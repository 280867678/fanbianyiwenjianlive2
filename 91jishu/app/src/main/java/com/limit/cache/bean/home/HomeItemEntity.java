package com.limit.cache.bean.home;

import com.limit.cache.bean.HomeItemDataEntity;
import java.util.List;

/* loaded from: classes.dex */
public class HomeItemEntity {
    private List<HomeItemDataEntity> data;

    /* renamed from: id */
    private int f22869id;
    private int mx_showmore;
    private int pic_type;
    private String remark;
    private String title;
    private int type;

    public List<HomeItemDataEntity> getData() {
        return this.data;
    }

    public int getId() {
        return this.f22869id;
    }

    public int getMx_showmore() {
        return this.mx_showmore;
    }

    public int getPic_type() {
        return this.pic_type;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setData(List<HomeItemDataEntity> list) {
        this.data = list;
    }

    public void setId(int i) {
        this.f22869id = i;
    }

    public void setMx_showmore(int i) {
        this.mx_showmore = i;
    }

    public void setPic_type(int i) {
        this.pic_type = i;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }
}
