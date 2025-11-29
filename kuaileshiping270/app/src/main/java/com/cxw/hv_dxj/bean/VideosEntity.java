package com.cxw.hv_dxj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class VideosEntity extends ArrayList<VideosItem> {

    /* loaded from: classes3.dex */
    public static final class VideosItem {
        public final String coverimg;
        public final String downvurl;
        public final String fimg;

        /* renamed from: id */
        public final int f294id;
        public final String ports;
        public final int rowNum;
        public final String title;
        public final String updatedate;
        public final int viewcount;
        public final int vtype;
        public final String vurl;
        public final String yuming;

        public VideosItem(String str, String str2, String str3, int i, String str4, int i2, String str5, String str6, int i3, int i4, String str7, String str8) {
            C1907tw.OooO0o0(str, "coverimg");
            C1907tw.OooO0o0(str2, "downvurl");
            C1907tw.OooO0o0(str3, "fimg");
            C1907tw.OooO0o0(str4, "ports");
            C1907tw.OooO0o0(str5, "title");
            C1907tw.OooO0o0(str6, "updatedate");
            C1907tw.OooO0o0(str7, "vurl");
            C1907tw.OooO0o0(str8, "yuming");
            this.coverimg = str;
            this.downvurl = str2;
            this.fimg = str3;
            this.f294id = i;
            this.ports = str4;
            this.rowNum = i2;
            this.title = str5;
            this.updatedate = str6;
            this.viewcount = i3;
            this.vtype = i4;
            this.vurl = str7;
            this.yuming = str8;
        }

        public final String component1() {
            return this.coverimg;
        }

        public final int component10() {
            return this.vtype;
        }

        public final String component11() {
            return this.vurl;
        }

        public final String component12() {
            return this.yuming;
        }

        public final String component2() {
            return this.downvurl;
        }

        public final String component3() {
            return this.fimg;
        }

        public final int component4() {
            return this.f294id;
        }

        public final String component5() {
            return this.ports;
        }

        public final int component6() {
            return this.rowNum;
        }

        public final String component7() {
            return this.title;
        }

        public final String component8() {
            return this.updatedate;
        }

        public final int component9() {
            return this.viewcount;
        }

        public final VideosItem copy(String str, String str2, String str3, int i, String str4, int i2, String str5, String str6, int i3, int i4, String str7, String str8) {
            C1907tw.OooO0o0(str, "coverimg");
            C1907tw.OooO0o0(str2, "downvurl");
            C1907tw.OooO0o0(str3, "fimg");
            C1907tw.OooO0o0(str4, "ports");
            C1907tw.OooO0o0(str5, "title");
            C1907tw.OooO0o0(str6, "updatedate");
            C1907tw.OooO0o0(str7, "vurl");
            C1907tw.OooO0o0(str8, "yuming");
            return new VideosItem(str, str2, str3, i, str4, i2, str5, str6, i3, i4, str7, str8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideosItem)) {
                return false;
            }
            VideosItem videosItem = (VideosItem) obj;
            return C1907tw.OooO00o(this.coverimg, videosItem.coverimg) && C1907tw.OooO00o(this.downvurl, videosItem.downvurl) && C1907tw.OooO00o(this.fimg, videosItem.fimg) && this.f294id == videosItem.f294id && C1907tw.OooO00o(this.ports, videosItem.ports) && this.rowNum == videosItem.rowNum && C1907tw.OooO00o(this.title, videosItem.title) && C1907tw.OooO00o(this.updatedate, videosItem.updatedate) && this.viewcount == videosItem.viewcount && this.vtype == videosItem.vtype && C1907tw.OooO00o(this.vurl, videosItem.vurl) && C1907tw.OooO00o(this.yuming, videosItem.yuming);
        }

        public final String getCoverimg() {
            return this.coverimg;
        }

        public final String getDownvurl() {
            return this.downvurl;
        }

        public final String getFimg() {
            return this.fimg;
        }

        public final int getId() {
            return this.f294id;
        }

        public final String getPorts() {
            return this.ports;
        }

        public final int getRowNum() {
            return this.rowNum;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUpdatedate() {
            return this.updatedate;
        }

        public final int getViewcount() {
            return this.viewcount;
        }

        public final int getVtype() {
            return this.vtype;
        }

        public final String getVurl() {
            return this.vurl;
        }

        public final String getYuming() {
            return this.yuming;
        }

        public int hashCode() {
            String str = this.coverimg;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.downvurl;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.fimg;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.f294id) * 31;
            String str4 = this.ports;
            int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.rowNum) * 31;
            String str5 = this.title;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.updatedate;
            int hashCode6 = (((((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.viewcount) * 31) + this.vtype) * 31;
            String str7 = this.vurl;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.yuming;
            if (str8 != null) {
                i = str8.hashCode();
            }
            return hashCode7 + i;
        }

        public String toString() {
            return "VideosItem(coverimg=" + this.coverimg + ", downvurl=" + this.downvurl + ", fimg=" + this.fimg + ", id=" + this.f294id + ", ports=" + this.ports + ", rowNum=" + this.rowNum + ", title=" + this.title + ", updatedate=" + this.updatedate + ", viewcount=" + this.viewcount + ", vtype=" + this.vtype + ", vurl=" + this.vurl + ", yuming=" + this.yuming + ")";
        }
    }

    public /* bridge */ boolean contains(VideosItem videosItem) {
        return super.contains((Object) videosItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(VideosItem videosItem) {
        return super.indexOf((Object) videosItem);
    }

    public /* bridge */ int lastIndexOf(VideosItem videosItem) {
        return super.lastIndexOf((Object) videosItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ VideosItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ VideosItem removeAt(int i) {
        return (VideosItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof VideosItem) {
            return contains((VideosItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof VideosItem) {
            return indexOf((VideosItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof VideosItem) {
            return lastIndexOf((VideosItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(VideosItem videosItem) {
        return super.remove((Object) videosItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof VideosItem) {
            return remove((VideosItem) obj);
        }
        return false;
    }
}
