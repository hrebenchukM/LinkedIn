package site.hrebenchukM.linkedin.model.post;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Post {

    @SerializedName("id")
    private String id;

    @SerializedName("content")
    private String content;

    @SerializedName("createdAt")
    private String createdAt;

    @SerializedName("user")
    private PostUser user;

    @SerializedName("media")
    private List<PostMedia> media;

    // ===== GETTERS =====

    public String getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public PostUser getUser() {
        return user;
    }

    public List<PostMedia> getMedia() {
        return media;
    }
}
