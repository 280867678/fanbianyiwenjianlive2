package com.qq.ssw.v2.nidongde.shanque.api.model;

import android.text.TextUtils;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: ShanQueVideoResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoInfo */
/* loaded from: classes.dex */
public final class ShanQueVideoInfo {
    private final String href;
    private final String is_ad;
    private final String thumb;
    private final String title;
    private final ShanQueUserInfo userinfo;
    private final String views;

    public ShanQueVideoInfo(String str, String str2, String str3, String str4, String str5, ShanQueUserInfo shanQueUserInfo) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "thumb");
        C5964j.m2153e(str3, "href");
        C5964j.m2153e(str4, "views");
        C5964j.m2153e(str5, "is_ad");
        C5964j.m2153e(shanQueUserInfo, "userinfo");
        this.title = str;
        this.thumb = str2;
        this.href = str3;
        this.views = str4;
        this.is_ad = str5;
        this.userinfo = shanQueUserInfo;
    }

    public static /* synthetic */ ShanQueVideoInfo copy$default(ShanQueVideoInfo shanQueVideoInfo, String str, String str2, String str3, String str4, String str5, ShanQueUserInfo shanQueUserInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shanQueVideoInfo.title;
        }
        if ((i & 2) != 0) {
            str2 = shanQueVideoInfo.thumb;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = shanQueVideoInfo.href;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = shanQueVideoInfo.views;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = shanQueVideoInfo.is_ad;
        }
        String str9 = str5;
        if ((i & 32) != 0) {
            shanQueUserInfo = shanQueVideoInfo.userinfo;
        }
        return shanQueVideoInfo.copy(str, str6, str7, str8, str9, shanQueUserInfo);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.thumb;
    }

    public final String component3() {
        return this.href;
    }

    public final String component4() {
        return this.views;
    }

    public final String component5() {
        return this.is_ad;
    }

    public final ShanQueUserInfo component6() {
        return this.userinfo;
    }

    public final ShanQueVideoInfo copy(String str, String str2, String str3, String str4, String str5, ShanQueUserInfo shanQueUserInfo) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "thumb");
        C5964j.m2153e(str3, "href");
        C5964j.m2153e(str4, "views");
        C5964j.m2153e(str5, "is_ad");
        C5964j.m2153e(shanQueUserInfo, "userinfo");
        return new ShanQueVideoInfo(str, str2, str3, str4, str5, shanQueUserInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShanQueVideoInfo)) {
            return false;
        }
        ShanQueVideoInfo shanQueVideoInfo = (ShanQueVideoInfo) obj;
        return C5964j.m2157a(this.title, shanQueVideoInfo.title) && C5964j.m2157a(this.thumb, shanQueVideoInfo.thumb) && C5964j.m2157a(this.href, shanQueVideoInfo.href) && C5964j.m2157a(this.views, shanQueVideoInfo.views) && C5964j.m2157a(this.is_ad, shanQueVideoInfo.is_ad) && C5964j.m2157a(this.userinfo, shanQueVideoInfo.userinfo);
    }

    public final String getHref() {
        return this.href;
    }

    public final String getPlayUrl() {
        String str;
        String str2 = this.href;
        if (TextUtils.isEmpty(str2)) {
            str = null;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.delete(0, sb.length());
            int length = str2.length();
            for (int i = 0; i < length; i++) {
                for (int i2 = 0; i2 < 70; i2++) {
                    if (str2.charAt(i) == "HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8VFNIlbfM/D74WjS_EUzYuw?1ecxXyLRB=&".charAt(i2)) {
                        int i3 = i2 - 1;
                        if (i3 < 0) {
                            sb.append("HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8VFNIlbfM/D74WjS_EUzYuw?1ecxXyLRB=&".charAt(69));
                        } else {
                            sb.append("HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8VFNIlbfM/D74WjS_EUzYuw?1ecxXyLRB=&".charAt(i3));
                        }
                    }
                }
            }
            str = sb.toString();
        }
        C5964j.m2154d(str, "decryptUrl(href)");
        return str;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ShanQueUserInfo getUserinfo() {
        return this.userinfo;
    }

    public final String getViews() {
        return this.views;
    }

    public int hashCode() {
        return this.userinfo.hashCode() + outline.m3647S(this.is_ad, outline.m3647S(this.views, outline.m3647S(this.href, outline.m3647S(this.thumb, this.title.hashCode() * 31, 31), 31), 31), 31);
    }

    public final String is_ad() {
        return this.is_ad;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ShanQueVideoInfo(title=");
        T.append(this.title);
        T.append(", thumb=");
        T.append(this.thumb);
        T.append(", href=");
        T.append(this.href);
        T.append(", views=");
        T.append(this.views);
        T.append(", is_ad=");
        T.append(this.is_ad);
        T.append(", userinfo=");
        T.append(this.userinfo);
        T.append(')');
        return T.toString();
    }
}
