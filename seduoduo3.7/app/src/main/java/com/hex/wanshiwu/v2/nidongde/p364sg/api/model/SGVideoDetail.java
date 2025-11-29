package com.hex.wanshiwu.v2.nidongde.p364sg.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SGVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.api.model.SGVideoDetail */
/* loaded from: classes2.dex */
public final class SGVideoDetail {

    /* renamed from: id */
    public final int f31223id;
    @NotNull
    public final List<SGLabel> labls;
    @NotNull
    public final String title;
    @NotNull
    public final String videopath;

    public SGVideoDetail(int i, @NotNull String title, @NotNull String videopath, @NotNull List<SGLabel> labls) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(videopath, "videopath");
        Intrinsics.m3923c(labls, "labls");
        this.f31223id = i;
        this.title = title;
        this.videopath = videopath;
        this.labls = labls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SGVideoDetail copy$default(SGVideoDetail sGVideoDetail, int i, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sGVideoDetail.f31223id;
        }
        if ((i2 & 2) != 0) {
            str = sGVideoDetail.title;
        }
        if ((i2 & 4) != 0) {
            str2 = sGVideoDetail.videopath;
        }
        if ((i2 & 8) != 0) {
            list = sGVideoDetail.labls;
        }
        return sGVideoDetail.copy(i, str, str2, list);
    }

    public final int component1() {
        return this.f31223id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.videopath;
    }

    @NotNull
    public final List<SGLabel> component4() {
        return this.labls;
    }

    @NotNull
    public final SGVideoDetail copy(int i, @NotNull String title, @NotNull String videopath, @NotNull List<SGLabel> labls) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(videopath, "videopath");
        Intrinsics.m3923c(labls, "labls");
        return new SGVideoDetail(i, title, videopath, labls);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGVideoDetail)) {
            return false;
        }
        SGVideoDetail sGVideoDetail = (SGVideoDetail) obj;
        return this.f31223id == sGVideoDetail.f31223id && Intrinsics.m3933a((Object) this.title, (Object) sGVideoDetail.title) && Intrinsics.m3933a((Object) this.videopath, (Object) sGVideoDetail.videopath) && Intrinsics.m3933a(this.labls, sGVideoDetail.labls);
    }

    public final int getId() {
        return this.f31223id;
    }

    @NotNull
    public final List<SGLabel> getLabls() {
        return this.labls;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getVideopath() {
        return this.videopath;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31223id).hashCode();
        return (((((hashCode * 31) + this.title.hashCode()) * 31) + this.videopath.hashCode()) * 31) + this.labls.hashCode();
    }

    @NotNull
    public String toString() {
        return "SGVideoDetail(id=" + this.f31223id + ", title=" + this.title + ", videopath=" + this.videopath + ", labls=" + this.labls + ')';
    }
}
