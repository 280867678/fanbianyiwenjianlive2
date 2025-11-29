package com.cxw.hv_yxfm.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes7.dex */
public final class TypeListEntity {
    public final List<C1034T> data;
    public final String msg;
    public final int status;

    /* renamed from: com.cxw.hv_yxfm.bean.TypeListEntity$T */
    /* loaded from: classes7.dex */
    public static final class C1034T {
        public final String album_img;
        public final String album_price;
        public final Categorys categorys;
        public final String cover_img;
        public final String create_time;
        public final String created_by;
        public final String desc;
        public final String host_id;
        public final String host_name;
        public final String hot_number;
        public final String is_best;
        public final String is_recommend;
        public final String is_share;
        public final String name;
        public final String play_times;
        public final int price;
        public final String published_at;
        public final String radio_album_id;
        public final String radio_count;
        public final String radio_types;
        public final String recommend_sort;
        public final String recommend_time;
        public final String single_price;
        public final String status;
        public final String total;
        public final String update_time;
        public final String views;

        /* renamed from: com.cxw.hv_yxfm.bean.TypeListEntity$T$Categorys */
        /* loaded from: classes7.dex */
        public static final class Categorys {
            public final Category category;
            public final ChildCategory child_category;

            /* renamed from: com.cxw.hv_yxfm.bean.TypeListEntity$T$Categorys$Category */
            /* loaded from: classes7.dex */
            public static final class Category {

                /* renamed from: id */
                public final int f1066id;
                public final String name;

                public Category(int i, String str) {
                    C1907tw.OooO0o0(str, "name");
                    this.f1066id = i;
                    this.name = str;
                }

                public static /* synthetic */ Category copy$default(Category category, int i, String str, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = category.f1066id;
                    }
                    if ((i2 & 2) != 0) {
                        str = category.name;
                    }
                    return category.copy(i, str);
                }

                public final int component1() {
                    return this.f1066id;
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
                    return this.f1066id == category.f1066id && C1907tw.OooO00o(this.name, category.name);
                }

                public final int getId() {
                    return this.f1066id;
                }

                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    int i = this.f1066id * 31;
                    String str = this.name;
                    return i + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    return "Category(id=" + this.f1066id + ", name=" + this.name + ")";
                }
            }

            /* renamed from: com.cxw.hv_yxfm.bean.TypeListEntity$T$Categorys$ChildCategory */
            /* loaded from: classes7.dex */
            public static final class ChildCategory {

                /* renamed from: id */
                public final String f1067id;
                public final String name;

                public ChildCategory(String str, String str2) {
                    C1907tw.OooO0o0(str, "id");
                    C1907tw.OooO0o0(str2, "name");
                    this.f1067id = str;
                    this.name = str2;
                }

                public static /* synthetic */ ChildCategory copy$default(ChildCategory childCategory, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = childCategory.f1067id;
                    }
                    if ((i & 2) != 0) {
                        str2 = childCategory.name;
                    }
                    return childCategory.copy(str, str2);
                }

                public final String component1() {
                    return this.f1067id;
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
                    return C1907tw.OooO00o(this.f1067id, childCategory.f1067id) && C1907tw.OooO00o(this.name, childCategory.name);
                }

                public final String getId() {
                    return this.f1067id;
                }

                public final String getName() {
                    return this.name;
                }

                public int hashCode() {
                    String str = this.f1067id;
                    int i = 0;
                    int hashCode = (str != null ? str.hashCode() : 0) * 31;
                    String str2 = this.name;
                    if (str2 != null) {
                        i = str2.hashCode();
                    }
                    return hashCode + i;
                }

