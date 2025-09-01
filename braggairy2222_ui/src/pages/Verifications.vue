<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <verification-table
            v-if="verifications && verifications.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:verifications="verifications"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-verifications="getAllVerifications"
             >

            </verification-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import VerificationTable from "@/components/VerificationTable";
import VerificationService from "../services/VerificationService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    VerificationTable,
  },
  data() {
    return {
      verifications: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllVerifications(sortBy='verificationId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await VerificationService.getAllVerifications(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.verifications.length) {
					this.verifications = response.data.verifications;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching verifications:", error);
        }
        
      } catch (error) {
        console.error("Error fetching verification details:", error);
      }
    },
  },
  mounted() {
    this.getAllVerifications();
  },
  created() {
    this.$root.$on('searchQueryForVerificationsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllVerifications();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllVerifications('verificationId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
