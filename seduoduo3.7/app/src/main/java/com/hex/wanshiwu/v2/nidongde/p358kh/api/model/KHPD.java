package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHPD.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHPD */
/* loaded from: classes2.dex */
public final class KHPD {
    @NotNull
    public final String channelId;
    @NotNull
    public final String channelName;
    @NotNull
    public final String image;

    public KHPD(@NotNull String channelId, @NotNull String channelName, @NotNull String image) {
        Intrinsics.m3923c(channelId, "channelId");
        Intrinsics.m3923c(channelName, "channelName");
        Intrinsics.m3923c(image, "image");
        this.channelId = channelId;
        this.channelName = channelName;
        this.image = image;
    }

    public static /* synthetic */ KHPD copy$default(KHPD khpd, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = khpd.channelId;
        }
        if ((i & 2) != 0) {
            str2 = khpd.channelName;
        }
        if ((i & 4) != 0) {
            str3 = khpd.image;
        }
        return khpd.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.channelId;
    }

    @NotNull
    public final String component2() {
        return this.channelName;
    }

    @NotNull
    public final String component3() {
        return this.image;
    }

    @NotNull
    public final KHPD copy(@NotNull String channelId, @NotNull String channelName, @NotNull String image) {
        Intrinsics.m3923c(channelId, "channelId");
        Intrinsics.m3923c(channelName, "channelName");
        Intrinsics.m3923c(image, "image");
        return new KHPD(channelId, channelName, image);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHPD)) {
            return false;
        }
        KHPD khpd = (KHPD) obj;
        return Intrinsics.m3933a((Object) this.channelId, (Object) khpd.channelId) && Intrinsics.m3933a((Object) this.channelName, (Object) khpd.channelName) && Intrinsics.m3933a((Object) this.image, (Object) khpd.image);
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final String getChannelName() {
        return this.channelName;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public int hashCode() {
        return (((this.channelId.hashCode() * 31) + this.channelName.hashCode()) * 31) + this.image.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHPD(channelId=" + this.channelId + ", channelName=" + this.channelName + ", image=" + this.image + ')';
    }
}
