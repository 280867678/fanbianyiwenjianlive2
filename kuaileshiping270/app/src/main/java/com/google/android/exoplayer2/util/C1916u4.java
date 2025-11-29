package com.google.android.exoplayer2.util;

import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.u4 */
/* loaded from: classes4.dex */
public final class C1916u4 {
    public final String OooO00o;
    public final List<Object> OooO0O0;
    public final List<OooO00o> OooO0OO;

    /* renamed from: com.google.android.exoplayer2.util.u4$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public final String OooO00o;
        public final List<C1311d5> OooO0O0;
        public final String OooO0OO;
        public final String OooO0Oo;

        public final List<C1311d5> OooO00o() {
            return this.OooO0O0;
        }

        public final String OooO0O0() {
            return this.OooO0OO;
        }

        public final String OooO0OO() {
            return this.OooO0Oo;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OooO00o)) {
                return false;
            }
            OooO00o oooO00o = (OooO00o) obj;
            return C1907tw.OooO00o(this.OooO00o, oooO00o.OooO00o) && C1907tw.OooO00o(this.OooO0O0, oooO00o.OooO0O0) && C1907tw.OooO00o(this.OooO0OO, oooO00o.OooO0OO) && C1907tw.OooO00o(this.OooO0Oo, oooO00o.OooO0Oo);
        }

        public int hashCode() {
            String str = this.OooO00o;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            List<C1311d5> list = this.OooO0O0;
            int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
            String str2 = this.OooO0OO;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.OooO0Oo;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "Subject(cursor=" + this.OooO00o + ", items=" + this.OooO0O0 + ", subject_id=" + this.OooO0OO + ", title=" + this.OooO0Oo + ")";
        }
    }

    public final String OooO00o() {
        return this.OooO00o;
    }

    public final List<OooO00o> OooO0O0() {
        return this.OooO0OO;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916u4)) {
            return false;
        }
        C1916u4 u4Var = (C1916u4) obj;
        return C1907tw.OooO00o(this.OooO00o, u4Var.OooO00o) && C1907tw.OooO00o(this.OooO0O0, u4Var.OooO0O0) && C1907tw.OooO00o(this.OooO0OO, u4Var.OooO0OO);
    }

    public int hashCode() {
        String str = this.OooO00o;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<Object> list = this.OooO0O0;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<OooO00o> list2 = this.OooO0OO;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "AvNavInTopicEntity(cursor=" + this.OooO00o + ", labels=" + this.OooO0O0 + ", subjects=" + this.OooO0OO + ")";
    }
}
