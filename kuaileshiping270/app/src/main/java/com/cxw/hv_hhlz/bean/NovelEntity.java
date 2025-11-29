package com.cxw.hv_hhlz.bean;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationCompatJellybean;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class NovelEntity {
    public final List<String> hot_word;
    public final List<Label> label;
    public final String label_total;
    public final String max_edit_time;

    /* loaded from: classes4.dex */
    public static final class Label {
        public final String ad_android_key;
        public final int ad_end_time;
        public final int ad_height;
        public final String ad_image;
        public final String ad_key;
        public final String ad_skip_url;
        public final int ad_start_time;
        public final String ad_subtitle;
        public final String ad_title;
        public final int ad_type;
        public final int ad_url_type;
        public final int ad_user_parame_need;
        public final int ad_user_type;
        public final int ad_width;
        public final int advert_id;
        public final int advert_interval;
        public final boolean can_more;
        public final boolean can_refresh;
        public final String label;
        public final String label_total;
        public final List<Data> list;
        public final String max_edit_time;
        public final String recommend_id;
        public final String style;
        public final int total;

        /* loaded from: classes4.dex */
        public static final class Data {
            public final String author;
            public final String book_id;
            public final String cover;
            public final String description;
            public final String h_cover;
            public final int is_finished;
            public final String is_limited_free;
            public final String jiao_biao;
            public final String name;
            public final List<String> property;
            public final List<Tag> tag;

            /* loaded from: classes4.dex */
            public static final class Tag {
                public final String color;
                public final String tab;

                public Tag(String str, String str2) {
                    C1907tw.OooO0o0(str, TtmlNode.ATTR_TTS_COLOR);
                    C1907tw.OooO0o0(str2, "tab");
                    this.color = str;
                    this.tab = str2;
                }

                public static /* synthetic */ Tag copy$default(Tag tag, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = tag.color;
                    }
                    if ((i & 2) != 0) {
                        str2 = tag.tab;
                    }
                    return tag.copy(str, str2);
                }

                public final String component1() {
                    return this.color;
                }

                public final String component2() {
                    return this.tab;
                }

                public final Tag copy(String str, String str2) {
                    C1907tw.OooO0o0(str, TtmlNode.ATTR_TTS_COLOR);
                    C1907tw.OooO0o0(str2, "tab");
                    return new Tag(str, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Tag)) {
                        return false;
                    }
                    Tag tag = (Tag) obj;
                    return C1907tw.OooO00o(this.color, tag.color) && C1907tw.OooO00o(this.tab, tag.tab);
                }

                public final String getColor() {
                    return this.color;
                }

                public final String getTab() {
                    return this.tab;
                }

                public int hashCode() {
                    String str = this.color;
                    int i = 0;
                    int hashCode = (str != null ? str.hashCode() : 0) * 31;
                    String str2 = this.tab;
                    if (str2 != null) {
                        i = str2.hashCode();
                    }
                    return hashCode + i;
                }

                public String toString() {
                    return "Tag(color=" + this.color + ", tab=" + this.tab + ")";
                }
            }

            public Data(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, List<String> list, List<Tag> list2) {
                C1907tw.OooO0o0(str, NotificationCompat.CarExtender.KEY_AUTHOR);
                C1907tw.OooO0o0(str2, "book_id");
                C1907tw.OooO0o0(str3, "cover");
                C1907tw.OooO0o0(str4, "description");
                C1907tw.OooO0o0(str5, "h_cover");
                C1907tw.OooO0o0(str6, "is_limited_free");
                C1907tw.OooO0o0(str7, "jiao_biao");
                C1907tw.OooO0o0(str8, "name");
                C1907tw.OooO0o0(list, "property");
                C1907tw.OooO0o0(list2, "tag");
                this.author = str;
                this.book_id = str2;
                this.cover = str3;
                this.description = str4;
                this.h_cover = str5;
                this.is_finished = i;
                this.is_limited_free = str6;
                this.jiao_biao = str7;
                this.name = str8;
                this.property = list;
                this.tag = list2;
            }

            public final String component1() {
                return this.author;
            }

            public final List<String> component10() {
                return this.property;
            }

            public final List<Tag> component11() {
                return this.tag;
            }

            public final String component2() {
                return this.book_id;
            }

            public final String component3() {
                return this.cover;
            }

            public final String component4() {
                return this.description;
            }

            public final String component5() {
                return this.h_cover;
            }

            public final int component6() {
                return this.is_finished;
            }

            public final String component7() {
                return this.is_limited_free;
            }

            public final String component8() {
                return this.jiao_biao;
            }

            public final String component9() {
                return this.name;
            }

            public final Data copy(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, String str8, List<String> list, List<Tag> list2) {
                C1907tw.OooO0o0(str, NotificationCompat.CarExtender.KEY_AUTHOR);
                C1907tw.OooO0o0(str2, "book_id");
                C1907tw.OooO0o0(str3, "cover");
                C1907tw.OooO0o0(str4, "description");
                C1907tw.OooO0o0(str5, "h_cover");
                C1907tw.OooO0o0(str6, "is_limited_free");
                C1907tw.OooO0o0(str7, "jiao_biao");
                C1907tw.OooO0o0(str8, "name");
                C1907tw.OooO0o0(list, "property");
                C1907tw.OooO0o0(list2, "tag");
                return new Data(str, str2, str3, str4, str5, i, str6, str7, str8, list, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Data)) {
                    return false;
                }
                Data data = (Data) obj;
                return C1907tw.OooO00o(this.author, data.author) && C1907tw.OooO00o(this.book_id, data.book_id) && C1907tw.OooO00o(this.cover, data.cover) && C1907tw.OooO00o(this.description, data.description) && C1907tw.OooO00o(this.h_cover, data.h_cover) && this.is_finished == data.is_finished && C1907tw.OooO00o(this.is_limited_free, data.is_limited_free) && C1907tw.OooO00o(this.jiao_biao, data.jiao_biao) && C1907tw.OooO00o(this.name, data.name) && C1907tw.OooO00o(this.property, data.property) && C1907tw.OooO00o(this.tag, data.tag);
            }

            public final String getAuthor() {
                return this.author;
            }

            public final String getBook_id() {
                return this.book_id;
            }

            public final String getCover() {
                return this.cover;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getH_cover() {
                return this.h_cover;
            }

            public final String getJiao_biao() {
                return this.jiao_biao;
            }

            public final String getName() {
                return this.name;
            }

            public final List<String> getProperty() {
                return this.property;
            }

            public final List<Tag> getTag() {
                return this.tag;
            }

            public int hashCode() {
                String str = this.author;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.book_id;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.cover;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.description;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                String str5 = this.h_cover;
                int hashCode5 = (((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.is_finished) * 31;
                String str6 = this.is_limited_free;
                int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
                String str7 = this.jiao_biao;
                int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
                String str8 = this.name;
                int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
                List<String> list = this.property;
                int hashCode9 = (hashCode8 + (list != null ? list.hashCode() : 0)) * 31;
                List<Tag> list2 = this.tag;
                if (list2 != null) {
                    i = list2.hashCode();
                }
                return hashCode9 + i;
            }

            public final int is_finished() {
                return this.is_finished;
            }

            public final String is_limited_free() {
                return this.is_limited_free;
            }

            public String toString() {
                return "Data(author=" + this.author + ", book_id=" + this.book_id + ", cover=" + this.cover + ", description=" + this.description + ", h_cover=" + this.h_cover + ", is_finished=" + this.is_finished + ", is_limited_free=" + this.is_limited_free + ", jiao_biao=" + this.jiao_biao + ", name=" + this.name + ", property=" + this.property + ", tag=" + this.tag + ")";
            }
        }

        public Label(String str, int i, int i2, String str2, String str3, String str4, int i3, String str5, String str6, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z, boolean z2, String str7, String str8, List<Data> list, String str9, String str10, String str11, int i11) {
            C1907tw.OooO0o0(str, "ad_android_key");
            C1907tw.OooO0o0(str2, "ad_image");
            C1907tw.OooO0o0(str3, "ad_key");
            C1907tw.OooO0o0(str4, "ad_skip_url");
            C1907tw.OooO0o0(str5, "ad_subtitle");
            C1907tw.OooO0o0(str6, "ad_title");
            C1907tw.OooO0o0(str7, NotificationCompatJellybean.KEY_LABEL);
            C1907tw.OooO0o0(str8, "label_total");
            C1907tw.OooO0o0(list, "list");
            C1907tw.OooO0o0(str9, "max_edit_time");
            C1907tw.OooO0o0(str10, "recommend_id");
            C1907tw.OooO0o0(str11, "style");
            this.ad_android_key = str;
            this.ad_end_time = i;
            this.ad_height = i2;
            this.ad_image = str2;
            this.ad_key = str3;
            this.ad_skip_url = str4;
            this.ad_start_time = i3;
            this.ad_subtitle = str5;
            this.ad_title = str6;
            this.ad_type = i4;
            this.ad_url_type = i5;
            this.ad_user_parame_need = i6;
            this.ad_user_type = i7;
            this.ad_width = i8;
            this.advert_id = i9;
            this.advert_interval = i10;
            this.can_more = z;
            this.can_refresh = z2;
            this.label = str7;
            this.label_total = str8;
            this.list = list;
            this.max_edit_time = str9;
            this.recommend_id = str10;
            this.style = str11;
            this.total = i11;
        }

        public final String component1() {
            return this.ad_android_key;
        }

        public final int component10() {
            return this.ad_type;
        }

        public final int component11() {
            return this.ad_url_type;
        }

        public final int component12() {
            return this.ad_user_parame_need;
        }

        public final int component13() {
            return this.ad_user_type;
        }

        public final int component14() {
            return this.ad_width;
        }

        public final int component15() {
            return this.advert_id;
        }

        public final int component16() {
            return this.advert_interval;
        }

        public final boolean component17() {
            return this.can_more;
        }

        public final boolean component18() {
            return this.can_refresh;
        }

        public final String component19() {
            return this.label;
        }

        public final int component2() {
            return this.ad_end_time;
        }

        public final String component20() {
            return this.label_total;
        }

        public final List<Data> component21() {
            return this.list;
        }

        public final String component22() {
            return this.max_edit_time;
        }

        public final String component23() {
            return this.recommend_id;
        }

        public final String component24() {
            return this.style;
        }

        public final int component25() {
            return this.total;
        }

        public final int component3() {
            return this.ad_height;
        }

        public final String component4() {
            return this.ad_image;
        }

        public final String component5() {
            return this.ad_key;
        }

        public final String component6() {
            return this.ad_skip_url;
        }

        public final int component7() {
            return this.ad_start_time;
        }

        public final String component8() {
            return this.ad_subtitle;
        }

        public final String component9() {
            return this.ad_title;
        }

        public final Label copy(String str, int i, int i2, String str2, String str3, String str4, int i3, String str5, String str6, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z, boolean z2, String str7, String str8, List<Data> list, String str9, String str10, String str11, int i11) {
            C1907tw.OooO0o0(str, "ad_android_key");
            C1907tw.OooO0o0(str2, "ad_image");
            C1907tw.OooO0o0(str3, "ad_key");
            C1907tw.OooO0o0(str4, "ad_skip_url");
            C1907tw.OooO0o0(str5, "ad_subtitle");
            C1907tw.OooO0o0(str6, "ad_title");
            C1907tw.OooO0o0(str7, NotificationCompatJellybean.KEY_LABEL);
            C1907tw.OooO0o0(str8, "label_total");
            C1907tw.OooO0o0(list, "list");
            C1907tw.OooO0o0(str9, "max_edit_time");
            C1907tw.OooO0o0(str10, "recommend_id");
            C1907tw.OooO0o0(str11, "style");
            return new Label(str, i, i2, str2, str3, str4, i3, str5, str6, i4, i5, i6, i7, i8, i9, i10, z, z2, str7, str8, list, str9, str10, str11, i11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Label)) {
                return false;
            }
            Label label = (Label) obj;
            return C1907tw.OooO00o(this.ad_android_key, label.ad_android_key) && this.ad_end_time == label.ad_end_time && this.ad_height == label.ad_height && C1907tw.OooO00o(this.ad_image, label.ad_image) && C1907tw.OooO00o(this.ad_key, label.ad_key) && C1907tw.OooO00o(this.ad_skip_url, label.ad_skip_url) && this.ad_start_time == label.ad_start_time && C1907tw.OooO00o(this.ad_subtitle, label.ad_subtitle) && C1907tw.OooO00o(this.ad_title, label.ad_title) && this.ad_type == label.ad_type && this.ad_url_type == label.ad_url_type && this.ad_user_parame_need == label.ad_user_parame_need && this.ad_user_type == label.ad_user_type && this.ad_width == label.ad_width && this.advert_id == label.advert_id && this.advert_interval == label.advert_interval && this.can_more == label.can_more && this.can_refresh == label.can_refresh && C1907tw.OooO00o(this.label, label.label) && C1907tw.OooO00o(this.label_total, label.label_total) && C1907tw.OooO00o(this.list, label.list) && C1907tw.OooO00o(this.max_edit_time, label.max_edit_time) && C1907tw.OooO00o(this.recommend_id, label.recommend_id) && C1907tw.OooO00o(this.style, label.style) && this.total == label.total;
        }

        public final String getAd_android_key() {
            return this.ad_android_key;
        }

        public final int getAd_end_time() {
            return this.ad_end_time;
        }

        public final int getAd_height() {
            return this.ad_height;
        }

        public final String getAd_image() {
            return this.ad_image;
        }

        public final String getAd_key() {
            return this.ad_key;
        }

        public final String getAd_skip_url() {
            return this.ad_skip_url;
        }

        public final int getAd_start_time() {
            return this.ad_start_time;
        }

        public final String getAd_subtitle() {
            return this.ad_subtitle;
        }

        public final String getAd_title() {
            return this.ad_title;
        }

        public final int getAd_type() {
            return this.ad_type;
        }

        public final int getAd_url_type() {
            return this.ad_url_type;
        }

        public final int getAd_user_parame_need() {
            return this.ad_user_parame_need;
        }

        public final int getAd_user_type() {
            return this.ad_user_type;
        }

        public final int getAd_width() {
            return this.ad_width;
        }

        public final int getAdvert_id() {
            return this.advert_id;
        }

        public final int getAdvert_interval() {
            return this.advert_interval;
        }

        public final boolean getCan_more() {
            return this.can_more;
        }

        public final boolean getCan_refresh() {
            return this.can_refresh;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getLabel_total() {
            return this.label_total;
        }

        public final List<Data> getList() {
            return this.list;
        }

        public final String getMax_edit_time() {
            return this.max_edit_time;
        }

        public final String getRecommend_id() {
            return this.recommend_id;
        }

        public final String getStyle() {
            return this.style;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            String str = this.ad_android_key;
            int i = 0;
            int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.ad_end_time) * 31) + this.ad_height) * 31;
            String str2 = this.ad_image;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.ad_key;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.ad_skip_url;
            int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.ad_start_time) * 31;
            String str5 = this.ad_subtitle;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.ad_title;
            int hashCode6 = (((((((((((((((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.ad_type) * 31) + this.ad_url_type) * 31) + this.ad_user_parame_need) * 31) + this.ad_user_type) * 31) + this.ad_width) * 31) + this.advert_id) * 31) + this.advert_interval) * 31;
            boolean z = this.can_more;
            int i2 = 1;
            if (z) {
                z = true;
            }
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = (hashCode6 + i3) * 31;
            boolean z2 = this.can_refresh;
            if (!z2) {
                i2 = z2 ? 1 : 0;
            }
            int i6 = (i5 + i2) * 31;
            String str7 = this.label;
            int hashCode7 = (i6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.label_total;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            List<Data> list = this.list;
            int hashCode9 = (hashCode8 + (list != null ? list.hashCode() : 0)) * 31;
            String str9 = this.max_edit_time;
            int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.recommend_id;
            int hashCode11 = (hashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.style;
            if (str11 != null) {
                i = str11.hashCode();
            }
            return ((hashCode11 + i) * 31) + this.total;
        }

        public String toString() {
            return "Label(ad_android_key=" + this.ad_android_key + ", ad_end_time=" + this.ad_end_time + ", ad_height=" + this.ad_height + ", ad_image=" + this.ad_image + ", ad_key=" + this.ad_key + ", ad_skip_url=" + this.ad_skip_url + ", ad_start_time=" + this.ad_start_time + ", ad_subtitle=" + this.ad_subtitle + ", ad_title=" + this.ad_title + ", ad_type=" + this.ad_type + ", ad_url_type=" + this.ad_url_type + ", ad_user_parame_need=" + this.ad_user_parame_need + ", ad_user_type=" + this.ad_user_type + ", ad_width=" + this.ad_width + ", advert_id=" + this.advert_id + ", advert_interval=" + this.advert_interval + ", can_more=" + this.can_more + ", can_refresh=" + this.can_refresh + ", label=" + this.label + ", label_total=" + this.label_total + ", list=" + this.list + ", max_edit_time=" + this.max_edit_time + ", recommend_id=" + this.recommend_id + ", style=" + this.style + ", total=" + this.total + ")";
        }
    }

    public NovelEntity(List<String> list, List<Label> list2, String str, String str2) {
        C1907tw.OooO0o0(list, "hot_word");
        C1907tw.OooO0o0(list2, NotificationCompatJellybean.KEY_LABEL);
        C1907tw.OooO0o0(str, "label_total");
        C1907tw.OooO0o0(str2, "max_edit_time");
        this.hot_word = list;
        this.label = list2;
        this.label_total = str;
        this.max_edit_time = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NovelEntity copy$default(NovelEntity novelEntity, List list, List list2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = novelEntity.hot_word;
        }
        if ((i & 2) != 0) {
            list2 = novelEntity.label;
        }
        if ((i & 4) != 0) {
            str = novelEntity.label_total;
        }
        if ((i & 8) != 0) {
            str2 = novelEntity.max_edit_time;
        }
        return novelEntity.copy(list, list2, str, str2);
    }

    public final List<String> component1() {
        return this.hot_word;
    }

    public final List<Label> component2() {
        return this.label;
    }

    public final String component3() {
        return this.label_total;
    }

    public final String component4() {
        return this.max_edit_time;
    }

    public final NovelEntity copy(List<String> list, List<Label> list2, String str, String str2) {
        C1907tw.OooO0o0(list, "hot_word");
        C1907tw.OooO0o0(list2, NotificationCompatJellybean.KEY_LABEL);
        C1907tw.OooO0o0(str, "label_total");
        C1907tw.OooO0o0(str2, "max_edit_time");
        return new NovelEntity(list, list2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NovelEntity)) {
            return false;
        }
        NovelEntity novelEntity = (NovelEntity) obj;
        return C1907tw.OooO00o(this.hot_word, novelEntity.hot_word) && C1907tw.OooO00o(this.label, novelEntity.label) && C1907tw.OooO00o(this.label_total, novelEntity.label_total) && C1907tw.OooO00o(this.max_edit_time, novelEntity.max_edit_time);
    }

    public final List<String> getHot_word() {
        return this.hot_word;
    }

    public final List<Label> getLabel() {
        return this.label;
    }

    public final String getLabel_total() {
        return this.label_total;
    }

    public final String getMax_edit_time() {
        return this.max_edit_time;
    }

    public int hashCode() {
        List<String> list = this.hot_word;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<Label> list2 = this.label;
        int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str = this.label_total;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.max_edit_time;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        return "NovelEntity(hot_word=" + this.hot_word + ", label=" + this.label + ", label_total=" + this.label_total + ", max_edit_time=" + this.max_edit_time + ")";
    }
}
