package site.hrebenchukM.linkedin.model;

import com.google.gson.annotations.SerializedName;

public class RestResponse<T> {

    @SerializedName("status")
    public RestStatus status;

    @SerializedName("meta")
    public RestMeta meta;

    @SerializedName("data")
    public T data;
}
