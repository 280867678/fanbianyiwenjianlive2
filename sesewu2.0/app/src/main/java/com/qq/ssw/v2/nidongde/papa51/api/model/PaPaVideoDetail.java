package com.qq.ssw.v2.nidongde.papa51.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: PaPaVideoDetail.kt */
/* renamed from: com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideoDetail */
/* loaded from: classes.dex */
public final class PaPaVideoDetail {
    private final List<PaPaPlayUrl> play_url;
    private final String v_cover;
    private final int v_id;
    private final String v_label_name;
    private final String v_title;
    private final int vc_id;
    private final String vc_ids;

    public PaPaVideoDetail(int i, String str, String str2, String str3, int i2, String str4, List<PaPaPlayUrl> list) {
        C5964j.m2153e(str, "v_title");
        C5964j.m2153e(str2, "v_cover");
        C5964j.m2153e(str3, "v_label_name");
        C5964j.m2153e(str4, "vc_ids");
        C5964j.m2153e(list, "play_url");
        this.v_id = i;
        this.v_title = str;
        this.v_cover = str2;
        this.v_label_name = str3;
        this.vc_id = i2;
        this.vc_ids = str4;
        this.play_url = list;
    }

    public static /* synthetic */ PaPaVideoDetail copy$default(PaPaVideoDetail paPaVideoDetail, int i, String str, String str2, String str3, int i2, String str4, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = paPaVideoDetail.v_id;
        }
        if ((i3 & 2) != 0) {
            str = paPaVideoDetail.v_title;
        }
        String str5 = str;
        if ((i3 & 4) != 0) {
            str2 = paPaVideoDetail.v_cover;
        }
        String str6 = str2;
        if ((i3 & 8) != 0) {
            str3 = paPaVideoDetail.v_label_name;
        }
        String str7 = str3;
        if ((i3 & 16) != 0) {
            i2 = paPaVideoDetail.vc_id;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            str4 = paPaVideoDetail.vc_ids;
        }
        String str8 = str4;
        List<PaPaPlayUrl> list2 = list;
        if ((i3 & 64) != 0) {
            list2 = paPaVideoDetail.play_url;
        }
        return paPaVideoDetail.copy(i, str5, str6, str7, i4, str8, list2);
    }

    public final int component1() {
        return this.v_id;
    }

    public final String component2() {
        return this.v_title;
    }

    public final String component3() {
        return this.v_cover;
    }

    public final String component4() {
        return this.v_label_name;
    }

    public final int component5() {
        return this.vc_id;
    }

    public final String component6() {
        return this.vc_ids;
    }

    public final List<PaPaPlayUrl> component7() {
        return this.play_url;
    }

    public final PaPaVideoDetail copy(int i, String str, String str2, String str3, int i2, String str4, List<PaPaPlayUrl> list) {
        C5964j.m2153e(str, "v_title");
        C5964j.m2153e(str2, "v_cover");
        C5964j.m2153e(str3, "v_label_name");
        C5964j.m2153e(str4, "vc_ids");
        C5964j.m2153e(list, "play_url");
        return new PaPaVideoDetail(i, str, str2, str3, i2, str4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaPaVideoDetail)) {
            return false;
        }
        PaPaVideoDetail paPaVideoDetail = (PaPaVideoDetail) obj;
        return this.v_id == paPaVideoDetail.v_id && C5964j.m2157a(this.v_title, paPaVideoDetail.v_title) && C5964j.m2157a(this.v_cover, paPaVideoDetail.v_cover) && C5964j.m2157a(this.v_label_name, paPaVideoDetail.v_label_name) && this.vc_id == paPaVideoDetail.vc_id && C5964j.m2157a(this.vc_ids, paPaVideoDetail.vc_ids) && C5964j.m2157a(this.play_url, paPaVideoDetail.play_url);
    }

    public final String getKw() {
        return this.v_label_name + '#' + this.vc_id;
    }

    public final List<PaPaPlayUrl> getPlay_url() {
        return this.play_url;
    }

    public final String getV_cover() {
        return this.v_cover;
    }

    public final int getV_id() {
        return this.v_id;
    }

    public final String getV_label_name() {
        return this.v_label_name;
    }

    public final String getV_title() {
        return this.v_title;
    }

    public final int getVc_id() {
        return this.vc_id;
    }

    public final String getVc_ids() {
        return this.vc_ids;
    }

    public final String getVideoUrl() {
        return this.play_url.get(0).getFm_path();
    }

    public int hashCode() {
        return this.play_url.hashCode() + outline.m3647S(this.vc_ids, outline.m3637b(this.vc_id, outline.m3647S(this.v_label_name, outline.m3647S(this.v_cover, outline.m3647S(this.v_title, Integer.hashCode(this.v_id) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("PaPaVideoDetail(v_id=");
        T.append(this.v_id);
        T.append(", v_title=");
        T.append(this.v_title);
        T.append(", v_cover=");
        T.append(this.v_cover);
        T.append(", v_label_name=");
        T.append(this.v_label_name);
        T.append(", vc_id=");
        T.append(this.vc_id);
        T.append(", vc_ids=");
        T.append(this.vc_ids);
        T.append(", play_url=");
        return outline.m3651O(T, this.play_url, ')');
    }
}
