package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoVideoClassifyResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassify */
/* loaded from: classes2.dex */
public final class XiongMaoVideoClassify {

    /* renamed from: id */
    public final int f31890id;
    @NotNull
    public final String images;
    @NotNull
    public final String name;

    public XiongMaoVideoClassify(int i, @NotNull String name, @NotNull String images) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(images, "images");
        this.f31890id = i;
        this.name = name;
        this.images = images;
    }

    public static /* synthetic */ XiongMaoVideoClassify copy$default(XiongMaoVideoClassify xiongMaoVideoClassify, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiongMaoVideoClassify.f31890id;
        }
        if ((i2 & 2) != 0) {
            str = xiongMaoVideoClassify.name;
        }
        if ((i2 & 4) != 0) {
            str2 = xiongMaoVideoClassify.images;
        }
        return xiongMaoVideoClassify.copy(i, str, str2);
    }

    public final int component1() {
        return this.f31890id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.images;
    }

    @NotNull
    public final XiongMaoVideoClassify copy(int i, @NotNull String name, @NotNull String images) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(images, "images");
        return new XiongMaoVideoClassify(i, name, images);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoVideoClassify)) {
            return false;
        }
        XiongMaoVideoClassify xiongMaoVideoClassify = (XiongMaoVideoClassify) obj;
        return this.f31890id == xiongMaoVideoClassify.f31890id && Intrinsics.m3933a((Object) this.name, (Object) xiongMaoVideoClassify.name) && Intrinsics.m3933a((Object) this.images, (Object) xiongMaoVideoClassify.images);
    }

    public final int getId() {
        return this.f31890id;
    }

    @NotNull
    public final String getImages() {
        return this.images;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31890id).hashCode();
        return (((hashCode * 31) + this.name.hashCode()) * 31) + this.images.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoVideoClassify(id=" + this.f31890id + ", name=" + this.name + ", images=" + this.images + ')';
    }
}
