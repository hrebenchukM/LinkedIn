package site.hrebenchukM.linkedin.model;

import com.google.gson.annotations.SerializedName;

public class RestPagination {

    @SerializedName("currentPage")
    public int currentPage;

    @SerializedName("perPage")
    public int perPage;

    @SerializedName("lastPage")
    public int lastPage;

    @SerializedName("totalItems")
    public int totalItems;

    @SerializedName("firstPageHref")
    public String firstPageHref;
}
