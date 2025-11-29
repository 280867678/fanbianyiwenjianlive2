package com.google.android.exoplayer2.util;

import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.w4 */
/* loaded from: classes4.dex */
public final class C1989w4 {
    public final String OooO00o;
    public final List<OooO00o> OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.w4$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public final boolean OooO;
        public final String OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;
        public final String OooO0Oo;
        public final String OooO0o;
        public final String OooO0o0;
        public final String OooO0oO;
        public final boolean OooO0oo;
        public final boolean OooOO0;
        public final List<C3038OooO00o> OooOO0O;
        public final int OooOO0o;
        public final int OooOOO;
        public final int OooOOO0;
        public final String OooOOOO;
        public final String OooOOOo;
        public final String OooOOo;
        public final String OooOOo0;
        public final OooO0O0 OooOOoo;
        public final int OooOo00;

        /* renamed from: com.google.android.exoplayer2.util.w4$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C3038OooO00o {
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
                if (!(obj instanceof C3038OooO00o)) {
                    return false;
                }
                C3038OooO00o oooO00o = (C3038OooO00o) obj;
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
                return "Label(id=" + this.OooO00o + ", name=" + this.OooO0O0 + ")";
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.w4$OooO00o$OooO0O0 */
        /* loaded from: classes4.dex */
        public static final class OooO0O0 {
            public final String OooO00o() {
                throw null;
            }

            public final String OooO0O0() {
                throw null;
            }
        }

        public final String OooO00o() {
            return this.OooO0Oo;
        }

        public final String OooO0O0() {
            return this.OooO0oO;
        }

        public final List<C3038OooO00o> OooO0OO() {
            return this.OooOO0O;
        }

        public final String OooO0Oo() {
            return this.OooOOo;
        }

        public final OooO0O0 OooO0o0() {
            return this.OooOOoo;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OooO00o)) {
                return false;
            }
            OooO00o oooO00o = (OooO00o) obj;
            return C1907tw.OooO00o(this.OooO00o, oooO00o.OooO00o) && this.OooO0O0 == oooO00o.OooO0O0 && this.OooO0OO == oooO00o.OooO0OO && C1907tw.OooO00o(this.OooO0Oo, oooO00o.OooO0Oo) && C1907tw.OooO00o(this.OooO0o0, oooO00o.OooO0o0) && C1907tw.OooO00o(this.OooO0o, oooO00o.OooO0o) && C1907tw.OooO00o(this.OooO0oO, oooO00o.OooO0oO) && this.OooO0oo == oooO00o.OooO0oo && this.OooO == oooO00o.OooO && this.OooOO0 == oooO00o.OooOO0 && C1907tw.OooO00o(this.OooOO0O, oooO00o.OooOO0O) && this.OooOO0o == oooO00o.OooOO0o && this.OooOOO0 == oooO00o.OooOOO0 && this.OooOOO == oooO00o.OooOOO && C1907tw.OooO00o(this.OooOOOO, oooO00o.OooOOOO) && C1907tw.OooO00o(this.OooOOOo, oooO00o.OooOOOo) && C1907tw.OooO00o(this.OooOOo0, oooO00o.OooOOo0) && C1907tw.OooO00o(this.OooOOo, oooO00o.OooOOo) && C1907tw.OooO00o(this.OooOOoo, oooO00o.OooOOoo) && this.OooOo00 == oooO00o.OooOo00;
        }

        public int hashCode() {
            String str = this.OooO00o;
            int i = 0;
            int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.OooO0O0) * 31) + this.OooO0OO) * 31;
            String str2 = this.OooO0Oo;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.OooO0o0;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.OooO0o;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.OooO0oO;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            boolean z = this.OooO0oo;
            int i2 = 1;
            if (z) {
                z = true;
            }
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = (hashCode5 + i3) * 31;
            boolean z2 = this.OooO;
            if (z2) {
                z2 = true;
            }
            int i6 = z2 ? 1 : 0;
            int i7 = z2 ? 1 : 0;
            int i8 = (i5 + i6) * 31;
            boolean z3 = this.OooOO0;
            if (!z3) {
                i2 = z3 ? 1 : 0;
            }
            int i9 = (i8 + i2) * 31;
            List<C3038OooO00o> list = this.OooOO0O;
            int hashCode6 = (((((((i9 + (list != null ? list.hashCode() : 0)) * 31) + this.OooOO0o) * 31) + this.OooOOO0) * 31) + this.OooOOO) * 31;
            String str6 = this.OooOOOO;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.OooOOOo;
            int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.OooOOo0;
            int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.OooOOo;
            int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
            OooO0O0 oooO0O0 = this.OooOOoo;
            if (oooO0O0 != null) {
                i = oooO0O0.hashCode();
            }
            return ((hashCode10 + i) * 31) + this.OooOo00;
        }

        public String toString() {
            return "Item(audit_status=" + this.OooO00o + ", collect_count=" + this.OooO0O0 + ", comment_count=" + this.OooO0OO + ", cover=" + this.OooO0Oo + ", filename=" + this.OooO0o0 + ", hot_title=" + this.OooO0o + ", id=" + this.OooO0oO + ", is_collected=" + this.OooO0oo + ", is_liked=" + this.OooO + ", is_vip_video=" + this.OooOO0 + ", labels=" + this.OooOO0O + ", like_count=" + this.OooOO0o + ", play_duration=" + this.OooOOO0 + ", share_count=" + this.OooOOO + ", share_cover=" + this.OooOOOO + ", share_qr_url=" + this.OooOOOo + ", share_url=" + this.OooOOo0 + ", title=" + this.OooOOo + ", user_info=" + this.OooOOoo + ", virtual_duration=" + this.OooOo00 + ")";
        }
    }

    public final String OooO00o() {
        return this.OooO00o;
    }

    public final List<OooO00o> OooO0O0() {
        return this.OooO0O0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1989w4)) {
            return false;
        }
        C1989w4 w4Var = (C1989w4) obj;
        return C1907tw.OooO00o(this.OooO00o, w4Var.OooO00o) && C1907tw.OooO00o(this.OooO0O0, w4Var.OooO0O0);
    }

    public int hashCode() {
        String str = this.OooO00o;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<OooO00o> list = this.OooO0O0;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ChoiceEntity(cursor=" + this.OooO00o + ", items=" + this.OooO0O0 + ")";
    }
}
