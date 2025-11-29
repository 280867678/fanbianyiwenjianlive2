package com.limit.cache.bean;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class VideoTag implements Serializable, MultiItemEntity {
    private String category_id;

    /* renamed from: id */
    private String f20715id;
    private boolean isSelected;
    private String title;
    private int type;

    public final String getCategory_id() {
        return this.category_id;
    }

    public final String getId() {
        return this.f20715id;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.type;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setCategory_id(String str) {
        this.category_id = str;
    }

    public final void setId(String str) {
        this.f20715id = str;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
