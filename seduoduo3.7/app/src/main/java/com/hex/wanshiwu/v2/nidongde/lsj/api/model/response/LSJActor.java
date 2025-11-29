package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJActorsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJActor */
/* loaded from: classes2.dex */
public final class LSJActor {
    @NotNull
    public final String logo;
    @NotNull
    public final String nickName;
    public final int userId;

    public LSJActor(int i, @NotNull String nickName, @NotNull String logo) {
        Intrinsics.m3923c(nickName, "nickName");
        Intrinsics.m3923c(logo, "logo");
        this.userId = i;
        this.nickName = nickName;
        this.logo = logo;
    }

    public static /* synthetic */ LSJActor copy$default(LSJActor lSJActor, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lSJActor.userId;
        }
        if ((i2 & 2) != 0) {
            str = lSJActor.nickName;
        }
        if ((i2 & 4) != 0) {
            str2 = lSJActor.logo;
        }
        return lSJActor.copy(i, str, str2);
    }

    public final int component1() {
        return this.userId;
    }

    @NotNull
    public final String component2() {
        return this.nickName;
    }

    @NotNull
    public final String component3() {
        return this.logo;
    }

    @NotNull
    public final LSJActor copy(int i, @NotNull String nickName, @NotNull String logo) {
        Intrinsics.m3923c(nickName, "nickName");
        Intrinsics.m3923c(logo, "logo");
        return new LSJActor(i, nickName, logo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJActor)) {
            return false;
        }
        LSJActor lSJActor = (LSJActor) obj;
        return this.userId == lSJActor.userId && Intrinsics.m3933a((Object) this.nickName, (Object) lSJActor.nickName) && Intrinsics.m3933a((Object) this.logo, (Object) lSJActor.logo);
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    @NotNull
    public final String getLogoUrl() {
        return "LSJ_IMG:" + ((Object) AppConst.LSJConfig.f28820e) + '/' + this.logo + "?m=1&w=600";
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    public final int getUserId() {
        return this.userId;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.userId).hashCode();
        return (((hashCode * 31) + this.nickName.hashCode()) * 31) + this.logo.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJActor(userId=" + this.userId + ", nickName=" + this.nickName + ", logo=" + this.logo + ')';
    }
}