                public String toString() {
                    return "ChildCategory(id=" + this.f1067id + ", name=" + this.name + ")";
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

        public C1034T(String str, String str2, Categorys categorys, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25) {
            C1907tw.OooO0o0(str, "album_img");
            C1907tw.OooO0o0(str2, "album_price");
            C1907tw.OooO0o0(categorys, "categorys");
            C1907tw.OooO0o0(str3, "cover_img");
            C1907tw.OooO0o0(str4, "create_time");
            C1907tw.OooO0o0(str5, "created_by");
            C1907tw.OooO0o0(str6, "desc");
            C1907tw.OooO0o0(str7, "host_id");
            C1907tw.OooO0o0(str8, "host_name");
            C1907tw.OooO0o0(str9, "hot_number");
            C1907tw.OooO0o0(str10, "is_best");
            C1907tw.OooO0o0(str11, "is_recommend");
            C1907tw.OooO0o0(str12, "is_share");
            C1907tw.OooO0o0(str13, "name");
            C1907tw.OooO0o0(str14, "play_times");
            C1907tw.OooO0o0(str15, "published_at");
            C1907tw.OooO0o0(str16, "radio_album_id");
            C1907tw.OooO0o0(str17, "radio_count");
            C1907tw.OooO0o0(str18, "radio_types");
            C1907tw.OooO0o0(str19, "recommend_sort");
            C1907tw.OooO0o0(str20, "recommend_time");
            C1907tw.OooO0o0(str21, "single_price");
            C1907tw.OooO0o0(str22, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str23, "total");
            C1907tw.OooO0o0(str24, "update_time");
            C1907tw.OooO0o0(str25, "views");
            this.album_img = str;
            this.album_price = str2;
            this.categorys = categorys;
            this.cover_img = str3;
            this.create_time = str4;
            this.created_by = str5;
            this.desc = str6;
            this.host_id = str7;
            this.host_name = str8;
            this.hot_number = str9;
            this.is_best = str10;
            this.is_recommend = str11;
            this.is_share = str12;
            this.name = str13;
            this.play_times = str14;
            this.price = i;
            this.published_at = str15;
            this.radio_album_id = str16;
            this.radio_count = str17;
            this.radio_types = str18;
            this.recommend_sort = str19;
            this.recommend_time = str20;
            this.single_price = str21;
            this.status = str22;
            this.total = str23;
            this.update_time = str24;
            this.views = str25;
        }

        public final String component1() {
            return this.album_img;
        }

        public final String component10() {
            return this.hot_number;
        }

        public final String component11() {
            return this.is_best;
        }

        public final String component12() {
            return this.is_recommend;
        }

        public final String component13() {
            return this.is_share;
        }

        public final String component14() {
            return this.name;
        }

        public final String component15() {
            return this.play_times;
        }

        public final int component16() {
            return this.price;
        }

        public final String component17() {
            return this.published_at;
        }

        public final String component18() {
            return this.radio_album_id;
        }

        public final String component19() {
            return this.radio_count;
        }

        public final String component2() {
            return this.album_price;
        }

        public final String component20() {
            return this.radio_types;
        }

        public final String component21() {
            return this.recommend_sort;
        }

        public final String component22() {
            return this.recommend_time;
        }

        public final String component23() {
            return this.single_price;
        }

        public final String component24() {
            return this.status;
        }

        public final String component25() {
            return this.total;
        }

        public final String component26() {
            return this.update_time;
        }

        public final String component27() {
            return this.views;
        }

        public final Categorys component3() {
            return this.categorys;
        }

        public final String component4() {
            return this.cover_img;
        }

        public final String component5() {
            return this.create_time;
        }

        public final String component6() {
            return this.created_by;
        }

        public final String component7() {
            return this.desc;
        }

        public final String component8() {
            return this.host_id;
        }

        public final String component9() {
            return this.host_name;
        }

        public final C1034T copy(String str, String str2, Categorys categorys, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25) {
            C1907tw.OooO0o0(str, "album_img");
            C1907tw.OooO0o0(str2, "album_price");
            C1907tw.OooO0o0(categorys, "categorys");
            C1907tw.OooO0o0(str3, "cover_img");
            C1907tw.OooO0o0(str4, "create_time");
            C1907tw.OooO0o0(str5, "created_by");
            C1907tw.OooO0o0(str6, "desc");
            C1907tw.OooO0o0(str7, "host_id");
            C1907tw.OooO0o0(str8, "host_name");
            C1907tw.OooO0o0(str9, "hot_number");
            C1907tw.OooO0o0(str10, "is_best");
            C1907tw.OooO0o0(str11, "is_recommend");
            C1907tw.OooO0o0(str12, "is_share");
            C1907tw.OooO0o0(str13, "name");
            C1907tw.OooO0o0(str14, "play_times");
            C1907tw.OooO0o0(str15, "published_at");
            C1907tw.OooO0o0(str16, "radio_album_id");
            C1907tw.OooO0o0(str17, "radio_count");
            C1907tw.OooO0o0(str18, "radio_types");
            C1907tw.OooO0o0(str19, "recommend_sort");
            C1907tw.OooO0o0(str20, "recommend_time");
            C1907tw.OooO0o0(str21, "single_price");
            C1907tw.OooO0o0(str22, NotificationCompat.CATEGORY_STATUS);
            C1907tw.OooO0o0(str23, "total");
            C1907tw.OooO0o0(str24, "update_time");
            C1907tw.OooO0o0(str25, "views");
            return new C1034T(str, str2, categorys, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, i, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1034T)) {
                return false;
            }
            C1034T t = (C1034T) obj;
            return C1907tw.OooO00o(this.album_img, t.album_img) && C1907tw.OooO00o(this.album_price, t.album_price) && C1907tw.OooO00o(this.categorys, t.categorys) && C1907tw.OooO00o(this.cover_img, t.cover_img) && C1907tw.OooO00o(this.create_time, t.create_time) && C1907tw.OooO00o(this.created_by, t.created_by) && C1907tw.OooO00o(this.desc, t.desc) && C1907tw.OooO00o(this.host_id, t.host_id) && C1907tw.OooO00o(this.host_name, t.host_name) && C1907tw.OooO00o(this.hot_number, t.hot_number) && C1907tw.OooO00o(this.is_best, t.is_best) && C1907tw.OooO00o(this.is_recommend, t.is_recommend) && C1907tw.OooO00o(this.is_share, t.is_share) && C1907tw.OooO00o(this.name, t.name) && C1907tw.OooO00o(this.play_times, t.play_times) && this.price == t.price && C1907tw.OooO00o(this.published_at, t.published_at) && C1907tw.OooO00o(this.radio_album_id, t.radio_album_id) && C1907tw.OooO00o(this.radio_count, t.radio_count) && C1907tw.OooO00o(this.radio_types, t.radio_types) && C1907tw.OooO00o(this.recommend_sort, t.recommend_sort) && C1907tw.OooO00o(this.recommend_time, t.recommend_time) && C1907tw.OooO00o(this.single_price, t.single_price) && C1907tw.OooO00o(this.status, t.status) && C1907tw.OooO00o(this.total, t.total) && C1907tw.OooO00o(this.update_time, t.update_time) && C1907tw.OooO00o(this.views, t.views);
        }

