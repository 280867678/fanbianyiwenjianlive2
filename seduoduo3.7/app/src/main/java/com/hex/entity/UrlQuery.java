package com.hex.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class UrlQuery {
    @SerializedName("last_update")
    public long last_update;
    @SerializedName("parsed_list")
    public List<String> parsed_list;
    @SerializedName("size")
    public int size;
    @SerializedName("url")
    public String url;
}
