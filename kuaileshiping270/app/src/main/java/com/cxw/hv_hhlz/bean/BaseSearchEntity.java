package com.cxw.hv_hhlz.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class BaseSearchEntity {
    public final List<String> hot_word;
    public final List<C0999T> list;

    /* renamed from: com.cxw.hv_hhlz.bean.BaseSearchEntity$T */
    /* loaded from: classes4.dex */
    public static final class C0999T {
        public final int book_id;
        public final String cover;
        public final String flag;
        public final String name;
        public final List<Tag> tag;

        /* renamed from: com.cxw.hv_hhlz.bean.BaseSearchEntity$T$Tag */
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

        public C0999T(int i, String str, String str2, String str3, List<Tag> list) {
            C1907tw.OooO0o0(str, "cover");
            C1907tw.OooO0o0(str2, "flag");
            C1907tw.OooO0o0(str3, "name");
            C1907tw.OooO0o0(list, "tag");
            this.book_id = i;
            this.cover = str;
            this.flag = str2;
            this.name = str3;
            this.tag = list;
        }

        public static /* synthetic */ C0999T copy$default(C0999T t, int i, String str, String str2, String str3, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = t.book_id;
            }
            if ((i2 & 2) != 0) {
                str = t.cover;
            }
            String str4 = str;
            if ((i2 & 4) != 0) {
                str2 = t.flag;
            }
            String str5 = str2;
            if ((i2 & 8) != 0) {
                str3 = t.name;
            }
            String str6 = str3;
            List<Tag> list2 = list;
            if ((i2 & 16) != 0) {
                list2 = t.tag;
            }
            return t.copy(i, str4, str5, str6, list2);
        }

        public final int component1() {
            return this.book_id;
        }

        public final String component2() {
            return this.cover;
        }

        public final String component3() {
            return this.flag;
        }

        public final String component4() {
            return this.name;
        }

        public final List<Tag> component5() {
            return this.tag;
        }

        public final C0999T copy(int i, String str, String str2, String str3, List<Tag> list) {
            C1907tw.OooO0o0(str, "cover");
            C1907tw.OooO0o0(str2, "flag");
            C1907tw.OooO0o0(str3, "name");
            C1907tw.OooO0o0(list, "tag");
            return new C0999T(i, str, str2, str3, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0999T)) {
                return false;
            }
            C0999T t = (C0999T) obj;
            return this.book_id == t.book_id && C1907tw.OooO00o(this.cover, t.cover) && C1907tw.OooO00o(this.flag, t.flag) && C1907tw.OooO00o(this.name, t.name) && C1907tw.OooO00o(this.tag, t.tag);
        }

        public final int getBook_id() {
            return this.book_id;
        }

        public final String getCover() {
            return this.cover;
        }

        public final String getFlag() {
            return this.flag;
        }

        public final String getName() {
            return this.name;
        }

        public final List<Tag> getTag() {
            return this.tag;
        }

        public int hashCode() {
            int i = this.book_id * 31;
            String str = this.cover;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.flag;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.name;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            List<Tag> list = this.tag;
            if (list != null) {
                i2 = list.hashCode();
            }
            return hashCode3 + i2;
        }

        public String toString() {
            return "T(book_id=" + this.book_id + ", cover=" + this.cover + ", flag=" + this.flag + ", name=" + this.name + ", tag=" + this.tag + ")";
        }
    }

    public BaseSearchEntity(List<String> list, List<C0999T> list2) {
        C1907tw.OooO0o0(list, "hot_word");
        C1907tw.OooO0o0(list2, "list");
        this.hot_word = list;
        this.list = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseSearchEntity copy$default(BaseSearchEntity baseSearchEntity, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = baseSearchEntity.hot_word;
        }
        if ((i & 2) != 0) {
            list2 = baseSearchEntity.list;
        }
        return baseSearchEntity.copy(list, list2);
    }

    public final List<String> component1() {
        return this.hot_word;
    }

    public final List<C0999T> component2() {
        return this.list;
    }

    public final BaseSearchEntity copy(List<String> list, List<C0999T> list2) {
        C1907tw.OooO0o0(list, "hot_word");
        C1907tw.OooO0o0(list2, "list");
        return new BaseSearchEntity(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseSearchEntity)) {
            return false;
        }
        BaseSearchEntity baseSearchEntity = (BaseSearchEntity) obj;
        return C1907tw.OooO00o(this.hot_word, baseSearchEntity.hot_word) && C1907tw.OooO00o(this.list, baseSearchEntity.list);
    }

    public final List<String> getHot_word() {
        return this.hot_word;
    }

    public final List<C0999T> getList() {
        return this.list;
    }

    public int hashCode() {
        List<String> list = this.hot_word;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<C0999T> list2 = this.list;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "BaseSearchEntity(hot_word=" + this.hot_word + ", list=" + this.list + ")";
    }
}
