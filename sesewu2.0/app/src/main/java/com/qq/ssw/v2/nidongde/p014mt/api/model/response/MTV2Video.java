package com.qq.ssw.v2.nidongde.p014mt.api.model.response;

import java.util.ArrayList;
import tencent.p049at.C0969e;
import tencent.p127dc.RandomKeywords;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MTV2Video.kt */
/* renamed from: com.qq.ssw.v2.nidongde.mt.api.model.response.MTV2Video */
/* loaded from: classes.dex */
public final class MTV2Video {
    private final String vod_class;
    private final String vod_name;
    private final String vod_pic;
    private final String vod_play_url;
    private final int void_id;

    public MTV2Video(int i, String str, String str2, String str3, String str4) {
        outline.m3608p0(str, "vod_name", str2, "vod_pic", str3, "vod_play_url", str4, "vod_class");
        this.void_id = i;
        this.vod_name = str;
        this.vod_pic = str2;
        this.vod_play_url = str3;
        this.vod_class = str4;
    }

    public static /* synthetic */ MTV2Video copy$default(MTV2Video mTV2Video, int i, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mTV2Video.void_id;
        }
        if ((i2 & 2) != 0) {
            str = mTV2Video.vod_name;
        }
        String str5 = str;
        if ((i2 & 4) != 0) {
            str2 = mTV2Video.vod_pic;
        }
        String str6 = str2;
        if ((i2 & 8) != 0) {
            str3 = mTV2Video.vod_play_url;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            str4 = mTV2Video.vod_class;
        }
        return mTV2Video.copy(i, str5, str6, str7, str4);
    }

    public final int component1() {
        return this.void_id;
    }

    public final String component2() {
        return this.vod_name;
    }

    public final String component3() {
        return this.vod_pic;
    }

    public final String component4() {
        return this.vod_play_url;
    }

    public final String component5() {
        return this.vod_class;
    }

    public final MTV2Video copy(int i, String str, String str2, String str3, String str4) {
        C5964j.m2153e(str, "vod_name");
        C5964j.m2153e(str2, "vod_pic");
        C5964j.m2153e(str3, "vod_play_url");
        C5964j.m2153e(str4, "vod_class");
        return new MTV2Video(i, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MTV2Video)) {
            return false;
        }
        MTV2Video mTV2Video = (MTV2Video) obj;
        return this.void_id == mTV2Video.void_id && C5964j.m2157a(this.vod_name, mTV2Video.vod_name) && C5964j.m2157a(this.vod_pic, mTV2Video.vod_pic) && C5964j.m2157a(this.vod_play_url, mTV2Video.vod_play_url) && C5964j.m2157a(this.vod_class, mTV2Video.vod_class);
    }

    public final String getKw() {
        if (!(this.vod_class.length() == 0)) {
            return (String) ((ArrayList) RxJavaPlugins.m7677n(C0969e.m9836p(this.vod_class, new String[]{","}, false, 0, 6))).get(0);
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "{\n                Random…words.get()\n            }");
        return b;
    }

    public final String getVod_class() {
        return this.vod_class;
    }

    public final String getVod_name() {
        return this.vod_name;
    }

    public final String getVod_pic() {
        return this.vod_pic;
    }

    public final String getVod_play_url() {
        return this.vod_play_url;
    }

    public final int getVoid_id() {
        return this.void_id;
    }

    public int hashCode() {
        return this.vod_class.hashCode() + outline.m3647S(this.vod_play_url, outline.m3647S(this.vod_pic, outline.m3647S(this.vod_name, Integer.hashCode(this.void_id) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MTV2Video(void_id=");
        T.append(this.void_id);
        T.append(", vod_name=");
        T.append(this.vod_name);
        T.append(", vod_pic=");
        T.append(this.vod_pic);
        T.append(", vod_play_url=");
        T.append(this.vod_play_url);
        T.append(", vod_class=");
        return outline.m3654L(T, this.vod_class, ')');
    }
}
