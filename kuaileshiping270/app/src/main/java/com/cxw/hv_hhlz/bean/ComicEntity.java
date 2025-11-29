package com.cxw.hv_hhlz.bean;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationCompatJellybean;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ComicEntity {
    public final List<String> hot_word;
    public final List<Label> label;
    public final String label_total;
    public final String max_edit_time;

    /* loaded from: classes4.dex */
    public static final class Label {
        public final String ad_android_key;
        public final Object ad_end_time;
        public final int ad_height;
        public final String ad_image;
        public final String ad_key;
        public final String ad_skip_url;
        public final Object ad_start_time;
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
        public final int recommend_id;
        public final int style;
        public final String total;

        /* loaded from: classes4.dex */
        public static final class Data {
            public final String author;
            public final int comic_id;
            public final String description;
            public final String flag;
            public final String h_cover;
            public final String horizontal_cover;
            public final int is_limited_free;
            public final String jiao_biao;
            public final String name;
            public final List<Tag> tag;
            public final String vertical_cover;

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

            public Data(String str, int i, String str2, String str3, String str4, String str5, int i2, String str6, String str7, List<Tag> list, String str8) {
                C1907tw.OooO0o0(str, NotificationCompat.CarExtender.KEY_AUTHOR);
                C1907tw.OooO0o0(str2, "description");
                C1907tw.OooO0o0(str3, "flag");
                C1907tw.OooO0o0(str4, "h_cover");
                C1907tw.OooO0o0(str5, "horizontal_cover");
                C1907tw.OooO0o0(str6, "jiao_biao");
                C1907tw.OooO0o0(str7, "name");
                C1907tw.OooO0o0(list, "tag");
                C1907tw.OooO0o0(str8, "vertical_cover");
                this.author = str;
                this.comic_id = i;
                this.description = str2;
                this.flag = str3;
                this.h_cover = str4;
                this.horizontal_cover = str5;
                this.is_limited_free = i2;
                this.jiao_biao = str6;
                this.name = str7;
                this.tag = list;
                this.vertical_cover = str8;
            }

            public final String component1() {
                return this.author;
            }

            public final List<Tag> component10() {
                return this.tag;
            }

            public final String component11() {
                return this.vertical_cover;
            }

            public final int component2() {
                return this.comic_id;
            }

            public final String component3() {
                return this.description;
            }

            public final String component4() {
                return this.flag;
            }

            public final String component5() {
                return this.h_cover;
            }

            public final String component6() {
                return this.horizontal_cover;
            }

            public final int component7() {
                return this.is_limited_free;
            }

            public final String component8() {
                return this.jiao_biao;
            }

            public final String component9() {
                return this.name;
            }

            public final Data copy(String str, int i, String str2, String str3, String str4, String str5, int i2, String str6, String str7, List<Tag> list, String str8) {
                C1907tw.OooO0o0(str, NotificationCompat.CarExtender.KEY_AUTHOR);
                C1907tw.OooO0o0(str2, "description");
                C1907tw.OooO0o0(str3, "flag");
                C1907tw.OooO0o0(str4, "h_cover");
                C1907tw.OooO0o0(str5, "horizontal_cover");
                C1907tw.OooO0o0(str6, "jiao_biao");
                C1907tw.OooO0o0(str7, "name");
                C1907tw.OooO0o0(list, "tag");
                C1907tw.OooO0o0(str8, "vertical_cover");
                return new Data(str, i, str2, str3, str4, str5, i2, str6, str7, list, str8);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Data)) {
                    return false;
                }
                Data data = (Data) obj;
                return C1907tw.OooO00o(this.author, data.author) && this.comic_id == data.comic_id && C1907tw.OooO00o(this.description, data.description) && C1907tw.OooO00o(this.flag, data.flag) && C1907tw.OooO00o(this.h_cover, data.h_cover) && C1907tw.OooO00o(this.horizontal_cover, data.horizontal_cover) && this.is_limited_free == data.is_limited_free && C1907tw.OooO00o(this.jiao_biao, data.jiao_biao) && C1907tw.OooO00o(this.name, data.name) && C1907tw.OooO00o(this.tag, data.tag) && C1907tw.OooO00o(this.vertical_cover, data.vertical_cover);
            }

            public final String getAuthor() {
                return this.author;
            }

            public final int getComic_id() {
                return this.comic_id;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getFlag() {
                return this.flag;
            }

            public final String getH_cover() {
                return this.h_cover;
            }

            public final String getHorizontal_cover() {
                return this.horizontal_cover;
            }

            public final String getJiao_biao() {
                return this.jiao_biao;
            }

            public final String getName() {
                return this.name;
            }

            public final List<Tag> getTag() {
                return this.tag;
            }

            public final String getVertical_cover() {
                return this.vertical_cover;
            }

            public int hashCode() {
                String str = this.author;
                int i = 0;
                int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.comic_id) * 31;
                String str2 = this.description;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.flag;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.h_cover;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                String str5 = this.horizontal_cover;
                int hashCode5 = (((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.is_limited_free) * 31;
                String str6 = this.jiao_biao;
                int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
                String str7 = this.name;
                int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
                List<Tag> list = this.tag;
                int hashCode8 = (hashCode7 + (list != null ? list.hashCode() : 0)) * 31;
                String str8 = this.vertical_cover;
                if (str8 != null) {
                    i = str8.hashCode();
                }
                return hashCode8 + i;
            }

            public final int is_limited_free() {
                return this.is_limited_free;
            }

            public String toString() {
                return "Data(author=" + this.author + ", comic_id=" + this.comic_id + ", description=" + this.description + ", flag=" + this.flag + ", h_cover=" + this.h_cover + ", horizontal_cover=" + this.horizontal_cover + ", is_limited_free=" + this.is_limited_free + ", jiao_biao=" + this.jiao_biao + ", name=" + this.name + ", tag=" + this.tag + ", vertical_cover=" + this.vertical_cover + ")";
            }
        }

        public Label(String str, Object obj, int i, String str2, String str3, String str4, Object obj2, String str5, String str6, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, String str7, String str8, List<Data> list, String str9, int i9, int i10, String str10) {
            C1907tw.OooO0o0(str, "ad_android_key");
            C1907tw.OooO0o0(obj, "ad_end_time");
            C1907tw.OooO0o0(str2, "ad_image");
            C1907tw.OooO0o0(str3, "ad_key");
            C1907tw.OooO0o0(str4, "ad_skip_url");
            C1907tw.OooO0o0(obj2, "ad_start_time");
            C1907tw.OooO0o0(str5, "ad_subtitle");
            C1907tw.OooO0o0(str6, "ad_title");
            C1907tw.OooO0o0(str7, NotificationCompatJellybean.KEY_LABEL);
            C1907tw.OooO0o0(str8, "label_total");
            C1907tw.OooO0o0(list, "list");
            C1907tw.OooO0o0(str9, "max_edit_time");
            C1907tw.OooO0o0(str10, "total");
            this.ad_android_key = str;
            this.ad_end_time = obj;
            this.ad_height = i;
            this.ad_image = str2;
            this.ad_key = str3;
            this.ad_skip_url = str4;
            this.ad_start_time = obj2;
            this.ad_subtitle = str5;
            this.ad_title = str6;
            this.ad_type = i2;
            this.ad_url_type = i3;
            this.ad_user_parame_need = i4;
            this.ad_user_type = i5;
            this.ad_width = i6;
            this.advert_id = i7;
            this.advert_interval = i8;
            this.can_more = z;
            this.can_refresh = z2;
            this.label = str7;
            this.label_total = str8;
            this.list = list;
            this.max_edit_time = str9;
            this.recommend_id = i9;
            this.style = i10;
            this.total = str10;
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

        public final Object component2() {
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

        public final int component23() {
            return this.recommend_id;
        }

        public final int component24() {
            return this.style;
        }

        public final String component25() {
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

        public final Object component7() {
            return this.ad_start_time;
        }

        public final String component8() {
            return this.ad_subtitle;
        }

        public final String component9() {
            return this.ad_title;
        }

        public final Label copy(String str, Object obj, int i, String str2, String str3, String str4, Object obj2, String str5, String str6, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2, String str7, String str8, List<Data> list, String str9, int i9, int i10, String str10) {
            C1907tw.OooO0o0(str, "ad_android_key");
            C1907tw.OooO0o0(obj, "ad_end_time");
            C1907tw.OooO0o0(str2, "ad_image");
            C1907tw.OooO0o0(str3, "ad_key");
            C1907tw.OooO0o0(str4, "ad_skip_url");
            C1907tw.OooO0o0(obj2, "ad_start_time");
            C1907tw.OooO0o0(str5, "ad_subtitle");
            C1907tw.OooO0o0(str6, "ad_title");
            C1907tw.OooO0o0(str7, NotificationCompatJellybean.KEY_LABEL);
            C1907tw.OooO0o0(str8, "label_total");
            C1907tw.OooO0o0(list, "list");
            C1907tw.OooO0o0(str9, "max_edit_time");
            C1907tw.OooO0o0(str10, "total");
            return new Label(str, obj, i, str2, str3, str4, obj2, str5, str6, i2, i3, i4, i5, i6, i7, i8, z, z2, str7, str8, list, str9, i9, i10, str10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Label)) {
                return false;
            }
            Label label = (Label) obj;
            return C1907tw.OooO00o(this.ad_android_key, label.ad_android_key) && C1907tw.OooO00o(this.ad_end_time, label.ad_end_time) && this.ad_height == label.ad_height && C1907tw.OooO00o(this.ad_image, label.ad_image) && C1907tw.OooO00o(this.ad_key, label.ad_key) && C1907tw.OooO00o(this.ad_skip_url, label.ad_skip_url) && C1907tw.OooO00o(this.ad_start_time, label.ad_start_time) && C1907tw.OooO00o(this.ad_subtitle, label.ad_subtitle) && C1907tw.OooO00o(this.ad_title, label.ad_title) && this.ad_type == label.ad_type && this.ad_url_type == label.ad_url_type && this.ad_user_parame_need == label.ad_user_parame_need && this.ad_user_type == label.ad_user_type && this.ad_width == label.ad_width && this.advert_id == label.advert_id && this.advert_interval == label.advert_interval && this.can_more == label.can_more && this.can_refresh == label.can_refresh && C1907tw.OooO00o(this.label, label.label) && C1907tw.OooO00o(this.label_total, label.label_total) && C1907tw.OooO00o(this.list, label.list) && C1907tw.OooO00o(this.max_edit_time, label.max_edit_time) && this.recommend_id == label.recommend_id && this.style == label.style && C1907tw.OooO00o(this.total, label.total);
        }

        public final String getAd_android_key() {
            return this.ad_android_key;
        }

        public final Object getAd_end_time() {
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

        public final Object getAd_start_time() {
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

        public final int getRecommend_id() {
            return this.recommend_id;
        }

        public final int getStyle() {
            return this.style;
        }

        public final String getTotal() {
            return this.total;
        }

        public int hashCode() {
            String str = this.ad_android_key;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            Object obj = this.ad_end_time;
            int hashCode2 = (((hashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.ad_height) * 31;
            String str2 = this.ad_image;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.ad_key;
            int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.ad_skip_url;
            int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            Object obj2 = this.ad_start_time;
            int hashCode6 = (hashCode5 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
            String str5 = this.ad_subtitle;
            int hashCode7 = (hashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.ad_title;
            int hashCode8 = (((((((((((((((hashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.ad_type) * 31) + this.ad_url_type) * 31) + this.ad_user_parame_need) * 31) + this.ad_user_type) * 31) + this.ad_width) * 31) + this.advert_id) * 31) + this.advert_interval) * 31;
            boolean z = this.can_more;
            int i2 = 1;
            if (z) {
                z = true;
            }
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = (hashCode8 + i3) * 31;
            boolean z2 = this.can_refresh;
            if (!z2) {
                i2 = z2 ? 1 : 0;
            }
            int i6 = (i5 + i2) * 31;
            String str7 = this.label;
            int hashCode9 = (i6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.label_total;
            int hashCode10 = (hashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
            List<Data> list = this.list;
            int hashCode11 = (hashCode10 + (list != null ? list.hashCode() : 0)) * 31;
            String str9 = this.max_edit_time;
            int hashCode12 = (((((hashCode11 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.recommend_id) * 31) + this.style) * 31;
            String str10 = this.total;
            if (str10 != null) {
                i = str10.hashCode();
            }
            return hashCode12 + i;
        }

        public String toString() {
            return "Label(ad_android_key=" + this.ad_android_key + ", ad_end_time=" + this.ad_end_time + ", ad_height=" + this.ad_height + ", ad_image=" + this.ad_image + ", ad_key=" + this.ad_key + ", ad_skip_url=" + this.ad_skip_url + ", ad_start_time=" + this.ad_start_time + ", ad_subtitle=" + this.ad_subtitle + ", ad_title=" + this.ad_title + ", ad_type=" + this.ad_type + ", ad_url_type=" + this.ad_url_type + ", ad_user_parame_need=" + this.ad_user_parame_need + ", ad_user_type=" + this.ad_user_type + ", ad_width=" + this.ad_width + ", advert_id=" + this.advert_id + ", advert_interval=" + this.advert_interval + ", can_more=" + this.can_more + ", can_refresh=" + this.can_refresh + ", label=" + this.label + ", label_total=" + this.label_total + ", list=" + this.list + ", max_edit_time=" + this.max_edit_time + ", recommend_id=" + this.recommend_id + ", style=" + this.style + ", total=" + this.total + ")";
        }
    }

    public ComicEntity(List<String> list, List<Label> list2, String str, String str2) {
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
    public static /* synthetic */ ComicEntity copy$default(ComicEntity comicEntity, List list, List list2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = comicEntity.hot_word;
        }
        if ((i & 2) != 0) {
            list2 = comicEntity.label;
        }
        if ((i & 4) != 0) {
            str = comicEntity.label_total;
        }
        if ((i & 8) != 0) {
            str2 = comicEntity.max_edit_time;
        }
        return comicEntity.copy(list, list2, str, str2);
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

    public final ComicEntity copy(List<String> list, List<Label> list2, String str, String str2) {
        C1907tw.OooO0o0(list, "hot_word");
        C1907tw.OooO0o0(list2, NotificationCompatJellybean.KEY_LABEL);
        C1907tw.OooO0o0(str, "label_total");
        C1907tw.OooO0o0(str2, "max_edit_time");
        return new ComicEntity(list, list2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComicEntity)) {
            return false;
        }
        ComicEntity comicEntity = (ComicEntity) obj;
        return C1907tw.OooO00o(this.hot_word, comicEntity.hot_word) && C1907tw.OooO00o(this.label, comicEntity.label) && C1907tw.OooO00o(this.label_total, comicEntity.label_total) && C1907tw.OooO00o(this.max_edit_time, comicEntity.max_edit_time);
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
        return "ComicEntity(hot_word=" + this.hot_word + ", label=" + this.label + ", label_total=" + this.label_total + ", max_edit_time=" + this.max_edit_time + ")";
    }
}
