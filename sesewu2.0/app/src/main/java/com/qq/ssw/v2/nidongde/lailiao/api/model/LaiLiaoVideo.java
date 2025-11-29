package com.qq.ssw.v2.nidongde.lailiao.api.model;

import android.text.TextUtils;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: LaiLiaoVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoVideo */
/* loaded from: classes.dex */
public final class LaiLiaoVideo {
    private final String classname;
    private final String href;

    /* renamed from: id */
    private final String f2819id;
    private final String is_ad;
    private final String thumb;
    private final String title;
    private int videoPage;

    public LaiLiaoVideo(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "thumb");
        C5964j.m2153e(str4, "href");
        C5964j.m2153e(str6, "is_ad");
        this.videoPage = i;
        this.f2819id = str;
        this.title = str2;
        this.thumb = str3;
        this.href = str4;
        this.classname = str5;
        this.is_ad = str6;
    }

    public static /* synthetic */ LaiLiaoVideo copy$default(LaiLiaoVideo laiLiaoVideo, int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = laiLiaoVideo.videoPage;
        }
        if ((i2 & 2) != 0) {
            str = laiLiaoVideo.f2819id;
        }
        String str7 = str;
        if ((i2 & 4) != 0) {
            str2 = laiLiaoVideo.title;
        }
        String str8 = str2;
        if ((i2 & 8) != 0) {
            str3 = laiLiaoVideo.thumb;
        }
        String str9 = str3;
        if ((i2 & 16) != 0) {
            str4 = laiLiaoVideo.href;
        }
        String str10 = str4;
        if ((i2 & 32) != 0) {
            str5 = laiLiaoVideo.classname;
        }
        String str11 = str5;
        if ((i2 & 64) != 0) {
            str6 = laiLiaoVideo.is_ad;
        }
        return laiLiaoVideo.copy(i, str7, str8, str9, str10, str11, str6);
    }

    public final int component1() {
        return this.videoPage;
    }

    public final String component2() {
        return this.f2819id;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.thumb;
    }

    public final String component5() {
        return this.href;
    }

    public final String component6() {
        return this.classname;
    }

    public final String component7() {
        return this.is_ad;
    }

    public final LaiLiaoVideo copy(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        C5964j.m2153e(str, "id");
        C5964j.m2153e(str2, "title");
        C5964j.m2153e(str3, "thumb");
        C5964j.m2153e(str4, "href");
        C5964j.m2153e(str6, "is_ad");
        return new LaiLiaoVideo(i, str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LaiLiaoVideo)) {
            return false;
        }
        LaiLiaoVideo laiLiaoVideo = (LaiLiaoVideo) obj;
        return this.videoPage == laiLiaoVideo.videoPage && C5964j.m2157a(this.f2819id, laiLiaoVideo.f2819id) && C5964j.m2157a(this.title, laiLiaoVideo.title) && C5964j.m2157a(this.thumb, laiLiaoVideo.thumb) && C5964j.m2157a(this.href, laiLiaoVideo.href) && C5964j.m2157a(this.classname, laiLiaoVideo.classname) && C5964j.m2157a(this.is_ad, laiLiaoVideo.is_ad);
    }

    public final String getClassname() {
        return this.classname;
    }

    public final String getHref() {
        return this.href;
    }

    public final String getId() {
        return this.f2819id;
    }

    public final String getPlayUrl() {
        String str;
        if (this.href.length() == 0) {
            return "";
        }
        String str2 = this.href;
        if (TextUtils.isEmpty(str2)) {
            str = null;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.delete(0, sb.length());
            int length = str2.length();
            for (int i = 0; i < length; i++) {
                for (int i2 = 0; i2 < 71; i2++) {
                    if (str2.charAt(i) == "HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8V;FNIlbfM/D74Wj&S_E=UzYuw?1ecxXyLRB".charAt(i2)) {
                        int i3 = i2 - 1;
                        if (i3 < 0) {
                            sb.append("HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8V;FNIlbfM/D74Wj&S_E=UzYuw?1ecxXyLRB".charAt(70));
                        } else {
                            sb.append("HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8V;FNIlbfM/D74Wj&S_E=UzYuw?1ecxXyLRB".charAt(i3));
                        }
                    }
                }
            }
            str = sb.toString();
        }
        C5964j.m2154d(str, "decrypt(href)");
        return str;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoPage() {
        return this.videoPage;
    }

    public int hashCode() {
        int S = outline.m3647S(this.href, outline.m3647S(this.thumb, outline.m3647S(this.title, outline.m3647S(this.f2819id, Integer.hashCode(this.videoPage) * 31, 31), 31), 31), 31);
        String str = this.classname;
        return this.is_ad.hashCode() + ((S + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String is_ad() {
        return this.is_ad;
    }

    public final void setVideoPage(int i) {
        this.videoPage = i;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LaiLiaoVideo(videoPage=");
        T.append(this.videoPage);
        T.append(", id=");
        T.append(this.f2819id);
        T.append(", title=");
        T.append(this.title);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", href=");
        T.append(this.href);
        T.append(", classname=");
        T.append((Object) this.classname);
        T.append(", is_ad=");
        return outline.m3654L(T, this.is_ad, ')');
    }

    public /* synthetic */ LaiLiaoVideo(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker fVar) {
        this((i2 & 1) != 0 ? -1 : i, str, str2, str3, str4, str5, str6);
    }
}
