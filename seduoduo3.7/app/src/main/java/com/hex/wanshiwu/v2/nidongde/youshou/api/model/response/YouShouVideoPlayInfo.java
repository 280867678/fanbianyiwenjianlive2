package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideoPlayInfo */
/* loaded from: classes2.dex */
public final class YouShouVideoPlayInfo {
    @NotNull
    public final String key;
    @NotNull
    public final String m3u8;
    @NotNull
    public final String sid;

    public YouShouVideoPlayInfo(@NotNull String m3u8, @NotNull String key, @NotNull String sid) {
        Intrinsics.m3923c(m3u8, "m3u8");
        Intrinsics.m3923c(key, "key");
        Intrinsics.m3923c(sid, "sid");
        this.m3u8 = m3u8;
        this.key = key;
        this.sid = sid;
    }

    public static /* synthetic */ YouShouVideoPlayInfo copy$default(YouShouVideoPlayInfo youShouVideoPlayInfo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = youShouVideoPlayInfo.m3u8;
        }
        if ((i & 2) != 0) {
            str2 = youShouVideoPlayInfo.key;
        }
        if ((i & 4) != 0) {
            str3 = youShouVideoPlayInfo.sid;
        }
        return youShouVideoPlayInfo.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.m3u8;
    }

    @NotNull
    public final String component2() {
        return this.key;
    }

    @NotNull
    public final String component3() {
        return this.sid;
    }

    @NotNull
    public final YouShouVideoPlayInfo copy(@NotNull String m3u8, @NotNull String key, @NotNull String sid) {
        Intrinsics.m3923c(m3u8, "m3u8");
        Intrinsics.m3923c(key, "key");
        Intrinsics.m3923c(sid, "sid");
        return new YouShouVideoPlayInfo(m3u8, key, sid);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouVideoPlayInfo)) {
            return false;
        }
        YouShouVideoPlayInfo youShouVideoPlayInfo = (YouShouVideoPlayInfo) obj;
        return Intrinsics.m3933a((Object) this.m3u8, (Object) youShouVideoPlayInfo.m3u8) && Intrinsics.m3933a((Object) this.key, (Object) youShouVideoPlayInfo.key) && Intrinsics.m3933a((Object) this.sid, (Object) youShouVideoPlayInfo.sid);
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getM3u8() {
        return this.m3u8;
    }

    @NotNull
    public final String getSid() {
        return this.sid;
    }

    public int hashCode() {
        return (((this.m3u8.hashCode() * 31) + this.key.hashCode()) * 31) + this.sid.hashCode();
    }

    @NotNull
    public String toString() {
        return "YouShouVideoPlayInfo(m3u8=" + this.m3u8 + ", key=" + this.key + ", sid=" + this.sid + ')';
    }
}
