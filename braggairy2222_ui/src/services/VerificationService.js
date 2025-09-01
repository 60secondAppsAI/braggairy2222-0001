import http from "../http-common"; 

class VerificationService {
  getAllVerifications(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/verification/verifications`, searchDTO);
  }
 

  get(verificationId) {
    return this.getRequest(`/verification/${verificationId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/verification?field=${matchData}`, null);
  }

  addVerification(data) {
    return http.post("/verification/addVerification", data);
  }

  update(data) {
  	return http.post("/verification/updateVerification", data);
  }
  
  uploadImage(data,verificationId) {
  	return http.postForm("/verification/uploadImage/"+verificationId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new VerificationService();
