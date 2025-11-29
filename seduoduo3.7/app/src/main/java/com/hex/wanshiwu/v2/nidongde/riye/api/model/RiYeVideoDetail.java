package com.hex.wanshiwu.v2.nidongde.riye.api.model;

import java.util.List;
import kotlin.collections.CollectionsJVM;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: RiYeVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.model.RiYeVideoDetail */
/* loaded from: classes2.dex */
public final class RiYeVideoDetail {
    @NotNull
    public final String cover;

    /* renamed from: id */
    public final int f31179id;
    @Nullable
    public final List<RiYeVideoURL> rinfo;
    @Nullable
    public final String tag_ids;
    @NotNull
    public final String title;

    public RiYeVideoDetail(int i, @Nullable String str, @NotNull String title, @NotNull String cover, @Nullable List<RiYeVideoURL> list) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        this.f31179id = i;
        this.tag_ids = str;
        this.title = title;
        this.cover = cover;
        this.rinfo = list;
    }

    public static /* synthetic */ RiYeVideoDetail copy$default(RiYeVideoDetail riYeVideoDetail, int i, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = riYeVideoDetail.f31179id;
        }
        if ((i2 & 2) != 0) {
            str = riYeVideoDetail.tag_ids;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = riYeVideoDetail.title;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = riYeVideoDetail.cover;
        }
        String str6 = str3;
        List<RiYeVideoURL> list2 = list;
        if ((i2 & 16) != 0) {
            list2 = riYeVideoDetail.rinfo;
        }
        return riYeVideoDetail.copy(i, str4, str5, str6, list2);
    }

    public final int component1() {
        return this.f31179id;
    }

    @Nullable
    public final String component2() {
        return this.tag_ids;
    }

    @NotNull
    public final String component3() {
        return this.title;
    }

    @NotNull
    public final String component4() {
        return this.cover;
    }

    @Nullable
    public final List<RiYeVideoURL> component5() {
        return this.rinfo;
    }

    @NotNull
    public final RiYeVideoDetail copy(int i, @Nullable String str, @NotNull String title, @NotNull String cover, @Nullable List<RiYeVideoURL> list) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(cover, "cover");
        return new RiYeVideoDetail(i, str, title, cover, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeVideoDetail)) {
            return false;
        }
        RiYeVideoDetail riYeVideoDetail = (RiYeVideoDetail) obj;
        return this.f31179id == riYeVideoDetail.f31179id && Intrinsics.m3933a((Object) this.tag_ids, (Object) riYeVideoDetail.tag_ids) && Intrinsics.m3933a((Object) this.title, (Object) riYeVideoDetail.title) && Intrinsics.m3933a((Object) this.cover, (Object) riYeVideoDetail.cover) && Intrinsics.m3933a(this.rinfo, riYeVideoDetail.rinfo);
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f31179id;
    }

    @NotNull
    public final String getKw() {
        String str = this.tag_ids;
        return str != null ? (String) CollectionsJVM.m4216a((Iterable) StringsKt__StringsKt.m3686a((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)).get(0) : "";
    }

    @NotNull
    public final String getPlayUrl() {
        List<RiYeVideoURL> list = this.rinfo;
        return (list == null || !(list.isEmpty() ^ true)) ? "" : this.rinfo.get(0).getUrl();
    }

    @Nullable
    public final List<RiYeVideoURL> getRinfo() {
        return this.rinfo;
    }

    @Nullable
    public final String getTag_ids() {
        return this.tag_ids;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31179id).hashCode();
        int i = hashCode * 31;
        String str = this.tag_ids;
        int i2 = 0;
        int hashCode2 = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.title.hashCode()) * 31) + this.cover.hashCode()) * 31;
        List<RiYeVideoURL> list = this.rinfo;
        if (list != null) {
            i2 = list.hashCode();
        }
        return hashCode2 + i2;
    }

    @NotNull
    public String toString() {
        return "RiYeVideoDetail(id=" + this.f31179id + ", tag_ids=" + ((Object) this.tag_ids) + ", title=" + this.title + ", cover=" + this.cover + ", rinfo=" + this.rinfo + ')';
    }
}
