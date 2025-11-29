package com.google.android.exoplayer2.util;

import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.b5 */
/* loaded from: classes4.dex */
public final class C1237b5 {
    public final String OooO00o;
    public final List<OooO00o> OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.b5$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public final String OooO00o;
        public final String OooO0O0;
        public final List<C3011OooO00o> OooO0OO;

        /* renamed from: com.google.android.exoplayer2.util.b5$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C3011OooO00o {
            public final String OooO;
            public final String OooO00o;
            public final String OooO0O0;
            public final long OooO0OO;
            public final String OooO0Oo;
            public final boolean OooO0o;
            public final boolean OooO0o0;
            public final int OooO0oO;
            public final int OooO0oo;

            public final String OooO00o() {
                return this.OooO0O0;
            }

            public final String OooO0O0() {
                return this.OooO0Oo;
            }

            public final String OooO0OO() {
                return this.OooO;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C3011OooO00o)) {
                    return false;
                }
                C3011OooO00o oooO00o = (C3011OooO00o) obj;
                return C1907tw.OooO00o(this.OooO00o, oooO00o.OooO00o) && C1907tw.OooO00o(this.OooO0O0, oooO00o.OooO0O0) && this.OooO0OO == oooO00o.OooO0OO && C1907tw.OooO00o(this.OooO0Oo, oooO00o.OooO0Oo) && this.OooO0o0 == oooO00o.OooO0o0 && this.OooO0o == oooO00o.OooO0o && this.OooO0oO == oooO00o.OooO0oO && this.OooO0oo == oooO00o.OooO0oo && C1907tw.OooO00o(this.OooO, oooO00o.OooO);
            }

            public int hashCode() {
                String str = this.OooO00o;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.OooO0O0;
                int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + OooO0OO.OooO00o(this.OooO0OO)) * 31;
                String str3 = this.OooO0Oo;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                boolean z = this.OooO0o0;
                int i2 = 1;
                if (z) {
                    z = true;
                }
                int i3 = z ? 1 : 0;
                int i4 = z ? 1 : 0;
                int i5 = (hashCode3 + i3) * 31;
                boolean z2 = this.OooO0o;
                if (!z2) {
                    i2 = z2 ? 1 : 0;
                }
                int i6 = (((((i5 + i2) * 31) + this.OooO0oO) * 31) + this.OooO0oo) * 31;
                String str4 = this.OooO;
                if (str4 != null) {
                    i = str4.hashCode();
                }
                return i6 + i;
            }

            public String toString() {
                return "Item(audit_status=" + this.OooO00o + ", cover=" + this.OooO0O0 + ", created_time=" + this.OooO0OO + ", id=" + this.OooO0Oo + ", is_hd=" + this.OooO0o0 + ", is_vip_video=" + this.OooO0o + ", like_count=" + this.OooO0oO + ", play_duration=" + this.OooO0oo + ", title=" + this.OooO + ")";
            }
        }

        public final String OooO00o() {
            return this.OooO00o;
        }

        public final String OooO0O0() {
            return this.OooO0O0;
        }

        public final List<C3011OooO00o> OooO0OO() {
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
            List<C3011OooO00o> list = this.OooO0OO;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "Item(channel_id=" + this.OooO00o + ", channel_title=" + this.OooO0O0 + ", items=" + this.OooO0OO + ")";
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
        if (!(obj instanceof C1237b5)) {
            return false;
        }
        C1237b5 b5Var = (C1237b5) obj;
        return C1907tw.OooO00o(this.OooO00o, b5Var.OooO00o) && C1907tw.OooO00o(this.OooO0O0, b5Var.OooO0O0);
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
        return "ShortVideoNavInRecEntity(cursor=" + this.OooO00o + ", items=" + this.OooO0O0 + ")";
    }
}
