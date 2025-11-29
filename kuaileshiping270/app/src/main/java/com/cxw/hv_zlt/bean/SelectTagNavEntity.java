package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class SelectTagNavEntity {
    public final String category_name;
    public final String category_uuid;
    public final List<Tag> tag;
    public final String title;

    /* loaded from: classes6.dex */
    public static final class Tag {
        public final String tag_category_uuid;
        public final String tag_name;
        public final String tag_uuid;

        public Tag(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "tag_category_uuid");
            C1907tw.OooO0o0(str2, "tag_name");
            C1907tw.OooO0o0(str3, "tag_uuid");
            this.tag_category_uuid = str;
            this.tag_name = str2;
            this.tag_uuid = str3;
        }

        public static /* synthetic */ Tag copy$default(Tag tag, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = tag.tag_category_uuid;
            }
            if ((i & 2) != 0) {
                str2 = tag.tag_name;
            }
            if ((i & 4) != 0) {
                str3 = tag.tag_uuid;
            }
            return tag.copy(str, str2, str3);
        }

        public final String component1() {
            return this.tag_category_uuid;
        }

        public final String component2() {
            return this.tag_name;
        }

        public final String component3() {
            return this.tag_uuid;
        }

        public final Tag copy(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "tag_category_uuid");
            C1907tw.OooO0o0(str2, "tag_name");
            C1907tw.OooO0o0(str3, "tag_uuid");
            return new Tag(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Tag)) {
                return false;
            }
            Tag tag = (Tag) obj;
            return C1907tw.OooO00o(this.tag_category_uuid, tag.tag_category_uuid) && C1907tw.OooO00o(this.tag_name, tag.tag_name) && C1907tw.OooO00o(this.tag_uuid, tag.tag_uuid);
        }

        public final String getTag_category_uuid() {
            return this.tag_category_uuid;
        }

        public final String getTag_name() {
            return this.tag_name;
        }

        public final String getTag_uuid() {
            return this.tag_uuid;
        }

        public int hashCode() {
            String str = this.tag_category_uuid;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.tag_name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.tag_uuid;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "Tag(tag_category_uuid=" + this.tag_category_uuid + ", tag_name=" + this.tag_name + ", tag_uuid=" + this.tag_uuid + ")";
        }
    }

    public SelectTagNavEntity(String str, String str2, List<Tag> list, String str3) {
        C1907tw.OooO0o0(str, "category_name");
        C1907tw.OooO0o0(str2, "category_uuid");
        C1907tw.OooO0o0(list, "tag");
        C1907tw.OooO0o0(str3, "title");
        this.category_name = str;
        this.category_uuid = str2;
        this.tag = list;
        this.title = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectTagNavEntity copy$default(SelectTagNavEntity selectTagNavEntity, String str, String str2, List list, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = selectTagNavEntity.category_name;
        }
        if ((i & 2) != 0) {
            str2 = selectTagNavEntity.category_uuid;
        }
        if ((i & 4) != 0) {
            list = selectTagNavEntity.tag;
        }
        if ((i & 8) != 0) {
            str3 = selectTagNavEntity.title;
        }
        return selectTagNavEntity.copy(str, str2, list, str3);
    }

    public final String component1() {
        return this.category_name;
    }

    public final String component2() {
        return this.category_uuid;
    }

    public final List<Tag> component3() {
        return this.tag;
    }

    public final String component4() {
        return this.title;
    }

    public final SelectTagNavEntity copy(String str, String str2, List<Tag> list, String str3) {
        C1907tw.OooO0o0(str, "category_name");
        C1907tw.OooO0o0(str2, "category_uuid");
        C1907tw.OooO0o0(list, "tag");
        C1907tw.OooO0o0(str3, "title");
        return new SelectTagNavEntity(str, str2, list, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectTagNavEntity)) {
            return false;
        }
        SelectTagNavEntity selectTagNavEntity = (SelectTagNavEntity) obj;
        return C1907tw.OooO00o(this.category_name, selectTagNavEntity.category_name) && C1907tw.OooO00o(this.category_uuid, selectTagNavEntity.category_uuid) && C1907tw.OooO00o(this.tag, selectTagNavEntity.tag) && C1907tw.OooO00o(this.title, selectTagNavEntity.title);
    }

    public final String getCategory_name() {
        return this.category_name;
    }

    public final String getCategory_uuid() {
        return this.category_uuid;
    }

    public final List<Tag> getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.category_name;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.category_uuid;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<Tag> list = this.tag;
        int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str3 = this.title;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        return "SelectTagNavEntity(category_name=" + this.category_name + ", category_uuid=" + this.category_uuid + ", tag=" + this.tag + ", title=" + this.title + ")";
    }
}
