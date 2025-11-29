package com.google.android.exoplayer2.util;

import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.y4 */
/* loaded from: classes4.dex */
public final class C2062y4 {
    public final List<OooO00o> OooO00o;
    public final List<OooO0O0> OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.y4$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public final String OooO00o;
        public final String OooO0O0;
        public final String OooO0OO;

        public final String OooO00o() {
            return this.OooO00o;
        }

        public final String OooO0O0() {
            return this.OooO0O0;
        }

        public final String OooO0OO() {
            return this.OooO0OO;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OooO00o)) {
                return false;
            }
            OooO00o oooO00o = (OooO00o) obj;
            return C1907tw.OooO00o(this.OooO00o, oooO00o.OooO00o) && C1907tw.OooO00o(this.OooO0O0, oooO00o.OooO0O0) && C1907tw.OooO00o(this.OooO0OO, oooO00o.OooO0OO);
        }

        public int hashCode() {
            String str = this.OooO00o;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.OooO0O0;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.OooO0OO;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "HighlightLabel(cover=" + this.OooO00o + ", id=" + this.OooO0O0 + ", name=" + this.OooO0OO + ")";
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.y4$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 {
        public final String OooO00o;
        public final String OooO0O0;

        public final String OooO00o() {
            return this.OooO00o;
        }

        public final String OooO0O0() {
            return this.OooO0O0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OooO0O0)) {
                return false;
            }
            OooO0O0 oooO0O0 = (OooO0O0) obj;
            return C1907tw.OooO00o(this.OooO00o, oooO0O0.OooO00o) && C1907tw.OooO00o(this.OooO0O0, oooO0O0.OooO0O0);
        }

        public int hashCode() {
            String str = this.OooO00o;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.OooO0O0;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "Label(id=" + this.OooO00o + ", name=" + this.OooO0O0 + ")";
        }
    }

    public final List<OooO00o> OooO00o() {
        return this.OooO00o;
    }

    public final List<OooO0O0> OooO0O0() {
        return this.OooO0O0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2062y4)) {
            return false;
        }
        C2062y4 y4Var = (C2062y4) obj;
        return C1907tw.OooO00o(this.OooO00o, y4Var.OooO00o) && C1907tw.OooO00o(this.OooO0O0, y4Var.OooO0O0);
    }

    public int hashCode() {
        List<OooO00o> list = this.OooO00o;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<OooO0O0> list2 = this.OooO0O0;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "LabelsEntity(highlight_labels=" + this.OooO00o + ", labels=" + this.OooO0O0 + ")";
    }
}
