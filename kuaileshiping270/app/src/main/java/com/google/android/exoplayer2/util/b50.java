package com.google.android.exoplayer2.util;

import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public final class b50 {
    public final int OooO;
    public final boolean OooO00o;
    public final boolean OooO0O0;
    public final int OooO0OO;
    public final int OooO0Oo;
    public final boolean OooO0o;
    public final boolean OooO0o0;
    public final boolean OooO0oO;
    public final int OooO0oo;
    public final boolean OooOO0;
    public final boolean OooOO0O;
    public final boolean OooOO0o;
    @Nullable
    public String OooOOO0;

    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public boolean OooO00o;
        public boolean OooO0O0;
        public boolean OooO0o;
        public boolean OooO0oO;
        public boolean OooO0oo;
        public int OooO0OO = -1;
        public int OooO0Oo = -1;
        public int OooO0o0 = -1;

        public b50 OooO00o() {
            return new b50(this);
        }

        public OooO00o OooO0O0(int i, TimeUnit timeUnit) {
            if (i >= 0) {
                long seconds = timeUnit.toSeconds(i);
                this.OooO0Oo = seconds > 2147483647L ? Integer.MAX_VALUE : (int) seconds;
                return this;
            }
            throw new IllegalArgumentException("maxStale < 0: " + i);
        }

        public OooO00o OooO0OO() {
            this.OooO00o = true;
            return this;
        }

        public OooO00o OooO0Oo() {
            this.OooO0o = true;
            return this;
        }
    }

    static {
        OooO00o oooO00o = new OooO00o();
        oooO00o.OooO0OO();
        oooO00o.OooO00o();
        OooO00o oooO00o2 = new OooO00o();
        oooO00o2.OooO0Oo();
        oooO00o2.OooO0O0(Integer.MAX_VALUE, TimeUnit.SECONDS);
        oooO00o2.OooO00o();
    }

    public b50(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, @Nullable String str) {
        this.OooO00o = z;
        this.OooO0O0 = z2;
        this.OooO0OO = i;
        this.OooO0Oo = i2;
        this.OooO0o0 = z3;
        this.OooO0o = z4;
        this.OooO0oO = z5;
        this.OooO0oo = i3;
        this.OooO = i4;
        this.OooOO0 = z6;
        this.OooOO0O = z7;
        this.OooOO0o = z8;
        this.OooOOO0 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.util.b50 OooOO0O(com.google.android.exoplayer2.util.r50 r22) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.b50.OooOO0O(com.google.android.exoplayer2.util.r50):com.google.android.exoplayer2.util.b50");
    }

    public boolean OooO() {
        return this.OooO0O0;
    }

    public final String OooO00o() {
        StringBuilder sb = new StringBuilder();
        if (this.OooO00o) {
            sb.append("no-cache, ");
        }
        if (this.OooO0O0) {
            sb.append("no-store, ");
        }
        if (this.OooO0OO != -1) {
            sb.append("max-age=");
            sb.append(this.OooO0OO);
            sb.append(", ");
        }
        if (this.OooO0Oo != -1) {
            sb.append("s-maxage=");
            sb.append(this.OooO0Oo);
            sb.append(", ");
        }
        if (this.OooO0o0) {
            sb.append("private, ");
        }
        if (this.OooO0o) {
            sb.append("public, ");
        }
        if (this.OooO0oO) {
            sb.append("must-revalidate, ");
        }
        if (this.OooO0oo != -1) {
            sb.append("max-stale=");
            sb.append(this.OooO0oo);
            sb.append(", ");
        }
        if (this.OooO != -1) {
            sb.append("min-fresh=");
            sb.append(this.OooO);
            sb.append(", ");
        }
        if (this.OooOO0) {
            sb.append("only-if-cached, ");
        }
        if (this.OooOO0O) {
            sb.append("no-transform, ");
        }
        if (this.OooOO0o) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        return sb.toString();
    }

    public boolean OooO0O0() {
        return this.OooO0o0;
    }

    public boolean OooO0OO() {
        return this.OooO0o;
    }

    public int OooO0Oo() {
        return this.OooO0OO;
    }

    public int OooO0o() {
        return this.OooO;
    }

    public int OooO0o0() {
        return this.OooO0oo;
    }

    public boolean OooO0oO() {
        return this.OooO0oO;
    }

    public boolean OooO0oo() {
        return this.OooO00o;
    }

    public boolean OooOO0() {
        return this.OooOO0;
    }

    public String toString() {
        String str = this.OooOOO0;
        if (str != null) {
            return str;
        }
        String OooO00o2 = OooO00o();
        this.OooOOO0 = OooO00o2;
        return OooO00o2;
    }

    public b50(OooO00o oooO00o) {
        this.OooO00o = oooO00o.OooO00o;
        this.OooO0O0 = oooO00o.OooO0O0;
        this.OooO0OO = oooO00o.OooO0OO;
        this.OooO0Oo = -1;
        this.OooO0o0 = false;
        this.OooO0o = false;
        this.OooO0oO = false;
        this.OooO0oo = oooO00o.OooO0Oo;
        this.OooO = oooO00o.OooO0o0;
        this.OooOO0 = oooO00o.OooO0o;
        this.OooOO0O = oooO00o.OooO0oO;
        this.OooOO0o = oooO00o.OooO0oo;
    }
}
