package com.cxw.hv_xj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ChannelSectionMoreEntity {
    public final Row row;
    public final List<Vod> vodrows;

    /* loaded from: classes5.dex */
    public static final class Row {
        public final String addtime;
        public final String age;
        public final String avatar;
        public final String coverpic;
        public final String cup;
        public final String downnum;
        public final String intro;
        public final String itemcount;
        public final String spid;
        public final String spname;
        public final String sptype;
        public final String updatetime;
        public final String upnum;
        public final Object vodrows;

        public Row(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Object obj) {
            C1907tw.OooO0o0(str, "addtime");
            C1907tw.OooO0o0(str2, "age");
            C1907tw.OooO0o0(str3, "avatar");
            C1907tw.OooO0o0(str4, "coverpic");
            C1907tw.OooO0o0(str5, "cup");
            C1907tw.OooO0o0(str6, "downnum");
            C1907tw.OooO0o0(str7, "intro");
            C1907tw.OooO0o0(str8, "itemcount");
            C1907tw.OooO0o0(str9, "spid");
            C1907tw.OooO0o0(str10, "spname");
            C1907tw.OooO0o0(str11, "sptype");
            C1907tw.OooO0o0(str12, "updatetime");
            C1907tw.OooO0o0(str13, "upnum");
            C1907tw.OooO0o0(obj, "vodrows");
            this.addtime = str;
            this.age = str2;
            this.avatar = str3;
            this.coverpic = str4;
            this.cup = str5;
            this.downnum = str6;
            this.intro = str7;
            this.itemcount = str8;
            this.spid = str9;
            this.spname = str10;
            this.sptype = str11;
            this.updatetime = str12;
            this.upnum = str13;
            this.vodrows = obj;
        }

        public final String component1() {
            return this.addtime;
        }

        public final String component10() {
            return this.spname;
        }

        public final String component11() {
            return this.sptype;
        }

        public final String component12() {
            return this.updatetime;
        }

        public final String component13() {
            return this.upnum;
        }

        public final Object component14() {
            return this.vodrows;
        }

        public final String component2() {
            return this.age;
        }

        public final String component3() {
            return this.avatar;
        }

        public final String component4() {
            return this.coverpic;
        }

        public final String component5() {
            return this.cup;
        }

        public final String component6() {
            return this.downnum;
        }

        public final String component7() {
            return this.intro;
        }

        public final String component8() {
            return this.itemcount;
        }

        public final String component9() {
            return this.spid;
        }

        public final Row copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Object obj) {
            C1907tw.OooO0o0(str, "addtime");
            C1907tw.OooO0o0(str2, "age");
            C1907tw.OooO0o0(str3, "avatar");
            C1907tw.OooO0o0(str4, "coverpic");
            C1907tw.OooO0o0(str5, "cup");
            C1907tw.OooO0o0(str6, "downnum");
            C1907tw.OooO0o0(str7, "intro");
            C1907tw.OooO0o0(str8, "itemcount");
            C1907tw.OooO0o0(str9, "spid");
            C1907tw.OooO0o0(str10, "spname");
            C1907tw.OooO0o0(str11, "sptype");
            C1907tw.OooO0o0(str12, "updatetime");
            C1907tw.OooO0o0(str13, "upnum");
            C1907tw.OooO0o0(obj, "vodrows");
            return new Row(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Row)) {
                return false;
            }
            Row row = (Row) obj;
            return C1907tw.OooO00o(this.addtime, row.addtime) && C1907tw.OooO00o(this.age, row.age) && C1907tw.OooO00o(this.avatar, row.avatar) && C1907tw.OooO00o(this.coverpic, row.coverpic) && C1907tw.OooO00o(this.cup, row.cup) && C1907tw.OooO00o(this.downnum, row.downnum) && C1907tw.OooO00o(this.intro, row.intro) && C1907tw.OooO00o(this.itemcount, row.itemcount) && C1907tw.OooO00o(this.spid, row.spid) && C1907tw.OooO00o(this.spname, row.spname) && C1907tw.OooO00o(this.sptype, row.sptype) && C1907tw.OooO00o(this.updatetime, row.updatetime) && C1907tw.OooO00o(this.upnum, row.upnum) && C1907tw.OooO00o(this.vodrows, row.vodrows);
        }

        public final String getAddtime() {
            return this.addtime;
        }

        public final String getAge() {
            return this.age;
        }

        public final String getAvatar() {
            return this.avatar;
        }

        public final String getCoverpic() {
            return this.coverpic;
        }

        public final String getCup() {
            return this.cup;
        }

        public final String getDownnum() {
            return this.downnum;
        }

        public final String getIntro() {
            return this.intro;
        }

        public final String getItemcount() {
            return this.itemcount;
        }

        public final String getSpid() {
            return this.spid;
        }

        public final String getSpname() {
            return this.spname;
        }

        public final String getSptype() {
            return this.sptype;
        }

        public final String getUpdatetime() {
            return this.updatetime;
        }

        public final String getUpnum() {
            return this.upnum;
        }

        public final Object getVodrows() {
            return this.vodrows;
        }

        public int hashCode() {
            String str = this.addtime;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.age;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.avatar;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.coverpic;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.cup;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.downnum;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.intro;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.itemcount;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.spid;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.spname;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.sptype;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.updatetime;
            int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.upnum;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            Object obj = this.vodrows;
            if (obj != null) {
                i = obj.hashCode();
            }
            return hashCode13 + i;
        }

        public String toString() {
            return "Row(addtime=" + this.addtime + ", age=" + this.age + ", avatar=" + this.avatar + ", coverpic=" + this.coverpic + ", cup=" + this.cup + ", downnum=" + this.downnum + ", intro=" + this.intro + ", itemcount=" + this.itemcount + ", spid=" + this.spid + ", spname=" + this.spname + ", sptype=" + this.sptype + ", updatetime=" + this.updatetime + ", upnum=" + this.upnum + ", vodrows=" + this.vodrows + ")";
        }
    }

    public ChannelSectionMoreEntity(Row row, List<Vod> list) {
        C1907tw.OooO0o0(row, "row");
        C1907tw.OooO0o0(list, "vodrows");
        this.row = row;
        this.vodrows = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChannelSectionMoreEntity copy$default(ChannelSectionMoreEntity channelSectionMoreEntity, Row row, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            row = channelSectionMoreEntity.row;
        }
        if ((i & 2) != 0) {
            list = channelSectionMoreEntity.vodrows;
        }
        return channelSectionMoreEntity.copy(row, list);
    }

    public final Row component1() {
        return this.row;
    }

    public final List<Vod> component2() {
        return this.vodrows;
    }

    public final ChannelSectionMoreEntity copy(Row row, List<Vod> list) {
        C1907tw.OooO0o0(row, "row");
        C1907tw.OooO0o0(list, "vodrows");
        return new ChannelSectionMoreEntity(row, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelSectionMoreEntity)) {
            return false;
        }
        ChannelSectionMoreEntity channelSectionMoreEntity = (ChannelSectionMoreEntity) obj;
        return C1907tw.OooO00o(this.row, channelSectionMoreEntity.row) && C1907tw.OooO00o(this.vodrows, channelSectionMoreEntity.vodrows);
    }

    public final Row getRow() {
        return this.row;
    }

    public final List<Vod> getVodrows() {
        return this.vodrows;
    }

    public int hashCode() {
        Row row = this.row;
        int i = 0;
        int hashCode = (row != null ? row.hashCode() : 0) * 31;
        List<Vod> list = this.vodrows;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ChannelSectionMoreEntity(row=" + this.row + ", vodrows=" + this.vodrows + ")";
    }
}
