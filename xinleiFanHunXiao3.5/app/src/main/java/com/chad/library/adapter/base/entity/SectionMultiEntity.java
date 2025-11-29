package com.chad.library.adapter.base.entity;

import java.io.Serializable;

/* loaded from: classes7.dex */
public abstract class SectionMultiEntity<T> implements Serializable, MultiItemEntity {
    public String header;
    public boolean isHeader;

    /* renamed from: t */
    public T f927t;

    public SectionMultiEntity(T t) {
        this.isHeader = false;
        this.header = null;
        this.f927t = t;
    }

    public SectionMultiEntity(boolean z, String str) {
        this.isHeader = z;
        this.header = str;
        this.f927t = null;
    }
}
