package com.qq.ssw.v2.nidongde.smt.api.modle.response;

import java.util.ArrayList;
import java.util.List;
import tencent.p127dc.RandomKeywords;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: SMTVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideo */
/* loaded from: classes.dex */
public final class SMTVideo {
    private final int coins;
    private final String cover;
    private final String cover_thumb_full;
    private final String duration_str;

    /* renamed from: id */
    private final int f2962id;
    private final String play_url;
    private final String score;
    private final String source_m3u8;
    private final List<String> tags_list;
    private final String title;

    public SMTVideo(int i, String str, String str2, String str3, String str4, List<String> list, String str5, String str6, String str7, int i2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "duration_str");
        C5964j.m2153e(str3, "cover");
        C5964j.m2153e(str4, "cover_thumb_full");
        C5964j.m2153e(list, "tags_list");
        C5964j.m2153e(str5, "score");
        C5964j.m2153e(str6, "source_m3u8");
        C5964j.m2153e(str7, "play_url");
        this.f2962id = i;
        this.title = str;
        this.duration_str = str2;
        this.cover = str3;
        this.cover_thumb_full = str4;
        this.tags_list = list;
        this.score = str5;
        this.source_m3u8 = str6;
        this.play_url = str7;
        this.coins = i2;
    }

    public final int component1() {
        return this.f2962id;
    }

    public final int component10() {
        return this.coins;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.duration_str;
    }

    public final String component4() {
        return this.cover;
    }

    public final String component5() {
        return this.cover_thumb_full;
    }

    public final List<String> component6() {
        return this.tags_list;
    }

    public final String component7() {
        return this.score;
    }

    public final String component8() {
        return this.source_m3u8;
    }

    public final String component9() {
        return this.play_url;
    }

    public final SMTVideo copy(int i, String str, String str2, String str3, String str4, List<String> list, String str5, String str6, String str7, int i2) {
        C5964j.m2153e(str, "title");
        C5964j.m2153e(str2, "duration_str");
        C5964j.m2153e(str3, "cover");
        C5964j.m2153e(str4, "cover_thumb_full");
        C5964j.m2153e(list, "tags_list");
        C5964j.m2153e(str5, "score");
        C5964j.m2153e(str6, "source_m3u8");
        C5964j.m2153e(str7, "play_url");
        return new SMTVideo(i, str, str2, str3, str4, list, str5, str6, str7, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTVideo)) {
            return false;
        }
        SMTVideo sMTVideo = (SMTVideo) obj;
        return this.f2962id == sMTVideo.f2962id && C5964j.m2157a(this.title, sMTVideo.title) && C5964j.m2157a(this.duration_str, sMTVideo.duration_str) && C5964j.m2157a(this.cover, sMTVideo.cover) && C5964j.m2157a(this.cover_thumb_full, sMTVideo.cover_thumb_full) && C5964j.m2157a(this.tags_list, sMTVideo.tags_list) && C5964j.m2157a(this.score, sMTVideo.score) && C5964j.m2157a(this.source_m3u8, sMTVideo.source_m3u8) && C5964j.m2157a(this.play_url, sMTVideo.play_url) && this.coins == sMTVideo.coins;
    }

    public final boolean getCanPlay() {
        return this.coins == 0;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCover_thumb_full() {
        return this.cover_thumb_full;
    }

    public final String getDuration_str() {
        return this.duration_str;
    }

    public final int getId() {
        return this.f2962id;
    }

    public final String getKw() {
        if (!this.tags_list.isEmpty()) {
            return (String) ((ArrayList) RxJavaPlugins.m7677n(this.tags_list)).get(0);
        }
        String b = RandomKeywords.m9085b();
        C5964j.m2154d(b, "get()");
        return b;
    }

    public final String getPlay_url() {
        return this.play_url;
    }

    public final String getScore() {
        return this.score;
    }

    public final String getSource_m3u8() {
        return this.source_m3u8;
    }

    public final List<String> getTags_list() {
        return this.tags_list;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return Integer.hashCode(this.coins) + outline.m3647S(this.play_url, outline.m3647S(this.source_m3u8, outline.m3647S(this.score, outline.m3632d0(this.tags_list, outline.m3647S(this.cover_thumb_full, outline.m3647S(this.cover, outline.m3647S(this.duration_str, outline.m3647S(this.title, Integer.hashCode(this.f2962id) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("SMTVideo(id=");
        T.append(this.f2962id);
        T.append(", title=");
        T.append(this.title);
        T.append(", duration_str=");
        T.append(this.duration_str);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", cover_thumb_full=");
        T.append(this.cover_thumb_full);
        T.append(", tags_list=");
        T.append(this.tags_list);
        T.append(", score=");
        T.append(this.score);
        T.append(", source_m3u8=");
        T.append(this.source_m3u8);
        T.append(", play_url=");
        T.append(this.play_url);
        T.append(", coins=");
        return outline.m3658H(T, this.coins, ')');
    }
}
