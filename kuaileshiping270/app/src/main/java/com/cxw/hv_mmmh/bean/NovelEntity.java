package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class NovelEntity {
    public final Success success;

    /* loaded from: classes5.dex */
    public static final class Success {
        public final List<Category> category;

        /* renamed from: new  reason: not valid java name */
        public final BasePage f2193new;
        public final BasePage ranking;
        public final BasePage recommend;

        /* loaded from: classes5.dex */
        public static final class BasePage {
            public final List<Novel> data;
            public final int lastPage;
            public final int total;

            public BasePage(List<Novel> list, int i, int i2) {
                C1907tw.OooO0o0(list, "data");
                this.data = list;
                this.lastPage = i;
                this.total = i2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ BasePage copy$default(BasePage basePage, List list, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    list = basePage.data;
                }
                if ((i3 & 2) != 0) {
                    i = basePage.lastPage;
                }
                if ((i3 & 4) != 0) {
                    i2 = basePage.total;
                }
                return basePage.copy(list, i, i2);
            }

            public final List<Novel> component1() {
                return this.data;
            }

            public final int component2() {
                return this.lastPage;
            }

            public final int component3() {
                return this.total;
            }

            public final BasePage copy(List<Novel> list, int i, int i2) {
                C1907tw.OooO0o0(list, "data");
                return new BasePage(list, i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BasePage)) {
                    return false;
                }
                BasePage basePage = (BasePage) obj;
                return C1907tw.OooO00o(this.data, basePage.data) && this.lastPage == basePage.lastPage && this.total == basePage.total;
            }

            public final List<Novel> getData() {
                return this.data;
            }

            public final int getLastPage() {
                return this.lastPage;
            }

            public final int getTotal() {
                return this.total;
            }

            public int hashCode() {
                List<Novel> list = this.data;
                return ((((list != null ? list.hashCode() : 0) * 31) + this.lastPage) * 31) + this.total;
            }

            public String toString() {
                return "BasePage(data=" + this.data + ", lastPage=" + this.lastPage + ", total=" + this.total + ")";
            }
        }

        /* loaded from: classes5.dex */
        public static final class Category {
            public final List<Novel> data;
            public final Info info;

            /* loaded from: classes5.dex */
            public static final class Info {
                public final String name;
                public final String tag;

                public Info(String str, String str2) {
                    C1907tw.OooO0o0(str, "name");
                    C1907tw.OooO0o0(str2, "tag");
                    this.name = str;
                    this.tag = str2;
                }

                public static /* synthetic */ Info copy$default(Info info, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = info.name;
                    }
                    if ((i & 2) != 0) {
                        str2 = info.tag;
                    }
                    return info.copy(str, str2);
                }

                public final String component1() {
                    return this.name;
                }

                public final String component2() {
                    return this.tag;
                }

                public final Info copy(String str, String str2) {
                    C1907tw.OooO0o0(str, "name");
                    C1907tw.OooO0o0(str2, "tag");
                    return new Info(str, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Info)) {
                        return false;
                    }
                    Info info = (Info) obj;
                    return C1907tw.OooO00o(this.name, info.name) && C1907tw.OooO00o(this.tag, info.tag);
                }

                public final String getName() {
                    return this.name;
                }

                public final String getTag() {
                    return this.tag;
                }

                public int hashCode() {
                    String str = this.name;
                    int i = 0;
                    int hashCode = (str != null ? str.hashCode() : 0) * 31;
                    String str2 = this.tag;
                    if (str2 != null) {
                        i = str2.hashCode();
                    }
                    return hashCode + i;
                }

                public String toString() {
                    return "Info(name=" + this.name + ", tag=" + this.tag + ")";
                }
            }

            public Category(List<Novel> list, Info info) {
                C1907tw.OooO0o0(list, "data");
                C1907tw.OooO0o0(info, "info");
                this.data = list;
                this.info = info;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Category copy$default(Category category, List list, Info info, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = category.data;
                }
                if ((i & 2) != 0) {
                    info = category.info;
                }
                return category.copy(list, info);
            }

            public final List<Novel> component1() {
                return this.data;
            }

            public final Info component2() {
                return this.info;
            }

            public final Category copy(List<Novel> list, Info info) {
                C1907tw.OooO0o0(list, "data");
                C1907tw.OooO0o0(info, "info");
                return new Category(list, info);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Category)) {
                    return false;
                }
                Category category = (Category) obj;
                return C1907tw.OooO00o(this.data, category.data) && C1907tw.OooO00o(this.info, category.info);
            }

            public final List<Novel> getData() {
                return this.data;
            }

            public final Info getInfo() {
                return this.info;
            }

            public int hashCode() {
                List<Novel> list = this.data;
                int i = 0;
                int hashCode = (list != null ? list.hashCode() : 0) * 31;
                Info info = this.info;
                if (info != null) {
                    i = info.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Category(data=" + this.data + ", info=" + this.info + ")";
            }
        }

        public Success(List<Category> list, BasePage basePage, BasePage basePage2, BasePage basePage3) {
            C1907tw.OooO0o0(list, "category");
            C1907tw.OooO0o0(basePage, "new");
            C1907tw.OooO0o0(basePage2, "ranking");
            C1907tw.OooO0o0(basePage3, "recommend");
            this.category = list;
            this.f2193new = basePage;
            this.ranking = basePage2;
            this.recommend = basePage3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, BasePage basePage, BasePage basePage2, BasePage basePage3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = success.category;
            }
            if ((i & 2) != 0) {
                basePage = success.f2193new;
            }
            if ((i & 4) != 0) {
                basePage2 = success.ranking;
            }
            if ((i & 8) != 0) {
                basePage3 = success.recommend;
            }
            return success.copy(list, basePage, basePage2, basePage3);
        }

        public final List<Category> component1() {
            return this.category;
        }

        public final BasePage component2() {
            return this.f2193new;
        }

        public final BasePage component3() {
            return this.ranking;
        }

        public final BasePage component4() {
            return this.recommend;
        }

        public final Success copy(List<Category> list, BasePage basePage, BasePage basePage2, BasePage basePage3) {
            C1907tw.OooO0o0(list, "category");
            C1907tw.OooO0o0(basePage, "new");
            C1907tw.OooO0o0(basePage2, "ranking");
            C1907tw.OooO0o0(basePage3, "recommend");
            return new Success(list, basePage, basePage2, basePage3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return C1907tw.OooO00o(this.category, success.category) && C1907tw.OooO00o(this.f2193new, success.f2193new) && C1907tw.OooO00o(this.ranking, success.ranking) && C1907tw.OooO00o(this.recommend, success.recommend);
        }

        public final List<Category> getCategory() {
            return this.category;
        }

        public final BasePage getNew() {
            return this.f2193new;
        }

        public final BasePage getRanking() {
            return this.ranking;
        }

        public final BasePage getRecommend() {
            return this.recommend;
        }

        public int hashCode() {
            List<Category> list = this.category;
            int i = 0;
            int hashCode = (list != null ? list.hashCode() : 0) * 31;
            BasePage basePage = this.f2193new;
            int hashCode2 = (hashCode + (basePage != null ? basePage.hashCode() : 0)) * 31;
            BasePage basePage2 = this.ranking;
            int hashCode3 = (hashCode2 + (basePage2 != null ? basePage2.hashCode() : 0)) * 31;
            BasePage basePage3 = this.recommend;
            if (basePage3 != null) {
                i = basePage3.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "Success(category=" + this.category + ", new=" + this.f2193new + ", ranking=" + this.ranking + ", recommend=" + this.recommend + ")";
        }
    }

    public NovelEntity(Success success) {
        C1907tw.OooO0o0(success, "success");
        this.success = success;
    }

    public static /* synthetic */ NovelEntity copy$default(NovelEntity novelEntity, Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            success = novelEntity.success;
        }
        return novelEntity.copy(success);
    }

    public final Success component1() {
        return this.success;
    }

    public final NovelEntity copy(Success success) {
        C1907tw.OooO0o0(success, "success");
        return new NovelEntity(success);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof NovelEntity) && C1907tw.OooO00o(this.success, ((NovelEntity) obj).success);
        }
        return true;
    }

    public final Success getSuccess() {
        return this.success;
    }

    public int hashCode() {
        Success success = this.success;
        if (success != null) {
            return success.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "NovelEntity(success=" + this.success + ")";
    }
}
