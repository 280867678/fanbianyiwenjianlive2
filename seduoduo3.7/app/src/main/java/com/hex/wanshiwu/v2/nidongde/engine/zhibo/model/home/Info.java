package com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Info.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.zhibo.model.home.Info */
/* loaded from: classes2.dex */
public final class Info {
    @NotNull
    public final List<Video> list;
    @NotNull
    public final List<Slide> slide;

    public Info(@NotNull List<Video> list, @NotNull List<Slide> slide) {
        Intrinsics.m3923c(list, "list");
        Intrinsics.m3923c(slide, "slide");
        this.list = list;
        this.slide = slide;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Info copy$default(Info info, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = info.list;
        }
        if ((i & 2) != 0) {
            list2 = info.slide;
        }
        return info.copy(list, list2);
    }

    @NotNull
    public final List<Video> component1() {
        return this.list;
    }

    @NotNull
    public final List<Slide> component2() {
        return this.slide;
    }

    @NotNull
    public final Info copy(@NotNull List<Video> list, @NotNull List<Slide> slide) {
        Intrinsics.m3923c(list, "list");
        Intrinsics.m3923c(slide, "slide");
        return new Info(list, slide);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Info)) {
            return false;
        }
        Info info = (Info) obj;
        return Intrinsics.m3933a(this.list, info.list) && Intrinsics.m3933a(this.slide, info.slide);
    }

    @NotNull
    public final List<Video> getList() {
        return this.list;
    }

    @NotNull
    public final List<Slide> getSlide() {
        return this.slide;
    }

    public int hashCode() {
        return (this.list.hashCode() * 31) + this.slide.hashCode();
    }

    @NotNull
    public String toString() {
        return "Info(list=" + this.list + ", slide=" + this.slide + ')';
    }
}
