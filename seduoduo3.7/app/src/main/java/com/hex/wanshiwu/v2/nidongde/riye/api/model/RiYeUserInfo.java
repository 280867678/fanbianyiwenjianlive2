package com.hex.wanshiwu.v2.nidongde.riye.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeUserInfo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeUserInfo */
/* loaded from: classes2.dex */
public final class RiYeUserInfo {
    @Nullable
    public final String token;
    @Nullable
    public final String user_id;

    public RiYeUserInfo(@Nullable String str, @Nullable String str2) {
        this.user_id = str;
        this.token = str2;
    }

    public static /* synthetic */ RiYeUserInfo copy$default(RiYeUserInfo riYeUserInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = riYeUserInfo.user_id;
        }
        if ((i & 2) != 0) {
            str2 = riYeUserInfo.token;
        }
        return riYeUserInfo.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.user_id;
    }

    @Nullable
    public final String component2() {
        return this.token;
    }

    @NotNull
    public final RiYeUserInfo copy(@Nullable String str, @Nullable String str2) {
        return new RiYeUserInfo(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeUserInfo)) {
            return false;
        }
        RiYeUserInfo riYeUserInfo = (RiYeUserInfo) obj;
        return Intrinsics.m3933a((Object) this.user_id, (Object) riYeUserInfo.user_id) && Intrinsics.m3933a((Object) this.token, (Object) riYeUserInfo.token);
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    @Nullable
    public final String getUser_id() {
        return this.user_id;
    }

    public int hashCode() {
        String str = this.user_id;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.token;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "RiYeUserInfo(user_id=" + ((Object) this.user_id) + ", token=" + ((Object) this.token) + ')';
    }
}
