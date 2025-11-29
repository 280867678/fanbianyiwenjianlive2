package com.cxw.hv_bl.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class ClassifyNavEntity extends ArrayList<HomeNavEntityItem> {

    /* loaded from: classes3.dex */
    public static final class HomeNavEntityItem {
        public final String desc;
        public final String icon;
        public final Icobase64 iconbase64;

        /* renamed from: id */
        public final int f219id;
        public final String title;

        /* loaded from: classes3.dex */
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

        public HomeNavEntityItem(Icobase64 icobase64, String str, String str2, int i, String str3) {
            C1907tw.OooO0o0(icobase64, "iconbase64");
            C1907tw.OooO0o0(str, "icon");
            C1907tw.OooO0o0(str2, "desc");
            C1907tw.OooO0o0(str3, "title");
            this.iconbase64 = icobase64;
            this.icon = str;
            this.desc = str2;
            this.f219id = i;
            this.title = str3;
        }

        public static /* synthetic */ HomeNavEntityItem copy$default(HomeNavEntityItem homeNavEntityItem, Icobase64 icobase64, String str, String str2, int i, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                icobase64 = homeNavEntityItem.iconbase64;
            }
            if ((i2 & 2) != 0) {
                str = homeNavEntityItem.icon;
            }
            String str4 = str;
            if ((i2 & 4) != 0) {
                str2 = homeNavEntityItem.desc;
            }
            String str5 = str2;
            if ((i2 & 8) != 0) {
                i = homeNavEntityItem.f219id;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                str3 = homeNavEntityItem.title;
            }
            return homeNavEntityItem.copy(icobase64, str4, str5, i3, str3);
        }

        public final Icobase64 component1() {
            return this.iconbase64;
        }

        public final String component2() {
            return this.icon;
        }

        public final String component3() {
            return this.desc;
        }

        public final int component4() {
            return this.f219id;
        }

        public final String component5() {
            return this.title;
        }

        public final HomeNavEntityItem copy(Icobase64 icobase64, String str, String str2, int i, String str3) {
            C1907tw.OooO0o0(icobase64, "iconbase64");
            C1907tw.OooO0o0(str, "icon");
            C1907tw.OooO0o0(str2, "desc");
            C1907tw.OooO0o0(str3, "title");
            return new HomeNavEntityItem(icobase64, str, str2, i, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HomeNavEntityItem)) {
                return false;
            }
            HomeNavEntityItem homeNavEntityItem = (HomeNavEntityItem) obj;
            return C1907tw.OooO00o(this.iconbase64, homeNavEntityItem.iconbase64) && C1907tw.OooO00o(this.icon, homeNavEntityItem.icon) && C1907tw.OooO00o(this.desc, homeNavEntityItem.desc) && this.f219id == homeNavEntityItem.f219id && C1907tw.OooO00o(this.title, homeNavEntityItem.title);
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getIcon() {
            return this.icon;
        }

        public final Icobase64 getIconbase64() {
            return this.iconbase64;
        }

        public final int getId() {
            return this.f219id;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            Icobase64 icobase64 = this.iconbase64;
            int i = 0;
            int hashCode = (icobase64 != null ? icobase64.hashCode() : 0) * 31;
            String str = this.icon;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.desc;
            int hashCode3 = (((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f219id) * 31;
            String str3 = this.title;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "HomeNavEntityItem(iconbase64=" + this.iconbase64 + ", icon=" + this.icon + ", desc=" + this.desc + ", id=" + this.f219id + ", title=" + this.title + ")";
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
