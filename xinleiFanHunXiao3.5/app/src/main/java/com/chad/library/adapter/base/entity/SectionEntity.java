package com.chad.library.adapter.base.entity;

import java.io.Serializable;

/* loaded from: classes7.dex */
public abstract class SectionEntity<T> implements Serializable {
    public String header;
    public boolean isHeader;

    /* renamed from: t */
    public T f926t;

    public SectionEntity(T t) {
        this.isHeader = false;
        this.header = null;
        this.f926t = t;
    }

    public SectionEntity(boolean z, String str) {
        this.isHeader = z;
        this.header = str;
        this.f926t = null;
    }
}
