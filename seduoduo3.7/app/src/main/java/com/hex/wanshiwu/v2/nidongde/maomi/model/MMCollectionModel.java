package com.hex.wanshiwu.v2.nidongde.maomi.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MMCollectionModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.model.MMCollectionModel */
/* loaded from: classes2.dex */
public final class MMCollectionModel {
    @NotNull
    public final String describe;

    /* renamed from: id */
    public final int f30998id;
    @NotNull
    public final String image;
    @NotNull
    public final String name;

    public MMCollectionModel(int i, @NotNull String image, @NotNull String name, @NotNull String describe) {
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(describe, "describe");
        this.f30998id = i;
        this.image = image;
        this.name = name;
        this.describe = describe;
    }

    @NotNull
    public final String getDescribe() {
        return this.describe;
    }

    public final int getId() {
        return this.f30998id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }
}
