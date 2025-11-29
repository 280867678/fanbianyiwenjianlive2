package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class ShortVideoEntity extends ArrayList<C1017T> {

    /* renamed from: com.cxw.hv_mhsp.bean.ShortVideoEntity$T */
    /* loaded from: classes5.dex */
    public static final class C1017T {
        public final int short_addtime;
        public final int short_comment;
        public final int short_id;
        public final String short_keywords;
        public final String short_length;
        public final String short_pic;
        public final int short_status;
        public final String short_title;
        public final String short_uface;
        public final int short_uid;
        public final String short_uname;
        public final int short_up;
        public final String short_url;

        public C1017T(int i, int i2, int i3, String str, String str2, String str3, int i4, String str4, String str5, int i5, String str6, int i6, String str7) {
            C1907tw.OooO0o0(str, "short_keywords");
            C1907tw.OooO0o0(str2, "short_length");
            C1907tw.OooO0o0(str3, "short_pic");
            C1907tw.OooO0o0(str4, "short_title");
            C1907tw.OooO0o0(str5, "short_uface");
            C1907tw.OooO0o0(str6, "short_uname");
            C1907tw.OooO0o0(str7, "short_url");
            this.short_addtime = i;
            this.short_comment = i2;
            this.short_id = i3;
            this.short_keywords = str;
            this.short_length = str2;
            this.short_pic = str3;
            this.short_status = i4;
            this.short_title = str4;
            this.short_uface = str5;
            this.short_uid = i5;
            this.short_uname = str6;
            this.short_up = i6;
            this.short_url = str7;
        }

        public final int component1() {
            return this.short_addtime;
        }

        public final int component10() {
            return this.short_uid;
        }

        public final String component11() {
            return this.short_uname;
        }

        public final int component12() {
            return this.short_up;
        }

        public final String component13() {
            return this.short_url;
        }

        public final int component2() {
            return this.short_comment;
        }

        public final int component3() {
            return this.short_id;
        }

        public final String component4() {
            return this.short_keywords;
        }

        public final String component5() {
            return this.short_length;
        }

        public final String component6() {
            return this.short_pic;
        }

        public final int component7() {
            return this.short_status;
        }

        public final String component8() {
            return this.short_title;
        }

        public final String component9() {
            return this.short_uface;
        }

        public final C1017T copy(int i, int i2, int i3, String str, String str2, String str3, int i4, String str4, String str5, int i5, String str6, int i6, String str7) {
            C1907tw.OooO0o0(str, "short_keywords");
            C1907tw.OooO0o0(str2, "short_length");
            C1907tw.OooO0o0(str3, "short_pic");
            C1907tw.OooO0o0(str4, "short_title");
            C1907tw.OooO0o0(str5, "short_uface");
            C1907tw.OooO0o0(str6, "short_uname");
            C1907tw.OooO0o0(str7, "short_url");
            return new C1017T(i, i2, i3, str, str2, str3, i4, str4, str5, i5, str6, i6, str7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1017T)) {
                return false;
            }
            C1017T t = (C1017T) obj;
            return this.short_addtime == t.short_addtime && this.short_comment == t.short_comment && this.short_id == t.short_id && C1907tw.OooO00o(this.short_keywords, t.short_keywords) && C1907tw.OooO00o(this.short_length, t.short_length) && C1907tw.OooO00o(this.short_pic, t.short_pic) && this.short_status == t.short_status && C1907tw.OooO00o(this.short_title, t.short_title) && C1907tw.OooO00o(this.short_uface, t.short_uface) && this.short_uid == t.short_uid && C1907tw.OooO00o(this.short_uname, t.short_uname) && this.short_up == t.short_up && C1907tw.OooO00o(this.short_url, t.short_url);
        }

        public final int getShort_addtime() {
            return this.short_addtime;
        }

        public final int getShort_comment() {
            return this.short_comment;
        }

        public final int getShort_id() {
            return this.short_id;
        }

        public final String getShort_keywords() {
            return this.short_keywords;
        }

        public final String getShort_length() {
            return this.short_length;
        }

        public final String getShort_pic() {
            return this.short_pic;
        }

        public final int getShort_status() {
            return this.short_status;
        }

        public final String getShort_title() {
            return this.short_title;
        }

        public final String getShort_uface() {
            return this.short_uface;
        }

        public final int getShort_uid() {
            return this.short_uid;
        }

        public final String getShort_uname() {
            return this.short_uname;
        }

        public final int getShort_up() {
            return this.short_up;
        }

        public final String getShort_url() {
            return this.short_url;
        }

        public int hashCode() {
            int i = ((((this.short_addtime * 31) + this.short_comment) * 31) + this.short_id) * 31;
            String str = this.short_keywords;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.short_length;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.short_pic;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.short_status) * 31;
            String str4 = this.short_title;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.short_uface;
            int hashCode5 = (((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.short_uid) * 31;
            String str6 = this.short_uname;
            int hashCode6 = (((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.short_up) * 31;
            String str7 = this.short_url;
            if (str7 != null) {
                i2 = str7.hashCode();
            }
            return hashCode6 + i2;
        }

        public String toString() {
            return "T(short_addtime=" + this.short_addtime + ", short_comment=" + this.short_comment + ", short_id=" + this.short_id + ", short_keywords=" + this.short_keywords + ", short_length=" + this.short_length + ", short_pic=" + this.short_pic + ", short_status=" + this.short_status + ", short_title=" + this.short_title + ", short_uface=" + this.short_uface + ", short_uid=" + this.short_uid + ", short_uname=" + this.short_uname + ", short_up=" + this.short_up + ", short_url=" + this.short_url + ")";
        }
    }

    public /* bridge */ boolean contains(C1017T t) {
        return super.contains((Object) t);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(C1017T t) {
        return super.indexOf((Object) t);
    }

    public /* bridge */ int lastIndexOf(C1017T t) {
        return super.lastIndexOf((Object) t);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ C1017T remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ C1017T removeAt(int i) {
        return (C1017T) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C1017T) {
            return contains((C1017T) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C1017T) {
            return indexOf((C1017T) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C1017T) {
            return lastIndexOf((C1017T) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(C1017T t) {
        return super.remove((Object) t);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof C1017T) {
            return remove((C1017T) obj);
        }
        return false;
    }
}
