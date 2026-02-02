package site.hrebenchukM.linkedin.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;

import site.hrebenchukM.linkedin.model.RestResponse;
//import site.hrebenchukM.linkedin.model.user.UserProfileModel;

public interface UserApi {

    // ===== AUTH =====
    @GET("user")
    Call<RestResponse<String>> login(
            @Header("Authorization") String basicAuth
    );

    // ===== PROFILE =====
//    @GET("user/profile")
//    Call<RestResponse<UserProfileModel>> profile();
}
