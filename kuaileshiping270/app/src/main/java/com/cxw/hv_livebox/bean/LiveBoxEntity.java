package com.cxw.hv_livebox.bean;

import com.google.android.exoplayer2.source.dash.manifest.UrlTemplate;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class LiveBoxEntity {
    public final List<Pingtai> pingtai;

    /* loaded from: classes4.dex */
    public static final class Pingtai {
        public final String Number;
        public final String address;
        public final String title;
        public final String xinimg;

        public Pingtai(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, UrlTemplate.NUMBER);
            C1907tw.OooO0o0(str2, "address");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "xinimg");
            this.Number = str;
            this.address = str2;
            this.title = str3;
            this.xinimg = str4;
        }

        public static /* synthetic */ Pingtai copy$default(Pingtai pingtai, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pingtai.Number;
            }
            if ((i & 2) != 0) {
                str2 = pingtai.address;
            }
            if ((i & 4) != 0) {
                str3 = pingtai.title;
            }
            if ((i & 8) != 0) {
                str4 = pingtai.xinimg;
            }
            return pingtai.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.Number;
        }

        public final String component2() {
            return this.address;
        }

        public final String component3() {
            return this.title;
        }

        public final String component4() {
            return this.xinimg;
        }

        public final Pingtai copy(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, UrlTemplate.NUMBER);
            C1907tw.OooO0o0(str2, "address");
            C1907tw.OooO0o0(str3, "title");
            C1907tw.OooO0o0(str4, "xinimg");
            return new Pingtai(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pingtai)) {
                return false;
            }
            Pingtai pingtai = (Pingtai) obj;
            return C1907tw.OooO00o(this.Number, pingtai.Number) && C1907tw.OooO00o(this.address, pingtai.address) && C1907tw.OooO00o(this.title, pingtai.title) && C1907tw.OooO00o(this.xinimg, pingtai.xinimg);
        }

        public final String getAddress() {
            return this.address;
        }

        public final String getNumber() {
            return this.Number;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getXinimg() {
            return this.xinimg;
        }

        public int hashCode() {
            String str = this.Number;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.address;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.title;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.xinimg;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "Pingtai(Number=" + this.Number + ", address=" + this.address + ", title=" + this.title + ", xinimg=" + this.xinimg + ")";
        }
    }

    public LiveBoxEntity(List<Pingtai> list) {
        C1907tw.OooO0o0(list, "pingtai");
        this.pingtai = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LiveBoxEntity copy$default(LiveBoxEntity liveBoxEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = liveBoxEntity.pingtai;
        }
        return liveBoxEntity.copy(list);
    }

    public final List<Pingtai> component1() {
        return this.pingtai;
    }

    public final LiveBoxEntity copy(List<Pingtai> list) {
        C1907tw.OooO0o0(list, "pingtai");
        return new LiveBoxEntity(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof LiveBoxEntity) && C1907tw.OooO00o(this.pingtai, ((LiveBoxEntity) obj).pingtai);
        }
        return true;
    }

    public final List<Pingtai> getPingtai() {
        return this.pingtai;
    }

    public int hashCode() {
        List<Pingtai> list = this.pingtai;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "LiveBoxEntity(pingtai=" + this.pingtai + ")";
    }
}
