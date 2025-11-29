package com.cxw.hv_zy.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class HomeNavEntity extends ArrayList<NavEntityItem> {

    /* loaded from: classes6.dex */
    public static final class NavEntityItem {
        public final String bgImg;
        public final int classifyId;
        public final String classifyTitle;

        /* renamed from: id */
        public final String f1137id;
        public final int type;

        public NavEntityItem(String str, int i, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "bgImg");
            C1907tw.OooO0o0(str2, "classifyTitle");
            C1907tw.OooO0o0(str3, "id");
            this.bgImg = str;
            this.classifyId = i;
            this.classifyTitle = str2;
            this.f1137id = str3;
            this.type = i2;
        }

        public static /* synthetic */ NavEntityItem copy$default(NavEntityItem navEntityItem, String str, int i, String str2, String str3, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = navEntityItem.bgImg;
            }
            if ((i3 & 2) != 0) {
                i = navEntityItem.classifyId;
            }
            int i4 = i;
            if ((i3 & 4) != 0) {
                str2 = navEntityItem.classifyTitle;
            }
            String str4 = str2;
            if ((i3 & 8) != 0) {
                str3 = navEntityItem.f1137id;
            }
            String str5 = str3;
            if ((i3 & 16) != 0) {
                i2 = navEntityItem.type;
            }
            return navEntityItem.copy(str, i4, str4, str5, i2);
        }

        public final String component1() {
            return this.bgImg;
        }

        public final int component2() {
            return this.classifyId;
        }

        public final String component3() {
            return this.classifyTitle;
        }

        public final String component4() {
            return this.f1137id;
        }

        public final int component5() {
            return this.type;
        }

        public final NavEntityItem copy(String str, int i, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "bgImg");
            C1907tw.OooO0o0(str2, "classifyTitle");
            C1907tw.OooO0o0(str3, "id");
            return new NavEntityItem(str, i, str2, str3, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NavEntityItem)) {
                return false;
            }
            NavEntityItem navEntityItem = (NavEntityItem) obj;
            return C1907tw.OooO00o(this.bgImg, navEntityItem.bgImg) && this.classifyId == navEntityItem.classifyId && C1907tw.OooO00o(this.classifyTitle, navEntityItem.classifyTitle) && C1907tw.OooO00o(this.f1137id, navEntityItem.f1137id) && this.type == navEntityItem.type;
        }

        public final String getBgImg() {
            return this.bgImg;
        }

        public final int getClassifyId() {
            return this.classifyId;
        }

        public final String getClassifyTitle() {
            return this.classifyTitle;
        }

        public final String getId() {
            return this.f1137id;
        }

        public final int getType() {
            return this.type;
        }

        public int hashCode() {
            String str = this.bgImg;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.classifyId) * 31;
            String str2 = this.classifyTitle;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f1137id;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return ((hashCode2 + i) * 31) + this.type;
        }

        public String toString() {
            return "NavEntityItem(bgImg=" + this.bgImg + ", classifyId=" + this.classifyId + ", classifyTitle=" + this.classifyTitle + ", id=" + this.f1137id + ", type=" + this.type + ")";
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
