package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class NavEntity {
    public final Menus menus;

    /* loaded from: classes4.dex */
    public static final class Menus {
        public final List<Cover> cover;
        public final List<Uncover> uncover;

        /* loaded from: classes4.dex */
        public static final class Cover {
            public final int menu_id;
            public final String menu_name;

            public Cover(int i, String str) {
                C1907tw.OooO0o0(str, "menu_name");
                this.menu_id = i;
                this.menu_name = str;
            }

            public static /* synthetic */ Cover copy$default(Cover cover, int i, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = cover.menu_id;
                }
                if ((i2 & 2) != 0) {
                    str = cover.menu_name;
                }
                return cover.copy(i, str);
            }

            public final int component1() {
                return this.menu_id;
            }

            public final String component2() {
                return this.menu_name;
            }

            public final Cover copy(int i, String str) {
                C1907tw.OooO0o0(str, "menu_name");
                return new Cover(i, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Cover)) {
                    return false;
                }
                Cover cover = (Cover) obj;
                return this.menu_id == cover.menu_id && C1907tw.OooO00o(this.menu_name, cover.menu_name);
            }

            public final int getMenu_id() {
                return this.menu_id;
            }

            public final String getMenu_name() {
                return this.menu_name;
            }

            public int hashCode() {
                int i = this.menu_id * 31;
                String str = this.menu_name;
                return i + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "Cover(menu_id=" + this.menu_id + ", menu_name=" + this.menu_name + ")";
            }
        }

        /* loaded from: classes4.dex */
        public static final class Uncover {
            public final int menu_id;
            public final String menu_name;

            public Uncover(int i, String str) {
                C1907tw.OooO0o0(str, "menu_name");
                this.menu_id = i;
                this.menu_name = str;
            }

            public static /* synthetic */ Uncover copy$default(Uncover uncover, int i, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = uncover.menu_id;
                }
                if ((i2 & 2) != 0) {
                    str = uncover.menu_name;
                }
                return uncover.copy(i, str);
            }

            public final int component1() {
                return this.menu_id;
            }

            public final String component2() {
                return this.menu_name;
            }

            public final Uncover copy(int i, String str) {
                C1907tw.OooO0o0(str, "menu_name");
                return new Uncover(i, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Uncover)) {
                    return false;
                }
                Uncover uncover = (Uncover) obj;
                return this.menu_id == uncover.menu_id && C1907tw.OooO00o(this.menu_name, uncover.menu_name);
            }

            public final int getMenu_id() {
                return this.menu_id;
            }

            public final String getMenu_name() {
                return this.menu_name;
            }

            public int hashCode() {
                int i = this.menu_id * 31;
                String str = this.menu_name;
                return i + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "Uncover(menu_id=" + this.menu_id + ", menu_name=" + this.menu_name + ")";
            }
        }

        public Menus(List<Cover> list, List<Uncover> list2) {
            C1907tw.OooO0o0(list, "cover");
            C1907tw.OooO0o0(list2, "uncover");
            this.cover = list;
            this.uncover = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Menus copy$default(Menus menus, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = menus.cover;
            }
            if ((i & 2) != 0) {
                list2 = menus.uncover;
            }
            return menus.copy(list, list2);
        }

        public final List<Cover> component1() {
            return this.cover;
        }

        public final List<Uncover> component2() {
            return this.uncover;
        }

        public final Menus copy(List<Cover> list, List<Uncover> list2) {
            C1907tw.OooO0o0(list, "cover");
            C1907tw.OooO0o0(list2, "uncover");
            return new Menus(list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Menus)) {
                return false;
            }
            Menus menus = (Menus) obj;
            return C1907tw.OooO00o(this.cover, menus.cover) && C1907tw.OooO00o(this.uncover, menus.uncover);
        }

        public final List<Cover> getCover() {
            return this.cover;
        }

        public final List<Uncover> getUncover() {
            return this.uncover;
        }

        public int hashCode() {
            List<Cover> list = this.cover;
            int i = 0;
            int hashCode = (list != null ? list.hashCode() : 0) * 31;
            List<Uncover> list2 = this.uncover;
            if (list2 != null) {
                i = list2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "Menus(cover=" + this.cover + ", uncover=" + this.uncover + ")";
        }
    }

    public NavEntity(Menus menus) {
        C1907tw.OooO0o0(menus, "menus");
        this.menus = menus;
    }

    public static /* synthetic */ NavEntity copy$default(NavEntity navEntity, Menus menus, int i, Object obj) {
        if ((i & 1) != 0) {
            menus = navEntity.menus;
        }
        return navEntity.copy(menus);
    }

    public final Menus component1() {
        return this.menus;
    }

    public final NavEntity copy(Menus menus) {
        C1907tw.OooO0o0(menus, "menus");
        return new NavEntity(menus);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof NavEntity) && C1907tw.OooO00o(this.menus, ((NavEntity) obj).menus);
        }
        return true;
    }

    public final Menus getMenus() {
        return this.menus;
    }

    public int hashCode() {
        Menus menus = this.menus;
        if (menus != null) {
            return menus.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "NavEntity(menus=" + this.menus + ")";
    }
}
