package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class VideoCategoryEntity {
    public final List<Category> categories;

    /* loaded from: classes4.dex */
    public static final class Category {
        public final int category_id;
        public final String category_image;
        public final String category_name;

        public Category(int i, String str, String str2) {
            C1907tw.OooO0o0(str, "category_image");
            C1907tw.OooO0o0(str2, "category_name");
            this.category_id = i;
            this.category_image = str;
            this.category_name = str2;
        }

        public static /* synthetic */ Category copy$default(Category category, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = category.category_id;
            }
            if ((i2 & 2) != 0) {
                str = category.category_image;
            }
            if ((i2 & 4) != 0) {
                str2 = category.category_name;
            }
            return category.copy(i, str, str2);
        }

        public final int component1() {
            return this.category_id;
        }

        public final String component2() {
            return this.category_image;
        }

        public final String component3() {
            return this.category_name;
        }

        public final Category copy(int i, String str, String str2) {
            C1907tw.OooO0o0(str, "category_image");
            C1907tw.OooO0o0(str2, "category_name");
            return new Category(i, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Category)) {
                return false;
            }
            Category category = (Category) obj;
            return this.category_id == category.category_id && C1907tw.OooO00o(this.category_image, category.category_image) && C1907tw.OooO00o(this.category_name, category.category_name);
        }

        public final int getCategory_id() {
            return this.category_id;
        }

        public final String getCategory_image() {
            return this.category_image;
        }

        public final String getCategory_name() {
            return this.category_name;
        }

        public int hashCode() {
            int i = this.category_id * 31;
            String str = this.category_image;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.category_name;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return hashCode + i2;
        }

        public String toString() {
            return "Category(category_id=" + this.category_id + ", category_image=" + this.category_image + ", category_name=" + this.category_name + ")";
        }
    }

    public VideoCategoryEntity(List<Category> list) {
        C1907tw.OooO0o0(list, "categories");
        this.categories = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoCategoryEntity copy$default(VideoCategoryEntity videoCategoryEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = videoCategoryEntity.categories;
        }
        return videoCategoryEntity.copy(list);
    }

    public final List<Category> component1() {
        return this.categories;
    }

    public final VideoCategoryEntity copy(List<Category> list) {
        C1907tw.OooO0o0(list, "categories");
        return new VideoCategoryEntity(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof VideoCategoryEntity) && C1907tw.OooO00o(this.categories, ((VideoCategoryEntity) obj).categories);
        }
        return true;
    }

    public final List<Category> getCategories() {
        return this.categories;
    }

    public int hashCode() {
        List<Category> list = this.categories;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "VideoCategoryEntity(categories=" + this.categories + ")";
    }
}
