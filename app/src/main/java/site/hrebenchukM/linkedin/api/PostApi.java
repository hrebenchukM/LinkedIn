package site.hrebenchukM.linkedin.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import site.hrebenchukM.linkedin.model.RestResponse;
import site.hrebenchukM.linkedin.model.post.Post;

import java.util.List;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface PostApi {

    @GET("post")
    Call<RestResponse<List<Post>>> getPosts(
            @Query("page") int page,
            @Query("perPage") int perPage
    );

    @Multipart
    @POST("post")
    Call<RestResponse<Post>> createPost(
            @Part("content") RequestBody content,
            @Part MultipartBody.Part image
    );


}
