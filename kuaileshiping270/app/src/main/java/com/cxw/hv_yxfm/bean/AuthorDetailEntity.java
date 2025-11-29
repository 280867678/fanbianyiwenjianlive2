package com.cxw.hv_yxfm.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes7.dex */
public final class AuthorDetailEntity {
    public final List<Data> data;
    public final String msg;
    public final int status;
    public final int total_page;

    /* loaded from: classes7.dex */
    public static final class Data {
        public final Categorys categorys;
        public final String cover_img;
        public final String desc;
        public final String host_id;
        public final String host_name;
        public final String hot_number;
        public final String is_best;
        public final List<Label> label_list;
        public final String name;
        public final int price;
        public final String radio_album_id;
        public final String radio_count;
        public final String radio_types;
        public final String views;

        /* loaded from: classes7.dex */
        public static final class Categorys {
            public final Category category;
            public final ChildCategory child_category;

            /* loaded from: classes7.dex */
            public static final class Category {

                /* renamed from: id */
                public final int f1063id;
                public final String name;

                public Category(int i, String str) {
                    C1907tw.OooO0o0(str, "name");
                    this.f1063id = i;
                    this.name = str;
                }

                public static /* synthetic */ Category copy$default(Category category, int i, String str, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = category.f1063id;
                    }
                    if ((i2 & 2) != 0) {
                        str = category.name;
                    }
                    return category.copy(i, str);
                }

                public final int component1() {
                    return this.f1063id;
                }

                public final String component2() {
                    return this.name;
                }

                public final Category copy(int i, String str) {
                    C1907tw.OooO0o0(str, "name");
                    return new Category(i, str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Category)) {
                        return false;
                    }
                    Category category = (Category) obj;
                    return this.f1063id == category.f1063id && C1907tw.OooO00o(this.name, category.name);
                }

