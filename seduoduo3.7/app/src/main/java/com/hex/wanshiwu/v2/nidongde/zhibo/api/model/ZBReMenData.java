package com.hex.wanshiwu.v2.nidongde.zhibo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZBReMenResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zhibo.api.model.ZBReMenData */
/* loaded from: classes2.dex */
public final class ZBReMenData {
    @NotNull
    public final String avatar;
    @NotNull
    public final String nums;
    @NotNull
    public final String pull;
    @NotNull
    public final String user_nicename;

    public ZBReMenData(@NotNull String pull, @NotNull String nums, @NotNull String avatar, @NotNull String user_nicename) {
        Intrinsics.m3923c(pull, "pull");
        Intrinsics.m3923c(nums, "nums");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(user_nicename, "user_nicename");
        this.pull = pull;
        this.nums = nums;
        this.avatar = avatar;
        this.user_nicename = user_nicename;
    }

    public static /* synthetic */ ZBReMenData copy$default(ZBReMenData zBReMenData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = zBReMenData.pull;
        }
        if ((i & 2) != 0) {
            str2 = zBReMenData.nums;
        }
        if ((i & 4) != 0) {
            str3 = zBReMenData.avatar;
        }
        if ((i & 8) != 0) {
            str4 = zBReMenData.user_nicename;
        }
        return zBReMenData.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.pull;
    }

    @NotNull
    public final String component2() {
        return this.nums;
    }

    @NotNull
    public final String component3() {
        return this.avatar;
    }

    @NotNull
    public final String component4() {
        return this.user_nicename;
    }

    @NotNull
    public final ZBReMenData copy(@NotNull String pull, @NotNull String nums, @NotNull String avatar, @NotNull String user_nicename) {
        Intrinsics.m3923c(pull, "pull");
        Intrinsics.m3923c(nums, "nums");
        Intrinsics.m3923c(avatar, "avatar");
        Intrinsics.m3923c(user_nicename, "user_nicename");
        return new ZBReMenData(pull, nums, avatar, user_nicename);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZBReMenData)) {
            return false;
        }
        ZBReMenData zBReMenData = (ZBReMenData) obj;
        return Intrinsics.m3933a((Object) this.pull, (Object) zBReMenData.pull) && Intrinsics.m3933a((Object) this.nums, (Object) zBReMenData.nums) && Intrinsics.m3933a((Object) this.avatar, (Object) zBReMenData.avatar) && Intrinsics.m3933a((Object) this.user_nicename, (Object) zBReMenData.user_nicename);
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getNums() {
        return this.nums;
    }

    @NotNull
    public final String getPull() {
        return this.pull;
    }

    @NotNull
    public final String getUser_nicename() {
        return this.user_nicename;
    }

    public int hashCode() {
        return (((((this.pull.hashCode() * 31) + this.nums.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.user_nicename.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZBReMenData(pull=" + this.pull + ", nums=" + this.nums + ", avatar=" + this.avatar + ", user_nicename=" + this.user_nicename + ')';
    }
}
