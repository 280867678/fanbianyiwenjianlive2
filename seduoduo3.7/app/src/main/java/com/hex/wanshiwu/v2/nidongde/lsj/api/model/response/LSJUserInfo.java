package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJTravelerResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJUserInfo */
/* loaded from: classes2.dex */
public final class LSJUserInfo {
    @NotNull
    public final String imgDomain;
    @Nullable
    public final String token;

    public LSJUserInfo(@Nullable String str, @NotNull String imgDomain) {
        Intrinsics.m3923c(imgDomain, "imgDomain");
        this.token = str;
        this.imgDomain = imgDomain;
    }

    public static /* synthetic */ LSJUserInfo copy$default(LSJUserInfo lSJUserInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJUserInfo.token;
        }
        if ((i & 2) != 0) {
            str2 = lSJUserInfo.imgDomain;
        }
        return lSJUserInfo.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.token;
    }

    @NotNull
    public final String component2() {
        return this.imgDomain;
    }

    @NotNull
    public final LSJUserInfo copy(@Nullable String str, @NotNull String imgDomain) {
        Intrinsics.m3923c(imgDomain, "imgDomain");
        return new LSJUserInfo(str, imgDomain);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJUserInfo)) {
            return false;
        }
        LSJUserInfo lSJUserInfo = (LSJUserInfo) obj;
        return Intrinsics.m3933a((Object) this.token, (Object) lSJUserInfo.token) && Intrinsics.m3933a((Object) this.imgDomain, (Object) lSJUserInfo.imgDomain);
    }

    @NotNull
    public final String getImgDomain() {
        return this.imgDomain;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.token;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.imgDomain.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJUserInfo(token=" + ((Object) this.token) + ", imgDomain=" + this.imgDomain + ')';
    }
}
