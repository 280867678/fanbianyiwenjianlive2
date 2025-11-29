package com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Slide.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home.Slide */
/* loaded from: classes2.dex */
public final class Slide {
    @NotNull
    public final String slide_pic;
    @NotNull
    public final String slide_url;

    public Slide(@NotNull String slide_pic, @NotNull String slide_url) {
        Intrinsics.m3923c(slide_pic, "slide_pic");
        Intrinsics.m3923c(slide_url, "slide_url");
        this.slide_pic = slide_pic;
        this.slide_url = slide_url;
    }

    public static /* synthetic */ Slide copy$default(Slide slide, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = slide.slide_pic;
        }
        if ((i & 2) != 0) {
            str2 = slide.slide_url;
        }
        return slide.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.slide_pic;
    }

    @NotNull
    public final String component2() {
        return this.slide_url;
    }

    @NotNull
    public final Slide copy(@NotNull String slide_pic, @NotNull String slide_url) {
        Intrinsics.m3923c(slide_pic, "slide_pic");
        Intrinsics.m3923c(slide_url, "slide_url");
        return new Slide(slide_pic, slide_url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Slide)) {
            return false;
        }
        Slide slide = (Slide) obj;
        return Intrinsics.m3933a((Object) this.slide_pic, (Object) slide.slide_pic) && Intrinsics.m3933a((Object) this.slide_url, (Object) slide.slide_url);
    }

    @NotNull
    public final String getSlide_pic() {
        return this.slide_pic;
    }

    @NotNull
    public final String getSlide_url() {
        return this.slide_url;
    }

    public int hashCode() {
        return (this.slide_pic.hashCode() * 31) + this.slide_url.hashCode();
    }

    @NotNull
    public String toString() {
        return "Slide(slide_pic=" + this.slide_pic + ", slide_url=" + this.slide_url + ')';
    }
}
