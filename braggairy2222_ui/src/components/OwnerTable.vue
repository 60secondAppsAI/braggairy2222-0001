
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Owners</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalOwners = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalOwners">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Owner</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="OwnerId" type="text" placeholder="Enter OwnerId" v-model="ownerToAdd.ownerId"></base-input>
  <base-input label="OwnerName" type="text" placeholder="Enter OwnerName" v-model="ownerToAdd.ownerName"></base-input>
  <base-input label="OwnerEmail" type="text" placeholder="Enter OwnerEmail" v-model="ownerToAdd.ownerEmail"></base-input>
  <base-input label="OwnerPhoneNumber" type="text" placeholder="Enter OwnerPhoneNumber" v-model="ownerToAdd.ownerPhoneNumber"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Owners</span>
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
            <a-table :columns="columnsBound" :data-source="owners" :row-key="record => record.OwnerId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="ownerId" slot-scope="dataIndex">
	              	<router-link  :to="`/owner/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <OwnerPictureView :owners="owners" />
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
import OwnerService from "../services/OwnerService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import OwnerPictureView from './OwnerPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const ownersColumns = [
  "ownerId",
  "ownerId"
]

export default {
  props: {
    owners: {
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
    OwnerPictureView
  },

  data() {
    return {
      modalOwners: false,
        isTableView: false,

      columns: [
        {
          title: 'Owner Id',
		dataIndex: 'ownerId',
          visible: true,
          scopedSlots: { customRender: 'ownerId' },
          sorter: true
          //sorter: (a, b) => a.ownerId - b.ownerId,
          //sorter: (a, b) => a.ownerId.localeCompare(b.ownerId),
        },
        {
          title: 'Owner Name',
		dataIndex: 'ownerName',
          visible: true,
          scopedSlots: { customRender: 'ownerName' },
          sorter: true
          //sorter: (a, b) => a.ownerName - b.ownerName,
          //sorter: (a, b) => a.ownerName.localeCompare(b.ownerName),
        },
        {
          title: 'Owner Email',
		dataIndex: 'ownerEmail',
          visible: true,
          scopedSlots: { customRender: 'ownerEmail' },
          sorter: true
          //sorter: (a, b) => a.ownerEmail - b.ownerEmail,
          //sorter: (a, b) => a.ownerEmail.localeCompare(b.ownerEmail),
        },
        {
          title: 'Owner Phone Number',
		dataIndex: 'ownerPhoneNumber',
          visible: true,
          scopedSlots: { customRender: 'ownerPhoneNumber' },
          sorter: true
          //sorter: (a, b) => a.ownerPhoneNumber - b.ownerPhoneNumber,
          //sorter: (a, b) => a.ownerPhoneNumber.localeCompare(b.ownerPhoneNumber),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} owners`,
			},

			owners: [],
			ownerToAdd: {},

			ownersTable: {
				columns: [...ownersColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'ownerId',           // Column to sort by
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
			this.$root.$emit('searchQueryForOwnersChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderOwnersTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let ownersTableData = [];
			for (let i = 0; i < this.owners.length; i++) {
				ownersTableData.push({
					id: i,
					ownerId: this.owners[i].ownerId,
					ownerId: this.owners[i].ownerId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-owners', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalOwners = false;
	
	      const currentDate = new Date().getTime();
	      this.ownerToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.ownerToAdd);
	      console.log(jsonData);
	      
	      const res = await OwnerService.addOwner(jsonData);
	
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
	    this.renderOwnersTable();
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

.owner-link {
	color: #11ba81;
}

</style>
