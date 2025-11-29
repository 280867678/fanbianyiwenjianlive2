package com.qq.ssw.v2.nidongde.xiangjiao.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJVideoModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoModel */
/* loaded from: classes.dex */
public final class XJVideoModel {
    private final String coverpic;
    private final String definition;
    private final String duration;
    private final String islimit;
    private final String islimitv3;
    private final String isvip;
    private final String play_url;
    private final String scorenum;
    private final List<Tag> tags;
    private final String title;
    private final String vodid;

    public XJVideoModel(String str, String str2, String str3, String str4, String str5, List<Tag> list, String str6, String str7, String str8, String str9, String str10) {
        C5964j.m2153e(str, "coverpic");
        C5964j.m2153e(str2, "duration");
        C5964j.m2153e(str3, "isvip");
        C5964j.m2153e(str4, "play_url");
        C5964j.m2153e(str5, "scorenum");
        C5964j.m2153e(list, "tags");
        C5964j.m2153e(str6, "title");
        C5964j.m2153e(str7, "vodid");
        C5964j.m2153e(str8, "islimitv3");
        C5964j.m2153e(str9, "islimit");
        C5964j.m2153e(str10, "definition");
        this.coverpic = str;
        this.duration = str2;
        this.isvip = str3;
        this.play_url = str4;
        this.scorenum = str5;
        this.tags = list;
        this.title = str6;
        this.vodid = str7;
        this.islimitv3 = str8;
        this.islimit = str9;
        this.definition = str10;
    }

    public final String component1() {
        return this.coverpic;
    }

    public final String component10() {
        return this.islimit;
    }

    public final String component11() {
        return this.definition;
    }

    public final String component2() {
        return this.duration;
    }

    public final String component3() {
        return this.isvip;
    }

    public final String component4() {
        return this.play_url;
    }

    public final String component5() {
        return this.scorenum;
    }

    public final List<Tag> component6() {
        return this.tags;
    }

    public final String component7() {
        return this.title;
    }

    public final String component8() {
        return this.vodid;
    }

    public final String component9() {
        return this.islimitv3;
    }

    public final XJVideoModel copy(String str, String str2, String str3, String str4, String str5, List<Tag> list, String str6, String str7, String str8, String str9, String str10) {
        C5964j.m2153e(str, "coverpic");
        C5964j.m2153e(str2, "duration");
        C5964j.m2153e(str3, "isvip");
        C5964j.m2153e(str4, "play_url");
        C5964j.m2153e(str5, "scorenum");
        C5964j.m2153e(list, "tags");
        C5964j.m2153e(str6, "title");
        C5964j.m2153e(str7, "vodid");
        C5964j.m2153e(str8, "islimitv3");
        C5964j.m2153e(str9, "islimit");
        C5964j.m2153e(str10, "definition");
        return new XJVideoModel(str, str2, str3, str4, str5, list, str6, str7, str8, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJVideoModel)) {
            return false;
        }
        XJVideoModel xJVideoModel = (XJVideoModel) obj;
        return C5964j.m2157a(this.coverpic, xJVideoModel.coverpic) && C5964j.m2157a(this.duration, xJVideoModel.duration) && C5964j.m2157a(this.isvip, xJVideoModel.isvip) && C5964j.m2157a(this.play_url, xJVideoModel.play_url) && C5964j.m2157a(this.scorenum, xJVideoModel.scorenum) && C5964j.m2157a(this.tags, xJVideoModel.tags) && C5964j.m2157a(this.title, xJVideoModel.title) && C5964j.m2157a(this.vodid, xJVideoModel.vodid) && C5964j.m2157a(this.islimitv3, xJVideoModel.islimitv3) && C5964j.m2157a(this.islimit, xJVideoModel.islimit) && C5964j.m2157a(this.definition, xJVideoModel.definition);
    }

    public final String getCoverpic() {
        return this.coverpic;
    }

    public final String getDefinition() {
        return this.definition;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getIslimit() {
        return this.islimit;
    }

    public final String getIslimitv3() {
        return this.islimitv3;
    }

    public final String getIsvip() {
        return this.isvip;
    }

    public final String getPlay_url() {
        return this.play_url;
    }

    public final String getScorenum() {
        return this.scorenum;
    }

    public final List<Tag> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVodid() {
        return this.vodid;
    }

    public int hashCode() {
        return this.definition.hashCode() + outline.m3647S(this.islimit, outline.m3647S(this.islimitv3, outline.m3647S(this.vodid, outline.m3647S(this.title, outline.m3632d0(this.tags, outline.m3647S(this.scorenum, outline.m3647S(this.play_url, outline.m3647S(this.isvip, outline.m3647S(this.duration, this.coverpic.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJVideoModel(coverpic=");
        T.append(this.coverpic);
        T.append(", duration=");
        T.append(this.duration);
        T.append(", isvip=");
        T.append(this.isvip);
        T.append(", play_url=");
        T.append(this.play_url);
        T.append(", scorenum=");
        T.append(this.scorenum);
        T.append(", tags=");
        T.append(this.tags);
        T.append(", title=");
        T.append(this.title);
        T.append(", vodid=");
        T.append(this.vodid);
        T.append(", islimitv3=");
        T.append(this.islimitv3);
        T.append(", islimit=");
        T.append(this.islimit);
        T.append(", definition=");
        return outline.m3654L(T, this.definition, ')');
    }
}
