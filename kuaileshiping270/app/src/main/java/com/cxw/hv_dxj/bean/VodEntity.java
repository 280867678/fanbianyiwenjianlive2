package com.cxw.hv_dxj.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes3.dex */
public final class VodEntity {
    public final Videoinfo videoinfo;

    /* renamed from: xl */
    public final C0991Xl f295xl;

    /* loaded from: classes3.dex */
    public static final class Videoinfo {
        public final String coverimg;
        public final String downvurl;

        /* renamed from: id */
        public final int f296id;
        public final String title;
        public final String updatedate;
        public final int viewcount;
        public final int votes1;
        public final String votes1_p;
        public final int votes2;
        public final String votes2_p;
        public final int votes3;
        public final String votes3_p;
        public final int votes4;
        public final String votes4_p;
        public final int votes5;
        public final String votes5_p;
        public final int votes6;
        public final String votes6_p;
        public final int votes7;
        public final String votes7_p;
        public final int vtype;
        public final String vurl;

        public Videoinfo(String str, String str2, int i, String str3, String str4, int i2, int i3, String str5, int i4, String str6, int i5, String str7, int i6, String str8, int i7, String str9, int i8, String str10, int i9, String str11, int i10, String str12) {
            C1907tw.OooO0o0(str, "coverimg");
            C1907tw.OooO0o0(str2, "downvurl");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "updatedate");
            C1907tw.OooO0o0(str5, "votes1_p");
            C1907tw.OooO0o0(str6, "votes2_p");
            C1907tw.OooO0o0(str7, "votes3_p");
            C1907tw.OooO0o0(str8, "votes4_p");
            C1907tw.OooO0o0(str9, "votes5_p");
            C1907tw.OooO0o0(str10, "votes6_p");
            C1907tw.OooO0o0(str11, "votes7_p");
            C1907tw.OooO0o0(str12, "vurl");
            this.coverimg = str;
            this.downvurl = str2;
            this.f296id = i;
            this.title = str3;
            this.updatedate = str4;
            this.viewcount = i2;
            this.votes1 = i3;
            this.votes1_p = str5;
            this.votes2 = i4;
            this.votes2_p = str6;
            this.votes3 = i5;
            this.votes3_p = str7;
            this.votes4 = i6;
            this.votes4_p = str8;
            this.votes5 = i7;
            this.votes5_p = str9;
            this.votes6 = i8;
            this.votes6_p = str10;
            this.votes7 = i9;
            this.votes7_p = str11;
            this.vtype = i10;
            this.vurl = str12;
        }

        public final String component1() {
            return this.coverimg;
        }

        public final String component10() {
            return this.votes2_p;
        }

        public final int component11() {
            return this.votes3;
        }

        public final String component12() {
            return this.votes3_p;
        }

        public final int component13() {
            return this.votes4;
        }

        public final String component14() {
            return this.votes4_p;
        }

        public final int component15() {
            return this.votes5;
        }

        public final String component16() {
            return this.votes5_p;
        }

        public final int component17() {
            return this.votes6;
        }

        public final String component18() {
            return this.votes6_p;
        }

        public final int component19() {
            return this.votes7;
        }

        public final String component2() {
            return this.downvurl;
        }

        public final String component20() {
            return this.votes7_p;
        }

        public final int component21() {
            return this.vtype;
        }

        public final String component22() {
            return this.vurl;
        }

        public final int component3() {
            return this.f296id;
        }

        public final String component4() {
            return this.title;
        }

        public final String component5() {
            return this.updatedate;
        }

        public final int component6() {
            return this.viewcount;
        }

        public final int component7() {
            return this.votes1;
        }

        public final String component8() {
            return this.votes1_p;
        }

        public final int component9() {
            return this.votes2;
        }

