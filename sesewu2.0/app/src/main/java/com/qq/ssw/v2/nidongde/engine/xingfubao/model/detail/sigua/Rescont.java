package com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.sigua;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: Rescont.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.sigua.Rescont */
/* loaded from: classes.dex */
public final class Rescont {
    private final int artist;
    private final String auther;
    private final String auther_no;
    private final String authername;
    private final String cover;
    private final String created_at;
    private final String ext;

    /* renamed from: id */
    private final int f2746id;
    private final String introduction;
    private final int is_like;
    private final int is_vip;
    private final List<Labl> labls;
    private final int pageviews;
    private final String playtimes;
    private final String short_video_path;
    private final int sort_id;
    private final String title;
    private final String uuid;
    private final String videopath;

    public Rescont(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7, int i3, int i4, List<Labl> list, int i5, String str8, String str9, int i6, String str10, String str11, String str12) {
        C5964j.m2153e(str, "auther");
        C5964j.m2153e(str2, "auther_no");
        C5964j.m2153e(str3, "authername");
        C5964j.m2153e(str4, "cover");
        C5964j.m2153e(str5, "created_at");
        C5964j.m2153e(str6, "ext");
        C5964j.m2153e(str7, "introduction");
        C5964j.m2153e(list, "labls");
        C5964j.m2153e(str8, "playtimes");
        C5964j.m2153e(str9, "short_video_path");
        C5964j.m2153e(str10, "title");
        C5964j.m2153e(str11, "uuid");
        C5964j.m2153e(str12, "videopath");
        this.artist = i;
        this.auther = str;
        this.auther_no = str2;
        this.authername = str3;
        this.cover = str4;
        this.created_at = str5;
        this.ext = str6;
        this.f2746id = i2;
        this.introduction = str7;
        this.is_like = i3;
        this.is_vip = i4;
        this.labls = list;
        this.pageviews = i5;
        this.playtimes = str8;
        this.short_video_path = str9;
        this.sort_id = i6;
        this.title = str10;
        this.uuid = str11;
        this.videopath = str12;
    }

    public final int component1() {
        return this.artist;
    }

    public final int component10() {
        return this.is_like;
    }

    public final int component11() {
        return this.is_vip;
    }

    public final List<Labl> component12() {
        return this.labls;
    }

    public final int component13() {
        return this.pageviews;
    }

    public final String component14() {
        return this.playtimes;
    }

    public final String component15() {
        return this.short_video_path;
    }

    public final int component16() {
        return this.sort_id;
    }

    public final String component17() {
        return this.title;
    }

    public final String component18() {
        return this.uuid;
    }

    public final String component19() {
        return this.videopath;
    }

    public final String component2() {
        return this.auther;
    }

    public final String component3() {
        return this.auther_no;
    }

    public final String component4() {
        return this.authername;
    }

    public final String component5() {
        return this.cover;
    }

    public final String component6() {
        return this.created_at;
    }

    public final String component7() {
        return this.ext;
    }

    public final int component8() {
        return this.f2746id;
    }

    public final String component9() {
        return this.introduction;
    }

