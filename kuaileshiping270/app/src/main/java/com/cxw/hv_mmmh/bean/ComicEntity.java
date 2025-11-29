package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ComicEntity {
    public final Success success;

    /* loaded from: classes5.dex */
    public static final class Success {
        public final List<Base> category;
        public final BasePage korea_end;
        public final BasePage korea_serial;

        /* renamed from: new  reason: not valid java name */
        public final BasePage f2192new;
        public final BasePage ranking;
        public final BasePage recommend;
        public final List<Base> type;

        /* loaded from: classes5.dex */
        public static final class Base {
            public final List<Comic> data;
            public final Info info;

            /* loaded from: classes5.dex */
            public static final class Info {
                public final String name;
                public final int type;

                public Info(String str, int i) {
                    C1907tw.OooO0o0(str, "name");
                    this.name = str;
                    this.type = i;
                }

                public static /* synthetic */ Info copy$default(Info info, String str, int i, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        str = info.name;
                    }
                    if ((i2 & 2) != 0) {
                        i = info.type;
                    }
                    return info.copy(str, i);
                }

                public final String component1() {
                    return this.name;
                }

                public final int component2() {
                    return this.type;
                }

                public final Info copy(String str, int i) {
                    C1907tw.OooO0o0(str, "name");
                    return new Info(str, i);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Info)) {
                        return false;
                    }
                    Info info = (Info) obj;
                    return C1907tw.OooO00o(this.name, info.name) && this.type == info.type;
                }

                public final String getName() {
                    return this.name;
                }

                public final int getType() {
                    return this.type;
                }

                public int hashCode() {
                    String str = this.name;
                    return ((str != null ? str.hashCode() : 0) * 31) + this.type;
                }

                public String toString() {
                    return "Info(name=" + this.name + ", type=" + this.type + ")";
                }
            }

            public Base(List<Comic> list, Info info) {
                C1907tw.OooO0o0(list, "data");
                C1907tw.OooO0o0(info, "info");
                this.data = list;
                this.info = info;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Base copy$default(Base base, List list, Info info, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = base.data;
                }
                if ((i & 2) != 0) {
                    info = base.info;
                }
                return base.copy(list, info);
            }

            public final List<Comic> component1() {
                return this.data;
            }

            public final Info component2() {
                return this.info;
            }

            public final Base copy(List<Comic> list, Info info) {
                C1907tw.OooO0o0(list, "data");
                C1907tw.OooO0o0(info, "info");
                return new Base(list, info);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Base)) {
                    return false;
                }
                Base base = (Base) obj;
                return C1907tw.OooO00o(this.data, base.data) && C1907tw.OooO00o(this.info, base.info);
            }

            public final List<Comic> getData() {
                return this.data;
            }

            public final Info getInfo() {
                return this.info;
            }

            public int hashCode() {
                List<Comic> list = this.data;
                int i = 0;
                int hashCode = (list != null ? list.hashCode() : 0) * 31;
                Info info = this.info;
                if (info != null) {
                    i = info.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Base(data=" + this.data + ", info=" + this.info + ")";
            }
        }

        /* loaded from: classes5.dex */
        public static final class BasePage {
            public final List<Comic> data;
            public final int lastPage;
            public final int total;

            public BasePage(List<Comic> list, int i, int i2) {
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

            public final List<Comic> component1() {
                return this.data;
            }

            public final int component2() {
                return this.lastPage;
            }

            public final int component3() {
                return this.total;
            }

            public final BasePage copy(List<Comic> list, int i, int i2) {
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

            public final List<Comic> getData() {
                return this.data;
            }

            public final int getLastPage() {
                return this.lastPage;
            }

            public final int getTotal() {
                return this.total;
            }

            public int hashCode() {
                List<Comic> list = this.data;
                return ((((list != null ? list.hashCode() : 0) * 31) + this.lastPage) * 31) + this.total;
            }

            public String toString() {
                return "BasePage(data=" + this.data + ", lastPage=" + this.lastPage + ", total=" + this.total + ")";
            }
        }

        public Success(List<Base> list, List<Base> list2, BasePage basePage, BasePage basePage2, BasePage basePage3, BasePage basePage4, BasePage basePage5) {
            C1907tw.OooO0o0(list, "category");
            C1907tw.OooO0o0(list2, "type");
            C1907tw.OooO0o0(basePage, "new");
            C1907tw.OooO0o0(basePage2, "korea_serial");
            C1907tw.OooO0o0(basePage3, "korea_end");
            C1907tw.OooO0o0(basePage4, "ranking");
            C1907tw.OooO0o0(basePage5, "recommend");
            this.category = list;
            this.type = list2;
            this.f2192new = basePage;
            this.korea_serial = basePage2;
            this.korea_end = basePage3;
            this.ranking = basePage4;
            this.recommend = basePage5;
        }

        public static /* synthetic */ Success copy$default(Success success, List list, List list2, BasePage basePage, BasePage basePage2, BasePage basePage3, BasePage basePage4, BasePage basePage5, int i, Object obj) {
            List<Base> list3 = list;
            if ((i & 1) != 0) {
                list3 = success.category;
            }
            List<Base> list4 = list2;
            if ((i & 2) != 0) {
                list4 = success.type;
            }
            List list5 = list4;
            if ((i & 4) != 0) {
                basePage = success.f2192new;
            }
            BasePage basePage6 = basePage;
            if ((i & 8) != 0) {
                basePage2 = success.korea_serial;
            }
            BasePage basePage7 = basePage2;
            if ((i & 16) != 0) {
                basePage3 = success.korea_end;
            }
            BasePage basePage8 = basePage3;
            if ((i & 32) != 0) {
                basePage4 = success.ranking;
            }
            BasePage basePage9 = basePage4;
            if ((i & 64) != 0) {
                basePage5 = success.recommend;
            }
            return success.copy(list3, list5, basePage6, basePage7, basePage8, basePage9, basePage5);
        }

        public final List<Base> component1() {
            return this.category;
        }

        public final List<Base> component2() {
            return this.type;
        }

        public final BasePage component3() {
            return this.f2192new;
        }

        public final BasePage component4() {
            return this.korea_serial;
        }

        public final BasePage component5() {
            return this.korea_end;
        }

        public final BasePage component6() {
            return this.ranking;
        }

        public final BasePage component7() {
            return this.recommend;
        }

        public final Success copy(List<Base> list, List<Base> list2, BasePage basePage, BasePage basePage2, BasePage basePage3, BasePage basePage4, BasePage basePage5) {
            C1907tw.OooO0o0(list, "category");
            C1907tw.OooO0o0(list2, "type");
            C1907tw.OooO0o0(basePage, "new");
            C1907tw.OooO0o0(basePage2, "korea_serial");
            C1907tw.OooO0o0(basePage3, "korea_end");
            C1907tw.OooO0o0(basePage4, "ranking");
            C1907tw.OooO0o0(basePage5, "recommend");
            return new Success(list, list2, basePage, basePage2, basePage3, basePage4, basePage5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return C1907tw.OooO00o(this.category, success.category) && C1907tw.OooO00o(this.type, success.type) && C1907tw.OooO00o(this.f2192new, success.f2192new) && C1907tw.OooO00o(this.korea_serial, success.korea_serial) && C1907tw.OooO00o(this.korea_end, success.korea_end) && C1907tw.OooO00o(this.ranking, success.ranking) && C1907tw.OooO00o(this.recommend, success.recommend);
        }

        public final List<Base> getCategory() {
            return this.category;
        }

        public final BasePage getKorea_end() {
            return this.korea_end;
        }

        public final BasePage getKorea_serial() {
            return this.korea_serial;
        }

        public final BasePage getNew() {
            return this.f2192new;
        }

        public final BasePage getRanking() {
            return this.ranking;
        }

        public final BasePage getRecommend() {
            return this.recommend;
        }

        public final List<Base> getType() {
            return this.type;
        }

        public int hashCode() {
            List<Base> list = this.category;
            int i = 0;
            int hashCode = (list != null ? list.hashCode() : 0) * 31;
            List<Base> list2 = this.type;
            int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
            BasePage basePage = this.f2192new;
            int hashCode3 = (hashCode2 + (basePage != null ? basePage.hashCode() : 0)) * 31;
            BasePage basePage2 = this.korea_serial;
            int hashCode4 = (hashCode3 + (basePage2 != null ? basePage2.hashCode() : 0)) * 31;
            BasePage basePage3 = this.korea_end;
            int hashCode5 = (hashCode4 + (basePage3 != null ? basePage3.hashCode() : 0)) * 31;
            BasePage basePage4 = this.ranking;
            int hashCode6 = (hashCode5 + (basePage4 != null ? basePage4.hashCode() : 0)) * 31;
            BasePage basePage5 = this.recommend;
            if (basePage5 != null) {
                i = basePage5.hashCode();
            }
            return hashCode6 + i;
        }

        public String toString() {
            return "Success(category=" + this.category + ", type=" + this.type + ", new=" + this.f2192new + ", korea_serial=" + this.korea_serial + ", korea_end=" + this.korea_end + ", ranking=" + this.ranking + ", recommend=" + this.recommend + ")";
        }
    }

    public ComicEntity(Success success) {
        C1907tw.OooO0o0(success, "success");
        this.success = success;
    }

    public static /* synthetic */ ComicEntity copy$default(ComicEntity comicEntity, Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            success = comicEntity.success;
        }
        return comicEntity.copy(success);
    }

    public final Success component1() {
        return this.success;
    }

    public final ComicEntity copy(Success success) {
        C1907tw.OooO0o0(success, "success");
        return new ComicEntity(success);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ComicEntity) && C1907tw.OooO00o(this.success, ((ComicEntity) obj).success);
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
        return "ComicEntity(success=" + this.success + ")";
    }
}