                public final int getId() {
                    return this.f1063id;
                }

                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    int i = this.f1063id * 31;
                    String str = this.name;
                    return i + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "Category(id=" + this.f1063id + ", name=" + this.name + ")";
                }
            }

            /* loaded from: classes7.dex */
            public static final class ChildCategory {

                /* renamed from: id */
                public final String f1064id;
                public final String name;

                public ChildCategory(String str, String str2) {
                    C1907tw.OooO0o0(str, "id");
                    C1907tw.OooO0o0(str2, "name");
                    this.f1064id = str;
                    this.name = str2;
                }

                public static /* synthetic */ ChildCategory copy$default(ChildCategory childCategory, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = childCategory.f1064id;
                    }
                    if ((i & 2) != 0) {
                        str2 = childCategory.name;
                    }
                    return childCategory.copy(str, str2);
                }

                public final String component1() {
                    return this.f1064id;
                }

                public final String component2() {
                    return this.name;
                }

                public final ChildCategory copy(String str, String str2) {
                    C1907tw.OooO0o0(str, "id");
                    C1907tw.OooO0o0(str2, "name");
                    return new ChildCategory(str, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof ChildCategory)) {
                        return false;
                    }
                    ChildCategory childCategory = (ChildCategory) obj;
                    return C1907tw.OooO00o(this.f1064id, childCategory.f1064id) && C1907tw.OooO00o(this.name, childCategory.name);
                }

                public final String getId() {
                    return this.f1064id;
                }

                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    String str = this.f1064id;
                    int i = 0;
                    int hashCode = (str != null ? str.hashCode() : 0) * 31;
                    String str2 = this.name;
                    if (str2 != null) {
                        i = str2.hashCode();
                    }
                    return hashCode + i;
                }

                public String toString() {
                    return "ChildCategory(id=" + this.f1064id + ", name=" + this.name + ")";
                }
            }

            public Categorys(Category category, ChildCategory childCategory) {
                C1907tw.OooO0o0(category, "category");
                C1907tw.OooO0o0(childCategory, "child_category");
                this.category = category;
                this.child_category = childCategory;
            }

            public static /* synthetic */ Categorys copy$default(Categorys categorys, Category category, ChildCategory childCategory, int i, Object obj) {
                if ((i & 1) != 0) {
                    category = categorys.category;
                }
                if ((i & 2) != 0) {
                    childCategory = categorys.child_category;
                }
                return categorys.copy(category, childCategory);
            }

            public final Category component1() {
                return this.category;
            }

            public final ChildCategory component2() {
                return this.child_category;
            }

            public final Categorys copy(Category category, ChildCategory childCategory) {
                C1907tw.OooO0o0(category, "category");
                C1907tw.OooO0o0(childCategory, "child_category");
                return new Categorys(category, childCategory);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Categorys)) {
                    return false;
                }
                Categorys categorys = (Categorys) obj;
                return C1907tw.OooO00o(this.category, categorys.category) && C1907tw.OooO00o(this.child_category, categorys.child_category);
            }

            public final Category getCategory() {
                return this.category;
            }

            public final ChildCategory getChild_category() {
                return this.child_category;
            }

            public int hashCode() {
                Category category = this.category;
                int i = 0;
                int hashCode = (category != null ? category.hashCode() : 0) * 31;
                ChildCategory childCategory = this.child_category;
                if (childCategory != null) {
                    i = childCategory.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Categorys(category=" + this.category + ", child_category=" + this.child_category + ")";
            }
        }

        /* loaded from: classes7.dex */
        public static final class Label {
            public final String category;

            /* renamed from: id */
            public final String f1065id;
            public final String title;

            public Label(String str, String str2, String str3) {
                C1907tw.OooO0o0(str, "category");
                C1907tw.OooO0o0(str2, "id");
                C1907tw.OooO0o0(str3, "title");
                this.category = str;
                this.f1065id = str2;
                this.title = str3;
            }

            public static /* synthetic */ Label copy$default(Label label, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = label.category;
                }
                if ((i & 2) != 0) {
                    str2 = label.f1065id;
                }
                if ((i & 4) != 0) {
                    str3 = label.title;
                }
                return label.copy(str, str2, str3);
            }

            public final String component1() {
                return this.category;
            }

            public final String component2() {
                return this.f1065id;
            }

            public final String component3() {
                return this.title;
            }

            public final Label copy(String str, String str2, String str3) {
                C1907tw.OooO0o0(str, "category");
                C1907tw.OooO0o0(str2, "id");
                C1907tw.OooO0o0(str3, "title");
                return new Label(str, str2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Label)) {
                    return false;
                }
                Label label = (Label) obj;
                return C1907tw.OooO00o(this.category, label.category) && C1907tw.OooO00o(this.f1065id, label.f1065id) && C1907tw.OooO00o(this.title, label.title);
            }

            public final String getCategory() {
                return this.category;
            }

            public final String getId() {
                return this.f1065id;
            }

            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.category;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.f1065id;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.title;
                if (str3 != null) {
                    i = str3.hashCode();
                }
                return hashCode2 + i;
            }

            public String toString() {
                return "Label(category=" + this.category + ", id=" + this.f1065id + ", title=" + this.title + ")";
            }
        }

        public Data(Categorys categorys, String str, String str2, String str3, String str4, String str5, String str6, List<Label> list, String str7, int i, String str8, String str9, String str10, String str11) {
            C1907tw.OooO0o0(categorys, "categorys");
            C1907tw.OooO0o0(str, "cover_img");
            C1907tw.OooO0o0(str2, "desc");
            C1907tw.OooO0o0(str3, "host_id");
            C1907tw.OooO0o0(str4, "host_name");
            C1907tw.OooO0o0(str5, "hot_number");
            C1907tw.OooO0o0(str6, "is_best");
            C1907tw.OooO0o0(list, "label_list");
            C1907tw.OooO0o0(str7, "name");
            C1907tw.OooO0o0(str8, "radio_album_id");
            C1907tw.OooO0o0(str9, "radio_count");
            C1907tw.OooO0o0(str10, "radio_types");
            C1907tw.OooO0o0(str11, "views");
            this.categorys = categorys;
            this.cover_img = str;
            this.desc = str2;
            this.host_id = str3;
            this.host_name = str4;
            this.hot_number = str5;
            this.is_best = str6;
            this.label_list = list;
            this.name = str7;
            this.price = i;
            this.radio_album_id = str8;
            this.radio_count = str9;
            this.radio_types = str10;
            this.views = str11;
        }

        public final Categorys component1() {
            return this.categorys;
        }

        public final int component10() {
            return this.price;
        }

        public final String component11() {
            return this.radio_album_id;
        }

        public final String component12() {
            return this.radio_count;
        }

        public final String component13() {
            return this.radio_types;
        }

        public final String component14() {
            return this.views;
        }

        public final String component2() {
            return this.cover_img;
        }

        public final String component3() {
            return this.desc;
        }

        public final String component4() {
            return this.host_id;
        }

        public final String component5() {
            return this.host_name;
        }

        public final String component6() {
            return this.hot_number;
        }

        public final String component7() {
            return this.is_best;
        }

        public final List<Label> component8() {
            return this.label_list;
        }

        public final String component9() {
            return this.name;
        }

        public final Data copy(Categorys categorys, String str, String str2, String str3, String str4, String str5, String str6, List<Label> list, String str7, int i, String str8, String str9, String str10, String str11) {
            C1907tw.OooO0o0(categorys, "categorys");
            C1907tw.OooO0o0(str, "cover_img");
            C1907tw.OooO0o0(str2, "desc");
            C1907tw.OooO0o0(str3, "host_id");
            C1907tw.OooO0o0(str4, "host_name");
            C1907tw.OooO0o0(str5, "hot_number");
            C1907tw.OooO0o0(str6, "is_best");
            C1907tw.OooO0o0(list, "label_list");
            C1907tw.OooO0o0(str7, "name");
            C1907tw.OooO0o0(str8, "radio_album_id");
            C1907tw.OooO0o0(str9, "radio_count");
            C1907tw.OooO0o0(str10, "radio_types");
            C1907tw.OooO0o0(str11, "views");
            return new Data(categorys, str, str2, str3, str4, str5, str6, list, str7, i, str8, str9, str10, str11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.categorys, data.categorys) && C1907tw.OooO00o(this.cover_img, data.cover_img) && C1907tw.OooO00o(this.desc, data.desc) && C1907tw.OooO00o(this.host_id, data.host_id) && C1907tw.OooO00o(this.host_name, data.host_name) && C1907tw.OooO00o(this.hot_number, data.hot_number) && C1907tw.OooO00o(this.is_best, data.is_best) && C1907tw.OooO00o(this.label_list, data.label_list) && C1907tw.OooO00o(this.name, data.name) && this.price == data.price && C1907tw.OooO00o(this.radio_album_id, data.radio_album_id) && C1907tw.OooO00o(this.radio_count, data.radio_count) && C1907tw.OooO00o(this.radio_types, data.radio_types) && C1907tw.OooO00o(this.views, data.views);
        }

        public final Categorys getCategorys() {
            return this.categorys;
        }

        public final String getCover_img() {
            return this.cover_img;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getHost_id() {
            return this.host_id;
        }

        public final String getHost_name() {
            return this.host_name;
        }

        public final String getHot_number() {
            return this.hot_number;
        }

        public final List<Label> getLabel_list() {
            return this.label_list;
        }

        public final String getName() {
            return this.name;
        }

        public final int getPrice() {
            return this.price;
        }

        public final String getRadio_album_id() {
            return this.radio_album_id;
        }

        public final String getRadio_count() {
            return this.radio_count;
        }

        public final String getRadio_types() {
            return this.radio_types;
        }

        public final String getViews() {
            return this.views;
        }

        public int hashCode() {
            Categorys categorys = this.categorys;
            int i = 0;
            int hashCode = (categorys != null ? categorys.hashCode() : 0) * 31;
            String str = this.cover_img;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.desc;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.host_id;
            int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.host_name;
            int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.hot_number;
            int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.is_best;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            List<Label> list = this.label_list;
            int hashCode8 = (hashCode7 + (list != null ? list.hashCode() : 0)) * 31;
            String str7 = this.name;
            int hashCode9 = (((hashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.price) * 31;
            String str8 = this.radio_album_id;
            int hashCode10 = (hashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.radio_count;
            int hashCode11 = (hashCode10 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.radio_types;
            int hashCode12 = (hashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.views;
            if (str11 != null) {
                i = str11.hashCode();
            }
            return hashCode12 + i;
        }

        public final String is_best() {
            return this.is_best;
        }

        public String toString() {
            return "Data(categorys=" + this.categorys + ", cover_img=" + this.cover_img + ", desc=" + this.desc + ", host_id=" + this.host_id + ", host_name=" + this.host_name + ", hot_number=" + this.hot_number + ", is_best=" + this.is_best + ", label_list=" + this.label_list + ", name=" + this.name + ", price=" + this.price + ", radio_album_id=" + this.radio_album_id + ", radio_count=" + this.radio_count + ", radio_types=" + this.radio_types + ", views=" + this.views + ")";
        }
    }

    public AuthorDetailEntity(List<Data> list, String str, int i, int i2) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        this.data = list;
        this.msg = str;
        this.status = i;
        this.total_page = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthorDetailEntity copy$default(AuthorDetailEntity authorDetailEntity, List list, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = authorDetailEntity.data;
        }
        if ((i3 & 2) != 0) {
            str = authorDetailEntity.msg;
        }
        if ((i3 & 4) != 0) {
            i = authorDetailEntity.status;
        }
        if ((i3 & 8) != 0) {
            i2 = authorDetailEntity.total_page;
        }
        return authorDetailEntity.copy(list, str, i, i2);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.msg;
    }

    public final int component3() {
        return this.status;
    }

    public final int component4() {
        return this.total_page;
    }

    public final AuthorDetailEntity copy(List<Data> list, String str, int i, int i2) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        return new AuthorDetailEntity(list, str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthorDetailEntity)) {
            return false;
        }
        AuthorDetailEntity authorDetailEntity = (AuthorDetailEntity) obj;
        return C1907tw.OooO00o(this.data, authorDetailEntity.data) && C1907tw.OooO00o(this.msg, authorDetailEntity.msg) && this.status == authorDetailEntity.status && this.total_page == authorDetailEntity.total_page;
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getTotal_page() {
        return this.total_page;
    }

    public int hashCode() {
        List<Data> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.msg;
        if (str != null) {
            i = str.hashCode();
        }
        return ((((hashCode + i) * 31) + this.status) * 31) + this.total_page;
    }

    public String toString() {
        return "AuthorDetailEntity(data=" + this.data + ", msg=" + this.msg + ", status=" + this.status + ", total_page=" + this.total_page + ")";
    }
}
