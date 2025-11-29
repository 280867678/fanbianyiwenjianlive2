package com.google.android.exoplayer2.util;

import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.a5 */
/* loaded from: classes4.dex */
public final class C1201a5 {
    public final List<OooO00o> OooO00o;
    public final List<OooO0O0> OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.a5$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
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
            if (!(obj instanceof OooO00o)) {
                return false;
            }
            OooO00o oooO00o = (OooO00o) obj;
            return C1907tw.OooO00o(this.OooO00o, oooO00o.OooO00o) && C1907tw.OooO00o(this.OooO0O0, oooO00o.OooO0O0);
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
            return "Film(id=" + this.OooO00o + ", name=" + this.OooO0O0 + ")";
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.a5$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 {
        public final String OooO00o;
        public final String OooO0O0;

        public final String OooO00o() {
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
            return "ShortVideo(id=" + this.OooO00o + ", name=" + this.OooO0O0 + ")";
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
        if (!(obj instanceof C1201a5)) {
            return false;
        }
        C1201a5 a5Var = (C1201a5) obj;
        return C1907tw.OooO00o(this.OooO00o, a5Var.OooO00o) && C1907tw.OooO00o(this.OooO0O0, a5Var.OooO0O0);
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
        return "NavEntity(film=" + this.OooO00o + ", short_video=" + this.OooO0O0 + ")";
    }
}
