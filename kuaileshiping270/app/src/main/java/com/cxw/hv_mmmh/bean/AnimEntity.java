package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class AnimEntity {
    public final Success success;

    /* loaded from: classes5.dex */
    public static final class Success {
        public final List<Base> category;

        /* renamed from: new  reason: not valid java name */
        public final BasePage f2191new;
        public final BasePage ranking;
        public final BasePage recommend;
        public final List<Anim> series;
        public final List<Base> type;

        /* loaded from: classes5.dex */
        public static final class Base {
            public final List<Anim> data;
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

            public Base(List<Anim> list, Info info) {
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

            public final List<Anim> component1() {
                return this.data;
            }

            public final Info component2() {
                return this.info;
            }

            public final Base copy(List<Anim> list, Info info) {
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

            public final List<Anim> getData() {
                return this.data;
            }

            public final Info getInfo() {
                return this.info;
            }

            public int hashCode() {
                List<Anim> list = this.data;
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
            public final List<Anim> data;
            public final int lastPage;
            public final int total;

            public BasePage(List<Anim> list, int i, int i2) {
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

            public final List<Anim> component1() {
                return this.data;
            }

            public final int component2() {
                return this.lastPage;
            }

            public final int component3() {
                return this.total;
            }

            public final BasePage copy(List<Anim> list, int i, int i2) {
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

            public final List<Anim> getData() {
                return this.data;
            }

            public final int getLastPage() {
                return this.lastPage;
            }

            public final int getTotal() {
                return this.total;
            }

            public int hashCode() {
                List<Anim> list = this.data;
                return ((((list != null ? list.hashCode() : 0) * 31) + this.lastPage) * 31) + this.total;
            }

            public String toString() {
                return "BasePage(data=" + this.data + ", lastPage=" + this.lastPage + ", total=" + this.total + ")";
            }
        }

        public Success(BasePage basePage, List<Anim> list, BasePage basePage2, BasePage basePage3, List<Base> list2, List<Base> list3) {
            C1907tw.OooO0o0(basePage, "new");
            C1907tw.OooO0o0(list, "series");
            C1907tw.OooO0o0(basePage2, "recommend");
            C1907tw.OooO0o0(basePage3, "ranking");
            C1907tw.OooO0o0(list2, "type");
            C1907tw.OooO0o0(list3, "category");
            this.f2191new = basePage;
            this.series = list;
            this.recommend = basePage2;
            this.ranking = basePage3;
            this.type = list2;
            this.category = list3;
        }

        public static /* synthetic */ Success copy$default(Success success, BasePage basePage, List list, BasePage basePage2, BasePage basePage3, List list2, List list3, int i, Object obj) {
            if ((i & 1) != 0) {
                basePage = success.f2191new;
            }
            List<Anim> list4 = list;
            if ((i & 2) != 0) {
                list4 = success.series;
            }
            List list5 = list4;
            if ((i & 4) != 0) {
                basePage2 = success.recommend;
            }
            BasePage basePage4 = basePage2;
            if ((i & 8) != 0) {
                basePage3 = success.ranking;
            }
            BasePage basePage5 = basePage3;
            List<Base> list6 = list2;
            if ((i & 16) != 0) {
                list6 = success.type;
            }
            List list7 = list6;
            List<Base> list8 = list3;
            if ((i & 32) != 0) {
                list8 = success.category;
            }
            return success.copy(basePage, list5, basePage4, basePage5, list7, list8);
        }

        public final BasePage component1() {
            return this.f2191new;
        }

        public final List<Anim> component2() {
            return this.series;
        }

        public final BasePage component3() {
            return this.recommend;
        }

        public final BasePage component4() {
            return this.ranking;
        }

        public final List<Base> component5() {
            return this.type;
        }

        public final List<Base> component6() {
            return this.category;
        }

        public final Success copy(BasePage basePage, List<Anim> list, BasePage basePage2, BasePage basePage3, List<Base> list2, List<Base> list3) {
            C1907tw.OooO0o0(basePage, "new");
            C1907tw.OooO0o0(list, "series");
            C1907tw.OooO0o0(basePage2, "recommend");
            C1907tw.OooO0o0(basePage3, "ranking");
            C1907tw.OooO0o0(list2, "type");
            C1907tw.OooO0o0(list3, "category");
            return new Success(basePage, list, basePage2, basePage3, list2, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return C1907tw.OooO00o(this.f2191new, success.f2191new) && C1907tw.OooO00o(this.series, success.series) && C1907tw.OooO00o(this.recommend, success.recommend) && C1907tw.OooO00o(this.ranking, success.ranking) && C1907tw.OooO00o(this.type, success.type) && C1907tw.OooO00o(this.category, success.category);
        }

        public final List<Base> getCategory() {
            return this.category;
        }

        public final BasePage getNew() {
            return this.f2191new;
        }

        public final BasePage getRanking() {
            return this.ranking;
        }

        public final BasePage getRecommend() {
            return this.recommend;
        }

        public final List<Anim> getSeries() {
            return this.series;
        }

        public final List<Base> getType() {
            return this.type;
        }

        public int hashCode() {
            BasePage basePage = this.f2191new;
            int i = 0;
            int hashCode = (basePage != null ? basePage.hashCode() : 0) * 31;
            List<Anim> list = this.series;
            int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
            BasePage basePage2 = this.recommend;
            int hashCode3 = (hashCode2 + (basePage2 != null ? basePage2.hashCode() : 0)) * 31;
            BasePage basePage3 = this.ranking;
            int hashCode4 = (hashCode3 + (basePage3 != null ? basePage3.hashCode() : 0)) * 31;
            List<Base> list2 = this.type;
            int hashCode5 = (hashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31;
            List<Base> list3 = this.category;
            if (list3 != null) {
                i = list3.hashCode();
            }
            return hashCode5 + i;
        }

        public String toString() {
            return "Success(new=" + this.f2191new + ", series=" + this.series + ", recommend=" + this.recommend + ", ranking=" + this.ranking + ", type=" + this.type + ", category=" + this.category + ")";
        }
    }

    public AnimEntity(Success success) {
        C1907tw.OooO0o0(success, "success");
        this.success = success;
    }

    public static /* synthetic */ AnimEntity copy$default(AnimEntity animEntity, Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            success = animEntity.success;
        }
        return animEntity.copy(success);
    }

    public final Success component1() {
        return this.success;
    }

    public final AnimEntity copy(Success success) {
        C1907tw.OooO0o0(success, "success");
        return new AnimEntity(success);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof AnimEntity) && C1907tw.OooO00o(this.success, ((AnimEntity) obj).success);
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
        return "AnimEntity(success=" + this.success + ")";
    }
}
