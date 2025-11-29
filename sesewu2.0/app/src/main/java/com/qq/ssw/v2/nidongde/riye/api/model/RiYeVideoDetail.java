package com.qq.ssw.v2.nidongde.riye.api.model;

import java.util.ArrayList;
import java.util.List;
import tencent.p049at.C0969e;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: RiYeVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoDetail */
/* loaded from: classes.dex */
public final class RiYeVideoDetail {
    private final String cover;

    /* renamed from: id */
    private final int f2940id;
    private final List<RiYeVideoURL> rinfo;
    private final String tag_ids;
    private final String title;

    public RiYeVideoDetail(int i, String str, String str2, String str3, List<RiYeVideoURL> list) {
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "cover");
        this.f2940id = i;
        this.tag_ids = str;
        this.title = str2;
        this.cover = str3;
        this.rinfo = list;
    }

    public static /* synthetic */ RiYeVideoDetail copy$default(RiYeVideoDetail riYeVideoDetail, int i, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = riYeVideoDetail.f2940id;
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
        return this.f2940id;
    }

    public final String component2() {
        return this.tag_ids;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.cover;
    }

    public final List<RiYeVideoURL> component5() {
        return this.rinfo;
    }

    public final RiYeVideoDetail copy(int i, String str, String str2, String str3, List<RiYeVideoURL> list) {
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "cover");
        return new RiYeVideoDetail(i, str, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RiYeVideoDetail)) {
            return false;
        }
        RiYeVideoDetail riYeVideoDetail = (RiYeVideoDetail) obj;
        return this.f2940id == riYeVideoDetail.f2940id && C5964j.m2157a(this.tag_ids, riYeVideoDetail.tag_ids) && C5964j.m2157a(this.title, riYeVideoDetail.title) && C5964j.m2157a(this.cover, riYeVideoDetail.cover) && C5964j.m2157a(this.rinfo, riYeVideoDetail.rinfo);
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f2940id;
    }

    public final String getKw() {
        String str = this.tag_ids;
        return str != null ? (String) ((ArrayList) RxJavaPlugins.m7677n(C0969e.m9836p(str, new String[]{","}, false, 0, 6))).get(0) : "";
    }

    public final String getPlayUrl() {
        List<RiYeVideoURL> list = this.rinfo;
        return (list == null || !(list.isEmpty() ^ true)) ? "" : this.rinfo.get(0).getUrl();
    }

    public final List<RiYeVideoURL> getRinfo() {
        return this.rinfo;
    }

    public final String getTag_ids() {
        return this.tag_ids;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.f2940id) * 31;
        String str = this.tag_ids;
        int i = 0;
        int S = outline.m3647S(this.cover, outline.m3647S(this.title, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        List<RiYeVideoURL> list = this.rinfo;
        if (list != null) {
            i = list.hashCode();
        }
        return S + i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("RiYeVideoDetail(id=");
        T.append(this.f2940id);
        T.append(", tag_ids=");
        T.append((Object) this.tag_ids);
        T.append(", title=");
        T.append(this.title);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", rinfo=");
        return outline.m3651O(T, this.rinfo, ')');
    }
}
