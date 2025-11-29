package com.hex.wanshiwu.v2.nidongde.shanque.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ShanQueVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.api.model.ShanQueUserInfo */
/* loaded from: classes2.dex */
public final class ShanQueUserInfo {
    @NotNull
    public final String avatar;
    @NotNull

    /* renamed from: id */
    public final String f31290id;
    @NotNull
    public final String signature;
    @NotNull
    public final String user_nicename;

    public ShanQueUserInfo(@NotNull String id, @NotNull String user_nicename, @NotNull String avatar, @NotNull String signature) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(user_nicename, "user_nicename");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(signature, "signature");
        this.f31290id = id;
        this.user_nicename = user_nicename;
        this.avatar = avatar;
        this.signature = signature;
    }

    public static /* synthetic */ ShanQueUserInfo copy$default(ShanQueUserInfo shanQueUserInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shanQueUserInfo.f31290id;
        }
        if ((i & 2) != 0) {
            str2 = shanQueUserInfo.user_nicename;
        }
        if ((i & 4) != 0) {
            str3 = shanQueUserInfo.avatar;
        }
        if ((i & 8) != 0) {
            str4 = shanQueUserInfo.signature;
        }
        return shanQueUserInfo.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.f31290id;
    }

    @NotNull
    public final String component2() {
        return this.user_nicename;
    }

    @NotNull
    public final String component3() {
        return this.avatar;
    }

    @NotNull
    public final String component4() {
        return this.signature;
    }

    @NotNull
    public final ShanQueUserInfo copy(@NotNull String id, @NotNull String user_nicename, @NotNull String avatar, @NotNull String signature) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(user_nicename, "user_nicename");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(signature, "signature");
        return new ShanQueUserInfo(id, user_nicename, avatar, signature);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShanQueUserInfo)) {
            return false;
        }
        ShanQueUserInfo shanQueUserInfo = (ShanQueUserInfo) obj;
        return Intrinsics.m3933a((Object) this.f31290id, (Object) shanQueUserInfo.f31290id) && Intrinsics.m3933a((Object) this.user_nicename, (Object) shanQueUserInfo.user_nicename) && Intrinsics.m3933a((Object) this.avatar, (Object) shanQueUserInfo.avatar) && Intrinsics.m3933a((Object) this.signature, (Object) shanQueUserInfo.signature);
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getId() {
        return this.f31290id;
    }

    @NotNull
    public final String getSignature() {
        return this.signature;
    }

    @NotNull
    public final String getUser_nicename() {
        return this.user_nicename;
    }

    public int hashCode() {
        return (((((this.f31290id.hashCode() * 31) + this.user_nicename.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.signature.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShanQueUserInfo(id=" + this.f31290id + ", user_nicename=" + this.user_nicename + ", avatar=" + this.avatar + ", signature=" + this.signature + ')';
    }
}
