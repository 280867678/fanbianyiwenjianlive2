package com.google.android.exoplayer2.util;

import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.s4 */
/* loaded from: classes4.dex */
public final class C1844s4 {
    public final List<OooO00o> OooO00o;
    public final String OooO0O0;
    public final List<OooO0O0> OooO0OO;

    /* renamed from: com.google.android.exoplayer2.util.s4$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public final String OooO00o;
        public final int OooO0O0;
        public final String OooO0OO;
        public final String OooO0Oo;
        public final long OooO0o;
        public final String OooO0o0;

        public final String OooO00o() {
            return this.OooO00o;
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
            return C1907tw.OooO00o(this.OooO00o, oooO00o.OooO00o) && this.OooO0O0 == oooO00o.OooO0O0 && C1907tw.OooO00o(this.OooO0OO, oooO00o.OooO0OO) && C1907tw.OooO00o(this.OooO0Oo, oooO00o.OooO0Oo) && C1907tw.OooO00o(this.OooO0o0, oooO00o.OooO0o0) && this.OooO0o == oooO00o.OooO0o;
        }

        public int hashCode() {
            String str = this.OooO00o;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.OooO0O0) * 31;
            String str2 = this.OooO0OO;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.OooO0Oo;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.OooO0o0;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return ((hashCode3 + i) * 31) + OooO0OO.OooO00o(this.OooO0o);
        }

        public String toString() {
            return "AllActor(avatar=" + this.OooO00o + ", collect_count=" + this.OooO0O0 + ", id=" + this.OooO0OO + ", name=" + this.OooO0Oo + ", stage_name=" + this.OooO0o0 + ", weight=" + this.OooO0o + ")";
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.s4$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 {
        public final OooO00o OooO00o;
        public final List<C3033OooO0O0> OooO0O0;

        /* renamed from: com.google.android.exoplayer2.util.s4$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o {
            public final String OooO00o() {
                throw null;
            }

            public final String OooO0O0() {
                throw null;
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.s4$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C3033OooO0O0 {
            public final boolean OooO;
            public final String OooO00o;
            public final String OooO0O0;
            public final String OooO0OO;
            public final long OooO0Oo;
            public final Object OooO0o;
            public final String OooO0o0;
            public final String OooO0oO;
            public final boolean OooO0oo;
            public final boolean OooOO0;
            public final boolean OooOO0O;
            public final boolean OooOO0o;
            public final int OooOOO;
            public final boolean OooOOO0;
            public final int OooOOOO;
            public final String OooOOOo;
            public final String OooOOo;
            public final long OooOOo0;
            public final int OooOOoo;

            public final String OooO00o() {
                return this.OooOOOo;
            }

            public final String OooO0O0() {
                return this.OooOOo;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C3033OooO0O0)) {
                    return false;
                }
                C3033OooO0O0 oooO0O0 = (C3033OooO0O0) obj;
                return C1907tw.OooO00o(this.OooO00o, oooO0O0.OooO00o) && C1907tw.OooO00o(this.OooO0O0, oooO0O0.OooO0O0) && C1907tw.OooO00o(this.OooO0OO, oooO0O0.OooO0OO) && this.OooO0Oo == oooO0O0.OooO0Oo && C1907tw.OooO00o(this.OooO0o0, oooO0O0.OooO0o0) && C1907tw.OooO00o(this.OooO0o, oooO0O0.OooO0o) && C1907tw.OooO00o(this.OooO0oO, oooO0O0.OooO0oO) && this.OooO0oo == oooO0O0.OooO0oo && this.OooO == oooO0O0.OooO && this.OooOO0 == oooO0O0.OooOO0 && this.OooOO0O == oooO0O0.OooOO0O && this.OooOO0o == oooO0O0.OooOO0o && this.OooOOO0 == oooO0O0.OooOOO0 && this.OooOOO == oooO0O0.OooOOO && this.OooOOOO == oooO0O0.OooOOOO && C1907tw.OooO00o(this.OooOOOo, oooO0O0.OooOOOo) && this.OooOOo0 == oooO0O0.OooOOo0 && C1907tw.OooO00o(this.OooOOo, oooO0O0.OooOOo) && this.OooOOoo == oooO0O0.OooOOoo;
            }

            public int hashCode() {
                String str = this.OooO00o;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.OooO0O0;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.OooO0OO;
                int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + OooO0OO.OooO00o(this.OooO0Oo)) * 31;
                String str4 = this.OooO0o0;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                Object obj = this.OooO0o;
                int hashCode5 = (hashCode4 + (obj != null ? obj.hashCode() : 0)) * 31;
                String str5 = this.OooO0oO;
                int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
                boolean z = this.OooO0oo;
                int i2 = 1;
                if (z) {
                    z = true;
                }
                int i3 = z ? 1 : 0;
                int i4 = z ? 1 : 0;
                int i5 = (hashCode6 + i3) * 31;
                boolean z2 = this.OooO;
                if (z2) {
                    z2 = true;
                }
                int i6 = z2 ? 1 : 0;
                int i7 = z2 ? 1 : 0;
                int i8 = (i5 + i6) * 31;
                boolean z3 = this.OooOO0;
                if (z3) {
                    z3 = true;
                }
                int i9 = z3 ? 1 : 0;
                int i10 = z3 ? 1 : 0;
                int i11 = (i8 + i9) * 31;
                boolean z4 = this.OooOO0O;
                if (z4) {
                    z4 = true;
                }
                int i12 = z4 ? 1 : 0;
                int i13 = z4 ? 1 : 0;
                int i14 = (i11 + i12) * 31;
                boolean z5 = this.OooOO0o;
                if (z5) {
                    z5 = true;
                }
                int i15 = z5 ? 1 : 0;
                int i16 = z5 ? 1 : 0;
                int i17 = (i14 + i15) * 31;
                boolean z6 = this.OooOOO0;
                if (!z6) {
                    i2 = z6 ? 1 : 0;
                }
                int i18 = (((((i17 + i2) * 31) + this.OooOOO) * 31) + this.OooOOOO) * 31;
                String str6 = this.OooOOOo;
                int hashCode7 = (((i18 + (str6 != null ? str6.hashCode() : 0)) * 31) + OooO0OO.OooO00o(this.OooOOo0)) * 31;
                String str7 = this.OooOOo;
                if (str7 != null) {
                    i = str7.hashCode();
                }
                return ((hashCode7 + i) * 31) + this.OooOOoo;
            }

            public String toString() {
                return "Item(audit_status=" + this.OooO00o + ", content=" + this.OooO0O0 + ", cover=" + this.OooO0OO + ", created_time=" + this.OooO0Oo + ", film_number=" + this.OooO0o0 + ", gif_cover=" + this.OooO0o + ", id=" + this.OooO0oO + ", is_chinese_subtitle=" + this.OooO0oo + ", is_coded=" + this.OooO + ", is_deleted=" + this.OooOO0 + ", is_hd=" + this.OooOO0O + ", is_vertical=" + this.OooOO0o + ", is_vip_video=" + this.OooOOO0 + ", play_duration=" + this.OooOOO + ", recommend_weight=" + this.OooOOOO + ", title=" + this.OooOOOo + ", updated_time=" + this.OooOOo0 + ", vertical_cover=" + this.OooOOo + ", virtual_duration=" + this.OooOOoo + ")";
            }
        }

        public final OooO00o OooO00o() {
            return this.OooO00o;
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
            OooO00o oooO00o = this.OooO00o;
            int i = 0;
            int hashCode = (oooO00o != null ? oooO00o.hashCode() : 0) * 31;
            List<C3033OooO0O0> list = this.OooO0O0;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "PopularActor(actor_info=" + this.OooO00o + ", items=" + this.OooO0O0 + ")";
        }
    }

    public final List<OooO00o> OooO00o() {
        return this.OooO00o;
    }

    public final String OooO0O0() {
        return this.OooO0O0;
    }

    public final List<OooO0O0> OooO0OO() {
        return this.OooO0OO;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844s4)) {
            return false;
        }
        C1844s4 s4Var = (C1844s4) obj;
        return C1907tw.OooO00o(this.OooO00o, s4Var.OooO00o) && C1907tw.OooO00o(this.OooO0O0, s4Var.OooO0O0) && C1907tw.OooO00o(this.OooO0OO, s4Var.OooO0OO);
    }

    public int hashCode() {
        List<OooO00o> list = this.OooO00o;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.OooO0O0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<OooO0O0> list2 = this.OooO0OO;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "AvNavInActressEntity(all_actors=" + this.OooO00o + ", cursor=" + this.OooO0O0 + ", popular_actors=" + this.OooO0OO + ")";
    }
}
