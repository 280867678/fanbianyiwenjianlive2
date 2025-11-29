package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.r50;
import com.google.android.exoplayer2.util.z50;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public final class n60 {
    @Nullable
    public final z50 OooO00o;
    @Nullable
    public final b60 OooO0O0;

    /* loaded from: classes5.dex */
    public static class OooO00o {
        public long OooO;
        public final long OooO00o;
        public final z50 OooO0O0;
        public final b60 OooO0OO;
        public Date OooO0Oo;
        public Date OooO0o;
        public String OooO0o0;
        public String OooO0oO;
        public Date OooO0oo;
        public long OooOO0;
        public String OooOO0O;
        public int OooOO0o;

        public OooO00o(long j, z50 z50Var, b60 b60Var) {
            this.OooOO0o = -1;
            this.OooO00o = j;
            this.OooO0O0 = z50Var;
            this.OooO0OO = b60Var;
            if (b60Var != null) {
                this.OooO = b60Var.OooOOoo();
                this.OooOO0 = b60Var.OooOOo0();
                r50 OooOO0 = b60Var.OooOO0();
                int OooO0oo = OooOO0.OooO0oo();
                for (int i = 0; i < OooO0oo; i++) {
                    String OooO0o0 = OooOO0.OooO0o0(i);
                    String OooO = OooOO0.OooO(i);
                    if ("Date".equalsIgnoreCase(OooO0o0)) {
                        this.OooO0Oo = f70.OooO0O0(OooO);
                        this.OooO0o0 = OooO;
                    } else if ("Expires".equalsIgnoreCase(OooO0o0)) {
                        this.OooO0oo = f70.OooO0O0(OooO);
                    } else if ("Last-Modified".equalsIgnoreCase(OooO0o0)) {
                        this.OooO0o = f70.OooO0O0(OooO);
                        this.OooO0oO = OooO;
                    } else if ("ETag".equalsIgnoreCase(OooO0o0)) {
                        this.OooOO0O = OooO;
                    } else if ("Age".equalsIgnoreCase(OooO0o0)) {
                        this.OooOO0o = g70.OooO0o(OooO, -1);
                    }
                }
            }
        }

        public static boolean OooO0o0(z50 z50Var) {
            return (z50Var.OooO0OO("If-Modified-Since") == null && z50Var.OooO0OO("If-None-Match") == null) ? false : true;
        }

        public final long OooO00o() {
            Date date = this.OooO0Oo;
            long j = 0;
            if (date != null) {
                j = Math.max(0L, this.OooOO0 - date.getTime());
            }
            int i = this.OooOO0o;
            if (i != -1) {
                j = Math.max(j, TimeUnit.SECONDS.toMillis(i));
            }
            long j2 = this.OooOO0;
            return j + (j2 - this.OooO) + (this.OooO00o - j2);
        }

        public final long OooO0O0() {
            long j;
            long j2;
            b50 OooO0O0 = this.OooO0OO.OooO0O0();
            if (OooO0O0.OooO0Oo() != -1) {
                return TimeUnit.SECONDS.toMillis(OooO0O0.OooO0Oo());
            }
            if (this.OooO0oo != null) {
                Date date = this.OooO0Oo;
                if (date != null) {
                    j2 = date.getTime();
                } else {
                    j2 = this.OooOO0;
                }
                long time = this.OooO0oo.getTime() - j2;
                if (time > 0) {
                    return time;
                }
                return 0L;
            } else if (this.OooO0o == null || this.OooO0OO.OooOOo().OooOO0().OooOoO() != null) {
                return 0L;
            } else {
                Date date2 = this.OooO0Oo;
                if (date2 != null) {
                    j = date2.getTime();
                } else {
                    j = this.OooO;
                }
                long time2 = j - this.OooO0o.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0L;
            }
        }

        public n60 OooO0OO() {
            n60 OooO0Oo = OooO0Oo();
            return (OooO0Oo.OooO00o == null || !this.OooO0O0.OooO0O0().OooOO0()) ? OooO0Oo : new n60(null, null);
        }

        public final n60 OooO0Oo() {
            if (this.OooO0OO == null) {
                return new n60(this.OooO0O0, null);
            }
            if (this.OooO0O0.OooO0o() && this.OooO0OO.OooO0Oo() == null) {
                return new n60(this.OooO0O0, null);
            }
            if (!n60.OooO00o(this.OooO0OO, this.OooO0O0)) {
                return new n60(this.OooO0O0, null);
            }
            b50 OooO0O0 = this.OooO0O0.OooO0O0();
            if (OooO0O0.OooO0oo() || OooO0o0(this.OooO0O0)) {
                return new n60(this.OooO0O0, null);
            }
            b50 OooO0O02 = this.OooO0OO.OooO0O0();
            long OooO00o = OooO00o();
            long OooO0O03 = OooO0O0();
            if (OooO0O0.OooO0Oo() != -1) {
                OooO0O03 = Math.min(OooO0O03, TimeUnit.SECONDS.toMillis(OooO0O0.OooO0Oo()));
            }
            long j = 0;
            long millis = OooO0O0.OooO0o() != -1 ? TimeUnit.SECONDS.toMillis(OooO0O0.OooO0o()) : 0L;
            if (!OooO0O02.OooO0oO() && OooO0O0.OooO0o0() != -1) {
                j = TimeUnit.SECONDS.toMillis(OooO0O0.OooO0o0());
            }
            if (!OooO0O02.OooO0oo()) {
                long j2 = millis + OooO00o;
                if (j2 < j + OooO0O03) {
                    b60.OooO00o OooOOO = this.OooO0OO.OooOOO();
                    if (j2 >= OooO0O03) {
                        OooOOO.OooO00o("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (OooO00o > 86400000 && OooO0o()) {
                        OooOOO.OooO00o("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new n60(null, OooOOO.OooO0OO());
                }
            }
            String str = this.OooOO0O;
            String str2 = "If-Modified-Since";
            if (str != null) {
                str2 = "If-None-Match";
            } else if (this.OooO0o != null) {
                str = this.OooO0oO;
            } else if (this.OooO0Oo == null) {
                return new n60(this.OooO0O0, null);
            } else {
                str = this.OooO0o0;
            }
            r50.OooO00o OooO0o = this.OooO0O0.OooO0o0().OooO0o();
            h60.OooO00o.OooO0O0(OooO0o, str2, str);
            z50.OooO00o OooO0oo = this.OooO0O0.OooO0oo();
            OooO0oo.OooO0Oo(OooO0o.OooO0Oo());
            return new n60(OooO0oo.OooO0O0(), this.OooO0OO);
        }

        public final boolean OooO0o() {
            return this.OooO0OO.OooO0O0().OooO0Oo() == -1 && this.OooO0oo == null;
        }
    }

    public n60(z50 z50Var, b60 b60Var) {
        this.OooO00o = z50Var;
        this.OooO0O0 = b60Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
        if (r3.OooO0O0().OooO0O0() == false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean OooO00o(com.google.android.exoplayer2.util.b60 r3, com.google.android.exoplayer2.util.z50 r4) {
        /*
            int r0 = r3.OooO0OO()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L5a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L5a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L5a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L5a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L5a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L5a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L31
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L5a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L5a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L5a
            switch(r0) {
                case 300: goto L5a;
                case 301: goto L5a;
                case 302: goto L31;
                default: goto L30;
            }
        L30:
            goto L59
        L31:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.OooO0o0(r0)
            if (r0 != 0) goto L5a
            com.google.android.exoplayer2.util.b50 r0 = r3.OooO0O0()
            int r0 = r0.OooO0Oo()
            r1 = -1
            if (r0 != r1) goto L5a
            com.google.android.exoplayer2.util.b50 r0 = r3.OooO0O0()
            boolean r0 = r0.OooO0OO()
            if (r0 != 0) goto L5a
            com.google.android.exoplayer2.util.b50 r0 = r3.OooO0O0()
            boolean r0 = r0.OooO0O0()
            if (r0 == 0) goto L59
            goto L5a
        L59:
            return r2
        L5a:
            com.google.android.exoplayer2.util.b50 r3 = r3.OooO0O0()
            boolean r3 = r3.OooO()
            if (r3 != 0) goto L6f
            com.google.android.exoplayer2.util.b50 r3 = r4.OooO0O0()
            boolean r3 = r3.OooO()
            if (r3 != 0) goto L6f
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.n60.OooO00o(com.google.android.exoplayer2.util.b60, com.google.android.exoplayer2.util.z50):boolean");
    }
}