        public final String getAlbum_img() {
            return this.album_img;
        }

        public final String getAlbum_price() {
            return this.album_price;
        }

        public final Categorys getCategorys() {
            return this.categorys;
        }

        public final String getCover_img() {
            return this.cover_img;
        }

        public final String getCreate_time() {
            return this.create_time;
        }

        public final String getCreated_by() {
            return this.created_by;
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

        public final String getName() {
            return this.name;
        }

        public final String getPlay_times() {
            return this.play_times;
        }

        public final int getPrice() {
            return this.price;
        }

        public final String getPublished_at() {
            return this.published_at;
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

        public final String getRecommend_sort() {
            return this.recommend_sort;
        }

        public final String getRecommend_time() {
            return this.recommend_time;
        }

        public final String getSingle_price() {
            return this.single_price;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getTotal() {
            return this.total;
        }

        public final String getUpdate_time() {
            return this.update_time;
        }

        public final String getViews() {
            return this.views;
        }

        public int hashCode() {
            String str = this.album_img;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.album_price;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            Categorys categorys = this.categorys;
            int hashCode3 = (hashCode2 + (categorys != null ? categorys.hashCode() : 0)) * 31;
            String str3 = this.cover_img;
            int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.create_time;
            int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.created_by;
            int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.desc;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.host_id;
            int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.host_name;
            int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.hot_number;
            int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.is_best;
            int hashCode11 = (hashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.is_recommend;
            int hashCode12 = (hashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.is_share;
            int hashCode13 = (hashCode12 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.name;
            int hashCode14 = (hashCode13 + (str13 != null ? str13.hashCode() : 0)) * 31;
            String str14 = this.play_times;
            int hashCode15 = (((hashCode14 + (str14 != null ? str14.hashCode() : 0)) * 31) + this.price) * 31;
            String str15 = this.published_at;
            int hashCode16 = (hashCode15 + (str15 != null ? str15.hashCode() : 0)) * 31;
            String str16 = this.radio_album_id;
            int hashCode17 = (hashCode16 + (str16 != null ? str16.hashCode() : 0)) * 31;
            String str17 = this.radio_count;
            int hashCode18 = (hashCode17 + (str17 != null ? str17.hashCode() : 0)) * 31;
            String str18 = this.radio_types;
            int hashCode19 = (hashCode18 + (str18 != null ? str18.hashCode() : 0)) * 31;
            String str19 = this.recommend_sort;
            int hashCode20 = (hashCode19 + (str19 != null ? str19.hashCode() : 0)) * 31;
            String str20 = this.recommend_time;
            int hashCode21 = (hashCode20 + (str20 != null ? str20.hashCode() : 0)) * 31;
            String str21 = this.single_price;
            int hashCode22 = (hashCode21 + (str21 != null ? str21.hashCode() : 0)) * 31;
            String str22 = this.status;
            int hashCode23 = (hashCode22 + (str22 != null ? str22.hashCode() : 0)) * 31;
            String str23 = this.total;
            int hashCode24 = (hashCode23 + (str23 != null ? str23.hashCode() : 0)) * 31;
            String str24 = this.update_time;
            int hashCode25 = (hashCode24 + (str24 != null ? str24.hashCode() : 0)) * 31;
            String str25 = this.views;
            if (str25 != null) {
                i = str25.hashCode();
            }
            return hashCode25 + i;
        }

        public final String is_best() {
            return this.is_best;
        }

        public final String is_recommend() {
            return this.is_recommend;
        }

        public final String is_share() {
            return this.is_share;
        }

        public String toString() {
            return "T(album_img=" + this.album_img + ", album_price=" + this.album_price + ", categorys=" + this.categorys + ", cover_img=" + this.cover_img + ", create_time=" + this.create_time + ", created_by=" + this.created_by + ", desc=" + this.desc + ", host_id=" + this.host_id + ", host_name=" + this.host_name + ", hot_number=" + this.hot_number + ", is_best=" + this.is_best + ", is_recommend=" + this.is_recommend + ", is_share=" + this.is_share + ", name=" + this.name + ", play_times=" + this.play_times + ", price=" + this.price + ", published_at=" + this.published_at + ", radio_album_id=" + this.radio_album_id + ", radio_count=" + this.radio_count + ", radio_types=" + this.radio_types + ", recommend_sort=" + this.recommend_sort + ", recommend_time=" + this.recommend_time + ", single_price=" + this.single_price + ", status=" + this.status + ", total=" + this.total + ", update_time=" + this.update_time + ", views=" + this.views + ")";
        }
    }

    public TypeListEntity(List<C1034T> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        this.data = list;
        this.msg = str;
        this.status = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TypeListEntity copy$default(TypeListEntity typeListEntity, List list, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = typeListEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = typeListEntity.msg;
        }
        if ((i2 & 4) != 0) {
            i = typeListEntity.status;
        }
        return typeListEntity.copy(list, str, i);
    }

    public final List<C1034T> component1() {
        return this.data;
    }

    public final String component2() {
        return this.msg;
    }

    public final int component3() {
        return this.status;
    }

    public final TypeListEntity copy(List<C1034T> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, NotificationCompat.CATEGORY_MESSAGE);
        return new TypeListEntity(list, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeListEntity)) {
            return false;
        }
        TypeListEntity typeListEntity = (TypeListEntity) obj;
        return C1907tw.OooO00o(this.data, typeListEntity.data) && C1907tw.OooO00o(this.msg, typeListEntity.msg) && this.status == typeListEntity.status;
    }

    public final List<C1034T> getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<C1034T> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.msg;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode + i) * 31) + this.status;
    }

    public String toString() {
        return "TypeListEntity(data=" + this.data + ", msg=" + this.msg + ", status=" + this.status + ")";
    }
}
