package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class HotRankTopicDetailEntity {
    public final int AllwatchOk;
    public final int add_time;
    public final String content;
    public final int hasNextPage;
    public final int has_title;

    /* renamed from: id */
    public final int f1105id;
    public final int is_activity;
    public final int is_recommend;
    public final String jump_url;
    public final int option;
    public final int orderno;
    public final int status;
    public final String thumb;
    public final String title;
    public final String update_time;
    public final List<Vod> videolist;
    public final String webp_thumb;

    public HotRankTopicDetailEntity(int i, int i2, String str, int i3, int i4, int i5, int i6, int i7, String str2, int i8, int i9, int i10, String str3, String str4, String str5, List<Vod> list, String str6) {
        C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(str2, "jump_url");
        C1907tw.OooO0o0(str3, "thumb");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "update_time");
        C1907tw.OooO0o0(list, "videolist");
        C1907tw.OooO0o0(str6, "webp_thumb");
        this.AllwatchOk = i;
        this.add_time = i2;
        this.content = str;
        this.hasNextPage = i3;
        this.has_title = i4;
        this.f1105id = i5;
        this.is_activity = i6;
        this.is_recommend = i7;
        this.jump_url = str2;
        this.option = i8;
        this.orderno = i9;
        this.status = i10;
        this.thumb = str3;
        this.title = str4;
        this.update_time = str5;
        this.videolist = list;
        this.webp_thumb = str6;
    }

    public final int component1() {
        return this.AllwatchOk;
    }

    public final int component10() {
        return this.option;
    }

    public final int component11() {
        return this.orderno;
    }

    public final int component12() {
        return this.status;
    }

    public final String component13() {
        return this.thumb;
    }

    public final String component14() {
        return this.title;
    }

    public final String component15() {
        return this.update_time;
    }

    public final List<Vod> component16() {
        return this.videolist;
    }

    public final String component17() {
        return this.webp_thumb;
    }

    public final int component2() {
        return this.add_time;
    }

    public final String component3() {
        return this.content;
    }

    public final int component4() {
        return this.hasNextPage;
    }

    public final int component5() {
        return this.has_title;
    }

    public final int component6() {
        return this.f1105id;
    }

    public final int component7() {
        return this.is_activity;
    }

    public final int component8() {
        return this.is_recommend;
    }

    public final String component9() {
        return this.jump_url;
    }

    public final HotRankTopicDetailEntity copy(int i, int i2, String str, int i3, int i4, int i5, int i6, int i7, String str2, int i8, int i9, int i10, String str3, String str4, String str5, List<Vod> list, String str6) {
        C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(str2, "jump_url");
        C1907tw.OooO0o0(str3, "thumb");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "update_time");
        C1907tw.OooO0o0(list, "videolist");
        C1907tw.OooO0o0(str6, "webp_thumb");
        return new HotRankTopicDetailEntity(i, i2, str, i3, i4, i5, i6, i7, str2, i8, i9, i10, str3, str4, str5, list, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotRankTopicDetailEntity)) {
            return false;
        }
        HotRankTopicDetailEntity hotRankTopicDetailEntity = (HotRankTopicDetailEntity) obj;
        return this.AllwatchOk == hotRankTopicDetailEntity.AllwatchOk && this.add_time == hotRankTopicDetailEntity.add_time && C1907tw.OooO00o(this.content, hotRankTopicDetailEntity.content) && this.hasNextPage == hotRankTopicDetailEntity.hasNextPage && this.has_title == hotRankTopicDetailEntity.has_title && this.f1105id == hotRankTopicDetailEntity.f1105id && this.is_activity == hotRankTopicDetailEntity.is_activity && this.is_recommend == hotRankTopicDetailEntity.is_recommend && C1907tw.OooO00o(this.jump_url, hotRankTopicDetailEntity.jump_url) && this.option == hotRankTopicDetailEntity.option && this.orderno == hotRankTopicDetailEntity.orderno && this.status == hotRankTopicDetailEntity.status && C1907tw.OooO00o(this.thumb, hotRankTopicDetailEntity.thumb) && C1907tw.OooO00o(this.title, hotRankTopicDetailEntity.title) && C1907tw.OooO00o(this.update_time, hotRankTopicDetailEntity.update_time) && C1907tw.OooO00o(this.videolist, hotRankTopicDetailEntity.videolist) && C1907tw.OooO00o(this.webp_thumb, hotRankTopicDetailEntity.webp_thumb);
    }

    public final int getAdd_time() {
        return this.add_time;
    }

    public final int getAllwatchOk() {
        return this.AllwatchOk;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final int getHas_title() {
        return this.has_title;
    }

    public final int getId() {
        return this.f1105id;
    }

    public final String getJump_url() {
        return this.jump_url;
    }

    public final int getOption() {
        return this.option;
    }

    public final int getOrderno() {
        return this.orderno;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdate_time() {
        return this.update_time;
    }

    public final List<Vod> getVideolist() {
        return this.videolist;
    }

    public final String getWebp_thumb() {
        return this.webp_thumb;
    }

    public int hashCode() {
        int i = ((this.AllwatchOk * 31) + this.add_time) * 31;
        String str = this.content;
        int i2 = 0;
        int hashCode = (((((((((((i + (str != null ? str.hashCode() : 0)) * 31) + this.hasNextPage) * 31) + this.has_title) * 31) + this.f1105id) * 31) + this.is_activity) * 31) + this.is_recommend) * 31;
        String str2 = this.jump_url;
        int hashCode2 = (((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.option) * 31) + this.orderno) * 31) + this.status) * 31;
        String str3 = this.thumb;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.title;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.update_time;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<Vod> list = this.videolist;
        int hashCode6 = (hashCode5 + (list != null ? list.hashCode() : 0)) * 31;
        String str6 = this.webp_thumb;
        if (str6 != null) {
            i2 = str6.hashCode();
        }
        return hashCode6 + i2;
    }

    public final int is_activity() {
        return this.is_activity;
    }

    public final int is_recommend() {
        return this.is_recommend;
    }

    public String toString() {
        return "HotRankTopicDetailEntity(AllwatchOk=" + this.AllwatchOk + ", add_time=" + this.add_time + ", content=" + this.content + ", hasNextPage=" + this.hasNextPage + ", has_title=" + this.has_title + ", id=" + this.f1105id + ", is_activity=" + this.is_activity + ", is_recommend=" + this.is_recommend + ", jump_url=" + this.jump_url + ", option=" + this.option + ", orderno=" + this.orderno + ", status=" + this.status + ", thumb=" + this.thumb + ", title=" + this.title + ", update_time=" + this.update_time + ", videolist=" + this.videolist + ", webp_thumb=" + this.webp_thumb + ")";
    }
}
