package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class VideoParentType implements Serializable {

    /* renamed from: id */
    private String f27065id;
    private String title;
    @JSONField(name = "type_list")
    private List<VideoType> typeList;

    public String getId() {
        return this.f27065id;
    }

    public void setId(String str) {
        this.f27065id = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public List<VideoType> getTypeList() {
        return this.typeList;
    }

    public void setTypeList(List<VideoType> list) {
        this.typeList = list;
    }
}
