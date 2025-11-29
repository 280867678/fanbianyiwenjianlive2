package com.qq.ssw.v2.nidongde.maomi.model;

import tencent.p583s1.outline;

/* compiled from: MMCollectionModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMCollectionModel */
/* loaded from: classes.dex */
public final class MMCollectionModel {
    private final String describe;

    /* renamed from: id */
    private final int f2872id;
    private final String image;
    private final String name;

    public MMCollectionModel(int i, String str, String str2, String str3) {
        outline.m3612n0(str, "image", str2, "name", str3, "describe");
        this.f2872id = i;
        this.image = str;
        this.name = str2;
        this.describe = str3;
    }

    public final String getDescribe() {
        return this.describe;
    }

    public final int getId() {
        return this.f2872id;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }
}
