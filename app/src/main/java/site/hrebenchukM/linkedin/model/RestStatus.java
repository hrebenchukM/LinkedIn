package site.hrebenchukM.linkedin.model;

import com.google.gson.annotations.SerializedName;

public class RestStatus {

    @SerializedName("code")
    public int code;

    @SerializedName("isOk")
    public boolean isOk;

    @SerializedName("phrase")
    public String phrase;
}
