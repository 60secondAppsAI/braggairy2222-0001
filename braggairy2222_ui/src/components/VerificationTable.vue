
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Verifications</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalVerifications = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalVerifications">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Verification</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="VerificationId" type="text" placeholder="Enter VerificationId" v-model="verificationToAdd.verificationId"></base-input>
  <base-input label="VerificationType" type="text" placeholder="Enter VerificationType" v-model="verificationToAdd.verificationType"></base-input>
  <base-input label="VerificationStatus" type="text" placeholder="Enter VerificationStatus" v-model="verificationToAdd.verificationStatus"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Verifications</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="verifications" :row-key="record => record.VerificationId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="verificationId" slot-scope="dataIndex">
	              	<router-link  :to="`/verification/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <VerificationPictureView :verifications="verifications" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import VerificationService from "../services/VerificationService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import VerificationPictureView from './VerificationPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const verificationsColumns = [
  "verificationId",
  "verificationId"
]

export default {
  props: {
    verifications: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    VerificationPictureView
  },

  data() {
    return {
      modalVerifications: false,
        isTableView: false,

      columns: [
        {
          title: 'Verification Id',
		dataIndex: 'verificationId',
          visible: true,
          scopedSlots: { customRender: 'verificationId' },
          sorter: true
          //sorter: (a, b) => a.verificationId - b.verificationId,
          //sorter: (a, b) => a.verificationId.localeCompare(b.verificationId),
        },
        {
          title: 'Verification Type',
		dataIndex: 'verificationType',
          visible: true,
          scopedSlots: { customRender: 'verificationType' },
          sorter: true
          //sorter: (a, b) => a.verificationType - b.verificationType,
          //sorter: (a, b) => a.verificationType.localeCompare(b.verificationType),
        },
        {
          title: 'Verification Status',
		dataIndex: 'verificationStatus',
          visible: true,
          scopedSlots: { customRender: 'verificationStatus' },
          sorter: true
          //sorter: (a, b) => a.verificationStatus - b.verificationStatus,
          //sorter: (a, b) => a.verificationStatus.localeCompare(b.verificationStatus),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} verifications`,
			},

			verifications: [],
			verificationToAdd: {},

			verificationsTable: {
				columns: [...verificationsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'verificationId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForVerificationsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderVerificationsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let verificationsTableData = [];
			for (let i = 0; i < this.verifications.length; i++) {
				verificationsTableData.push({
					id: i,
					verificationId: this.verifications[i].verificationId,
					verificationId: this.verifications[i].verificationId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-verifications', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToOwnerDetail(id) {
	      this.$router.push({ name: 'OwnerDetail', params: { ownerId: id.toString() }})
	    },
	    routingToPropertyAmenityDetail(id) {
	      this.$router.push({ name: 'PropertyAmenityDetail', params: { propertyAmenityId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToInquiryDetail(id) {
	      this.$router.push({ name: 'InquiryDetail', params: { inquiryId: id.toString() }})
	    },
	    routingToImageDetail(id) {
	      this.$router.push({ name: 'ImageDetail', params: { imageId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToSupportTicketDetail(id) {
	      this.$router.push({ name: 'SupportTicketDetail', params: { supportTicketId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToFeedbackDetail(id) {
	      this.$router.push({ name: 'FeedbackDetail', params: { feedbackId: id.toString() }})
	    },
	    routingToCalendarDetail(id) {
	      this.$router.push({ name: 'CalendarDetail', params: { calendarId: id.toString() }})
	    },
	    routingToCityDetail(id) {
	      this.$router.push({ name: 'CityDetail', params: { cityId: id.toString() }})
	    },
	    routingToPromotionDetail(id) {
	      this.$router.push({ name: 'PromotionDetail', params: { promotionId: id.toString() }})
	    },
	    routingToVerificationDetail(id) {
	      this.$router.push({ name: 'VerificationDetail', params: { verificationId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalVerifications = false;
	
	      const currentDate = new Date().getTime();
	      this.verificationToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.verificationToAdd);
	      console.log(jsonData);
	      
	      const res = await VerificationService.addVerification(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderVerificationsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.verification-link {
	color: #11ba81;
}

</style>
