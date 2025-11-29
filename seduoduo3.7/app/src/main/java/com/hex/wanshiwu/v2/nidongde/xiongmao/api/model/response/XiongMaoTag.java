package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoTag */
/* loaded from: classes2.dex */
public final class XiongMaoTag {

    /* renamed from: id */
    public final int f31888id;
    @NotNull
    public final String name;

    public XiongMaoTag(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        this.f31888id = i;
        this.name = name;
    }

    public static /* synthetic */ XiongMaoTag copy$default(XiongMaoTag xiongMaoTag, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xiongMaoTag.f31888id;
        }
        if ((i2 & 2) != 0) {
            str = xiongMaoTag.name;
        }
        return xiongMaoTag.copy(i, str);
    }

    public final int component1() {
        return this.f31888id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final XiongMaoTag copy(int i, @NotNull String name) {
        Intrinsics.m3923c(name, "name");
        return new XiongMaoTag(i, name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoTag)) {
            return false;
        }
        XiongMaoTag xiongMaoTag = (XiongMaoTag) obj;
        return this.f31888id == xiongMaoTag.f31888id && Intrinsics.m3933a((Object) this.name, (Object) xiongMaoTag.name);
    }

    public final int getId() {
        return this.f31888id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31888id).hashCode();
        return (hashCode * 31) + this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoTag(id=" + this.f31888id + ", name=" + this.name + ')';
    }
}
