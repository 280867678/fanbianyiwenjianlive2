package com.cxw.hv_aq.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class PicAndNovelDetailListEntity extends ArrayList<C0983T> {

    /* renamed from: com.cxw.hv_aq.bean.PicAndNovelDetailListEntity$T */
    /* loaded from: classes3.dex */
    public static final class C0983T {
        public final String createtime;

        /* renamed from: id */
        public final int f177id;
        public final int pic_count;
        public final int res_type;
        public final String title;

        public C0983T(String str, int i, int i2, int i3, String str2) {
            C1907tw.OooO0o0(str, "createtime");
            C1907tw.OooO0o0(str2, "title");
            this.createtime = str;
            this.f177id = i;
            this.pic_count = i2;
            this.res_type = i3;
            this.title = str2;
        }

        public static /* synthetic */ C0983T copy$default(C0983T t, String str, int i, int i2, int i3, String str2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = t.createtime;
            }
            if ((i4 & 2) != 0) {
                i = t.f177id;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                i2 = t.pic_count;
            }
            int i6 = i2;
            if ((i4 & 8) != 0) {
                i3 = t.res_type;
            }
            int i7 = i3;
            if ((i4 & 16) != 0) {
                str2 = t.title;
            }
            return t.copy(str, i5, i6, i7, str2);
        }

        public final String component1() {
            return this.createtime;
        }

        public final int component2() {
            return this.f177id;
        }

        public final int component3() {
            return this.pic_count;
        }

        public final int component4() {
            return this.res_type;
        }

        public final String component5() {
            return this.title;
        }

        public final C0983T copy(String str, int i, int i2, int i3, String str2) {
            C1907tw.OooO0o0(str, "createtime");
            C1907tw.OooO0o0(str2, "title");
            return new C0983T(str, i, i2, i3, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0983T)) {
                return false;
            }
            C0983T t = (C0983T) obj;
            return C1907tw.OooO00o(this.createtime, t.createtime) && this.f177id == t.f177id && this.pic_count == t.pic_count && this.res_type == t.res_type && C1907tw.OooO00o(this.title, t.title);
        }

        public final String getCreatetime() {
            return this.createtime;
        }

        public final int getId() {
            return this.f177id;
        }

        public final int getPic_count() {
            return this.pic_count;
        }

        public final int getRes_type() {
            return this.res_type;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.createtime;
            int i = 0;
            int hashCode = (((((((str != null ? str.hashCode() : 0) * 31) + this.f177id) * 31) + this.pic_count) * 31) + this.res_type) * 31;
            String str2 = this.title;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "T(createtime=" + this.createtime + ", id=" + this.f177id + ", pic_count=" + this.pic_count + ", res_type=" + this.res_type + ", title=" + this.title + ")";
        }
    }

    public /* bridge */ boolean contains(C0983T t) {
        return super.contains((Object) t);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(C0983T t) {
        return super.indexOf((Object) t);
    }

    public /* bridge */ int lastIndexOf(C0983T t) {
        return super.lastIndexOf((Object) t);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ C0983T remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ C0983T removeAt(int i) {
        return (C0983T) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C0983T) {
            return contains((C0983T) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C0983T) {
            return indexOf((C0983T) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C0983T) {
            return lastIndexOf((C0983T) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(C0983T t) {
        return super.remove((Object) t);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof C0983T) {
            return remove((C0983T) obj);
        }
        return false;
    }
}
