package com.cxw.hv_xj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class HomeEntity {
    public final List<Vod> a_vodrows;
    public final List<Vod> b_vodrows;
    public final List<Vod> c_vodrows;
    public final List<Vod> d_vodrows;
    public final List<Vod> dayrows;
    public final List<Vod> hotrows;
    public final List<Vod> latestrows;
    public final List<Vod> likerows;
    public final List<Vod> tagvodrows;
    public final List<V2SlideRows> v2sliderows;

    /* loaded from: classes5.dex */
    public static final class V2SlideRows {
        public final String pic;
        public final String scene;
        public final String spid;
        public final String title;

        public V2SlideRows(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "scene");
            C1907tw.OooO0o0(str2, "title");
            C1907tw.OooO0o0(str3, "spid");
            C1907tw.OooO0o0(str4, "pic");
            this.scene = str;
            this.title = str2;
            this.spid = str3;
            this.pic = str4;
        }

        public static /* synthetic */ V2SlideRows copy$default(V2SlideRows v2SlideRows, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = v2SlideRows.scene;
            }
            if ((i & 2) != 0) {
                str2 = v2SlideRows.title;
            }
            if ((i & 4) != 0) {
                str3 = v2SlideRows.spid;
            }
            if ((i & 8) != 0) {
                str4 = v2SlideRows.pic;
            }
            return v2SlideRows.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.scene;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.spid;
        }

        public final String component4() {
            return this.pic;
        }

        public final V2SlideRows copy(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "scene");
            C1907tw.OooO0o0(str2, "title");
            C1907tw.OooO0o0(str3, "spid");
            C1907tw.OooO0o0(str4, "pic");
            return new V2SlideRows(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof V2SlideRows)) {
                return false;
            }
            V2SlideRows v2SlideRows = (V2SlideRows) obj;
            return C1907tw.OooO00o(this.scene, v2SlideRows.scene) && C1907tw.OooO00o(this.title, v2SlideRows.title) && C1907tw.OooO00o(this.spid, v2SlideRows.spid) && C1907tw.OooO00o(this.pic, v2SlideRows.pic);
        }

        public final String getPic() {
            return this.pic;
        }

        public final String getScene() {
            return this.scene;
        }

        public final String getSpid() {
            return this.spid;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.scene;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.title;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.spid;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.pic;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "V2SlideRows(scene=" + this.scene + ", title=" + this.title + ", spid=" + this.spid + ", pic=" + this.pic + ")";
        }
    }

    public HomeEntity(List<Vod> list, List<Vod> list2, List<Vod> list3, List<Vod> list4, List<Vod> list5, List<Vod> list6, List<Vod> list7, List<Vod> list8, List<Vod> list9, List<V2SlideRows> list10) {
        C1907tw.OooO0o0(list, "a_vodrows");
        C1907tw.OooO0o0(list2, "b_vodrows");
        C1907tw.OooO0o0(list3, "c_vodrows");
        C1907tw.OooO0o0(list4, "d_vodrows");
        C1907tw.OooO0o0(list5, "dayrows");
        C1907tw.OooO0o0(list6, "hotrows");
        C1907tw.OooO0o0(list7, "latestrows");
        C1907tw.OooO0o0(list8, "likerows");
        C1907tw.OooO0o0(list9, "tagvodrows");
        C1907tw.OooO0o0(list10, "v2sliderows");
        this.a_vodrows = list;
        this.b_vodrows = list2;
        this.c_vodrows = list3;
        this.d_vodrows = list4;
        this.dayrows = list5;
        this.hotrows = list6;
        this.latestrows = list7;
        this.likerows = list8;
        this.tagvodrows = list9;
        this.v2sliderows = list10;
    }

    public final List<Vod> component1() {
        return this.a_vodrows;
    }

    public final List<V2SlideRows> component10() {
        return this.v2sliderows;
    }

    public final List<Vod> component2() {
        return this.b_vodrows;
    }

    public final List<Vod> component3() {
        return this.c_vodrows;
    }

    public final List<Vod> component4() {
        return this.d_vodrows;
    }

    public final List<Vod> component5() {
        return this.dayrows;
    }

    public final List<Vod> component6() {
        return this.hotrows;
    }

    public final List<Vod> component7() {
        return this.latestrows;
    }

    public final List<Vod> component8() {
        return this.likerows;
    }

    public final List<Vod> component9() {
        return this.tagvodrows;
    }

    public final HomeEntity copy(List<Vod> list, List<Vod> list2, List<Vod> list3, List<Vod> list4, List<Vod> list5, List<Vod> list6, List<Vod> list7, List<Vod> list8, List<Vod> list9, List<V2SlideRows> list10) {
        C1907tw.OooO0o0(list, "a_vodrows");
        C1907tw.OooO0o0(list2, "b_vodrows");
        C1907tw.OooO0o0(list3, "c_vodrows");
        C1907tw.OooO0o0(list4, "d_vodrows");
        C1907tw.OooO0o0(list5, "dayrows");
        C1907tw.OooO0o0(list6, "hotrows");
        C1907tw.OooO0o0(list7, "latestrows");
        C1907tw.OooO0o0(list8, "likerows");
        C1907tw.OooO0o0(list9, "tagvodrows");
        C1907tw.OooO0o0(list10, "v2sliderows");
        return new HomeEntity(list, list2, list3, list4, list5, list6, list7, list8, list9, list10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeEntity)) {
            return false;
        }
        HomeEntity homeEntity = (HomeEntity) obj;
        return C1907tw.OooO00o(this.a_vodrows, homeEntity.a_vodrows) && C1907tw.OooO00o(this.b_vodrows, homeEntity.b_vodrows) && C1907tw.OooO00o(this.c_vodrows, homeEntity.c_vodrows) && C1907tw.OooO00o(this.d_vodrows, homeEntity.d_vodrows) && C1907tw.OooO00o(this.dayrows, homeEntity.dayrows) && C1907tw.OooO00o(this.hotrows, homeEntity.hotrows) && C1907tw.OooO00o(this.latestrows, homeEntity.latestrows) && C1907tw.OooO00o(this.likerows, homeEntity.likerows) && C1907tw.OooO00o(this.tagvodrows, homeEntity.tagvodrows) && C1907tw.OooO00o(this.v2sliderows, homeEntity.v2sliderows);
    }

    public final List<Vod> getA_vodrows() {
        return this.a_vodrows;
    }

    public final List<Vod> getB_vodrows() {
        return this.b_vodrows;
    }

    public final List<Vod> getC_vodrows() {
        return this.c_vodrows;
    }

    public final List<Vod> getD_vodrows() {
        return this.d_vodrows;
    }

    public final List<Vod> getDayrows() {
        return this.dayrows;
    }

    public final List<Vod> getHotrows() {
        return this.hotrows;
    }

    public final List<Vod> getLatestrows() {
        return this.latestrows;
    }

    public final List<Vod> getLikerows() {
        return this.likerows;
    }

    public final List<Vod> getTagvodrows() {
        return this.tagvodrows;
    }

    public final List<V2SlideRows> getV2sliderows() {
        return this.v2sliderows;
    }

    public int hashCode() {
        List<Vod> list = this.a_vodrows;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<Vod> list2 = this.b_vodrows;
        int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<Vod> list3 = this.c_vodrows;
        int hashCode3 = (hashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<Vod> list4 = this.d_vodrows;
        int hashCode4 = (hashCode3 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<Vod> list5 = this.dayrows;
        int hashCode5 = (hashCode4 + (list5 != null ? list5.hashCode() : 0)) * 31;
        List<Vod> list6 = this.hotrows;
        int hashCode6 = (hashCode5 + (list6 != null ? list6.hashCode() : 0)) * 31;
        List<Vod> list7 = this.latestrows;
        int hashCode7 = (hashCode6 + (list7 != null ? list7.hashCode() : 0)) * 31;
        List<Vod> list8 = this.likerows;
        int hashCode8 = (hashCode7 + (list8 != null ? list8.hashCode() : 0)) * 31;
        List<Vod> list9 = this.tagvodrows;
        int hashCode9 = (hashCode8 + (list9 != null ? list9.hashCode() : 0)) * 31;
        List<V2SlideRows> list10 = this.v2sliderows;
        if (list10 != null) {
            i = list10.hashCode();
        }
        return hashCode9 + i;
    }

    public String toString() {
        return "HomeEntity(a_vodrows=" + this.a_vodrows + ", b_vodrows=" + this.b_vodrows + ", c_vodrows=" + this.c_vodrows + ", d_vodrows=" + this.d_vodrows + ", dayrows=" + this.dayrows + ", hotrows=" + this.hotrows + ", latestrows=" + this.latestrows + ", likerows=" + this.likerows + ", tagvodrows=" + this.tagvodrows + ", v2sliderows=" + this.v2sliderows + ")";
    }
}
