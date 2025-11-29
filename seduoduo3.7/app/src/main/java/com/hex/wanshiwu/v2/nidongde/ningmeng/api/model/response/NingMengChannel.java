package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NingMengChannel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.response.NingMengChannel */
/* loaded from: classes2.dex */
public final class NingMengChannel {

    /* renamed from: id */
    public final int f31055id;
    @NotNull
    public final String name;
    public final int sort;

    public NingMengChannel(int i, @NotNull String name, int i2) {
        Intrinsics.m3923c(name, "name");
        this.f31055id = i;
        this.name = name;
        this.sort = i2;
    }

    public static /* synthetic */ NingMengChannel copy$default(NingMengChannel ningMengChannel, int i, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = ningMengChannel.f31055id;
        }
        if ((i3 & 2) != 0) {
            str = ningMengChannel.name;
        }
        if ((i3 & 4) != 0) {
            i2 = ningMengChannel.sort;
        }
        return ningMengChannel.copy(i, str, i2);
    }

    public final int component1() {
        return this.f31055id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.sort;
    }

    @NotNull
    public final NingMengChannel copy(int i, @NotNull String name, int i2) {
        Intrinsics.m3923c(name, "name");
        return new NingMengChannel(i, name, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NingMengChannel)) {
            return false;
        }
        NingMengChannel ningMengChannel = (NingMengChannel) obj;
        return this.f31055id == ningMengChannel.f31055id && Intrinsics.m3933a((Object) this.name, (Object) ningMengChannel.name) && this.sort == ningMengChannel.sort;
    }

    public final int getId() {
        return this.f31055id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getSort() {
        return this.sort;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31055id).hashCode();
        hashCode2 = Integer.valueOf(this.sort).hashCode();
        return (((hashCode * 31) + this.name.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "NingMengChannel(id=" + this.f31055id + ", name=" + this.name + ", sort=" + this.sort + ')';
    }
}
