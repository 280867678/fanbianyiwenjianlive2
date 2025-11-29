package com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.home;

import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.home.Data */
/* loaded from: classes2.dex */
public class Data {
    public long categoryId;
    public List<List> list;
    public long subCategoryId;

    public long getCategoryId() {
        return this.categoryId;
    }

    public List<List> getList() {
        return this.list;
    }

    public long getSubCategoryId() {
        return this.subCategoryId;
    }

    public void setCategoryId(long j) {
        this.categoryId = j;
    }

    public void setList(List<List> list) {
        this.list = list;
    }

    public void setSubCategoryId(long j) {
        this.subCategoryId = j;
    }
}
