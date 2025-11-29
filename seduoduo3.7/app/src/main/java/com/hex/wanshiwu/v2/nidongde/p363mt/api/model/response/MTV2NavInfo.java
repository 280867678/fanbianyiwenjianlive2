package com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MTV2NavInfoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.model.response.MTV2NavInfo */
/* loaded from: classes2.dex */
public final class MTV2NavInfo {
    public final int type_id;
    @NotNull
    public final String type_name;

    public MTV2NavInfo(int i, @NotNull String type_name) {
        Intrinsics.m3923c(type_name, "type_name");
        this.type_id = i;
        this.type_name = type_name;
    }

    public static /* synthetic */ MTV2NavInfo copy$default(MTV2NavInfo mTV2NavInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mTV2NavInfo.type_id;
        }
        if ((i2 & 2) != 0) {
            str = mTV2NavInfo.type_name;
        }
        return mTV2NavInfo.copy(i, str);
    }

    public final int component1() {
        return this.type_id;
    }

    @NotNull
    public final String component2() {
        return this.type_name;
    }

    @NotNull
    public final MTV2NavInfo copy(int i, @NotNull String type_name) {
        Intrinsics.m3923c(type_name, "type_name");
        return new MTV2NavInfo(i, type_name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MTV2NavInfo)) {
            return false;
        }
        MTV2NavInfo mTV2NavInfo = (MTV2NavInfo) obj;
        return this.type_id == mTV2NavInfo.type_id && Intrinsics.m3933a((Object) this.type_name, (Object) mTV2NavInfo.type_name);
    }

    public final int getType_id() {
        return this.type_id;
    }

    @NotNull
    public final String getType_name() {
        return this.type_name;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.type_id).hashCode();
        return (hashCode * 31) + this.type_name.hashCode();
    }

    @NotNull
    public String toString() {
        return "MTV2NavInfo(type_id=" + this.type_id + ", type_name=" + this.type_name + ')';
    }
}
