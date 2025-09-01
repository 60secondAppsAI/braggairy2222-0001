<template> 


    <div>
        <div class="row card-container">
            <div class="col verification-card" v-for="verification in verifications" :key="verification.verificationId">
                <div class="verification-info">
                
                         <div class="verification-image">
                            <img :src="require('@/assets/a01.png')" alt="Verification image" class="verification-img" />
                        </div>

        		<div class="verification-name"><a :href="'#verification/' +  verification.verificationId"  target="_blank" class="verification-link">{{ verification.verificationType }}</a></div>
		  	        		<div class="verification-detail">{{ verification.verificationStatus }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        verifications: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.verification-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.verification-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.verification-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.verification-info {
    margin-top: 0px;
}

.verification-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.verification-details p {
    margin-top: 0px;
    text-align: left;
}

.verification-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.verification-image {
	height: 200px;

}

.verification-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
