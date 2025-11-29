package com.cxw.hv_aq.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ClassifyListEntity extends ArrayList<C0981T> {

    /* renamed from: com.cxw.hv_aq.bean.ClassifyListEntity$T */
    /* loaded from: classes3.dex */
    public static final class C0981T {
        public final String createtime;
        public final String icon;

        /* renamed from: id */
        public final int f173id;
        public final String name;
        public final int pid;
        public final int sort;
        public final int status;
        public final int type;
        public final String updatetime;

        public C0981T(String str, String str2, int i, String str3, int i2, int i3, int i4, int i5, String str4) {
            C1907tw.OooO0o0(str, "createtime");
            C1907tw.OooO0o0(str2, "icon");
            C1907tw.OooO0o0(str3, "name");
            C1907tw.OooO0o0(str4, "updatetime");
            this.createtime = str;
            this.icon = str2;
            this.f173id = i;
            this.name = str3;
            this.pid = i2;
            this.sort = i3;
            this.status = i4;
            this.type = i5;
            this.updatetime = str4;
        }

        public final String component1() {
            return this.createtime;
        }

        public final String component2() {
            return this.icon;
        }

        public final int component3() {
            return this.f173id;
        }

        public final String component4() {
            return this.name;
        }

        public final int component5() {
            return this.pid;
        }

        public final int component6() {
            return this.sort;
        }

        public final int component7() {
            return this.status;
        }

        public final int component8() {
            return this.type;
        }

        public final String component9() {
            return this.updatetime;
        }

        public final C0981T copy(String str, String str2, int i, String str3, int i2, int i3, int i4, int i5, String str4) {
            C1907tw.OooO0o0(str, "createtime");
            C1907tw.OooO0o0(str2, "icon");
            C1907tw.OooO0o0(str3, "name");
            C1907tw.OooO0o0(str4, "updatetime");
            return new C0981T(str, str2, i, str3, i2, i3, i4, i5, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0981T)) {
                return false;
            }
            C0981T t = (C0981T) obj;
            return C1907tw.OooO00o(this.createtime, t.createtime) && C1907tw.OooO00o(this.icon, t.icon) && this.f173id == t.f173id && C1907tw.OooO00o(this.name, t.name) && this.pid == t.pid && this.sort == t.sort && this.status == t.status && this.type == t.type && C1907tw.OooO00o(this.updatetime, t.updatetime);
        }

        public final String getCreatetime() {
            return this.createtime;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final int getId() {
            return this.f173id;
        }

        public final String getName() {
            return this.name;
        }

        public final int getPid() {
            return this.pid;
        }

        public final int getSort() {
            return this.sort;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int getType() {
            return this.type;
        }

        public final String getUpdatetime() {
            return this.updatetime;
        }

        public int hashCode() {
            String str = this.createtime;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.icon;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f173id) * 31;
            String str3 = this.name;
            int hashCode3 = (((((((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.pid) * 31) + this.sort) * 31) + this.status) * 31) + this.type) * 31;
            String str4 = this.updatetime;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "T(createtime=" + this.createtime + ", icon=" + this.icon + ", id=" + this.f173id + ", name=" + this.name + ", pid=" + this.pid + ", sort=" + this.sort + ", status=" + this.status + ", type=" + this.type + ", updatetime=" + this.updatetime + ")";
        }
    }

    public /* bridge */ boolean contains(C0981T t) {
        return super.contains((Object) t);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(C0981T t) {
        return super.indexOf((Object) t);
    }

    public /* bridge */ int lastIndexOf(C0981T t) {
        return super.lastIndexOf((Object) t);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ C0981T remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ C0981T removeAt(int i) {
        return (C0981T) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C0981T) {
            return contains((C0981T) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C0981T) {
            return indexOf((C0981T) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C0981T) {
            return lastIndexOf((C0981T) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(C0981T t) {
        return super.remove((Object) t);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof C0981T) {
            return remove((C0981T) obj);
        }
        return false;
    }
}
