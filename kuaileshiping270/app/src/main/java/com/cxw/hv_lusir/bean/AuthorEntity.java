package com.cxw.hv_lusir.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class AuthorEntity {
    public final List<Data> data;
    public final Page page;
    public final int status;

    /* loaded from: classes4.dex */
    public static final class Data {
        public final String _id;
        public final String actor_cup;
        public final int av_count;
        public final String chinaName;
        public final String cover;
        public final int cover_saved;
        public final String created_at;

        /* renamed from: id */
        public final int f625id;
        public final boolean isSaved;
        public final String name;
        public final String pinyin;
        public final int renqi;
        public final int sort;

        public Data(String str, String str2, int i, String str3, String str4, int i2, String str5, int i3, boolean z, String str6, String str7, int i4, int i5) {
            C1907tw.OooO0o0(str, "_id");
            C1907tw.OooO0o0(str2, "actor_cup");
            C1907tw.OooO0o0(str3, "chinaName");
            C1907tw.OooO0o0(str4, "cover");
            C1907tw.OooO0o0(str5, "created_at");
            C1907tw.OooO0o0(str6, "name");
            C1907tw.OooO0o0(str7, "pinyin");
            this._id = str;
            this.actor_cup = str2;
            this.av_count = i;
            this.chinaName = str3;
            this.cover = str4;
            this.cover_saved = i2;
            this.created_at = str5;
            this.f625id = i3;
            this.isSaved = z;
            this.name = str6;
            this.pinyin = str7;
            this.renqi = i4;
            this.sort = i5;
        }

        public final String component1() {
            return this._id;
        }

        public final String component10() {
            return this.name;
        }

        public final String component11() {
            return this.pinyin;
        }

        public final int component12() {
            return this.renqi;
        }

        public final int component13() {
            return this.sort;
        }

        public final String component2() {
            return this.actor_cup;
        }

        public final int component3() {
            return this.av_count;
        }

        public final String component4() {
            return this.chinaName;
        }

        public final String component5() {
            return this.cover;
        }

        public final int component6() {
            return this.cover_saved;
        }

        public final String component7() {
            return this.created_at;
        }

        public final int component8() {
            return this.f625id;
        }

        public final boolean component9() {
            return this.isSaved;
        }

        public final Data copy(String str, String str2, int i, String str3, String str4, int i2, String str5, int i3, boolean z, String str6, String str7, int i4, int i5) {
            C1907tw.OooO0o0(str, "_id");
            C1907tw.OooO0o0(str2, "actor_cup");
            C1907tw.OooO0o0(str3, "chinaName");
            C1907tw.OooO0o0(str4, "cover");
            C1907tw.OooO0o0(str5, "created_at");
            C1907tw.OooO0o0(str6, "name");
            C1907tw.OooO0o0(str7, "pinyin");
            return new Data(str, str2, i, str3, str4, i2, str5, i3, z, str6, str7, i4, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this._id, data._id) && C1907tw.OooO00o(this.actor_cup, data.actor_cup) && this.av_count == data.av_count && C1907tw.OooO00o(this.chinaName, data.chinaName) && C1907tw.OooO00o(this.cover, data.cover) && this.cover_saved == data.cover_saved && C1907tw.OooO00o(this.created_at, data.created_at) && this.f625id == data.f625id && this.isSaved == data.isSaved && C1907tw.OooO00o(this.name, data.name) && C1907tw.OooO00o(this.pinyin, data.pinyin) && this.renqi == data.renqi && this.sort == data.sort;
        }

        public final String getActor_cup() {
            return this.actor_cup;
        }

        public final int getAv_count() {
            return this.av_count;
        }

        public final String getChinaName() {
            return this.chinaName;
        }

        public final String getCover() {
            return this.cover;
        }

        public final int getCover_saved() {
            return this.cover_saved;
        }

        public final String getCreated_at() {
            return this.created_at;
        }

        public final int getId() {
            return this.f625id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPinyin() {
            return this.pinyin;
        }

        public final int getRenqi() {
            return this.renqi;
        }

        public final int getSort() {
            return this.sort;
        }

        public final String get_id() {
            return this._id;
        }

        public int hashCode() {
            String str = this._id;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.actor_cup;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.av_count) * 31;
            String str3 = this.chinaName;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.cover;
            int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.cover_saved) * 31;
            String str5 = this.created_at;
            int hashCode5 = (((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f625id) * 31;
            boolean z = this.isSaved;
            if (z) {
                z = true;
            }
            int i2 = z ? 1 : 0;
            int i3 = z ? 1 : 0;
            int i4 = (hashCode5 + i2) * 31;
            String str6 = this.name;
            int hashCode6 = (i4 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.pinyin;
            if (str7 != null) {
                i = str7.hashCode();
            }
            return ((((hashCode6 + i) * 31) + this.renqi) * 31) + this.sort;
        }

        public final boolean isSaved() {
            return this.isSaved;
        }

        public String toString() {
            return "Data(_id=" + this._id + ", actor_cup=" + this.actor_cup + ", av_count=" + this.av_count + ", chinaName=" + this.chinaName + ", cover=" + this.cover + ", cover_saved=" + this.cover_saved + ", created_at=" + this.created_at + ", id=" + this.f625id + ", isSaved=" + this.isSaved + ", name=" + this.name + ", pinyin=" + this.pinyin + ", renqi=" + this.renqi + ", sort=" + this.sort + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class Page {
        public final int pageindex;
        public final int pagesize;
        public final int total;

        public Page(int i, int i2, int i3) {
            this.pageindex = i;
            this.pagesize = i2;
            this.total = i3;
        }

        public static /* synthetic */ Page copy$default(Page page, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = page.pageindex;
            }
            if ((i4 & 2) != 0) {
                i2 = page.pagesize;
            }
            if ((i4 & 4) != 0) {
                i3 = page.total;
            }
            return page.copy(i, i2, i3);
        }

        public final int component1() {
            return this.pageindex;
        }

        public final int component2() {
            return this.pagesize;
        }

        public final int component3() {
            return this.total;
        }

        public final Page copy(int i, int i2, int i3) {
            return new Page(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Page)) {
                return false;
            }
            Page page = (Page) obj;
            return this.pageindex == page.pageindex && this.pagesize == page.pagesize && this.total == page.total;
        }

        public final int getPageindex() {
            return this.pageindex;
        }

        public final int getPagesize() {
            return this.pagesize;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            return (((this.pageindex * 31) + this.pagesize) * 31) + this.total;
        }

        public String toString() {
            return "Page(pageindex=" + this.pageindex + ", pagesize=" + this.pagesize + ", total=" + this.total + ")";
        }
    }

    public AuthorEntity(List<Data> list, Page page, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(page, "page");
        this.data = list;
        this.page = page;
        this.status = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthorEntity copy$default(AuthorEntity authorEntity, List list, Page page, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = authorEntity.data;
        }
        if ((i2 & 2) != 0) {
            page = authorEntity.page;
        }
        if ((i2 & 4) != 0) {
            i = authorEntity.status;
        }
        return authorEntity.copy(list, page, i);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final Page component2() {
        return this.page;
    }

    public final int component3() {
        return this.status;
    }

    public final AuthorEntity copy(List<Data> list, Page page, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(page, "page");
        return new AuthorEntity(list, page, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthorEntity)) {
            return false;
        }
        AuthorEntity authorEntity = (AuthorEntity) obj;
        return C1907tw.OooO00o(this.data, authorEntity.data) && C1907tw.OooO00o(this.page, authorEntity.page) && this.status == authorEntity.status;
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final Page getPage() {
        return this.page;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<Data> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        Page page = this.page;
        if (page != null) {
            i = page.hashCode();
        }
        return ((hashCode + i) * 31) + this.status;
    }

    public String toString() {
        return "AuthorEntity(data=" + this.data + ", page=" + this.page + ", status=" + this.status + ")";
    }
}
