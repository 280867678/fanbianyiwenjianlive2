package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class VideoParentType implements Serializable {
    private String id;
    private String title;
    @JSONField(name = "type_list")
    private List<VideoType> typeList;

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public List<VideoType> getTypeList() {
        return this.typeList;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTypeList(List<VideoType> list) {
        this.typeList = list;
    }
}
