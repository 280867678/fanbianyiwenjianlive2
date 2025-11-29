package com.cxw.hv_xrk.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class ClassifyNavEntity extends ArrayList<HomeNavEntityItem> {

    /* loaded from: classes5.dex */
    public static final class HomeNavEntityItem {
        public final Icobase64 icobase64;
        public final String icopath;

        /* renamed from: id */
        public final int f995id;
        public final String name;

        /* loaded from: classes5.dex */
        public static final class Icobase64 {
            public final String type;
            public final String url;

            public Icobase64(String str, String str2) {
                C1907tw.OooO0o0(str, "type");
                C1907tw.OooO0o0(str2, "url");
                this.type = str;
                this.url = str2;
            }

            public static /* synthetic */ Icobase64 copy$default(Icobase64 icobase64, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = icobase64.type;
                }
                if ((i & 2) != 0) {
                    str2 = icobase64.url;
                }
                return icobase64.copy(str, str2);
            }

            public final String component1() {
                return this.type;
            }

            public final String component2() {
                return this.url;
            }

            public final Icobase64 copy(String str, String str2) {
                C1907tw.OooO0o0(str, "type");
                C1907tw.OooO0o0(str2, "url");
                return new Icobase64(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Icobase64)) {
                    return false;
                }
                Icobase64 icobase64 = (Icobase64) obj;
                return C1907tw.OooO00o(this.type, icobase64.type) && C1907tw.OooO00o(this.url, icobase64.url);
            }

            public final String getType() {
                return this.type;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                String str = this.type;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.url;
                if (str2 != null) {
                    i = str2.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Icobase64(type=" + this.type + ", url=" + this.url + ")";
            }
        }

        public HomeNavEntityItem(Icobase64 icobase64, String str, int i, String str2) {
            C1907tw.OooO0o0(icobase64, "icobase64");
            C1907tw.OooO0o0(str, "icopath");
            C1907tw.OooO0o0(str2, "name");
            this.icobase64 = icobase64;
            this.icopath = str;
            this.f995id = i;
            this.name = str2;
        }

        public static /* synthetic */ HomeNavEntityItem copy$default(HomeNavEntityItem homeNavEntityItem, Icobase64 icobase64, String str, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                icobase64 = homeNavEntityItem.icobase64;
            }
            if ((i2 & 2) != 0) {
                str = homeNavEntityItem.icopath;
            }
            if ((i2 & 4) != 0) {
                i = homeNavEntityItem.f995id;
            }
            if ((i2 & 8) != 0) {
                str2 = homeNavEntityItem.name;
            }
            return homeNavEntityItem.copy(icobase64, str, i, str2);
        }

        public final Icobase64 component1() {
            return this.icobase64;
        }

        public final String component2() {
            return this.icopath;
        }

        public final int component3() {
            return this.f995id;
        }

        public final String component4() {
            return this.name;
        }

        public final HomeNavEntityItem copy(Icobase64 icobase64, String str, int i, String str2) {
            C1907tw.OooO0o0(icobase64, "icobase64");
            C1907tw.OooO0o0(str, "icopath");
            C1907tw.OooO0o0(str2, "name");
            return new HomeNavEntityItem(icobase64, str, i, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HomeNavEntityItem)) {
                return false;
            }
            HomeNavEntityItem homeNavEntityItem = (HomeNavEntityItem) obj;
            return C1907tw.OooO00o(this.icobase64, homeNavEntityItem.icobase64) && C1907tw.OooO00o(this.icopath, homeNavEntityItem.icopath) && this.f995id == homeNavEntityItem.f995id && C1907tw.OooO00o(this.name, homeNavEntityItem.name);
        }

        public final Icobase64 getIcobase64() {
            return this.icobase64;
        }

        public final String getIcopath() {
            return this.icopath;
        }

        public final int getId() {
            return this.f995id;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            Icobase64 icobase64 = this.icobase64;
            int i = 0;
            int hashCode = (icobase64 != null ? icobase64.hashCode() : 0) * 31;
            String str = this.icopath;
            int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f995id) * 31;
            String str2 = this.name;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "HomeNavEntityItem(icobase64=" + this.icobase64 + ", icopath=" + this.icopath + ", id=" + this.f995id + ", name=" + this.name + ")";
        }
    }

    public /* bridge */ boolean contains(HomeNavEntityItem homeNavEntityItem) {
        return super.contains((Object) homeNavEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(HomeNavEntityItem homeNavEntityItem) {
        return super.indexOf((Object) homeNavEntityItem);
    }

    public /* bridge */ int lastIndexOf(HomeNavEntityItem homeNavEntityItem) {
        return super.lastIndexOf((Object) homeNavEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ HomeNavEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ HomeNavEntityItem removeAt(int i) {
        return (HomeNavEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof HomeNavEntityItem) {
            return contains((HomeNavEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof HomeNavEntityItem) {
            return indexOf((HomeNavEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof HomeNavEntityItem) {
            return lastIndexOf((HomeNavEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(HomeNavEntityItem homeNavEntityItem) {
        return super.remove((Object) homeNavEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof HomeNavEntityItem) {
            return remove((HomeNavEntityItem) obj);
        }
        return false;
    }
}
