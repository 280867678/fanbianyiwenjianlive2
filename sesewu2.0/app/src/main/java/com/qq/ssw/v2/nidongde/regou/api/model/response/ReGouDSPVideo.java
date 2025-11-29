package com.qq.ssw.v2.nidongde.regou.api.model.response;

import java.util.List;
import java.util.NoSuchElementException;
import tencent.p127dc.RandomKeywords;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;
import tencent.p734ws.Random;

/* compiled from: ReGouDSPVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo */
/* loaded from: classes.dex */
public final class ReGouDSPVideo {
    private final String code;
    private final String durationName;

    /* renamed from: id */
    private final int f2924id;
    private final String name;
    private final String poster;
    private final int type;
    private final ReGouUserInfo userInfoVo;
    private int videoPage;
    private List<ReGouPlayUrl> videoRouteVoList;
    private final List<ReGouTag> vlogTagsVoList;

    public ReGouDSPVideo(int i, String str, String str2, String str3, int i2, List<ReGouTag> list, List<ReGouPlayUrl> list2, ReGouUserInfo reGouUserInfo, int i3, String str4) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "code");
        C5964j.m2153e(str3, "poster");
        C5964j.m2153e(reGouUserInfo, "userInfoVo");
        this.f2924id = i;
        this.name = str;
        this.code = str2;
        this.poster = str3;
        this.type = i2;
        this.vlogTagsVoList = list;
        this.videoRouteVoList = list2;
        this.userInfoVo = reGouUserInfo;
        this.videoPage = i3;
        this.durationName = str4;
    }

    public final int component1() {
        return this.f2924id;
    }

    public final String component10() {
        return this.durationName;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.code;
    }

    public final String component4() {
        return this.poster;
    }

    public final int component5() {
        return this.type;
    }

    public final List<ReGouTag> component6() {
        return this.vlogTagsVoList;
    }

    public final List<ReGouPlayUrl> component7() {
        return this.videoRouteVoList;
    }

    public final ReGouUserInfo component8() {
        return this.userInfoVo;
    }

    public final int component9() {
        return this.videoPage;
    }

    public final ReGouDSPVideo copy(int i, String str, String str2, String str3, int i2, List<ReGouTag> list, List<ReGouPlayUrl> list2, ReGouUserInfo reGouUserInfo, int i3, String str4) {
        C5964j.m2153e(str, "name");
        C5964j.m2153e(str2, "code");
        C5964j.m2153e(str3, "poster");
        C5964j.m2153e(reGouUserInfo, "userInfoVo");
        return new ReGouDSPVideo(i, str, str2, str3, i2, list, list2, reGouUserInfo, i3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReGouDSPVideo)) {
            return false;
        }
        ReGouDSPVideo reGouDSPVideo = (ReGouDSPVideo) obj;
        return this.f2924id == reGouDSPVideo.f2924id && C5964j.m2157a(this.name, reGouDSPVideo.name) && C5964j.m2157a(this.code, reGouDSPVideo.code) && C5964j.m2157a(this.poster, reGouDSPVideo.poster) && this.type == reGouDSPVideo.type && C5964j.m2157a(this.vlogTagsVoList, reGouDSPVideo.vlogTagsVoList) && C5964j.m2157a(this.videoRouteVoList, reGouDSPVideo.videoRouteVoList) && C5964j.m2157a(this.userInfoVo, reGouDSPVideo.userInfoVo) && this.videoPage == reGouDSPVideo.videoPage && C5964j.m2157a(this.durationName, reGouDSPVideo.durationName);
    }

    public final boolean getCanPlay() {
        return this.type == 2;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDurationName() {
        return this.durationName;
    }

    public final int getId() {
        return this.f2924id;
    }

    public final String getKw() {
        String str;
        List<ReGouTag> list = this.vlogTagsVoList;
        boolean z = true;
        if (list == null || !(!list.isEmpty())) {
            str = "";
        } else {
            List<ReGouTag> list2 = this.vlogTagsVoList;
            Random.C6306a aVar = Random.f23944a;
            C5964j.m2153e(list2, "<this>");
            C5964j.m2153e(aVar, "random");
            if (!list2.isEmpty()) {
                int a = aVar.mo1727a(list2.size());
                C5964j.m2153e(list2, "<this>");
                str = list2.get(a).getName();
            } else {
                throw new NoSuchElementException("Collection is empty.");
            }
        }
        if (str.length() != 0) {
            z = false;
        }
        if (!z) {
            return str;
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlayUrl() {
        List<ReGouPlayUrl> list = this.videoRouteVoList;
        if (list != null) {
            C5964j.m2155c(list);
            if (!list.isEmpty()) {
                List<ReGouPlayUrl> list2 = this.videoRouteVoList;
                C5964j.m2155c(list2);
                return list2.get(0).getPlayUrl();
            }
        }
        return "";
    }

    public final String getPoster() {
        return this.poster;
    }

    public final int getType() {
        return this.type;
    }

    public final ReGouUserInfo getUserInfoVo() {
        return this.userInfoVo;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public final List<ReGouPlayUrl> getVideoRouteVoList() {
        return this.videoRouteVoList;
    }

    public final List<ReGouTag> getVlogTagsVoList() {
        return this.vlogTagsVoList;
    }

    public int hashCode() {
        int b = outline.m3637b(this.type, outline.m3647S(this.poster, outline.m3647S(this.code, outline.m3647S(this.name, Integer.hashCode(this.f2924id) * 31, 31), 31), 31), 31);
        List<ReGouTag> list = this.vlogTagsVoList;
        int i = 0;
        int hashCode = (b + (list == null ? 0 : list.hashCode())) * 31;
        List<ReGouPlayUrl> list2 = this.videoRouteVoList;
        int hashCode2 = list2 == null ? 0 : list2.hashCode();
        int b2 = outline.m3637b(this.videoPage, (this.userInfoVo.hashCode() + ((hashCode + hashCode2) * 31)) * 31, 31);
        String str = this.durationName;
        if (str != null) {
            i = str.hashCode();
        }
        return b2 + i;
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    public final void setVideoRouteVoList(List<ReGouPlayUrl> list) {
        this.videoRouteVoList = list;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ReGouDSPVideo(id=");
        T.append(this.f2924id);
        T.append(", name=");
        T.append(this.name);
        T.append(", code=");
        T.append(this.code);
        T.append(", poster=");
        T.append(this.poster);
        T.append(", type=");
        T.append(this.type);
        T.append(", vlogTagsVoList=");
        T.append(this.vlogTagsVoList);
        T.append(", videoRouteVoList=");
        T.append(this.videoRouteVoList);
        T.append(", userInfoVo=");
        T.append(this.userInfoVo);
        T.append(", videoPage=");
        T.append(this.videoPage);
        T.append(", durationName=");
        T.append((Object) this.durationName);
        T.append(')');
        return T.toString();
    }

    public /* synthetic */ ReGouDSPVideo(int i, String str, String str2, String str3, int i2, List list, List list2, ReGouUserInfo reGouUserInfo, int i3, String str4, int i4, DefaultConstructorMarker fVar) {
        this(i, str, str2, str3, i2, list, list2, reGouUserInfo, (i4 & 256) != 0 ? -1 : i3, str4);
    }
}
