package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class FindEntity {
    public final List<OriGod> oriGod;
    public final Select select;
    public final Week week;

    /* loaded from: classes6.dex */
    public static final class OriGod {
        public final String author_img;
        public final String author_name;
        public final String author_uuid;
        public final String cover;
        public final int is_show;
        public final int video_num;

        public OriGod(String str, String str2, String str3, String str4, int i, int i2) {
            C1907tw.OooO0o0(str, "author_img");
            C1907tw.OooO0o0(str2, "author_name");
            C1907tw.OooO0o0(str3, "author_uuid");
            C1907tw.OooO0o0(str4, "cover");
            this.author_img = str;
            this.author_name = str2;
            this.author_uuid = str3;
            this.cover = str4;
            this.is_show = i;
            this.video_num = i2;
        }

        public static /* synthetic */ OriGod copy$default(OriGod oriGod, String str, String str2, String str3, String str4, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = oriGod.author_img;
            }
            if ((i3 & 2) != 0) {
                str2 = oriGod.author_name;
            }
            String str5 = str2;
            if ((i3 & 4) != 0) {
                str3 = oriGod.author_uuid;
            }
            String str6 = str3;
            if ((i3 & 8) != 0) {
                str4 = oriGod.cover;
            }
            String str7 = str4;
            if ((i3 & 16) != 0) {
                i = oriGod.is_show;
            }
            int i4 = i;
            if ((i3 & 32) != 0) {
                i2 = oriGod.video_num;
            }
            return oriGod.copy(str, str5, str6, str7, i4, i2);
        }

        public final String component1() {
            return this.author_img;
        }

        public final String component2() {
            return this.author_name;
        }

        public final String component3() {
            return this.author_uuid;
        }

        public final String component4() {
            return this.cover;
        }

        public final int component5() {
            return this.is_show;
        }

        public final int component6() {
            return this.video_num;
        }

        public final OriGod copy(String str, String str2, String str3, String str4, int i, int i2) {
            C1907tw.OooO0o0(str, "author_img");
            C1907tw.OooO0o0(str2, "author_name");
            C1907tw.OooO0o0(str3, "author_uuid");
            C1907tw.OooO0o0(str4, "cover");
            return new OriGod(str, str2, str3, str4, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OriGod)) {
                return false;
            }
            OriGod oriGod = (OriGod) obj;
            return C1907tw.OooO00o(this.author_img, oriGod.author_img) && C1907tw.OooO00o(this.author_name, oriGod.author_name) && C1907tw.OooO00o(this.author_uuid, oriGod.author_uuid) && C1907tw.OooO00o(this.cover, oriGod.cover) && this.is_show == oriGod.is_show && this.video_num == oriGod.video_num;
        }

        public final String getAuthor_img() {
            return this.author_img;
        }

        public final String getAuthor_name() {
            return this.author_name;
        }

        public final String getAuthor_uuid() {
            return this.author_uuid;
        }

        public final String getCover() {
            return this.cover;
        }

        public final int getVideo_num() {
            return this.video_num;
        }

        public int hashCode() {
            String str = this.author_img;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.author_name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.author_uuid;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.cover;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return ((((hashCode3 + i) * 31) + this.is_show) * 31) + this.video_num;
        }

        public final int is_show() {
            return this.is_show;
        }

        public String toString() {
            return "OriGod(author_img=" + this.author_img + ", author_name=" + this.author_name + ", author_uuid=" + this.author_uuid + ", cover=" + this.cover + ", is_show=" + this.is_show + ", video_num=" + this.video_num + ")";
        }
    }

    /* loaded from: classes6.dex */
    public static final class Select {
        public final int currentPage;
        public final int hasNextPage;
        public final List<C1036T> list;
        public final int totalPage;

        /* renamed from: com.cxw.hv_zlt.bean.FindEntity$Select$T */
        /* loaded from: classes6.dex */
        public static final class C1036T {
            public final String cover;
            public final int play_num;
            public final String select_uuid;
            public final String title;

            public C1036T(String str, int i, String str2, String str3) {
                C1907tw.OooO0o0(str, "cover");
                C1907tw.OooO0o0(str2, "select_uuid");
                C1907tw.OooO0o0(str3, "title");
                this.cover = str;
                this.play_num = i;
                this.select_uuid = str2;
                this.title = str3;
            }

            public static /* synthetic */ C1036T copy$default(C1036T t, String str, int i, String str2, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = t.cover;
                }
                if ((i2 & 2) != 0) {
                    i = t.play_num;
                }
                if ((i2 & 4) != 0) {
                    str2 = t.select_uuid;
                }
                if ((i2 & 8) != 0) {
                    str3 = t.title;
                }
                return t.copy(str, i, str2, str3);
            }

            public final String component1() {
                return this.cover;
            }

            public final int component2() {
                return this.play_num;
            }

            public final String component3() {
                return this.select_uuid;
            }

            public final String component4() {
                return this.title;
            }

            public final C1036T copy(String str, int i, String str2, String str3) {
                C1907tw.OooO0o0(str, "cover");
                C1907tw.OooO0o0(str2, "select_uuid");
                C1907tw.OooO0o0(str3, "title");
                return new C1036T(str, i, str2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1036T)) {
                    return false;
                }
                C1036T t = (C1036T) obj;
                return C1907tw.OooO00o(this.cover, t.cover) && this.play_num == t.play_num && C1907tw.OooO00o(this.select_uuid, t.select_uuid) && C1907tw.OooO00o(this.title, t.title);
            }

            public final String getCover() {
                return this.cover;
            }

            public final int getPlay_num() {
                return this.play_num;
            }

            public final String getSelect_uuid() {
                return this.select_uuid;
            }

            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                String str = this.cover;
                int i = 0;
                int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.play_num) * 31;
                String str2 = this.select_uuid;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.title;
                if (str3 != null) {
                    i = str3.hashCode();
                }
                return hashCode2 + i;
            }

            public String toString() {
                return "T(cover=" + this.cover + ", play_num=" + this.play_num + ", select_uuid=" + this.select_uuid + ", title=" + this.title + ")";
            }
        }

        public Select(int i, int i2, List<C1036T> list, int i3) {
            C1907tw.OooO0o0(list, "list");
            this.currentPage = i;
            this.hasNextPage = i2;
            this.list = list;
            this.totalPage = i3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Select copy$default(Select select, int i, int i2, List list, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = select.currentPage;
            }
            if ((i4 & 2) != 0) {
                i2 = select.hasNextPage;
            }
            if ((i4 & 4) != 0) {
                list = select.list;
            }
            if ((i4 & 8) != 0) {
                i3 = select.totalPage;
            }
            return select.copy(i, i2, list, i3);
        }

        public final int component1() {
            return this.currentPage;
        }

        public final int component2() {
            return this.hasNextPage;
        }

        public final List<C1036T> component3() {
            return this.list;
        }

        public final int component4() {
            return this.totalPage;
        }

        public final Select copy(int i, int i2, List<C1036T> list, int i3) {
            C1907tw.OooO0o0(list, "list");
            return new Select(i, i2, list, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Select)) {
                return false;
            }
            Select select = (Select) obj;
            return this.currentPage == select.currentPage && this.hasNextPage == select.hasNextPage && C1907tw.OooO00o(this.list, select.list) && this.totalPage == select.totalPage;
        }

        public final int getCurrentPage() {
            return this.currentPage;
        }

        public final int getHasNextPage() {
            return this.hasNextPage;
        }

        public final List<C1036T> getList() {
            return this.list;
        }

        public final int getTotalPage() {
            return this.totalPage;
        }

        public int hashCode() {
            int i = ((this.currentPage * 31) + this.hasNextPage) * 31;
            List<C1036T> list = this.list;
            return ((i + (list != null ? list.hashCode() : 0)) * 31) + this.totalPage;
        }

        public String toString() {
            return "Select(currentPage=" + this.currentPage + ", hasNextPage=" + this.hasNextPage + ", list=" + this.list + ", totalPage=" + this.totalPage + ")";
        }
    }

    /* loaded from: classes6.dex */
    public static final class Week {
        public final String category_uuid;
        public final String cover;
        public final int isall;
        public final String title;
        public final String week_uuid;

        public Week(String str, String str2, int i, String str3, String str4) {
            C1907tw.OooO0o0(str, "category_uuid");
            C1907tw.OooO0o0(str2, "cover");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "week_uuid");
            this.category_uuid = str;
            this.cover = str2;
            this.isall = i;
            this.title = str3;
            this.week_uuid = str4;
        }

        public static /* synthetic */ Week copy$default(Week week, String str, String str2, int i, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = week.category_uuid;
            }
            if ((i2 & 2) != 0) {
                str2 = week.cover;
            }
            String str5 = str2;
            if ((i2 & 4) != 0) {
                i = week.isall;
            }
            int i3 = i;
            if ((i2 & 8) != 0) {
                str3 = week.title;
            }
            String str6 = str3;
            if ((i2 & 16) != 0) {
                str4 = week.week_uuid;
            }
            return week.copy(str, str5, i3, str6, str4);
        }

        public final String component1() {
            return this.category_uuid;
        }

        public final String component2() {
            return this.cover;
        }

        public final int component3() {
            return this.isall;
        }

        public final String component4() {
            return this.title;
        }

        public final String component5() {
            return this.week_uuid;
        }

        public final Week copy(String str, String str2, int i, String str3, String str4) {
            C1907tw.OooO0o0(str, "category_uuid");
            C1907tw.OooO0o0(str2, "cover");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "week_uuid");
            return new Week(str, str2, i, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Week)) {
                return false;
            }
            Week week = (Week) obj;
            return C1907tw.OooO00o(this.category_uuid, week.category_uuid) && C1907tw.OooO00o(this.cover, week.cover) && this.isall == week.isall && C1907tw.OooO00o(this.title, week.title) && C1907tw.OooO00o(this.week_uuid, week.week_uuid);
        }

        public final String getCategory_uuid() {
            return this.category_uuid;
        }

        public final String getCover() {
            return this.cover;
        }

        public final int getIsall() {
            return this.isall;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getWeek_uuid() {
            return this.week_uuid;
        }

        public int hashCode() {
            String str = this.category_uuid;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.cover;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.isall) * 31;
            String str3 = this.title;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.week_uuid;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "Week(category_uuid=" + this.category_uuid + ", cover=" + this.cover + ", isall=" + this.isall + ", title=" + this.title + ", week_uuid=" + this.week_uuid + ")";
        }
    }

    public FindEntity(List<OriGod> list, Select select, Week week) {
        C1907tw.OooO0o0(list, "oriGod");
        C1907tw.OooO0o0(select, "select");
        C1907tw.OooO0o0(week, "week");
        this.oriGod = list;
        this.select = select;
        this.week = week;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FindEntity copy$default(FindEntity findEntity, List list, Select select, Week week, int i, Object obj) {
        if ((i & 1) != 0) {
            list = findEntity.oriGod;
        }
        if ((i & 2) != 0) {
            select = findEntity.select;
        }
        if ((i & 4) != 0) {
            week = findEntity.week;
        }
        return findEntity.copy(list, select, week);
    }

    public final List<OriGod> component1() {
        return this.oriGod;
    }

    public final Select component2() {
        return this.select;
    }

    public final Week component3() {
        return this.week;
    }

    public final FindEntity copy(List<OriGod> list, Select select, Week week) {
        C1907tw.OooO0o0(list, "oriGod");
        C1907tw.OooO0o0(select, "select");
        C1907tw.OooO0o0(week, "week");
        return new FindEntity(list, select, week);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FindEntity)) {
            return false;
        }
        FindEntity findEntity = (FindEntity) obj;
        return C1907tw.OooO00o(this.oriGod, findEntity.oriGod) && C1907tw.OooO00o(this.select, findEntity.select) && C1907tw.OooO00o(this.week, findEntity.week);
    }

    public final List<OriGod> getOriGod() {
        return this.oriGod;
    }

    public final Select getSelect() {
        return this.select;
    }

    public final Week getWeek() {
        return this.week;
    }

    public int hashCode() {
        List<OriGod> list = this.oriGod;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        Select select = this.select;
        int hashCode2 = (hashCode + (select != null ? select.hashCode() : 0)) * 31;
        Week week = this.week;
        if (week != null) {
            i = week.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "FindEntity(oriGod=" + this.oriGod + ", select=" + this.select + ", week=" + this.week + ")";
    }
}
