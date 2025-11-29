package com.qq.ssw.v2.nidongde.engine.mumu.model.home;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MuMuPic.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.mumu.model.home.MuMuPic */
/* loaded from: classes.dex */
public final class MuMuPic {
    private final String mc_id;
    private final List<String> mp_content;
    private final String mp_created;
    private final String mp_id;
    private final String mp_title;
    private final String mp_updated;

    public MuMuPic(String str, List<String> list, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "mc_id");
        C5964j.m2153e(list, "mp_content");
        C5964j.m2153e(str2, "mp_created");
        C5964j.m2153e(str3, "mp_id");
        C5964j.m2153e(str4, "mp_title");
        C5964j.m2153e(str5, "mp_updated");
        this.mc_id = str;
        this.mp_content = list;
        this.mp_created = str2;
        this.mp_id = str3;
        this.mp_title = str4;
        this.mp_updated = str5;
    }

    public static /* synthetic */ MuMuPic copy$default(MuMuPic muMuPic, String str, List list, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = muMuPic.mc_id;
        }
        List<String> list2 = list;
        if ((i & 2) != 0) {
            list2 = muMuPic.mp_content;
        }
        List list3 = list2;
        if ((i & 4) != 0) {
            str2 = muMuPic.mp_created;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            str3 = muMuPic.mp_id;
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = muMuPic.mp_title;
        }
        String str8 = str4;
        if ((i & 32) != 0) {
            str5 = muMuPic.mp_updated;
        }
        return muMuPic.copy(str, list3, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.mc_id;
    }

    public final List<String> component2() {
        return this.mp_content;
    }

    public final String component3() {
        return this.mp_created;
    }

    public final String component4() {
        return this.mp_id;
    }

    public final String component5() {
        return this.mp_title;
    }

    public final String component6() {
        return this.mp_updated;
    }

    public final MuMuPic copy(String str, List<String> list, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "mc_id");
        C5964j.m2153e(list, "mp_content");
        C5964j.m2153e(str2, "mp_created");
        C5964j.m2153e(str3, "mp_id");
        C5964j.m2153e(str4, "mp_title");
        C5964j.m2153e(str5, "mp_updated");
        return new MuMuPic(str, list, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MuMuPic)) {
            return false;
        }
        MuMuPic muMuPic = (MuMuPic) obj;
        return C5964j.m2157a(this.mc_id, muMuPic.mc_id) && C5964j.m2157a(this.mp_content, muMuPic.mp_content) && C5964j.m2157a(this.mp_created, muMuPic.mp_created) && C5964j.m2157a(this.mp_id, muMuPic.mp_id) && C5964j.m2157a(this.mp_title, muMuPic.mp_title) && C5964j.m2157a(this.mp_updated, muMuPic.mp_updated);
    }

    public final String getMc_id() {
        return this.mc_id;
    }

    public final List<String> getMp_content() {
        return this.mp_content;
    }

    public final String getMp_created() {
        return this.mp_created;
    }

    public final String getMp_id() {
        return this.mp_id;
    }

    public final String getMp_title() {
        return this.mp_title;
    }

    public final String getMp_updated() {
        return this.mp_updated;
    }

    public int hashCode() {
        return this.mp_updated.hashCode() + outline.m3647S(this.mp_title, outline.m3647S(this.mp_id, outline.m3647S(this.mp_created, outline.m3632d0(this.mp_content, this.mc_id.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MuMuPic(mc_id=");
        T.append(this.mc_id);
        T.append(", mp_content=");
        T.append(this.mp_content);
        T.append(", mp_created=");
        T.append(this.mp_created);
        T.append(", mp_id=");
        T.append(this.mp_id);
        T.append(", mp_title=");
        T.append(this.mp_title);
        T.append(", mp_updated=");
        return outline.m3654L(T, this.mp_updated, ')');
    }
}
