package com.hex.wanshiwu.v2.nidongde.youshou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YouShouVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideo */
/* loaded from: classes2.dex */
public final class YouShouVideo {
    @NotNull
    public final String name;
    @NotNull
    public final String pic;
    @NotNull
    public final String shichang;
    public final int type;
    @NotNull
    public final String vid;
    @NotNull
    public final String view_num;

    public YouShouVideo(@NotNull String vid, @NotNull String name, @NotNull String pic, @NotNull String view_num, @NotNull String shichang, int i) {
        Intrinsics.m3923c(vid, "vid");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(view_num, "view_num");
        Intrinsics.m3923c(shichang, "shichang");
        this.vid = vid;
        this.name = name;
        this.pic = pic;
        this.view_num = view_num;
        this.shichang = shichang;
        this.type = i;
    }

    public static /* synthetic */ YouShouVideo copy$default(YouShouVideo youShouVideo, String str, String str2, String str3, String str4, String str5, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = youShouVideo.vid;
        }
        if ((i2 & 2) != 0) {
            str2 = youShouVideo.name;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = youShouVideo.pic;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            str4 = youShouVideo.view_num;
        }
        String str8 = str4;
        if ((i2 & 16) != 0) {
            str5 = youShouVideo.shichang;
        }
        String str9 = str5;
        if ((i2 & 32) != 0) {
            i = youShouVideo.type;
        }
        return youShouVideo.copy(str, str6, str7, str8, str9, i);
    }

    @NotNull
    public final String component1() {
        return this.vid;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.pic;
    }

    @NotNull
    public final String component4() {
        return this.view_num;
    }

    @NotNull
    public final String component5() {
        return this.shichang;
    }

    public final int component6() {
        return this.type;
    }

    @NotNull
    public final YouShouVideo copy(@NotNull String vid, @NotNull String name, @NotNull String pic, @NotNull String view_num, @NotNull String shichang, int i) {
        Intrinsics.m3923c(vid, "vid");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(pic, "pic");
        Intrinsics.m3923c(view_num, "view_num");
        Intrinsics.m3923c(shichang, "shichang");
        return new YouShouVideo(vid, name, pic, view_num, shichang, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YouShouVideo)) {
            return false;
        }
        YouShouVideo youShouVideo = (YouShouVideo) obj;
        return Intrinsics.m3933a((Object) this.vid, (Object) youShouVideo.vid) && Intrinsics.m3933a((Object) this.name, (Object) youShouVideo.name) && Intrinsics.m3933a((Object) this.pic, (Object) youShouVideo.pic) && Intrinsics.m3933a((Object) this.view_num, (Object) youShouVideo.view_num) && Intrinsics.m3933a((Object) this.shichang, (Object) youShouVideo.shichang) && this.type == youShouVideo.type;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    public final String getShichang() {
        return this.shichang;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final String getVid() {
        return this.vid;
    }

    @NotNull
    public final String getView_num() {
        return this.view_num;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.type).hashCode();
        return (((((((((this.vid.hashCode() * 31) + this.name.hashCode()) * 31) + this.pic.hashCode()) * 31) + this.view_num.hashCode()) * 31) + this.shichang.hashCode()) * 31) + hashCode;
    }

    public final boolean isNotAd() {
        return this.type == 1;
    }

    @NotNull
    public String toString() {
        return "YouShouVideo(vid=" + this.vid + ", name=" + this.name + ", pic=" + this.pic + ", view_num=" + this.view_num + ", shichang=" + this.shichang + ", type=" + this.type + ')';
    }
}
