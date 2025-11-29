package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class HomeNavEntity {
    public final List<Fixed> fixedList;
    public final List<Fixed> list;

    /* loaded from: classes6.dex */
    public static final class Fixed {
        public final int fixed;
        public final int is_show;
        public final String modular_uuid;
        public final String title;
        public final int weight;

        public Fixed() {
            this(0, 0, null, null, 0, 31, null);
        }

        public Fixed(int i, int i2, String str, String str2, int i3) {
            C1907tw.OooO0o0(str, "modular_uuid");
            C1907tw.OooO0o0(str2, "title");
            this.fixed = i;
            this.is_show = i2;
            this.modular_uuid = str;
            this.title = str2;
            this.weight = i3;
        }

        public static /* synthetic */ Fixed copy$default(Fixed fixed, int i, int i2, String str, String str2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = fixed.fixed;
            }
            if ((i4 & 2) != 0) {
                i2 = fixed.is_show;
            }
            int i5 = i2;
            if ((i4 & 4) != 0) {
                str = fixed.modular_uuid;
            }
            String str3 = str;
            if ((i4 & 8) != 0) {
                str2 = fixed.title;
            }
            String str4 = str2;
            if ((i4 & 16) != 0) {
                i3 = fixed.weight;
            }
            return fixed.copy(i, i5, str3, str4, i3);
        }

        public final int component1() {
            return this.fixed;
        }

        public final int component2() {
            return this.is_show;
        }

        public final String component3() {
            return this.modular_uuid;
        }

        public final String component4() {
            return this.title;
        }

        public final int component5() {
            return this.weight;
        }

        public final Fixed copy(int i, int i2, String str, String str2, int i3) {
            C1907tw.OooO0o0(str, "modular_uuid");
            C1907tw.OooO0o0(str2, "title");
            return new Fixed(i, i2, str, str2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Fixed)) {
                return false;
            }
            Fixed fixed = (Fixed) obj;
            return this.fixed == fixed.fixed && this.is_show == fixed.is_show && C1907tw.OooO00o(this.modular_uuid, fixed.modular_uuid) && C1907tw.OooO00o(this.title, fixed.title) && this.weight == fixed.weight;
        }

        public final int getFixed() {
            return this.fixed;
        }

        public final String getModular_uuid() {
            return this.modular_uuid;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getWeight() {
            return this.weight;
        }

        public int hashCode() {
            int i = ((this.fixed * 31) + this.is_show) * 31;
            String str = this.modular_uuid;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.title;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return ((hashCode + i2) * 31) + this.weight;
        }

        public final int is_show() {
            return this.is_show;
        }

        public String toString() {
            return "Fixed(fixed=" + this.fixed + ", is_show=" + this.is_show + ", modular_uuid=" + this.modular_uuid + ", title=" + this.title + ", weight=" + this.weight + ")";
        }

        public /* synthetic */ Fixed(int i, int i2, String str, String str2, int i3, int i4, C1728ow owVar) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? 0 : i3);
        }
    }

    public HomeNavEntity(List<Fixed> list, List<Fixed> list2) {
        C1907tw.OooO0o0(list, "fixedList");
        C1907tw.OooO0o0(list2, "list");
        this.fixedList = list;
        this.list = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeNavEntity copy$default(HomeNavEntity homeNavEntity, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = homeNavEntity.fixedList;
        }
        if ((i & 2) != 0) {
            list2 = homeNavEntity.list;
        }
        return homeNavEntity.copy(list, list2);
    }

    public final List<Fixed> component1() {
        return this.fixedList;
    }

    public final List<Fixed> component2() {
        return this.list;
    }

    public final HomeNavEntity copy(List<Fixed> list, List<Fixed> list2) {
        C1907tw.OooO0o0(list, "fixedList");
        C1907tw.OooO0o0(list2, "list");
        return new HomeNavEntity(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeNavEntity)) {
            return false;
        }
        HomeNavEntity homeNavEntity = (HomeNavEntity) obj;
        return C1907tw.OooO00o(this.fixedList, homeNavEntity.fixedList) && C1907tw.OooO00o(this.list, homeNavEntity.list);
    }

    public final List<Fixed> getFixedList() {
        return this.fixedList;
    }

    public final List<Fixed> getList() {
        return this.list;
    }

    public int hashCode() {
        List<Fixed> list = this.fixedList;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<Fixed> list2 = this.list;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "HomeNavEntity(fixedList=" + this.fixedList + ", list=" + this.list + ")";
    }
}
