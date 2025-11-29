package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class HotRankEntity {
    public final List<Album> album;
    public final List<VodList> click;
    public final String count_down;
    public final List<VodList> dayHot;
    public final List<VodList> member;
    public final List<Rank> rankList;
    public final List<Topic> topic;

    /* loaded from: classes6.dex */
    public static final class Album {
        public final int add_time;
        public final String desc;

        /* renamed from: id */
        public final int f1101id;
        public final int status;
        public final String thumb;
        public final String title;
        public final String webp_thumb;

        public Album(int i, String str, int i2, int i3, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "desc");
            C1907tw.OooO0o0(str2, "thumb");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "webp_thumb");
            this.add_time = i;
            this.desc = str;
            this.f1101id = i2;
            this.status = i3;
            this.thumb = str2;
            this.title = str3;
            this.webp_thumb = str4;
        }

        public static /* synthetic */ Album copy$default(Album album, int i, String str, int i2, int i3, String str2, String str3, String str4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = album.add_time;
            }
            if ((i4 & 2) != 0) {
                str = album.desc;
            }
            String str5 = str;
            if ((i4 & 4) != 0) {
                i2 = album.f1101id;
            }
            int i5 = i2;
            if ((i4 & 8) != 0) {
                i3 = album.status;
            }
            int i6 = i3;
            if ((i4 & 16) != 0) {
                str2 = album.thumb;
            }
            String str6 = str2;
            if ((i4 & 32) != 0) {
                str3 = album.title;
            }
            String str7 = str3;
            if ((i4 & 64) != 0) {
                str4 = album.webp_thumb;
            }
            return album.copy(i, str5, i5, i6, str6, str7, str4);
        }

        public final int component1() {
            return this.add_time;
        }

        public final String component2() {
            return this.desc;
        }

        public final int component3() {
            return this.f1101id;
        }

        public final int component4() {
            return this.status;
        }

        public final String component5() {
            return this.thumb;
        }

        public final String component6() {
            return this.title;
        }

        public final String component7() {
            return this.webp_thumb;
        }

        public final Album copy(int i, String str, int i2, int i3, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "desc");
            C1907tw.OooO0o0(str2, "thumb");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "webp_thumb");
            return new Album(i, str, i2, i3, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Album)) {
                return false;
            }
            Album album = (Album) obj;
            return this.add_time == album.add_time && C1907tw.OooO00o(this.desc, album.desc) && this.f1101id == album.f1101id && this.status == album.status && C1907tw.OooO00o(this.thumb, album.thumb) && C1907tw.OooO00o(this.title, album.title) && C1907tw.OooO00o(this.webp_thumb, album.webp_thumb);
        }

        public final int getAdd_time() {
            return this.add_time;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final int getId() {
            return this.f1101id;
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

        public final String getWebp_thumb() {
            return this.webp_thumb;
        }

        public int hashCode() {
            int i = this.add_time * 31;
            String str = this.desc;
            int i2 = 0;
            int hashCode = (((((i + (str != null ? str.hashCode() : 0)) * 31) + this.f1101id) * 31) + this.status) * 31;
            String str2 = this.thumb;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.title;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.webp_thumb;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return hashCode3 + i2;
        }

        public String toString() {
            return "Album(add_time=" + this.add_time + ", desc=" + this.desc + ", id=" + this.f1101id + ", status=" + this.status + ", thumb=" + this.thumb + ", title=" + this.title + ", webp_thumb=" + this.webp_thumb + ")";
        }
    }

    /* loaded from: classes6.dex */
    public static final class Rank {
        public final int activity_type;
        public final int has_title;

        /* renamed from: id */
        public final int f1102id;
        public final int jump_type;
        public final String jump_url;
        public final String name;
        public final String recommend_thumb;
        public final String thumb;
        public final int typeSign;

        public Rank(int i, int i2, int i3, int i4, String str, String str2, String str3, String str4, int i5) {
            C1907tw.OooO0o0(str, "jump_url");
            C1907tw.OooO0o0(str2, "name");
            C1907tw.OooO0o0(str3, "recommend_thumb");
            C1907tw.OooO0o0(str4, "thumb");
            this.activity_type = i;
            this.has_title = i2;
            this.f1102id = i3;
            this.jump_type = i4;
            this.jump_url = str;
            this.name = str2;
            this.recommend_thumb = str3;
            this.thumb = str4;
            this.typeSign = i5;
        }

        public final int component1() {
            return this.activity_type;
        }

        public final int component2() {
            return this.has_title;
        }

        public final int component3() {
            return this.f1102id;
        }

        public final int component4() {
            return this.jump_type;
        }

        public final String component5() {
            return this.jump_url;
        }

        public final String component6() {
            return this.name;
        }

        public final String component7() {
            return this.recommend_thumb;
        }

        public final String component8() {
            return this.thumb;
        }

        public final int component9() {
            return this.typeSign;
        }

        public final Rank copy(int i, int i2, int i3, int i4, String str, String str2, String str3, String str4, int i5) {
            C1907tw.OooO0o0(str, "jump_url");
            C1907tw.OooO0o0(str2, "name");
            C1907tw.OooO0o0(str3, "recommend_thumb");
            C1907tw.OooO0o0(str4, "thumb");
            return new Rank(i, i2, i3, i4, str, str2, str3, str4, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Rank)) {
                return false;
            }
            Rank rank = (Rank) obj;
            return this.activity_type == rank.activity_type && this.has_title == rank.has_title && this.f1102id == rank.f1102id && this.jump_type == rank.jump_type && C1907tw.OooO00o(this.jump_url, rank.jump_url) && C1907tw.OooO00o(this.name, rank.name) && C1907tw.OooO00o(this.recommend_thumb, rank.recommend_thumb) && C1907tw.OooO00o(this.thumb, rank.thumb) && this.typeSign == rank.typeSign;
        }

        public final int getActivity_type() {
            return this.activity_type;
        }

        public final int getHas_title() {
            return this.has_title;
        }

        public final int getId() {
            return this.f1102id;
        }

        public final int getJump_type() {
            return this.jump_type;
        }

        public final String getJump_url() {
            return this.jump_url;
        }

        public final String getName() {
            return this.name;
        }

        public final String getRecommend_thumb() {
            return this.recommend_thumb;
        }

        public final String getThumb() {
            return this.thumb;
        }

        public final int getTypeSign() {
            return this.typeSign;
        }

        public int hashCode() {
            int i = ((((((this.activity_type * 31) + this.has_title) * 31) + this.f1102id) * 31) + this.jump_type) * 31;
            String str = this.jump_url;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.recommend_thumb;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.thumb;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return ((hashCode3 + i2) * 31) + this.typeSign;
        }

        public String toString() {
            return "Rank(activity_type=" + this.activity_type + ", has_title=" + this.has_title + ", id=" + this.f1102id + ", jump_type=" + this.jump_type + ", jump_url=" + this.jump_url + ", name=" + this.name + ", recommend_thumb=" + this.recommend_thumb + ", thumb=" + this.thumb + ", typeSign=" + this.typeSign + ")";
        }
    }

    /* loaded from: classes6.dex */
    public static final class Topic {
        public final String content;

        /* renamed from: id */
        public final int f1103id;
        public final String thumb;
        public final String title;
        public final String webp_thumb;

        public Topic(String str, int i, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "thumb");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "webp_thumb");
            this.content = str;
            this.f1103id = i;
            this.thumb = str2;
            this.title = str3;
            this.webp_thumb = str4;
        }

        public static /* synthetic */ Topic copy$default(Topic topic, String str, int i, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = topic.content;
            }
            if ((i2 & 2) != 0) {
                i = topic.f1103id;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                str2 = topic.thumb;
            }
            String str5 = str2;
            if ((i2 & 8) != 0) {
                str3 = topic.title;
            }
            String str6 = str3;
            if ((i2 & 16) != 0) {
                str4 = topic.webp_thumb;
            }
            return topic.copy(str, i3, str5, str6, str4);
        }

        public final String component1() {
            return this.content;
        }

        public final int component2() {
            return this.f1103id;
        }

        public final String component3() {
            return this.thumb;
        }

        public final String component4() {
            return this.title;
        }

        public final String component5() {
            return this.webp_thumb;
        }

        public final Topic copy(String str, int i, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "thumb");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "webp_thumb");
            return new Topic(str, i, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Topic)) {
                return false;
            }
            Topic topic = (Topic) obj;
            return C1907tw.OooO00o(this.content, topic.content) && this.f1103id == topic.f1103id && C1907tw.OooO00o(this.thumb, topic.thumb) && C1907tw.OooO00o(this.title, topic.title) && C1907tw.OooO00o(this.webp_thumb, topic.webp_thumb);
        }

        public final String getContent() {
            return this.content;
        }

        public final int getId() {
            return this.f1103id;
        }

        public final String getThumb() {
            return this.thumb;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getWebp_thumb() {
            return this.webp_thumb;
        }

        public int hashCode() {
            String str = this.content;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f1103id) * 31;
            String str2 = this.thumb;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.title;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.webp_thumb;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "Topic(content=" + this.content + ", id=" + this.f1103id + ", thumb=" + this.thumb + ", title=" + this.title + ", webp_thumb=" + this.webp_thumb + ")";
        }
    }

    /* loaded from: classes6.dex */
    public static final class VodList {

        /* renamed from: id */
        public final int f1104id;
        public final List<Img> img;
        public final int isBuy;
        public final int member_price;
        public final int payment_type;
        public final int play_num;
        public final int price;
        public final int star_num;
        public final String title;
        public final String video_uuid;

        /* loaded from: classes6.dex */
        public static final class Img {
            public final String img;
            public final int img_height;
            public final int img_width;
            public final String video_uuid;

            public Img(String str, int i, int i2, String str2) {
                C1907tw.OooO0o0(str, "img");
                C1907tw.OooO0o0(str2, "video_uuid");
                this.img = str;
                this.img_height = i;
                this.img_width = i2;
                this.video_uuid = str2;
            }

            public static /* synthetic */ Img copy$default(Img img, String str, int i, int i2, String str2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = img.img;
                }
                if ((i3 & 2) != 0) {
                    i = img.img_height;
                }
                if ((i3 & 4) != 0) {
                    i2 = img.img_width;
                }
                if ((i3 & 8) != 0) {
                    str2 = img.video_uuid;
                }
                return img.copy(str, i, i2, str2);
            }

            public final String component1() {
                return this.img;
            }

            public final int component2() {
                return this.img_height;
            }

            public final int component3() {
                return this.img_width;
            }

            public final String component4() {
                return this.video_uuid;
            }

            public final Img copy(String str, int i, int i2, String str2) {
                C1907tw.OooO0o0(str, "img");
                C1907tw.OooO0o0(str2, "video_uuid");
                return new Img(str, i, i2, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Img)) {
                    return false;
                }
                Img img = (Img) obj;
                return C1907tw.OooO00o(this.img, img.img) && this.img_height == img.img_height && this.img_width == img.img_width && C1907tw.OooO00o(this.video_uuid, img.video_uuid);
            }

            public final String getImg() {
                return this.img;
            }

            public final int getImg_height() {
                return this.img_height;
            }

            public final int getImg_width() {
                return this.img_width;
            }

            public final String getVideo_uuid() {
                return this.video_uuid;
            }

            public int hashCode() {
                String str = this.img;
                int i = 0;
                int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.img_height) * 31) + this.img_width) * 31;
                String str2 = this.video_uuid;
                if (str2 != null) {
                    i = str2.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Img(img=" + this.img + ", img_height=" + this.img_height + ", img_width=" + this.img_width + ", video_uuid=" + this.video_uuid + ")";
            }
        }

        public VodList(int i, List<Img> list, int i2, int i3, int i4, int i5, int i6, int i7, String str, String str2) {
            C1907tw.OooO0o0(list, "img");
            C1907tw.OooO0o0(str, "title");
            C1907tw.OooO0o0(str2, "video_uuid");
            this.f1104id = i;
            this.img = list;
            this.isBuy = i2;
            this.member_price = i3;
            this.payment_type = i4;
            this.play_num = i5;
            this.price = i6;
            this.star_num = i7;
            this.title = str;
            this.video_uuid = str2;
        }

        public final int component1() {
            return this.f1104id;
        }

        public final String component10() {
            return this.video_uuid;
        }

        public final List<Img> component2() {
            return this.img;
        }

        public final int component3() {
            return this.isBuy;
        }

        public final int component4() {
            return this.member_price;
        }

        public final int component5() {
            return this.payment_type;
        }

        public final int component6() {
            return this.play_num;
        }

        public final int component7() {
            return this.price;
        }

        public final int component8() {
            return this.star_num;
        }

        public final String component9() {
            return this.title;
        }

        public final VodList copy(int i, List<Img> list, int i2, int i3, int i4, int i5, int i6, int i7, String str, String str2) {
            C1907tw.OooO0o0(list, "img");
            C1907tw.OooO0o0(str, "title");
            C1907tw.OooO0o0(str2, "video_uuid");
            return new VodList(i, list, i2, i3, i4, i5, i6, i7, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VodList)) {
                return false;
            }
            VodList vodList = (VodList) obj;
            return this.f1104id == vodList.f1104id && C1907tw.OooO00o(this.img, vodList.img) && this.isBuy == vodList.isBuy && this.member_price == vodList.member_price && this.payment_type == vodList.payment_type && this.play_num == vodList.play_num && this.price == vodList.price && this.star_num == vodList.star_num && C1907tw.OooO00o(this.title, vodList.title) && C1907tw.OooO00o(this.video_uuid, vodList.video_uuid);
        }

        public final int getId() {
            return this.f1104id;
        }

        public final List<Img> getImg() {
            return this.img;
        }

        public final int getMember_price() {
            return this.member_price;
        }

        public final int getPayment_type() {
            return this.payment_type;
        }

        public final int getPlay_num() {
            return this.play_num;
        }

        public final int getPrice() {
            return this.price;
        }

        public final int getStar_num() {
            return this.star_num;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getVideo_uuid() {
            return this.video_uuid;
        }

        public int hashCode() {
            int i = this.f1104id * 31;
            List<Img> list = this.img;
            int i2 = 0;
            int hashCode = (((((((((((((i + (list != null ? list.hashCode() : 0)) * 31) + this.isBuy) * 31) + this.member_price) * 31) + this.payment_type) * 31) + this.play_num) * 31) + this.price) * 31) + this.star_num) * 31;
            String str = this.title;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.video_uuid;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return hashCode2 + i2;
        }

        public final int isBuy() {
            return this.isBuy;
        }

        public String toString() {
            return "VodList(id=" + this.f1104id + ", img=" + this.img + ", isBuy=" + this.isBuy + ", member_price=" + this.member_price + ", payment_type=" + this.payment_type + ", play_num=" + this.play_num + ", price=" + this.price + ", star_num=" + this.star_num + ", title=" + this.title + ", video_uuid=" + this.video_uuid + ")";
        }
    }

    public HotRankEntity(List<Album> list, List<VodList> list2, String str, List<VodList> list3, List<VodList> list4, List<Rank> list5, List<Topic> list6) {
        C1907tw.OooO0o0(list, "album");
        C1907tw.OooO0o0(list2, "click");
        C1907tw.OooO0o0(str, "count_down");
        C1907tw.OooO0o0(list3, "dayHot");
        C1907tw.OooO0o0(list4, "member");
        C1907tw.OooO0o0(list5, "rankList");
        C1907tw.OooO0o0(list6, "topic");
        this.album = list;
        this.click = list2;
        this.count_down = str;
        this.dayHot = list3;
        this.member = list4;
        this.rankList = list5;
        this.topic = list6;
    }

    public static /* synthetic */ HotRankEntity copy$default(HotRankEntity hotRankEntity, List list, List list2, String str, List list3, List list4, List list5, List list6, int i, Object obj) {
        List<Album> list7 = list;
        if ((i & 1) != 0) {
            list7 = hotRankEntity.album;
        }
        List<VodList> list8 = list2;
        if ((i & 2) != 0) {
            list8 = hotRankEntity.click;
        }
        List list9 = list8;
        if ((i & 4) != 0) {
            str = hotRankEntity.count_down;
        }
        String str2 = str;
        List<VodList> list10 = list3;
        if ((i & 8) != 0) {
            list10 = hotRankEntity.dayHot;
        }
        List list11 = list10;
        List<VodList> list12 = list4;
        if ((i & 16) != 0) {
            list12 = hotRankEntity.member;
        }
        List list13 = list12;
        List<Rank> list14 = list5;
        if ((i & 32) != 0) {
            list14 = hotRankEntity.rankList;
        }
        List list15 = list14;
        List<Topic> list16 = list6;
        if ((i & 64) != 0) {
            list16 = hotRankEntity.topic;
        }
        return hotRankEntity.copy(list7, list9, str2, list11, list13, list15, list16);
    }

    public final List<Album> component1() {
        return this.album;
    }

    public final List<VodList> component2() {
        return this.click;
    }

    public final String component3() {
        return this.count_down;
    }

    public final List<VodList> component4() {
        return this.dayHot;
    }

    public final List<VodList> component5() {
        return this.member;
    }

    public final List<Rank> component6() {
        return this.rankList;
    }

    public final List<Topic> component7() {
        return this.topic;
    }

    public final HotRankEntity copy(List<Album> list, List<VodList> list2, String str, List<VodList> list3, List<VodList> list4, List<Rank> list5, List<Topic> list6) {
        C1907tw.OooO0o0(list, "album");
        C1907tw.OooO0o0(list2, "click");
        C1907tw.OooO0o0(str, "count_down");
        C1907tw.OooO0o0(list3, "dayHot");
        C1907tw.OooO0o0(list4, "member");
        C1907tw.OooO0o0(list5, "rankList");
        C1907tw.OooO0o0(list6, "topic");
        return new HotRankEntity(list, list2, str, list3, list4, list5, list6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotRankEntity)) {
            return false;
        }
        HotRankEntity hotRankEntity = (HotRankEntity) obj;
        return C1907tw.OooO00o(this.album, hotRankEntity.album) && C1907tw.OooO00o(this.click, hotRankEntity.click) && C1907tw.OooO00o(this.count_down, hotRankEntity.count_down) && C1907tw.OooO00o(this.dayHot, hotRankEntity.dayHot) && C1907tw.OooO00o(this.member, hotRankEntity.member) && C1907tw.OooO00o(this.rankList, hotRankEntity.rankList) && C1907tw.OooO00o(this.topic, hotRankEntity.topic);
    }

    public final List<Album> getAlbum() {
        return this.album;
    }

    public final List<VodList> getClick() {
        return this.click;
    }

    public final String getCount_down() {
        return this.count_down;
    }

    public final List<VodList> getDayHot() {
        return this.dayHot;
    }

    public final List<VodList> getMember() {
        return this.member;
    }

    public final List<Rank> getRankList() {
        return this.rankList;
    }

    public final List<Topic> getTopic() {
        return this.topic;
    }

    public int hashCode() {
        List<Album> list = this.album;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<VodList> list2 = this.click;
        int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str = this.count_down;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        List<VodList> list3 = this.dayHot;
        int hashCode4 = (hashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<VodList> list4 = this.member;
        int hashCode5 = (hashCode4 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<Rank> list5 = this.rankList;
        int hashCode6 = (hashCode5 + (list5 != null ? list5.hashCode() : 0)) * 31;
        List<Topic> list6 = this.topic;
        if (list6 != null) {
            i = list6.hashCode();
        }
        return hashCode6 + i;
    }

    public String toString() {
        return "HotRankEntity(album=" + this.album + ", click=" + this.click + ", count_down=" + this.count_down + ", dayHot=" + this.dayHot + ", member=" + this.member + ", rankList=" + this.rankList + ", topic=" + this.topic + ")";
    }
}
