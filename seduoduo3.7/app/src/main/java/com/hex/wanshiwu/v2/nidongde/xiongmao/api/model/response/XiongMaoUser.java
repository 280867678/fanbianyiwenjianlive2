package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoUser.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoUser */
/* loaded from: classes2.dex */
public final class XiongMaoUser {
    @NotNull
    public final String small_avatar;
    @NotNull
    public final String username;

    public XiongMaoUser(@NotNull String username, @NotNull String small_avatar) {
        Intrinsics.m3923c(username, "username");
        Intrinsics.m3923c(small_avatar, "small_avatar");
        this.username = username;
        this.small_avatar = small_avatar;
    }

    public static /* synthetic */ XiongMaoUser copy$default(XiongMaoUser xiongMaoUser, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiongMaoUser.username;
        }
        if ((i & 2) != 0) {
            str2 = xiongMaoUser.small_avatar;
        }
        return xiongMaoUser.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.username;
    }

    @NotNull
    public final String component2() {
        return this.small_avatar;
    }

    @NotNull
    public final XiongMaoUser copy(@NotNull String username, @NotNull String small_avatar) {
        Intrinsics.m3923c(username, "username");
        Intrinsics.m3923c(small_avatar, "small_avatar");
        return new XiongMaoUser(username, small_avatar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoUser)) {
            return false;
        }
        XiongMaoUser xiongMaoUser = (XiongMaoUser) obj;
        return Intrinsics.m3933a((Object) this.username, (Object) xiongMaoUser.username) && Intrinsics.m3933a((Object) this.small_avatar, (Object) xiongMaoUser.small_avatar);
    }

    @NotNull
    public final String getSmall_avatar() {
        return this.small_avatar;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (this.username.hashCode() * 31) + this.small_avatar.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoUser(username=" + this.username + ", small_avatar=" + this.small_avatar + ')';
    }
}
