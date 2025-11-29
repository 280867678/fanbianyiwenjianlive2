package com.cxw.hv_yxfm.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes7.dex */
public final class AnchorListEntity {
    public final List<C1032T> data;
    public final String msg;
    public final int status;

    /* renamed from: com.cxw.hv_yxfm.bean.AnchorListEntity$T */
    /* loaded from: classes7.dex */
    public static final class C1032T {
        public final String desc;
        public final String dml_flag;
        public final String dml_time;
        public final String hits_count;
        public final String host_id;
        public final String img;
        public final String init_time;
        public final String name;
        public final String pos;
        public final String radio_count;
        public final String views;
        public final String works_count;

        public C1032T(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
            C1907tw.OooO0o0(str, "desc");
            C1907tw.OooO0o0(str2, "dml_flag");
            C1907tw.OooO0o0(str3, "dml_time");
            C1907tw.OooO0o0(str4, "hits_count");
            C1907tw.OooO0o0(str5, "host_id");
            C1907tw.OooO0o0(str6, "img");
            C1907tw.OooO0o0(str7, "init_time");
            C1907tw.OooO0o0(str8, "name");
            C1907tw.OooO0o0(str9, "pos");
            C1907tw.OooO0o0(str10, "radio_count");
            C1907tw.OooO0o0(str11, "views");
            C1907tw.OooO0o0(str12, "works_count");
            this.desc = str;
            this.dml_flag = str2;
            this.dml_time = str3;
            this.hits_count = str4;
            this.host_id = str5;
            this.img = str6;
            this.init_time = str7;
            this.name = str8;
            this.pos = str9;
            this.radio_count = str10;
            this.views = str11;
            this.works_count = str12;
        }

        public final String component1() {
            return this.desc;
        }

        public final String component10() {
            return this.radio_count;
        }

        public final String component11() {
            return this.views;
        }

        public final String component12() {
            return this.works_count;
        }

        public final String component2() {
            return this.dml_flag;
        }

        public final String component3() {
            return this.dml_time;
        }

        public final String component4() {
            return this.hits_count;
        }

        public final String component5() {
            return this.host_id;
        }

        public final String component6() {
            return this.img;
        }

        public final String component7() {
            return this.init_time;
        }

        public final String component8() {
            return this.name;
        }

        public final String component9() {
            return this.pos;
        }

        public final C1032T copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
            C1907tw.OooO0o0(str, "desc");
            C1907tw.OooO0o0(str2, "dml_flag");
            C1907tw.OooO0o0(str3, "dml_time");
            C1907tw.OooO0o0(str4, "hits_count");
            C1907tw.OooO0o0(str5, "host_id");
            C1907tw.OooO0o0(str6, "img");
            C1907tw.OooO0o0(str7, "init_time");
            C1907tw.OooO0o0(str8, "name");
            C1907tw.OooO0o0(str9, "pos");
            C1907tw.OooO0o0(str10, "radio_count");
            C1907tw.OooO0o0(str11, "views");
            C1907tw.OooO0o0(str12, "works_count");
            return new C1032T(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1032T)) {
                return false;
            }
            C1032T t = (C1032T) obj;
            return C1907tw.OooO00o(this.desc, t.desc) && C1907tw.OooO00o(this.dml_flag, t.dml_flag) && C1907tw.OooO00o(this.dml_time, t.dml_time) && C1907tw.OooO00o(this.hits_count, t.hits_count) && C1907tw.OooO00o(this.host_id, t.host_id) && C1907tw.OooO00o(this.img, t.img) && C1907tw.OooO00o(this.init_time, t.init_time) && C1907tw.OooO00o(this.name, t.name) && C1907tw.OooO00o(this.pos, t.pos) && C1907tw.OooO00o(this.radio_count, t.radio_count) && C1907tw.OooO00o(this.views, t.views) && C1907tw.OooO00o(this.works_count, t.works_count);
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getDml_flag() {
            return this.dml_flag;
        }

        public final String getDml_time() {
            return this.dml_time;
        }

        public final String getHits_count() {
            return this.hits_count;
        }

        public final String getHost_id() {
            return this.host_id;
        }

        public final String getImg() {
            return this.img;
        }

        public final String getInit_time() {
            return this.init_time;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPos() {
            return this.pos;
        }

        public final String getRadio_count() {
            return this.radio_count;
        }

        public final String getViews() {
            return this.views;
        }

        public final String getWorks_count() {
            return this.works_count;
        }

        public int hashCode() {
            String str = this.desc;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.dml_flag;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.dml_time;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.hits_count;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.host_id;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.img;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.init_time;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.name;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.pos;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.radio_count;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.views;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.works_count;
            if (str12 != null) {
                i = str12.hashCode();
            }
            return hashCode11 + i;
        }

        public String toString() {
            return "T(desc=" + this.desc + ", dml_flag=" + this.dml_flag + ", dml_time=" + this.dml_time + ", hits_count=" + this.hits_count + ", host_id=" + this.host_id + ", img=" + this.img + ", init_time=" + this.init_time + ", name=" + this.name + ", pos=" + this.pos + ", radio_count=" + this.radio_count + ", views=" + this.views + ", works_count=" + this.works_count + ")";
        }
    }

    public AnchorListEntity(List<C1032T> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        this.data = list;
        this.msg = str;
        this.status = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnchorListEntity copy$default(AnchorListEntity anchorListEntity, List list, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = anchorListEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = anchorListEntity.msg;
        }
        if ((i2 & 4) != 0) {
            i = anchorListEntity.status;
        }
        return anchorListEntity.copy(list, str, i);
    }

    public final List<C1032T> component1() {
        return this.data;
    }

    public final String component2() {
        return this.msg;
    }

    public final int component3() {
        return this.status;
    }

    public final AnchorListEntity copy(List<C1032T> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        return new AnchorListEntity(list, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorListEntity)) {
            return false;
        }
        AnchorListEntity anchorListEntity = (AnchorListEntity) obj;
        return C1907tw.OooO00o(this.data, anchorListEntity.data) && C1907tw.OooO00o(this.msg, anchorListEntity.msg) && this.status == anchorListEntity.status;
    }

    public final List<C1032T> getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<C1032T> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.msg;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode + i) * 31) + this.status;
    }

    public String toString() {
        return "AnchorListEntity(data=" + this.data + ", msg=" + this.msg + ", status=" + this.status + ")";
    }
}
