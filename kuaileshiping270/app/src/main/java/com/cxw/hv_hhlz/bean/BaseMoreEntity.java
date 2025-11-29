package com.cxw.hv_hhlz.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class BaseMoreEntity {
    public final C0997I list;
    public final Recommend recommend;

    /* renamed from: com.cxw.hv_hhlz.bean.BaseMoreEntity$I */
    /* loaded from: classes4.dex */
    public static final class C0997I {
        public final int current_page;
        public final List<C0998T> list;
        public final int page_size;
        public final int total_count;
        public final int total_page;

        /* renamed from: com.cxw.hv_hhlz.bean.BaseMoreEntity$I$T */
        /* loaded from: classes4.dex */
        public static final class C0998T {
            public final String author;
            public final int book_id;
            public final int comic_id;
            public final String cover;
            public final String description;
            public final String finished;
            public final String name;
            public final List<Tag> tag;

            /* renamed from: com.cxw.hv_hhlz.bean.BaseMoreEntity$I$T$Tag */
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

            public C0998T(int i, int i2, String str, String str2, String str3, String str4, List<Tag> list, String str5) {
                C1907tw.OooO0o0(str, "cover");
                C1907tw.OooO0o0(str2, "name");
                C1907tw.OooO0o0(str3, "description");
                C1907tw.OooO0o0(str4, NotificationCompat.CarExtender.KEY_AUTHOR);
                C1907tw.OooO0o0(list, "tag");
                C1907tw.OooO0o0(str5, "finished");
                this.book_id = i;
                this.comic_id = i2;
                this.cover = str;
                this.name = str2;
                this.description = str3;
                this.author = str4;
                this.tag = list;
                this.finished = str5;
            }

            public final int component1() {
                return this.book_id;
            }

            public final int component2() {
                return this.comic_id;
            }

            public final String component3() {
                return this.cover;
            }

            public final String component4() {
                return this.name;
            }

            public final String component5() {
                return this.description;
            }

            public final String component6() {
                return this.author;
            }

            public final List<Tag> component7() {
                return this.tag;
            }

            public final String component8() {
                return this.finished;
            }

            public final C0998T copy(int i, int i2, String str, String str2, String str3, String str4, List<Tag> list, String str5) {
                C1907tw.OooO0o0(str, "cover");
                C1907tw.OooO0o0(str2, "name");
                C1907tw.OooO0o0(str3, "description");
                C1907tw.OooO0o0(str4, NotificationCompat.CarExtender.KEY_AUTHOR);
                C1907tw.OooO0o0(list, "tag");
                C1907tw.OooO0o0(str5, "finished");
                return new C0998T(i, i2, str, str2, str3, str4, list, str5);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0998T)) {
                    return false;
                }
                C0998T t = (C0998T) obj;
                return this.book_id == t.book_id && this.comic_id == t.comic_id && C1907tw.OooO00o(this.cover, t.cover) && C1907tw.OooO00o(this.name, t.name) && C1907tw.OooO00o(this.description, t.description) && C1907tw.OooO00o(this.author, t.author) && C1907tw.OooO00o(this.tag, t.tag) && C1907tw.OooO00o(this.finished, t.finished);
            }

            public final String getAuthor() {
                return this.author;
            }

            public final int getBook_id() {
                return this.book_id;
            }

            public final int getComic_id() {
                return this.comic_id;
            }

            public final String getCover() {
                return this.cover;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getFinished() {
                return this.finished;
            }

            public final String getName() {
                return this.name;
            }

            public final List<Tag> getTag() {
                return this.tag;
            }

            public int hashCode() {
                int i = ((this.book_id * 31) + this.comic_id) * 31;
                String str = this.cover;
                int i2 = 0;
                int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.name;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.description;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.author;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                List<Tag> list = this.tag;
                int hashCode5 = (hashCode4 + (list != null ? list.hashCode() : 0)) * 31;
                String str5 = this.finished;
                if (str5 != null) {
                    i2 = str5.hashCode();
                }
                return hashCode5 + i2;
            }

            public String toString() {
                return "T(book_id=" + this.book_id + ", comic_id=" + this.comic_id + ", cover=" + this.cover + ", name=" + this.name + ", description=" + this.description + ", author=" + this.author + ", tag=" + this.tag + ", finished=" + this.finished + ")";
            }
        }

        public C0997I(int i, List<C0998T> list, int i2, int i3, int i4) {
            C1907tw.OooO0o0(list, "list");
            this.current_page = i;
            this.list = list;
            this.page_size = i2;
            this.total_count = i3;
            this.total_page = i4;
        }

        public static /* synthetic */ C0997I copy$default(C0997I i, int i2, List list, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                i2 = i.current_page;
            }
            List<C0998T> list2 = list;
            if ((i6 & 2) != 0) {
                list2 = i.list;
            }
            List list3 = list2;
            if ((i6 & 4) != 0) {
                i3 = i.page_size;
            }
            int i7 = i3;
            if ((i6 & 8) != 0) {
                i4 = i.total_count;
            }
            int i8 = i4;
            if ((i6 & 16) != 0) {
                i5 = i.total_page;
            }
            return i.copy(i2, list3, i7, i8, i5);
        }

        public final int component1() {
            return this.current_page;
        }

        public final List<C0998T> component2() {
            return this.list;
        }

        public final int component3() {
            return this.page_size;
        }

        public final int component4() {
            return this.total_count;
        }

        public final int component5() {
            return this.total_page;
        }

        public final C0997I copy(int i, List<C0998T> list, int i2, int i3, int i4) {
            C1907tw.OooO0o0(list, "list");
            return new C0997I(i, list, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0997I)) {
                return false;
            }
            C0997I i = (C0997I) obj;
            return this.current_page == i.current_page && C1907tw.OooO00o(this.list, i.list) && this.page_size == i.page_size && this.total_count == i.total_count && this.total_page == i.total_page;
        }

        public final int getCurrent_page() {
            return this.current_page;
        }

        public final List<C0998T> getList() {
            return this.list;
        }

        public final int getPage_size() {
            return this.page_size;
        }

        public final int getTotal_count() {
            return this.total_count;
        }

        public final int getTotal_page() {
            return this.total_page;
        }

        public int hashCode() {
            int i = this.current_page * 31;
            List<C0998T> list = this.list;
            return ((((((i + (list != null ? list.hashCode() : 0)) * 31) + this.page_size) * 31) + this.total_count) * 31) + this.total_page;
        }

        public String toString() {
            return "I(current_page=" + this.current_page + ", list=" + this.list + ", page_size=" + this.page_size + ", total_count=" + this.total_count + ", total_page=" + this.total_page + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class Recommend {
        public final String title;

        public Recommend(String str) {
            C1907tw.OooO0o0(str, "title");
            this.title = str;
        }

        public static /* synthetic */ Recommend copy$default(Recommend recommend, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = recommend.title;
            }
            return recommend.copy(str);
        }

        public final String component1() {
            return this.title;
        }

        public final Recommend copy(String str) {
            C1907tw.OooO0o0(str, "title");
            return new Recommend(str);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof Recommend) && C1907tw.OooO00o(this.title, ((Recommend) obj).title);
            }
            return true;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Recommend(title=" + this.title + ")";
        }
    }

    public BaseMoreEntity(C0997I i, Recommend recommend) {
        C1907tw.OooO0o0(i, "list");
        C1907tw.OooO0o0(recommend, "recommend");
        this.list = i;
        this.recommend = recommend;
    }

    public static /* synthetic */ BaseMoreEntity copy$default(BaseMoreEntity baseMoreEntity, C0997I i, Recommend recommend, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = baseMoreEntity.list;
        }
        if ((i2 & 2) != 0) {
            recommend = baseMoreEntity.recommend;
        }
        return baseMoreEntity.copy(i, recommend);
    }

    public final C0997I component1() {
        return this.list;
    }

    public final Recommend component2() {
        return this.recommend;
    }

    public final BaseMoreEntity copy(C0997I i, Recommend recommend) {
        C1907tw.OooO0o0(i, "list");
        C1907tw.OooO0o0(recommend, "recommend");
        return new BaseMoreEntity(i, recommend);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseMoreEntity)) {
            return false;
        }
        BaseMoreEntity baseMoreEntity = (BaseMoreEntity) obj;
        return C1907tw.OooO00o(this.list, baseMoreEntity.list) && C1907tw.OooO00o(this.recommend, baseMoreEntity.recommend);
    }

    public final C0997I getList() {
        return this.list;
    }

    public final Recommend getRecommend() {
        return this.recommend;
    }

    public int hashCode() {
        C0997I i = this.list;
        int i2 = 0;
        int hashCode = (i != null ? i.hashCode() : 0) * 31;
        Recommend recommend = this.recommend;
        if (recommend != null) {
            i2 = recommend.hashCode();
        }
        return hashCode + i2;
    }

    public String toString() {
        return "BaseMoreEntity(list=" + this.list + ", recommend=" + this.recommend + ")";
    }
}
