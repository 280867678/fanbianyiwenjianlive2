package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes7.dex */
public final class ColumnBean {
    public final List<Actor> actor;
    public final List<Column> column;
    public final List<Special> special;

    /* loaded from: classes7.dex */
    public static final class Actor {
        public final String actor_bwh;
        public final String actor_cup;
        public final int actor_film;
        public final String actor_head;
        public final int actor_id;
        public final String actor_intro;
        public final String actor_name;
        public final List<Video> fvod;
        public final int pageNum;
        public final int pageSize;

        public Actor(String str, String str2, int i, String str3, int i2, String str4, String str5, List<Video> list, int i3, int i4) {
            C1907tw.OooO0o0(str, "actor_bwh");
            C1907tw.OooO0o0(str2, "actor_cup");
            C1907tw.OooO0o0(str3, "actor_head");
            C1907tw.OooO0o0(str4, "actor_intro");
            C1907tw.OooO0o0(str5, "actor_name");
            C1907tw.OooO0o0(list, "fvod");
            this.actor_bwh = str;
            this.actor_cup = str2;
            this.actor_film = i;
            this.actor_head = str3;
            this.actor_id = i2;
            this.actor_intro = str4;
            this.actor_name = str5;
            this.fvod = list;
            this.pageNum = i3;
            this.pageSize = i4;
        }

        public final String component1() {
            return this.actor_bwh;
        }

        public final int component10() {
            return this.pageSize;
        }

        public final String component2() {
            return this.actor_cup;
        }

        public final int component3() {
            return this.actor_film;
        }

        public final String component4() {
            return this.actor_head;
        }

        public final int component5() {
            return this.actor_id;
        }

        public final String component6() {
            return this.actor_intro;
        }

        public final String component7() {
            return this.actor_name;
        }

        public final List<Video> component8() {
            return this.fvod;
        }

        public final int component9() {
            return this.pageNum;
        }

        public final Actor copy(String str, String str2, int i, String str3, int i2, String str4, String str5, List<Video> list, int i3, int i4) {
            C1907tw.OooO0o0(str, "actor_bwh");
            C1907tw.OooO0o0(str2, "actor_cup");
            C1907tw.OooO0o0(str3, "actor_head");
            C1907tw.OooO0o0(str4, "actor_intro");
            C1907tw.OooO0o0(str5, "actor_name");
            C1907tw.OooO0o0(list, "fvod");
            return new Actor(str, str2, i, str3, i2, str4, str5, list, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Actor)) {
                return false;
            }
            Actor actor = (Actor) obj;
            return C1907tw.OooO00o(this.actor_bwh, actor.actor_bwh) && C1907tw.OooO00o(this.actor_cup, actor.actor_cup) && this.actor_film == actor.actor_film && C1907tw.OooO00o(this.actor_head, actor.actor_head) && this.actor_id == actor.actor_id && C1907tw.OooO00o(this.actor_intro, actor.actor_intro) && C1907tw.OooO00o(this.actor_name, actor.actor_name) && C1907tw.OooO00o(this.fvod, actor.fvod) && this.pageNum == actor.pageNum && this.pageSize == actor.pageSize;
        }

        public final String getActor_bwh() {
            return this.actor_bwh;
        }

        public final String getActor_cup() {
            return this.actor_cup;
        }

        public final int getActor_film() {
            return this.actor_film;
        }

        public final String getActor_head() {
            return this.actor_head;
        }

        public final int getActor_id() {
            return this.actor_id;
        }

        public final String getActor_intro() {
            return this.actor_intro;
        }

        public final String getActor_name() {
            return this.actor_name;
        }

        public final List<Video> getFvod() {
            return this.fvod;
        }

        public final int getPageNum() {
            return this.pageNum;
        }

        public final int getPageSize() {
            return this.pageSize;
        }

