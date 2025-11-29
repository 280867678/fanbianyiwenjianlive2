package com.cxw.hv_aq.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class PicAndNovelListEntity extends ArrayList<C0984T> {

    /* renamed from: com.cxw.hv_aq.bean.PicAndNovelListEntity$T */
    /* loaded from: classes3.dex */
    public static final class C0984T {
        public final String classify_name;
        public final String createtime;

        /* renamed from: id */
        public final int f178id;
        public final int sort;
        public final int status;
        public final int type;
        public final String updatetime;

        public C0984T(String str, String str2, int i, int i2, int i3, int i4, String str3) {
            C1907tw.OooO0o0(str, "classify_name");
            C1907tw.OooO0o0(str2, "createtime");
            C1907tw.OooO0o0(str3, "updatetime");
            this.classify_name = str;
            this.createtime = str2;
            this.f178id = i;
            this.sort = i2;
            this.status = i3;
            this.type = i4;
            this.updatetime = str3;
        }

        public static /* synthetic */ C0984T copy$default(C0984T t, String str, String str2, int i, int i2, int i3, int i4, String str3, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                str = t.classify_name;
            }
            if ((i5 & 2) != 0) {
                str2 = t.createtime;
            }
            String str4 = str2;
            if ((i5 & 4) != 0) {
                i = t.f178id;
            }
            int i6 = i;
            if ((i5 & 8) != 0) {
                i2 = t.sort;
            }
            int i7 = i2;
            if ((i5 & 16) != 0) {
                i3 = t.status;
            }
            int i8 = i3;
            if ((i5 & 32) != 0) {
                i4 = t.type;
            }
            int i9 = i4;
            if ((i5 & 64) != 0) {
                str3 = t.updatetime;
            }
            return t.copy(str, str4, i6, i7, i8, i9, str3);
        }

        public final String component1() {
            return this.classify_name;
        }

        public final String component2() {
            return this.createtime;
        }

        public final int component3() {
            return this.f178id;
        }

        public final int component4() {
            return this.sort;
        }

        public final int component5() {
            return this.status;
        }

        public final int component6() {
            return this.type;
        }

        public final String component7() {
            return this.updatetime;
        }

        public final C0984T copy(String str, String str2, int i, int i2, int i3, int i4, String str3) {
            C1907tw.OooO0o0(str, "classify_name");
            C1907tw.OooO0o0(str2, "createtime");
            C1907tw.OooO0o0(str3, "updatetime");
            return new C0984T(str, str2, i, i2, i3, i4, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0984T)) {
                return false;
            }
            C0984T t = (C0984T) obj;
            return C1907tw.OooO00o(this.classify_name, t.classify_name) && C1907tw.OooO00o(this.createtime, t.createtime) && this.f178id == t.f178id && this.sort == t.sort && this.status == t.status && this.type == t.type && C1907tw.OooO00o(this.updatetime, t.updatetime);
        }

        public final String getClassify_name() {
            return this.classify_name;
        }

        public final String getCreatetime() {
            return this.createtime;
        }

        public final int getId() {
            return this.f178id;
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
            String str = this.classify_name;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.createtime;
            int hashCode2 = (((((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f178id) * 31) + this.sort) * 31) + this.status) * 31) + this.type) * 31;
            String str3 = this.updatetime;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "T(classify_name=" + this.classify_name + ", createtime=" + this.createtime + ", id=" + this.f178id + ", sort=" + this.sort + ", status=" + this.status + ", type=" + this.type + ", updatetime=" + this.updatetime + ")";
        }
    }

    public /* bridge */ boolean contains(C0984T t) {
        return super.contains((Object) t);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(C0984T t) {
        return super.indexOf((Object) t);
    }

    public /* bridge */ int lastIndexOf(C0984T t) {
        return super.lastIndexOf((Object) t);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ C0984T remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ C0984T removeAt(int i) {
        return (C0984T) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C0984T) {
            return contains((C0984T) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C0984T) {
            return indexOf((C0984T) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C0984T) {
            return lastIndexOf((C0984T) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(C0984T t) {
        return super.remove((Object) t);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof C0984T) {
            return remove((C0984T) obj);
        }
        return false;
    }
}
