package com.cxw.hv_dxj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class PicturesEntity extends ArrayList<PicturesEntityItem> {

    /* loaded from: classes3.dex */
    public static final class PicturesEntityItem {
        public final String fimg;

        /* renamed from: id */
        public final int f293id;
        public final String imgsrc;
        public final int photoid;
        public final int sort;

        public PicturesEntityItem(String str, int i, String str2, int i2, int i3) {
            C1907tw.OooO0o0(str, "fimg");
            C1907tw.OooO0o0(str2, "imgsrc");
            this.fimg = str;
            this.f293id = i;
            this.imgsrc = str2;
            this.photoid = i2;
            this.sort = i3;
        }

        public static /* synthetic */ PicturesEntityItem copy$default(PicturesEntityItem picturesEntityItem, String str, int i, String str2, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = picturesEntityItem.fimg;
            }
            if ((i4 & 2) != 0) {
                i = picturesEntityItem.f293id;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                str2 = picturesEntityItem.imgsrc;
            }
            String str3 = str2;
            if ((i4 & 8) != 0) {
                i2 = picturesEntityItem.photoid;
            }
            int i6 = i2;
            if ((i4 & 16) != 0) {
                i3 = picturesEntityItem.sort;
            }
            return picturesEntityItem.copy(str, i5, str3, i6, i3);
        }

        public final String component1() {
            return this.fimg;
        }

        public final int component2() {
            return this.f293id;
        }

        public final String component3() {
            return this.imgsrc;
        }

        public final int component4() {
            return this.photoid;
        }

        public final int component5() {
            return this.sort;
        }

        public final PicturesEntityItem copy(String str, int i, String str2, int i2, int i3) {
            C1907tw.OooO0o0(str, "fimg");
            C1907tw.OooO0o0(str2, "imgsrc");
            return new PicturesEntityItem(str, i, str2, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PicturesEntityItem)) {
                return false;
            }
            PicturesEntityItem picturesEntityItem = (PicturesEntityItem) obj;
            return C1907tw.OooO00o(this.fimg, picturesEntityItem.fimg) && this.f293id == picturesEntityItem.f293id && C1907tw.OooO00o(this.imgsrc, picturesEntityItem.imgsrc) && this.photoid == picturesEntityItem.photoid && this.sort == picturesEntityItem.sort;
        }

        public final String getFimg() {
            return this.fimg;
        }

        public final int getId() {
            return this.f293id;
        }

        public final String getImgsrc() {
            return this.imgsrc;
        }

        public final int getPhotoid() {
            return this.photoid;
        }

        public final int getSort() {
            return this.sort;
        }

        public int hashCode() {
            String str = this.fimg;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f293id) * 31;
            String str2 = this.imgsrc;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return ((((hashCode + i) * 31) + this.photoid) * 31) + this.sort;
        }

        public String toString() {
            return "PicturesEntityItem(fimg=" + this.fimg + ", id=" + this.f293id + ", imgsrc=" + this.imgsrc + ", photoid=" + this.photoid + ", sort=" + this.sort + ")";
        }
    }

    public /* bridge */ boolean contains(PicturesEntityItem picturesEntityItem) {
        return super.contains((Object) picturesEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(PicturesEntityItem picturesEntityItem) {
        return super.indexOf((Object) picturesEntityItem);
    }

    public /* bridge */ int lastIndexOf(PicturesEntityItem picturesEntityItem) {
        return super.lastIndexOf((Object) picturesEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ PicturesEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ PicturesEntityItem removeAt(int i) {
        return (PicturesEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof PicturesEntityItem) {
            return contains((PicturesEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof PicturesEntityItem) {
            return indexOf((PicturesEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof PicturesEntityItem) {
            return lastIndexOf((PicturesEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(PicturesEntityItem picturesEntityItem) {
        return super.remove((Object) picturesEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof PicturesEntityItem) {
            return remove((PicturesEntityItem) obj);
        }
        return false;
    }
}
