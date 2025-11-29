package com.cxw.hv_aq.bean;

import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes3.dex */
public final class ReadPicAndNovelEntity {
    public final int cid;
    public final String content;
    public final String createtime;

    /* renamed from: id */
    public final int f179id;
    public final List<String> pic;
    public final int pic_count;
    public final int pic_type;
    public final int res_type;
    public final int status;
    public final String title;
    public final String updatetime;
    public final int view_count;

    public ReadPicAndNovelEntity(int i, String str, String str2, int i2, List<String> list, int i3, int i4, int i5, int i6, String str3, String str4, int i7) {
        C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(str2, "createtime");
        C1907tw.OooO0o0(list, "pic");
        C1907tw.OooO0o0(str3, "title");
        C1907tw.OooO0o0(str4, "updatetime");
        this.cid = i;
        this.content = str;
        this.createtime = str2;
        this.f179id = i2;
        this.pic = list;
        this.pic_count = i3;
        this.pic_type = i4;
        this.res_type = i5;
        this.status = i6;
        this.title = str3;
        this.updatetime = str4;
        this.view_count = i7;
    }

    public final int component1() {
        return this.cid;
    }

    public final String component10() {
        return this.title;
    }

    public final String component11() {
        return this.updatetime;
    }

    public final int component12() {
        return this.view_count;
    }

    public final String component2() {
        return this.content;
    }

    public final String component3() {
        return this.createtime;
    }

    public final int component4() {
        return this.f179id;
    }

    public final List<String> component5() {
        return this.pic;
    }

    public final int component6() {
        return this.pic_count;
    }

    public final int component7() {
        return this.pic_type;
    }

    public final int component8() {
        return this.res_type;
    }

    public final int component9() {
        return this.status;
    }

    public final ReadPicAndNovelEntity copy(int i, String str, String str2, int i2, List<String> list, int i3, int i4, int i5, int i6, String str3, String str4, int i7) {
        C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(str2, "createtime");
        C1907tw.OooO0o0(list, "pic");
        C1907tw.OooO0o0(str3, "title");
        C1907tw.OooO0o0(str4, "updatetime");
        return new ReadPicAndNovelEntity(i, str, str2, i2, list, i3, i4, i5, i6, str3, str4, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReadPicAndNovelEntity)) {
            return false;
        }
        ReadPicAndNovelEntity readPicAndNovelEntity = (ReadPicAndNovelEntity) obj;
        return this.cid == readPicAndNovelEntity.cid && C1907tw.OooO00o(this.content, readPicAndNovelEntity.content) && C1907tw.OooO00o(this.createtime, readPicAndNovelEntity.createtime) && this.f179id == readPicAndNovelEntity.f179id && C1907tw.OooO00o(this.pic, readPicAndNovelEntity.pic) && this.pic_count == readPicAndNovelEntity.pic_count && this.pic_type == readPicAndNovelEntity.pic_type && this.res_type == readPicAndNovelEntity.res_type && this.status == readPicAndNovelEntity.status && C1907tw.OooO00o(this.title, readPicAndNovelEntity.title) && C1907tw.OooO00o(this.updatetime, readPicAndNovelEntity.updatetime) && this.view_count == readPicAndNovelEntity.view_count;
    }

    public final int getCid() {
        return this.cid;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getCreatetime() {
        return this.createtime;
    }

    public final int getId() {
        return this.f179id;
    }

    public final List<String> getPic() {
        return this.pic;
    }

    public final int getPic_count() {
        return this.pic_count;
    }

    public final int getPic_type() {
        return this.pic_type;
    }

    public final int getRes_type() {
        return this.res_type;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdatetime() {
        return this.updatetime;
    }

    public final int getView_count() {
        return this.view_count;
    }

    public int hashCode() {
        int i = this.cid * 31;
        String str = this.content;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.createtime;
        int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f179id) * 31;
        List<String> list = this.pic;
        int hashCode3 = (((((((((hashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.pic_count) * 31) + this.pic_type) * 31) + this.res_type) * 31) + this.status) * 31;
        String str3 = this.title;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.updatetime;
        if (str4 != null) {
            i2 = str4.hashCode();
        }
        return ((hashCode4 + i2) * 31) + this.view_count;
    }

    public String toString() {
        return "ReadPicAndNovelEntity(cid=" + this.cid + ", content=" + this.content + ", createtime=" + this.createtime + ", id=" + this.f179id + ", pic=" + this.pic + ", pic_count=" + this.pic_count + ", pic_type=" + this.pic_type + ", res_type=" + this.res_type + ", status=" + this.status + ", title=" + this.title + ", updatetime=" + this.updatetime + ", view_count=" + this.view_count + ")";
    }
}
