package com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KSUser.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.model.response.KSUser */
/* loaded from: classes2.dex */
public final class KSUser {
    @NotNull
    public final String nickname;
    @NotNull
    public final String thumb;
    public final int uid;

    public KSUser(int i, @NotNull String thumb, @NotNull String nickname) {
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(nickname, "nickname");
        this.uid = i;
        this.thumb = thumb;
        this.nickname = nickname;
    }

    public static /* synthetic */ KSUser copy$default(KSUser kSUser, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = kSUser.uid;
        }
        if ((i2 & 2) != 0) {
            str = kSUser.thumb;
        }
        if ((i2 & 4) != 0) {
            str2 = kSUser.nickname;
        }
        return kSUser.copy(i, str, str2);
    }

    public final int component1() {
        return this.uid;
    }

    @NotNull
    public final String component2() {
        return this.thumb;
    }

    @NotNull
    public final String component3() {
        return this.nickname;
    }

    @NotNull
    public final KSUser copy(int i, @NotNull String thumb, @NotNull String nickname) {
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(nickname, "nickname");
        return new KSUser(i, thumb, nickname);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KSUser)) {
            return false;
        }
        KSUser kSUser = (KSUser) obj;
        return this.uid == kSUser.uid && Intrinsics.m3933a((Object) this.thumb, (Object) kSUser.thumb) && Intrinsics.m3933a((Object) this.nickname, (Object) kSUser.nickname);
    }

    @NotNull
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    public final int getUid() {
        return this.uid;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.uid).hashCode();
        return (((hashCode * 31) + this.thumb.hashCode()) * 31) + this.nickname.hashCode();
    }

    @NotNull
    public String toString() {
        return "KSUser(uid=" + this.uid + ", thumb=" + this.thumb + ", nickname=" + this.nickname + ')';
    }
}