    public final Rescont copy(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7, int i3, int i4, List<Labl> list, int i5, String str8, String str9, int i6, String str10, String str11, String str12) {
        C5964j.m2153e(str, "auther");
        C5964j.m2153e(str2, "auther_no");
        C5964j.m2153e(str3, "authername");
        C5964j.m2153e(str4, "cover");
        C5964j.m2153e(str5, "created_at");
        C5964j.m2153e(str6, "ext");
        C5964j.m2153e(str7, "introduction");
        C5964j.m2153e(list, "labls");
        C5964j.m2153e(str8, "playtimes");
        C5964j.m2153e(str9, "short_video_path");
        C5964j.m2153e(str10, "title");
        C5964j.m2153e(str11, "uuid");
        C5964j.m2153e(str12, "videopath");
        return new Rescont(i, str, str2, str3, str4, str5, str6, i2, str7, i3, i4, list, i5, str8, str9, i6, str10, str11, str12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rescont)) {
            return false;
        }
        Rescont rescont = (Rescont) obj;
        return this.artist == rescont.artist && C5964j.m2157a(this.auther, rescont.auther) && C5964j.m2157a(this.auther_no, rescont.auther_no) && C5964j.m2157a(this.authername, rescont.authername) && C5964j.m2157a(this.cover, rescont.cover) && C5964j.m2157a(this.created_at, rescont.created_at) && C5964j.m2157a(this.ext, rescont.ext) && this.f2746id == rescont.f2746id && C5964j.m2157a(this.introduction, rescont.introduction) && this.is_like == rescont.is_like && this.is_vip == rescont.is_vip && C5964j.m2157a(this.labls, rescont.labls) && this.pageviews == rescont.pageviews && C5964j.m2157a(this.playtimes, rescont.playtimes) && C5964j.m2157a(this.short_video_path, rescont.short_video_path) && this.sort_id == rescont.sort_id && C5964j.m2157a(this.title, rescont.title) && C5964j.m2157a(this.uuid, rescont.uuid) && C5964j.m2157a(this.videopath, rescont.videopath);
    }

    public final int getArtist() {
        return this.artist;
    }

    public final String getAuther() {
        return this.auther;
    }

    public final String getAuther_no() {
        return this.auther_no;
    }

    public final String getAuthername() {
        return this.authername;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCreated_at() {
        return this.created_at;
    }

    public final String getExt() {
        return this.ext;
    }

    public final int getId() {
        return this.f2746id;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final List<Labl> getLabls() {
        return this.labls;
    }

    public final int getPageviews() {
        return this.pageviews;
    }

    public final String getPlaytimes() {
        return this.playtimes;
    }

    public final String getShort_video_path() {
        return this.short_video_path;
    }

    public final int getSort_id() {
        return this.sort_id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final String getVideopath() {
        return this.videopath;
    }

    public int hashCode() {
        return this.videopath.hashCode() + outline.m3647S(this.uuid, outline.m3647S(this.title, outline.m3637b(this.sort_id, outline.m3647S(this.short_video_path, outline.m3647S(this.playtimes, outline.m3637b(this.pageviews, outline.m3632d0(this.labls, outline.m3637b(this.is_vip, outline.m3637b(this.is_like, outline.m3647S(this.introduction, outline.m3637b(this.f2746id, outline.m3647S(this.ext, outline.m3647S(this.created_at, outline.m3647S(this.cover, outline.m3647S(this.authername, outline.m3647S(this.auther_no, outline.m3647S(this.auther, Integer.hashCode(this.artist) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final int is_like() {
        return this.is_like;
    }

    public final int is_vip() {
        return this.is_vip;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Rescont(artist=");
        T.append(this.artist);
        T.append(", auther=");
        T.append(this.auther);
        T.append(", auther_no=");
        T.append(this.auther_no);
        T.append(", authername=");
        T.append(this.authername);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", created_at=");
        T.append(this.created_at);
        T.append(", ext=");
        T.append(this.ext);
        T.append(", id=");
        T.append(this.f2746id);
        T.append(", introduction=");
        T.append(this.introduction);
        T.append(", is_like=");
        T.append(this.is_like);
        T.append(", is_vip=");
        T.append(this.is_vip);
        T.append(", labls=");
        T.append(this.labls);
        T.append(", pageviews=");
        T.append(this.pageviews);
        T.append(", playtimes=");
        T.append(this.playtimes);
        T.append(", short_video_path=");
        T.append(this.short_video_path);
        T.append(", sort_id=");
        T.append(this.sort_id);
        T.append(", title=");
        T.append(this.title);
        T.append(", uuid=");
        T.append(this.uuid);
        T.append(", videopath=");
        return outline.m3654L(T, this.videopath, ')');
    }
}
