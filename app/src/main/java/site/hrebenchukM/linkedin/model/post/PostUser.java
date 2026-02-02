package site.hrebenchukM.linkedin.model.post;

import com.google.gson.annotations.SerializedName;

public class PostUser {

    @SerializedName("firstName")
    private String firstName;

    @SerializedName("secondName")
    private String secondName;

    @SerializedName("avatarUrl")
    private String avatarUrl;

    @SerializedName("position")
    private String position;

    // ===== GETTERS =====

    public String getFirstName() {
        return firstName;
    }

    public String getSecondName() {
        return secondName;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public String getPosition() {
        return position;
    }
}
