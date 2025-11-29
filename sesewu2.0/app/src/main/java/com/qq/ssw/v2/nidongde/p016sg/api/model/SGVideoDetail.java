package com.qq.ssw.v2.nidongde.p016sg.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SGVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.sg.api.model.SGVideoDetail */
/* loaded from: classes.dex */
public final class SGVideoDetail {

    /* renamed from: id */
    private final int f2947id;
    private final List<SGLabel> labls;
    private final String title;
    private final String videopath;

    public SGVideoDetail(int i, String str, String str2, List<SGLabel> list) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "videopath");
        C5964j.m2153e(list, "labls");
        this.f2947id = i;
        this.title = str;
        this.videopath = str2;
        this.labls = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SGVideoDetail copy$default(SGVideoDetail sGVideoDetail, int i, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sGVideoDetail.f2947id;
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
        return this.f2947id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.videopath;
    }

    public final List<SGLabel> component4() {
        return this.labls;
    }

    public final SGVideoDetail copy(int i, String str, String str2, List<SGLabel> list) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "videopath");
        C5964j.m2153e(list, "labls");
        return new SGVideoDetail(i, str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGVideoDetail)) {
            return false;
        }
        SGVideoDetail sGVideoDetail = (SGVideoDetail) obj;
        return this.f2947id == sGVideoDetail.f2947id && C5964j.m2157a(this.title, sGVideoDetail.title) && C5964j.m2157a(this.videopath, sGVideoDetail.videopath) && C5964j.m2157a(this.labls, sGVideoDetail.labls);
    }

    public final int getId() {
        return this.f2947id;
    }

    public final List<SGLabel> getLabls() {
        return this.labls;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVideopath() {
        return this.videopath;
    }

    public int hashCode() {
        return this.labls.hashCode() + outline.m3647S(this.videopath, outline.m3647S(this.title, Integer.hashCode(this.f2947id) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SGVideoDetail(id=");
        T.append(this.f2947id);
        T.append(", title=");
        T.append(this.title);
        T.append(", videopath=");
        T.append(this.videopath);
        T.append(", labls=");
        return outline.m3651O(T, this.labls, ')');
    }
}
