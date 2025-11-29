package com.cxw.hv_xz.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class HomeNavEntity {
    public final List<Group> groups;
    public final int lower;
    public final int total;
    public final int upper;

    /* loaded from: classes5.dex */
    public static final class Group {
        public final String createdAt;

        /* renamed from: id */
        public final int f1030id;
        public final String name;
        public final int order;
        public final String updatedAt;

        public Group(String str, int i, String str2, int i2, String str3) {
            C1907tw.OooO0o0(str, "createdAt");
            C1907tw.OooO0o0(str2, "name");
            C1907tw.OooO0o0(str3, "updatedAt");
            this.createdAt = str;
            this.f1030id = i;
            this.name = str2;
            this.order = i2;
            this.updatedAt = str3;
        }

        public static /* synthetic */ Group copy$default(Group group, String str, int i, String str2, int i2, String str3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = group.createdAt;
            }
            if ((i3 & 2) != 0) {
                i = group.f1030id;
            }
            int i4 = i;
            if ((i3 & 4) != 0) {
                str2 = group.name;
            }
            String str4 = str2;
            if ((i3 & 8) != 0) {
                i2 = group.order;
            }
            int i5 = i2;
            if ((i3 & 16) != 0) {
                str3 = group.updatedAt;
            }
            return group.copy(str, i4, str4, i5, str3);
        }

        public final String component1() {
            return this.createdAt;
        }

        public final int component2() {
            return this.f1030id;
        }

        public final String component3() {
            return this.name;
        }

        public final int component4() {
            return this.order;
        }

        public final String component5() {
            return this.updatedAt;
        }

        public final Group copy(String str, int i, String str2, int i2, String str3) {
            C1907tw.OooO0o0(str, "createdAt");
            C1907tw.OooO0o0(str2, "name");
            C1907tw.OooO0o0(str3, "updatedAt");
            return new Group(str, i, str2, i2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Group)) {
                return false;
            }
            Group group = (Group) obj;
            return C1907tw.OooO00o(this.createdAt, group.createdAt) && this.f1030id == group.f1030id && C1907tw.OooO00o(this.name, group.name) && this.order == group.order && C1907tw.OooO00o(this.updatedAt, group.updatedAt);
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final int getId() {
            return this.f1030id;
        }

        public final String getName() {
            return this.name;
        }

        public final int getOrder() {
            return this.order;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public int hashCode() {
            String str = this.createdAt;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f1030id) * 31;
            String str2 = this.name;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.order) * 31;
            String str3 = this.updatedAt;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "Group(createdAt=" + this.createdAt + ", id=" + this.f1030id + ", name=" + this.name + ", order=" + this.order + ", updatedAt=" + this.updatedAt + ")";
        }
    }

    public HomeNavEntity(List<Group> list, int i, int i2, int i3) {
        C1907tw.OooO0o0(list, "groups");
        this.groups = list;
        this.lower = i;
        this.total = i2;
        this.upper = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeNavEntity copy$default(HomeNavEntity homeNavEntity, List list, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = homeNavEntity.groups;
        }
        if ((i4 & 2) != 0) {
            i = homeNavEntity.lower;
        }
        if ((i4 & 4) != 0) {
            i2 = homeNavEntity.total;
        }
        if ((i4 & 8) != 0) {
            i3 = homeNavEntity.upper;
        }
        return homeNavEntity.copy(list, i, i2, i3);
    }

    public final List<Group> component1() {
        return this.groups;
    }

    public final int component2() {
        return this.lower;
    }

    public final int component3() {
        return this.total;
    }

    public final int component4() {
        return this.upper;
    }

    public final HomeNavEntity copy(List<Group> list, int i, int i2, int i3) {
        C1907tw.OooO0o0(list, "groups");
        return new HomeNavEntity(list, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeNavEntity)) {
            return false;
        }
        HomeNavEntity homeNavEntity = (HomeNavEntity) obj;
        return C1907tw.OooO00o(this.groups, homeNavEntity.groups) && this.lower == homeNavEntity.lower && this.total == homeNavEntity.total && this.upper == homeNavEntity.upper;
    }

    public final List<Group> getGroups() {
        return this.groups;
    }

    public final int getLower() {
        return this.lower;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getUpper() {
        return this.upper;
    }

    public int hashCode() {
        List<Group> list = this.groups;
        return ((((((list != null ? list.hashCode() : 0) * 31) + this.lower) * 31) + this.total) * 31) + this.upper;
    }

    public String toString() {
        return "HomeNavEntity(groups=" + this.groups + ", lower=" + this.lower + ", total=" + this.total + ", upper=" + this.upper + ")";
    }
}
