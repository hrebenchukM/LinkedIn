package site.hrebenchukM.linkedin.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

public class RestMeta {

    @SerializedName("serviceName")
    public String serviceName;

    @SerializedName("pagination")
    public Object pagination;

    @SerializedName("cacheSeconds")
    public Integer cacheSeconds;

    @SerializedName("dataType")
    public String dataType;

    @SerializedName("manipulations")
    public List<String> manipulations;

    @SerializedName("links")
    public Map<String, String> links;

    @SerializedName("params")
    public Map<String, Object> params;

    @SerializedName("pathParams")
    public Object pathParams;
}
