package com.cxw.hv_xj.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class Vod {
    public final List<ActorTag> actor_tags;
    public final String areaid;
    public final String areaname;
    public final String author;
    public final String authorid;
    public final String cateid;
    public final String catename;
    public final String commentcount;
    public final String coverpic;
    public final String createtime;
    public final String definition;
    public final String down_url;
    public final int downcount_total;
    public final String downnum;
    public final String duration;
    public final String episode_status;
    public final String episode_total;
    public final int exclusive;
    public final String intro;
    public final String islimit;
    public final String islimitv3;
    public final String isvip;
    public final int limit_free;
    public final String mosaic;
    public final String play_url;
    public final int playcount_total;
    public final int playindex;
    public final String portrait;
    public final String scorenum;
    public final List<Tag> tags;
    public final String title;
    public final String updatetime;
    public final String upnum;
    public final String view_price;
    public final String vodid;
    public final String vodkey;
    public final String yearid;
    public final String yearname;

    /* loaded from: classes5.dex */
    public static final class ActorTag {
        public final String itemcount;
        public final String tagid;
        public final String tagname;
        public final String tagtype;

        public ActorTag(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "itemcount");
            C1907tw.OooO0o0(str2, "tagid");
            C1907tw.OooO0o0(str3, "tagname");
            C1907tw.OooO0o0(str4, "tagtype");
            this.itemcount = str;
            this.tagid = str2;
            this.tagname = str3;
            this.tagtype = str4;
        }

        public static /* synthetic */ ActorTag copy$default(ActorTag actorTag, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = actorTag.itemcount;
            }
            if ((i & 2) != 0) {
                str2 = actorTag.tagid;
            }
            if ((i & 4) != 0) {
                str3 = actorTag.tagname;
            }
            if ((i & 8) != 0) {
                str4 = actorTag.tagtype;
            }
            return actorTag.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.itemcount;
        }

        public final String component2() {
            return this.tagid;
        }

        public final String component3() {
            return this.tagname;
        }

        public final String component4() {
            return this.tagtype;
        }

        public final ActorTag copy(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "itemcount");
            C1907tw.OooO0o0(str2, "tagid");
            C1907tw.OooO0o0(str3, "tagname");
            C1907tw.OooO0o0(str4, "tagtype");
            return new ActorTag(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActorTag)) {
                return false;
            }
            ActorTag actorTag = (ActorTag) obj;
            return C1907tw.OooO00o(this.itemcount, actorTag.itemcount) && C1907tw.OooO00o(this.tagid, actorTag.tagid) && C1907tw.OooO00o(this.tagname, actorTag.tagname) && C1907tw.OooO00o(this.tagtype, actorTag.tagtype);
        }

        public final String getItemcount() {
            return this.itemcount;
        }

        public final String getTagid() {
            return this.tagid;
        }

        public final String getTagname() {
            return this.tagname;
        }

        public final String getTagtype() {
            return this.tagtype;
        }

        public int hashCode() {
            String str = this.itemcount;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.tagid;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.tagname;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.tagtype;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "ActorTag(itemcount=" + this.itemcount + ", tagid=" + this.tagid + ", tagname=" + this.tagname + ", tagtype=" + this.tagtype + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Tag {
        public final String itemcount;
        public final String tagid;
        public final String tagname;
        public final String tagtype;

        public Tag(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "itemcount");
            C1907tw.OooO0o0(str2, "tagid");
            C1907tw.OooO0o0(str3, "tagname");
            C1907tw.OooO0o0(str4, "tagtype");
            this.itemcount = str;
            this.tagid = str2;
            this.tagname = str3;
            this.tagtype = str4;
        }

        public static /* synthetic */ Tag copy$default(Tag tag, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tag.itemcount;
            }
            if ((i & 2) != 0) {
                str2 = tag.tagid;
            }
            if ((i & 4) != 0) {
                str3 = tag.tagname;
            }
            if ((i & 8) != 0) {
                str4 = tag.tagtype;
            }
            return tag.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.itemcount;
        }

        public final String component2() {
            return this.tagid;
        }

        public final String component3() {
            return this.tagname;
        }

        public final String component4() {
            return this.tagtype;
        }

        public final Tag copy(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "itemcount");
            C1907tw.OooO0o0(str2, "tagid");
            C1907tw.OooO0o0(str3, "tagname");
            C1907tw.OooO0o0(str4, "tagtype");
            return new Tag(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Tag)) {
                return false;
            }
            Tag tag = (Tag) obj;
            return C1907tw.OooO00o(this.itemcount, tag.itemcount) && C1907tw.OooO00o(this.tagid, tag.tagid) && C1907tw.OooO00o(this.tagname, tag.tagname) && C1907tw.OooO00o(this.tagtype, tag.tagtype);
        }

        public final String getItemcount() {
            return this.itemcount;
        }

        public final String getTagid() {
            return this.tagid;
        }

        public final String getTagname() {
            return this.tagname;
        }

        public final String getTagtype() {
            return this.tagtype;
        }

        public int hashCode() {
            String str = this.itemcount;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.tagid;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.tagname;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.tagtype;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "Tag(itemcount=" + this.itemcount + ", tagid=" + this.tagid + ", tagname=" + this.tagname + ", tagtype=" + this.tagtype + ")";
        }
    }

    public Vod(List<ActorTag> list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, String str12, String str13, String str14, String str15, int i2, String str16, String str17, String str18, String str19, int i3, String str20, String str21, int i4, int i5, String str22, String str23, List<Tag> list2, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31) {
        C1907tw.OooO0o0(list, "actor_tags");
        C1907tw.OooO0o0(str, "areaid");
        C1907tw.OooO0o0(str2, "areaname");
        C1907tw.OooO0o0(str3, NotificationCompat.CarExtender.KEY_AUTHOR);
        C1907tw.OooO0o0(str4, "authorid");
        C1907tw.OooO0o0(str5, "cateid");
        C1907tw.OooO0o0(str6, "catename");
        C1907tw.OooO0o0(str7, "commentcount");
        C1907tw.OooO0o0(str8, "coverpic");
        C1907tw.OooO0o0(str9, "createtime");
        C1907tw.OooO0o0(str10, "definition");
        C1907tw.OooO0o0(str11, "down_url");
        C1907tw.OooO0o0(str12, "downnum");
        C1907tw.OooO0o0(str13, ScriptTagPayloadReader.KEY_DURATION);
        C1907tw.OooO0o0(str14, "episode_status");
        C1907tw.OooO0o0(str15, "episode_total");
        C1907tw.OooO0o0(str16, "intro");
        C1907tw.OooO0o0(str17, "islimit");
        C1907tw.OooO0o0(str18, "islimitv3");
        C1907tw.OooO0o0(str19, "isvip");
        C1907tw.OooO0o0(str20, "mosaic");
        C1907tw.OooO0o0(str21, "play_url");
        C1907tw.OooO0o0(str22, "portrait");
        C1907tw.OooO0o0(str23, "scorenum");
        C1907tw.OooO0o0(list2, "tags");
        C1907tw.OooO0o0(str24, "title");
        C1907tw.OooO0o0(str25, "updatetime");
        C1907tw.OooO0o0(str26, "upnum");
        C1907tw.OooO0o0(str27, "view_price");
        C1907tw.OooO0o0(str28, "vodid");
        C1907tw.OooO0o0(str29, "vodkey");
        C1907tw.OooO0o0(str30, "yearid");
        C1907tw.OooO0o0(str31, "yearname");
        this.actor_tags = list;
        this.areaid = str;
        this.areaname = str2;
        this.author = str3;
        this.authorid = str4;
        this.cateid = str5;
        this.catename = str6;
        this.commentcount = str7;
        this.coverpic = str8;
        this.createtime = str9;
        this.definition = str10;
        this.down_url = str11;
        this.downcount_total = i;
        this.downnum = str12;
        this.duration = str13;
        this.episode_status = str14;
        this.episode_total = str15;
        this.exclusive = i2;
        this.intro = str16;
        this.islimit = str17;
        this.islimitv3 = str18;
        this.isvip = str19;
        this.limit_free = i3;
        this.mosaic = str20;
        this.play_url = str21;
        this.playcount_total = i4;
        this.playindex = i5;
        this.portrait = str22;
        this.scorenum = str23;
        this.tags = list2;
        this.title = str24;
        this.updatetime = str25;
        this.upnum = str26;
        this.view_price = str27;
        this.vodid = str28;
        this.vodkey = str29;
        this.yearid = str30;
        this.yearname = str31;
    }

    public final List<ActorTag> component1() {
        return this.actor_tags;
    }

    public final String component10() {
        return this.createtime;
    }

    public final String component11() {
        return this.definition;
    }

    public final String component12() {
        return this.down_url;
    }

    public final int component13() {
        return this.downcount_total;
    }

    public final String component14() {
        return this.downnum;
    }

    public final String component15() {
        return this.duration;
    }

    public final String component16() {
        return this.episode_status;
    }

    public final String component17() {
        return this.episode_total;
    }

    public final int component18() {
        return this.exclusive;
    }

    public final String component19() {
        return this.intro;
    }

    public final String component2() {
        return this.areaid;
    }

    public final String component20() {
        return this.islimit;
    }

    public final String component21() {
        return this.islimitv3;
    }

    public final String component22() {
        return this.isvip;
    }

    public final int component23() {
        return this.limit_free;
    }

    public final String component24() {
        return this.mosaic;
    }

    public final String component25() {
        return this.play_url;
    }

    public final int component26() {
        return this.playcount_total;
    }

    public final int component27() {
        return this.playindex;
    }

    public final String component28() {
        return this.portrait;
    }

    public final String component29() {
        return this.scorenum;
    }

    public final String component3() {
        return this.areaname;
    }

    public final List<Tag> component30() {
        return this.tags;
    }

    public final String component31() {
        return this.title;
    }

    public final String component32() {
        return this.updatetime;
    }

    public final String component33() {
        return this.upnum;
    }

    public final String component34() {
        return this.view_price;
    }

    public final String component35() {
        return this.vodid;
    }

    public final String component36() {
        return this.vodkey;
    }

    public final String component37() {
        return this.yearid;
    }

    public final String component38() {
        return this.yearname;
    }

    public final String component4() {
        return this.author;
    }

    public final String component5() {
        return this.authorid;
    }

    public final String component6() {
        return this.cateid;
    }

    public final String component7() {
        return this.catename;
    }

    public final String component8() {
        return this.commentcount;
    }

    public final String component9() {
        return this.coverpic;
    }

    public final Vod copy(List<ActorTag> list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, String str12, String str13, String str14, String str15, int i2, String str16, String str17, String str18, String str19, int i3, String str20, String str21, int i4, int i5, String str22, String str23, List<Tag> list2, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31) {
        C1907tw.OooO0o0(list, "actor_tags");
        C1907tw.OooO0o0(str, "areaid");
        C1907tw.OooO0o0(str2, "areaname");
        C1907tw.OooO0o0(str3, NotificationCompat.CarExtender.KEY_AUTHOR);
        C1907tw.OooO0o0(str4, "authorid");
        C1907tw.OooO0o0(str5, "cateid");
        C1907tw.OooO0o0(str6, "catename");
        C1907tw.OooO0o0(str7, "commentcount");
        C1907tw.OooO0o0(str8, "coverpic");
        C1907tw.OooO0o0(str9, "createtime");
        C1907tw.OooO0o0(str10, "definition");
        C1907tw.OooO0o0(str11, "down_url");
        C1907tw.OooO0o0(str12, "downnum");
        C1907tw.OooO0o0(str13, ScriptTagPayloadReader.KEY_DURATION);
        C1907tw.OooO0o0(str14, "episode_status");
        C1907tw.OooO0o0(str15, "episode_total");
        C1907tw.OooO0o0(str16, "intro");
        C1907tw.OooO0o0(str17, "islimit");
        C1907tw.OooO0o0(str18, "islimitv3");
        C1907tw.OooO0o0(str19, "isvip");
        C1907tw.OooO0o0(str20, "mosaic");
        C1907tw.OooO0o0(str21, "play_url");
        C1907tw.OooO0o0(str22, "portrait");
        C1907tw.OooO0o0(str23, "scorenum");
        C1907tw.OooO0o0(list2, "tags");
        C1907tw.OooO0o0(str24, "title");
        C1907tw.OooO0o0(str25, "updatetime");
        C1907tw.OooO0o0(str26, "upnum");
        C1907tw.OooO0o0(str27, "view_price");
        C1907tw.OooO0o0(str28, "vodid");
        C1907tw.OooO0o0(str29, "vodkey");
        C1907tw.OooO0o0(str30, "yearid");
        C1907tw.OooO0o0(str31, "yearname");
        return new Vod(list, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, i, str12, str13, str14, str15, i2, str16, str17, str18, str19, i3, str20, str21, i4, i5, str22, str23, list2, str24, str25, str26, str27, str28, str29, str30, str31);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vod)) {
            return false;
        }
        Vod vod = (Vod) obj;
        return C1907tw.OooO00o(this.actor_tags, vod.actor_tags) && C1907tw.OooO00o(this.areaid, vod.areaid) && C1907tw.OooO00o(this.areaname, vod.areaname) && C1907tw.OooO00o(this.author, vod.author) && C1907tw.OooO00o(this.authorid, vod.authorid) && C1907tw.OooO00o(this.cateid, vod.cateid) && C1907tw.OooO00o(this.catename, vod.catename) && C1907tw.OooO00o(this.commentcount, vod.commentcount) && C1907tw.OooO00o(this.coverpic, vod.coverpic) && C1907tw.OooO00o(this.createtime, vod.createtime) && C1907tw.OooO00o(this.definition, vod.definition) && C1907tw.OooO00o(this.down_url, vod.down_url) && this.downcount_total == vod.downcount_total && C1907tw.OooO00o(this.downnum, vod.downnum) && C1907tw.OooO00o(this.duration, vod.duration) && C1907tw.OooO00o(this.episode_status, vod.episode_status) && C1907tw.OooO00o(this.episode_total, vod.episode_total) && this.exclusive == vod.exclusive && C1907tw.OooO00o(this.intro, vod.intro) && C1907tw.OooO00o(this.islimit, vod.islimit) && C1907tw.OooO00o(this.islimitv3, vod.islimitv3) && C1907tw.OooO00o(this.isvip, vod.isvip) && this.limit_free == vod.limit_free && C1907tw.OooO00o(this.mosaic, vod.mosaic) && C1907tw.OooO00o(this.play_url, vod.play_url) && this.playcount_total == vod.playcount_total && this.playindex == vod.playindex && C1907tw.OooO00o(this.portrait, vod.portrait) && C1907tw.OooO00o(this.scorenum, vod.scorenum) && C1907tw.OooO00o(this.tags, vod.tags) && C1907tw.OooO00o(this.title, vod.title) && C1907tw.OooO00o(this.updatetime, vod.updatetime) && C1907tw.OooO00o(this.upnum, vod.upnum) && C1907tw.OooO00o(this.view_price, vod.view_price) && C1907tw.OooO00o(this.vodid, vod.vodid) && C1907tw.OooO00o(this.vodkey, vod.vodkey) && C1907tw.OooO00o(this.yearid, vod.yearid) && C1907tw.OooO00o(this.yearname, vod.yearname);
    }

    public final List<ActorTag> getActor_tags() {
        return this.actor_tags;
    }

    public final String getAreaid() {
        return this.areaid;
    }

    public final String getAreaname() {
        return this.areaname;
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getAuthorid() {
        return this.authorid;
    }

    public final String getCateid() {
        return this.cateid;
    }

    public final String getCatename() {
        return this.catename;
    }

    public final String getCommentcount() {
        return this.commentcount;
    }

    public final String getCoverpic() {
        return this.coverpic;
    }

    public final String getCreatetime() {
        return this.createtime;
    }

    public final String getDefinition() {
        return this.definition;
    }

    public final String getDown_url() {
        return this.down_url;
    }

    public final int getDowncount_total() {
        return this.downcount_total;
    }

    public final String getDownnum() {
        return this.downnum;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getEpisode_status() {
        return this.episode_status;
    }

    public final String getEpisode_total() {
        return this.episode_total;
    }

    public final int getExclusive() {
        return this.exclusive;
    }

    public final String getIntro() {
        return this.intro;
    }

    public final String getIslimit() {
        return this.islimit;
    }

    public final String getIslimitv3() {
        return this.islimitv3;
    }

    public final String getIsvip() {
        return this.isvip;
    }

    public final int getLimit_free() {
        return this.limit_free;
    }

    public final String getMosaic() {
        return this.mosaic;
    }

    public final String getPlay_url() {
        return this.play_url;
    }

    public final int getPlaycount_total() {
        return this.playcount_total;
    }

    public final int getPlayindex() {
        return this.playindex;
    }

    public final String getPortrait() {
        return this.portrait;
    }

    public final String getScorenum() {
        return this.scorenum;
    }

    public final List<Tag> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdatetime() {
        return this.updatetime;
    }

    public final String getUpnum() {
        return this.upnum;
    }

    public final String getView_price() {
        return this.view_price;
    }

    public final String getVodid() {
        return this.vodid;
    }

    public final String getVodkey() {
        return this.vodkey;
    }

    public final String getYearid() {
        return this.yearid;
    }

    public final String getYearname() {
        return this.yearname;
    }

    public int hashCode() {
        List<ActorTag> list = this.actor_tags;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.areaid;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.areaname;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.author;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.authorid;
        int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.cateid;
        int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.catename;
        int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.commentcount;
        int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.coverpic;
        int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.createtime;
        int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.definition;
        int hashCode11 = (hashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.down_url;
        int hashCode12 = (((hashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.downcount_total) * 31;
        String str12 = this.downnum;
        int hashCode13 = (hashCode12 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.duration;
        int hashCode14 = (hashCode13 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.episode_status;
        int hashCode15 = (hashCode14 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.episode_total;
        int hashCode16 = (((hashCode15 + (str15 != null ? str15.hashCode() : 0)) * 31) + this.exclusive) * 31;
        String str16 = this.intro;
        int hashCode17 = (hashCode16 + (str16 != null ? str16.hashCode() : 0)) * 31;
        String str17 = this.islimit;
        int hashCode18 = (hashCode17 + (str17 != null ? str17.hashCode() : 0)) * 31;
        String str18 = this.islimitv3;
        int hashCode19 = (hashCode18 + (str18 != null ? str18.hashCode() : 0)) * 31;
        String str19 = this.isvip;
        int hashCode20 = (((hashCode19 + (str19 != null ? str19.hashCode() : 0)) * 31) + this.limit_free) * 31;
        String str20 = this.mosaic;
        int hashCode21 = (hashCode20 + (str20 != null ? str20.hashCode() : 0)) * 31;
        String str21 = this.play_url;
        int hashCode22 = (((((hashCode21 + (str21 != null ? str21.hashCode() : 0)) * 31) + this.playcount_total) * 31) + this.playindex) * 31;
        String str22 = this.portrait;
        int hashCode23 = (hashCode22 + (str22 != null ? str22.hashCode() : 0)) * 31;
        String str23 = this.scorenum;
        int hashCode24 = (hashCode23 + (str23 != null ? str23.hashCode() : 0)) * 31;
        List<Tag> list2 = this.tags;
        int hashCode25 = (hashCode24 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str24 = this.title;
        int hashCode26 = (hashCode25 + (str24 != null ? str24.hashCode() : 0)) * 31;
        String str25 = this.updatetime;
        int hashCode27 = (hashCode26 + (str25 != null ? str25.hashCode() : 0)) * 31;
        String str26 = this.upnum;
        int hashCode28 = (hashCode27 + (str26 != null ? str26.hashCode() : 0)) * 31;
        String str27 = this.view_price;
        int hashCode29 = (hashCode28 + (str27 != null ? str27.hashCode() : 0)) * 31;
        String str28 = this.vodid;
        int hashCode30 = (hashCode29 + (str28 != null ? str28.hashCode() : 0)) * 31;
        String str29 = this.vodkey;
        int hashCode31 = (hashCode30 + (str29 != null ? str29.hashCode() : 0)) * 31;
        String str30 = this.yearid;
        int hashCode32 = (hashCode31 + (str30 != null ? str30.hashCode() : 0)) * 31;
        String str31 = this.yearname;
        if (str31 != null) {
            i = str31.hashCode();
        }
        return hashCode32 + i;
    }

    public String toString() {
        return "Vod(actor_tags=" + this.actor_tags + ", areaid=" + this.areaid + ", areaname=" + this.areaname + ", author=" + this.author + ", authorid=" + this.authorid + ", cateid=" + this.cateid + ", catename=" + this.catename + ", commentcount=" + this.commentcount + ", coverpic=" + this.coverpic + ", createtime=" + this.createtime + ", definition=" + this.definition + ", down_url=" + this.down_url + ", downcount_total=" + this.downcount_total + ", downnum=" + this.downnum + ", duration=" + this.duration + ", episode_status=" + this.episode_status + ", episode_total=" + this.episode_total + ", exclusive=" + this.exclusive + ", intro=" + this.intro + ", islimit=" + this.islimit + ", islimitv3=" + this.islimitv3 + ", isvip=" + this.isvip + ", limit_free=" + this.limit_free + ", mosaic=" + this.mosaic + ", play_url=" + this.play_url + ", playcount_total=" + this.playcount_total + ", playindex=" + this.playindex + ", portrait=" + this.portrait + ", scorenum=" + this.scorenum + ", tags=" + this.tags + ", title=" + this.title + ", updatetime=" + this.updatetime + ", upnum=" + this.upnum + ", view_price=" + this.view_price + ", vodid=" + this.vodid + ", vodkey=" + this.vodkey + ", yearid=" + this.yearid + ", yearname=" + this.yearname + ")";
    }
}