        public int hashCode() {
            String str = this.actor_bwh;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.actor_cup;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.actor_film) * 31;
            String str3 = this.actor_head;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.actor_id) * 31;
            String str4 = this.actor_intro;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.actor_name;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            List<Video> list = this.fvod;
            if (list != null) {
                i = list.hashCode();
            }
            return ((((hashCode5 + i) * 31) + this.pageNum) * 31) + this.pageSize;
        }

        public String toString() {
            return "Actor(actor_bwh=" + this.actor_bwh + ", actor_cup=" + this.actor_cup + ", actor_film=" + this.actor_film + ", actor_head=" + this.actor_head + ", actor_id=" + this.actor_id + ", actor_intro=" + this.actor_intro + ", actor_name=" + this.actor_name + ", fvod=" + this.fvod + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ")";
        }
    }

    /* loaded from: classes7.dex */
    public static final class Column {
        public final int special_addtime;
        public final String special_banner;
        public final int special_cid;
        public final String special_content;
        public final int special_id;
        public final String special_logo;
        public final String special_name;

        public Column(int i, String str, int i2, String str2, int i3, String str3, String str4) {
            C1907tw.OooO0o0(str, "special_banner");
            C1907tw.OooO0o0(str2, "special_content");
            C1907tw.OooO0o0(str3, "special_logo");
            C1907tw.OooO0o0(str4, "special_name");
            this.special_addtime = i;
            this.special_banner = str;
            this.special_cid = i2;
            this.special_content = str2;
            this.special_id = i3;
            this.special_logo = str3;
            this.special_name = str4;
        }

        public static /* synthetic */ Column copy$default(Column column, int i, String str, int i2, String str2, int i3, String str3, String str4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = column.special_addtime;
            }
            if ((i4 & 2) != 0) {
                str = column.special_banner;
            }
            String str5 = str;
            if ((i4 & 4) != 0) {
                i2 = column.special_cid;
            }
            int i5 = i2;
            if ((i4 & 8) != 0) {
                str2 = column.special_content;
            }
            String str6 = str2;
            if ((i4 & 16) != 0) {
                i3 = column.special_id;
            }
            int i6 = i3;
            if ((i4 & 32) != 0) {
                str3 = column.special_logo;
            }
            String str7 = str3;
            if ((i4 & 64) != 0) {
                str4 = column.special_name;
            }
            return column.copy(i, str5, i5, str6, i6, str7, str4);
        }

        public final int component1() {
            return this.special_addtime;
        }

        public final String component2() {
            return this.special_banner;
        }

        public final int component3() {
            return this.special_cid;
        }

        public final String component4() {
            return this.special_content;
        }

        public final int component5() {
            return this.special_id;
        }

        public final String component6() {
            return this.special_logo;
        }

        public final String component7() {
            return this.special_name;
        }

        public final Column copy(int i, String str, int i2, String str2, int i3, String str3, String str4) {
            C1907tw.OooO0o0(str, "special_banner");
            C1907tw.OooO0o0(str2, "special_content");
            C1907tw.OooO0o0(str3, "special_logo");
            C1907tw.OooO0o0(str4, "special_name");
            return new Column(i, str, i2, str2, i3, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Column)) {
                return false;
            }
            Column column = (Column) obj;
            return this.special_addtime == column.special_addtime && C1907tw.OooO00o(this.special_banner, column.special_banner) && this.special_cid == column.special_cid && C1907tw.OooO00o(this.special_content, column.special_content) && this.special_id == column.special_id && C1907tw.OooO00o(this.special_logo, column.special_logo) && C1907tw.OooO00o(this.special_name, column.special_name);
        }

        public final int getSpecial_addtime() {
            return this.special_addtime;
        }

        public final String getSpecial_banner() {
            return this.special_banner;
        }

        public final int getSpecial_cid() {
            return this.special_cid;
        }

        public final String getSpecial_content() {
            return this.special_content;
        }

        public final int getSpecial_id() {
            return this.special_id;
        }

        public final String getSpecial_logo() {
            return this.special_logo;
        }

        public final String getSpecial_name() {
            return this.special_name;
        }

        public int hashCode() {
            int i = this.special_addtime * 31;
            String str = this.special_banner;
            int i2 = 0;
            int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.special_cid) * 31;
            String str2 = this.special_content;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.special_id) * 31;
            String str3 = this.special_logo;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.special_name;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return hashCode3 + i2;
        }

        public String toString() {
            return "Column(special_addtime=" + this.special_addtime + ", special_banner=" + this.special_banner + ", special_cid=" + this.special_cid + ", special_content=" + this.special_content + ", special_id=" + this.special_id + ", special_logo=" + this.special_logo + ", special_name=" + this.special_name + ")";
        }
    }

    /* loaded from: classes7.dex */
    public static final class Special {
        public final int special_addtime;
        public final String special_banner;
        public final int special_cid;
        public final String special_content;
        public final int special_id;
        public final String special_logo;
        public final String special_name;

        public Special(int i, String str, int i2, String str2, int i3, String str3, String str4) {
            C1907tw.OooO0o0(str, "special_banner");
            C1907tw.OooO0o0(str2, "special_content");
            C1907tw.OooO0o0(str3, "special_logo");
            C1907tw.OooO0o0(str4, "special_name");
            this.special_addtime = i;
            this.special_banner = str;
            this.special_cid = i2;
            this.special_content = str2;
            this.special_id = i3;
            this.special_logo = str3;
            this.special_name = str4;
        }

        public static /* synthetic */ Special copy$default(Special special, int i, String str, int i2, String str2, int i3, String str3, String str4, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = special.special_addtime;
            }
            if ((i4 & 2) != 0) {
                str = special.special_banner;
            }
            String str5 = str;
            if ((i4 & 4) != 0) {
                i2 = special.special_cid;
            }
            int i5 = i2;
            if ((i4 & 8) != 0) {
                str2 = special.special_content;
            }
            String str6 = str2;
            if ((i4 & 16) != 0) {
                i3 = special.special_id;
            }
            int i6 = i3;
            if ((i4 & 32) != 0) {
                str3 = special.special_logo;
            }
            String str7 = str3;
            if ((i4 & 64) != 0) {
                str4 = special.special_name;
            }
            return special.copy(i, str5, i5, str6, i6, str7, str4);
        }

        public final int component1() {
            return this.special_addtime;
        }

        public final String component2() {
            return this.special_banner;
        }

        public final int component3() {
            return this.special_cid;
        }

        public final String component4() {
            return this.special_content;
        }

        public final int component5() {
            return this.special_id;
        }

        public final String component6() {
            return this.special_logo;
        }

        public final String component7() {
            return this.special_name;
        }

        public final Special copy(int i, String str, int i2, String str2, int i3, String str3, String str4) {
            C1907tw.OooO0o0(str, "special_banner");
            C1907tw.OooO0o0(str2, "special_content");
            C1907tw.OooO0o0(str3, "special_logo");
            C1907tw.OooO0o0(str4, "special_name");
            return new Special(i, str, i2, str2, i3, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Special)) {
                return false;
            }
            Special special = (Special) obj;
            return this.special_addtime == special.special_addtime && C1907tw.OooO00o(this.special_banner, special.special_banner) && this.special_cid == special.special_cid && C1907tw.OooO00o(this.special_content, special.special_content) && this.special_id == special.special_id && C1907tw.OooO00o(this.special_logo, special.special_logo) && C1907tw.OooO00o(this.special_name, special.special_name);
        }

        public final int getSpecial_addtime() {
            return this.special_addtime;
        }

        public final String getSpecial_banner() {
            return this.special_banner;
        }

        public final int getSpecial_cid() {
            return this.special_cid;
        }

        public final String getSpecial_content() {
            return this.special_content;
        }

        public final int getSpecial_id() {
            return this.special_id;
        }

        public final String getSpecial_logo() {
            return this.special_logo;
        }

        public final String getSpecial_name() {
            return this.special_name;
        }

        public int hashCode() {
            int i = this.special_addtime * 31;
            String str = this.special_banner;
            int i2 = 0;
            int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.special_cid) * 31;
            String str2 = this.special_content;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.special_id) * 31;
            String str3 = this.special_logo;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.special_name;
            if (str4 != null) {
                i2 = str4.hashCode();
            }
            return hashCode3 + i2;
        }

        public String toString() {
            return "Special(special_addtime=" + this.special_addtime + ", special_banner=" + this.special_banner + ", special_cid=" + this.special_cid + ", special_content=" + this.special_content + ", special_id=" + this.special_id + ", special_logo=" + this.special_logo + ", special_name=" + this.special_name + ")";
        }
    }

    public ColumnBean(List<Actor> list, List<Column> list2, List<Special> list3) {
        C1907tw.OooO0o0(list, "actor");
        C1907tw.OooO0o0(list2, "column");
        C1907tw.OooO0o0(list3, "special");
        this.actor = list;
        this.column = list2;
        this.special = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ColumnBean copy$default(ColumnBean columnBean, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = columnBean.actor;
        }
        if ((i & 2) != 0) {
            list2 = columnBean.column;
        }
        if ((i & 4) != 0) {
            list3 = columnBean.special;
        }
        return columnBean.copy(list, list2, list3);
    }

    public final List<Actor> component1() {
        return this.actor;
    }

    public final List<Column> component2() {
        return this.column;
    }

    public final List<Special> component3() {
        return this.special;
    }

    public final ColumnBean copy(List<Actor> list, List<Column> list2, List<Special> list3) {
        C1907tw.OooO0o0(list, "actor");
        C1907tw.OooO0o0(list2, "column");
        C1907tw.OooO0o0(list3, "special");
        return new ColumnBean(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColumnBean)) {
            return false;
        }
        ColumnBean columnBean = (ColumnBean) obj;
        return C1907tw.OooO00o(this.actor, columnBean.actor) && C1907tw.OooO00o(this.column, columnBean.column) && C1907tw.OooO00o(this.special, columnBean.special);
    }

    public final List<Actor> getActor() {
        return this.actor;
    }

    public final List<Column> getColumn() {
        return this.column;
    }

    public final List<Special> getSpecial() {
        return this.special;
    }

    public int hashCode() {
        List<Actor> list = this.actor;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<Column> list2 = this.column;
        int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<Special> list3 = this.special;
        if (list3 != null) {
            i = list3.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "ColumnBean(actor=" + this.actor + ", column=" + this.column + ", special=" + this.special + ")";
    }
}
