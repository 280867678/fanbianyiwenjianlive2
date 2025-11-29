package com.cxw.hv_mt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class NavEntity extends ArrayList<NavEntityItem> {

    /* loaded from: classes5.dex */
    public static final class NavEntityItem {
        public final int classifyId;
        public final String classifyTitle;

        /* renamed from: id */
        public final String f825id;
        public final int type;

        public NavEntityItem(int i, String str, String str2, int i2) {
            C1907tw.OooO0o0(str, "classifyTitle");
            C1907tw.OooO0o0(str2, "id");
            this.classifyId = i;
            this.classifyTitle = str;
            this.f825id = str2;
            this.type = i2;
        }

        public static /* synthetic */ NavEntityItem copy$default(NavEntityItem navEntityItem, int i, String str, String str2, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = navEntityItem.classifyId;
            }
            if ((i3 & 2) != 0) {
                str = navEntityItem.classifyTitle;
            }
            if ((i3 & 4) != 0) {
                str2 = navEntityItem.f825id;
            }
            if ((i3 & 8) != 0) {
                i2 = navEntityItem.type;
            }
            return navEntityItem.copy(i, str, str2, i2);
        }

        public final int component1() {
            return this.classifyId;
        }

        public final String component2() {
            return this.classifyTitle;
        }

        public final String component3() {
            return this.f825id;
        }

        public final int component4() {
            return this.type;
        }

        public final NavEntityItem copy(int i, String str, String str2, int i2) {
            C1907tw.OooO0o0(str, "classifyTitle");
            C1907tw.OooO0o0(str2, "id");
            return new NavEntityItem(i, str, str2, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NavEntityItem)) {
                return false;
            }
            NavEntityItem navEntityItem = (NavEntityItem) obj;
            return this.classifyId == navEntityItem.classifyId && C1907tw.OooO00o(this.classifyTitle, navEntityItem.classifyTitle) && C1907tw.OooO00o(this.f825id, navEntityItem.f825id) && this.type == navEntityItem.type;
        }

        public final int getClassifyId() {
            return this.classifyId;
        }

        public final String getClassifyTitle() {
            return this.classifyTitle;
        }

        public final String getId() {
            return this.f825id;
        }

        public final int getType() {
            return this.type;
        }

        public int hashCode() {
            int i = this.classifyId * 31;
            String str = this.classifyTitle;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f825id;
            if (str2 != null) {
                i2 = str2.hashCode();
            }
            return ((hashCode + i2) * 31) + this.type;
        }

        public String toString() {
            return "NavEntityItem(classifyId=" + this.classifyId + ", classifyTitle=" + this.classifyTitle + ", id=" + this.f825id + ", type=" + this.type + ")";
        }
    }

    public /* bridge */ boolean contains(NavEntityItem navEntityItem) {
        return super.contains((Object) navEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(NavEntityItem navEntityItem) {
        return super.indexOf((Object) navEntityItem);
    }

    public /* bridge */ int lastIndexOf(NavEntityItem navEntityItem) {
        return super.lastIndexOf((Object) navEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ NavEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ NavEntityItem removeAt(int i) {
        return (NavEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof NavEntityItem) {
            return contains((NavEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof NavEntityItem) {
            return indexOf((NavEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof NavEntityItem) {
            return lastIndexOf((NavEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(NavEntityItem navEntityItem) {
        return super.remove((Object) navEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof NavEntityItem) {
            return remove((NavEntityItem) obj);
        }
        return false;
    }
}