        public final Videoinfo copy(String str, String str2, int i, String str3, String str4, int i2, int i3, String str5, int i4, String str6, int i5, String str7, int i6, String str8, int i7, String str9, int i8, String str10, int i9, String str11, int i10, String str12) {
            C1907tw.OooO0o0(str, "coverimg");
            C1907tw.OooO0o0(str2, "downvurl");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "updatedate");
            C1907tw.OooO0o0(str5, "votes1_p");
            C1907tw.OooO0o0(str6, "votes2_p");
            C1907tw.OooO0o0(str7, "votes3_p");
            C1907tw.OooO0o0(str8, "votes4_p");
            C1907tw.OooO0o0(str9, "votes5_p");
            C1907tw.OooO0o0(str10, "votes6_p");
            C1907tw.OooO0o0(str11, "votes7_p");
            C1907tw.OooO0o0(str12, "vurl");
            return new Videoinfo(str, str2, i, str3, str4, i2, i3, str5, i4, str6, i5, str7, i6, str8, i7, str9, i8, str10, i9, str11, i10, str12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Videoinfo)) {
                return false;
            }
            Videoinfo videoinfo = (Videoinfo) obj;
            return C1907tw.OooO00o(this.coverimg, videoinfo.coverimg) && C1907tw.OooO00o(this.downvurl, videoinfo.downvurl) && this.f296id == videoinfo.f296id && C1907tw.OooO00o(this.title, videoinfo.title) && C1907tw.OooO00o(this.updatedate, videoinfo.updatedate) && this.viewcount == videoinfo.viewcount && this.votes1 == videoinfo.votes1 && C1907tw.OooO00o(this.votes1_p, videoinfo.votes1_p) && this.votes2 == videoinfo.votes2 && C1907tw.OooO00o(this.votes2_p, videoinfo.votes2_p) && this.votes3 == videoinfo.votes3 && C1907tw.OooO00o(this.votes3_p, videoinfo.votes3_p) && this.votes4 == videoinfo.votes4 && C1907tw.OooO00o(this.votes4_p, videoinfo.votes4_p) && this.votes5 == videoinfo.votes5 && C1907tw.OooO00o(this.votes5_p, videoinfo.votes5_p) && this.votes6 == videoinfo.votes6 && C1907tw.OooO00o(this.votes6_p, videoinfo.votes6_p) && this.votes7 == videoinfo.votes7 && C1907tw.OooO00o(this.votes7_p, videoinfo.votes7_p) && this.vtype == videoinfo.vtype && C1907tw.OooO00o(this.vurl, videoinfo.vurl);
        }

        public final String getCoverimg() {
            return this.coverimg;
        }

        public final String getDownvurl() {
            return this.downvurl;
        }

        public final int getId() {
            return this.f296id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUpdatedate() {
            return this.updatedate;
        }

        public final int getViewcount() {
            return this.viewcount;
        }

        public final int getVotes1() {
            return this.votes1;
        }

        public final String getVotes1_p() {
            return this.votes1_p;
        }

        public final int getVotes2() {
            return this.votes2;
        }

        public final String getVotes2_p() {
            return this.votes2_p;
        }

        public final int getVotes3() {
            return this.votes3;
        }

        public final String getVotes3_p() {
            return this.votes3_p;
        }

        public final int getVotes4() {
            return this.votes4;
        }

        public final String getVotes4_p() {
            return this.votes4_p;
        }

        public final int getVotes5() {
            return this.votes5;
        }

        public final String getVotes5_p() {
            return this.votes5_p;
        }

        public final int getVotes6() {
            return this.votes6;
        }

        public final String getVotes6_p() {
            return this.votes6_p;
        }

        public final int getVotes7() {
            return this.votes7;
        }

        public final String getVotes7_p() {
            return this.votes7_p;
        }

        public final int getVtype() {
            return this.vtype;
        }

        public final String getVurl() {
            return this.vurl;
        }

        public int hashCode() {
            String str = this.coverimg;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.downvurl;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f296id) * 31;
            String str3 = this.title;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.updatedate;
            int hashCode4 = (((((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.viewcount) * 31) + this.votes1) * 31;
            String str5 = this.votes1_p;
            int hashCode5 = (((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.votes2) * 31;
            String str6 = this.votes2_p;
            int hashCode6 = (((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.votes3) * 31;
            String str7 = this.votes3_p;
            int hashCode7 = (((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.votes4) * 31;
            String str8 = this.votes4_p;
            int hashCode8 = (((hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.votes5) * 31;
            String str9 = this.votes5_p;
            int hashCode9 = (((hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.votes6) * 31;
            String str10 = this.votes6_p;
            int hashCode10 = (((hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.votes7) * 31;
            String str11 = this.votes7_p;
            int hashCode11 = (((hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.vtype) * 31;
            String str12 = this.vurl;
            if (str12 != null) {
                i = str12.hashCode();
            }
            return hashCode11 + i;
        }

        public String toString() {
            return "Videoinfo(coverimg=" + this.coverimg + ", downvurl=" + this.downvurl + ", id=" + this.f296id + ", title=" + this.title + ", updatedate=" + this.updatedate + ", viewcount=" + this.viewcount + ", votes1=" + this.votes1 + ", votes1_p=" + this.votes1_p + ", votes2=" + this.votes2 + ", votes2_p=" + this.votes2_p + ", votes3=" + this.votes3 + ", votes3_p=" + this.votes3_p + ", votes4=" + this.votes4 + ", votes4_p=" + this.votes4_p + ", votes5=" + this.votes5 + ", votes5_p=" + this.votes5_p + ", votes6=" + this.votes6 + ", votes6_p=" + this.votes6_p + ", votes7=" + this.votes7 + ", votes7_p=" + this.votes7_p + ", vtype=" + this.vtype + ", vurl=" + this.vurl + ")";
        }
    }

    /* renamed from: com.cxw.hv_dxj.bean.VodEntity$Xl */
    /* loaded from: classes3.dex */
    public static final class C0991Xl {
        public final String down;
        public final String vip1;
        public final String vip2;
        public final String xl1;
        public final String xl2;

        public C0991Xl(String str, String str2, String str3, String str4, String str5) {
            C1907tw.OooO0o0(str, "down");
            C1907tw.OooO0o0(str2, "vip1");
            C1907tw.OooO0o0(str3, "vip2");
            C1907tw.OooO0o0(str4, "xl1");
            C1907tw.OooO0o0(str5, "xl2");
            this.down = str;
            this.vip1 = str2;
            this.vip2 = str3;
            this.xl1 = str4;
            this.xl2 = str5;
        }

        public static /* synthetic */ C0991Xl copy$default(C0991Xl xl, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = xl.down;
            }
            if ((i & 2) != 0) {
                str2 = xl.vip1;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = xl.vip2;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = xl.xl1;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = xl.xl2;
            }
            return xl.copy(str, str6, str7, str8, str5);
        }

        public final String component1() {
            return this.down;
        }

        public final String component2() {
            return this.vip1;
        }

        public final String component3() {
            return this.vip2;
        }

        public final String component4() {
            return this.xl1;
        }

        public final String component5() {
            return this.xl2;
        }

        public final C0991Xl copy(String str, String str2, String str3, String str4, String str5) {
            C1907tw.OooO0o0(str, "down");
            C1907tw.OooO0o0(str2, "vip1");
            C1907tw.OooO0o0(str3, "vip2");
            C1907tw.OooO0o0(str4, "xl1");
            C1907tw.OooO0o0(str5, "xl2");
            return new C0991Xl(str, str2, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0991Xl)) {
                return false;
            }
            C0991Xl xl = (C0991Xl) obj;
            return C1907tw.OooO00o(this.down, xl.down) && C1907tw.OooO00o(this.vip1, xl.vip1) && C1907tw.OooO00o(this.vip2, xl.vip2) && C1907tw.OooO00o(this.xl1, xl.xl1) && C1907tw.OooO00o(this.xl2, xl.xl2);
        }

        public final String getDown() {
            return this.down;
        }

        public final String getVip1() {
            return this.vip1;
        }

        public final String getVip2() {
            return this.vip2;
        }

        public final String getXl1() {
            return this.xl1;
        }

        public final String getXl2() {
            return this.xl2;
        }

        public int hashCode() {
            String str = this.down;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.vip1;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.vip2;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.xl1;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.xl2;
            if (str5 != null) {
                i = str5.hashCode();
            }
            return hashCode4 + i;
        }

        public String toString() {
            return "Xl(down=" + this.down + ", vip1=" + this.vip1 + ", vip2=" + this.vip2 + ", xl1=" + this.xl1 + ", xl2=" + this.xl2 + ")";
        }
    }

    public VodEntity(Videoinfo videoinfo, C0991Xl xl) {
        C1907tw.OooO0o0(videoinfo, "videoinfo");
        C1907tw.OooO0o0(xl, "xl");
        this.videoinfo = videoinfo;
        this.f295xl = xl;
    }

    public static /* synthetic */ VodEntity copy$default(VodEntity vodEntity, Videoinfo videoinfo, C0991Xl xl, int i, Object obj) {
        if ((i & 1) != 0) {
            videoinfo = vodEntity.videoinfo;
        }
        if ((i & 2) != 0) {
            xl = vodEntity.f295xl;
        }
        return vodEntity.copy(videoinfo, xl);
    }

    public final Videoinfo component1() {
        return this.videoinfo;
    }

    public final C0991Xl component2() {
        return this.f295xl;
    }

    public final VodEntity copy(Videoinfo videoinfo, C0991Xl xl) {
        C1907tw.OooO0o0(videoinfo, "videoinfo");
        C1907tw.OooO0o0(xl, "xl");
        return new VodEntity(videoinfo, xl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodEntity)) {
            return false;
        }
        VodEntity vodEntity = (VodEntity) obj;
        return C1907tw.OooO00o(this.videoinfo, vodEntity.videoinfo) && C1907tw.OooO00o(this.f295xl, vodEntity.f295xl);
    }

    public final Videoinfo getVideoinfo() {
        return this.videoinfo;
    }

    public final C0991Xl getXl() {
        return this.f295xl;
    }

    public int hashCode() {
        Videoinfo videoinfo = this.videoinfo;
        int i = 0;
        int hashCode = (videoinfo != null ? videoinfo.hashCode() : 0) * 31;
        C0991Xl xl = this.f295xl;
        if (xl != null) {
            i = xl.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "VodEntity(videoinfo=" + this.videoinfo + ", xl=" + this.f295xl + ")";
    }
}
