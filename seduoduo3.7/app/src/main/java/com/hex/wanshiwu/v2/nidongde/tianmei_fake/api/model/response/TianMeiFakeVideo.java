package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiFakeVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideo */
/* loaded from: classes2.dex */
public final class TianMeiFakeVideo {

    /* renamed from: id */
    public final int f31374id;
    @NotNull
    public final String image;
    @NotNull
    public final String link;
    @NotNull
    public final String title;

    public TianMeiFakeVideo(int i, @NotNull String title, @NotNull String link, @NotNull String image) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(link, "link");
        Intrinsics.m3923c(image, "image");
        this.f31374id = i;
        this.title = title;
        this.link = link;
        this.image = image;
    }

    public static /* synthetic */ TianMeiFakeVideo copy$default(TianMeiFakeVideo tianMeiFakeVideo, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tianMeiFakeVideo.f31374id;
        }
        if ((i2 & 2) != 0) {
            str = tianMeiFakeVideo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = tianMeiFakeVideo.link;
        }
        if ((i2 & 8) != 0) {
            str3 = tianMeiFakeVideo.image;
        }
        return tianMeiFakeVideo.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f31374id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.link;
    }

    @NotNull
    public final String component4() {
        return this.image;
    }

    @NotNull
    public final TianMeiFakeVideo copy(int i, @NotNull String title, @NotNull String link, @NotNull String image) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(link, "link");
        Intrinsics.m3923c(image, "image");
        return new TianMeiFakeVideo(i, title, link, image);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TianMeiFakeVideo)) {
            return false;
        }
        TianMeiFakeVideo tianMeiFakeVideo = (TianMeiFakeVideo) obj;
        return this.f31374id == tianMeiFakeVideo.f31374id && Intrinsics.m3933a((Object) this.title, (Object) tianMeiFakeVideo.title) && Intrinsics.m3933a((Object) this.link, (Object) tianMeiFakeVideo.link) && Intrinsics.m3933a((Object) this.image, (Object) tianMeiFakeVideo.image);
    }

    public final int getId() {
        return this.f31374id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31374id).hashCode();
        return (((((hashCode * 31) + this.title.hashCode()) * 31) + this.link.hashCode()) * 31) + this.image.hashCode();
    }

    @NotNull
    public String toString() {
        return "TianMeiFakeVideo(id=" + this.f31374id + ", title=" + this.title + ", link=" + this.link + ", image=" + this.image + ')';
    }
}
