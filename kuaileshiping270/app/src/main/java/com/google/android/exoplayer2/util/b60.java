package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.r50;
import java.io.Closeable;
import javax.annotation.Nullable;

/* loaded from: classes5.dex */
public final class b60 implements Closeable {
    public final r50 OooO;
    public final z50 OooO0Oo;
    public final int OooO0o;
    public final x50 OooO0o0;
    public final String OooO0oO;
    @Nullable
    public final q50 OooO0oo;
    @Nullable
    public final c60 OooOO0;
    @Nullable
    public final b60 OooOO0O;
    @Nullable
    public final b60 OooOO0o;
    public final long OooOOO;
    @Nullable
    public final b60 OooOOO0;
    public final long OooOOOO;
    @Nullable
    public final u60 OooOOOo;
    @Nullable
    public volatile b50 OooOOo0;

    public b60(OooO00o oooO00o) {
        this.OooO0Oo = oooO00o.OooO00o;
        this.OooO0o0 = oooO00o.OooO0O0;
        this.OooO0o = oooO00o.OooO0OO;
        this.OooO0oO = oooO00o.OooO0Oo;
        this.OooO0oo = oooO00o.OooO0o0;
        this.OooO = oooO00o.OooO0o.OooO0Oo();
        this.OooOO0 = oooO00o.OooO0oO;
        this.OooOO0O = oooO00o.OooO0oo;
        this.OooOO0o = oooO00o.OooO;
        this.OooOOO0 = oooO00o.OooOO0;
        this.OooOOO = oooO00o.OooOO0O;
        this.OooOOOO = oooO00o.OooOO0o;
        this.OooOOOo = oooO00o.OooOOO0;
    }

    @Nullable
    public c60 OooO00o() {
        return this.OooOO0;
    }

    public b50 OooO0O0() {
        b50 b50Var = this.OooOOo0;
        if (b50Var != null) {
            return b50Var;
        }
        b50 OooOO0O = b50.OooOO0O(this.OooO);
        this.OooOOo0 = OooOO0O;
        return OooOO0O;
    }

    public int OooO0OO() {
        return this.OooO0o;
    }

    @Nullable
    public q50 OooO0Oo() {
        return this.OooO0oo;
    }

    @Nullable
    public String OooO0o0(String str) {
        return OooO0oo(str, null);
    }

    @Nullable
    public String OooO0oo(String str, @Nullable String str2) {
        String OooO0OO = this.OooO.OooO0OO(str);
        return OooO0OO != null ? OooO0OO : str2;
    }

    public r50 OooOO0() {
        return this.OooO;
    }

    public boolean OooOO0O() {
        int i = this.OooO0o;
        return i >= 200 && i < 300;
    }

    public String OooOO0o() {
        return this.OooO0oO;
    }

    public OooO00o OooOOO() {
        return new OooO00o(this);
    }

    @Nullable
    public b60 OooOOO0() {
        return this.OooOO0O;
    }

    @Nullable
    public b60 OooOOOO() {
        return this.OooOOO0;
    }

    public x50 OooOOOo() {
        return this.OooO0o0;
    }

    public z50 OooOOo() {
        return this.OooO0Oo;
    }

    public long OooOOo0() {
        return this.OooOOOO;
    }

    public long OooOOoo() {
        return this.OooOOO;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c60 c60Var = this.OooOO0;
        if (c60Var != null) {
            c60Var.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public String toString() {
        return "Response{protocol=" + this.OooO0o0 + ", code=" + this.OooO0o + ", message=" + this.OooO0oO + ", url=" + this.OooO0Oo.OooOO0() + '}';
    }

    /* loaded from: classes5.dex */
    public static class OooO00o {
        @Nullable
        public b60 OooO;
        @Nullable
        public z50 OooO00o;
        @Nullable
        public x50 OooO0O0;
        public int OooO0OO;
        public String OooO0Oo;
        public r50.OooO00o OooO0o;
        @Nullable
        public q50 OooO0o0;
        @Nullable
        public c60 OooO0oO;
        @Nullable
        public b60 OooO0oo;
        @Nullable
        public b60 OooOO0;
        public long OooOO0O;
        public long OooOO0o;
        @Nullable
        public u60 OooOOO0;

        public OooO00o() {
            this.OooO0OO = -1;
            this.OooO0o = new r50.OooO00o();
        }

        public OooO00o OooO(String str, String str2) {
            this.OooO0o.OooO0oO(str, str2);
            return this;
        }

        public OooO00o OooO00o(String str, String str2) {
            this.OooO0o.OooO00o(str, str2);
            return this;
        }

        public OooO00o OooO0O0(@Nullable c60 c60Var) {
            this.OooO0oO = c60Var;
            return this;
        }

        public b60 OooO0OO() {
            if (this.OooO00o == null) {
                throw new IllegalStateException("request == null");
            } else if (this.OooO0O0 == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.OooO0OO < 0) {
                throw new IllegalStateException("code < 0: " + this.OooO0OO);
            } else if (this.OooO0Oo != null) {
                return new b60(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }

        public OooO00o OooO0Oo(@Nullable b60 b60Var) {
            if (b60Var != null) {
                OooO0o("cacheResponse", b60Var);
            }
            this.OooO = b60Var;
            return this;
        }

        public final void OooO0o(String str, b60 b60Var) {
            if (b60Var.OooOO0 != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (b60Var.OooOO0O != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (b60Var.OooOO0o != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (b60Var.OooOOO0 != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        public final void OooO0o0(b60 b60Var) {
            if (b60Var.OooOO0 != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public OooO00o OooO0oO(int i) {
            this.OooO0OO = i;
            return this;
        }

        public OooO00o OooO0oo(@Nullable q50 q50Var) {
            this.OooO0o0 = q50Var;
            return this;
        }

        public OooO00o OooOO0(r50 r50Var) {
            this.OooO0o = r50Var.OooO0o();
            return this;
        }

        public void OooOO0O(u60 u60Var) {
            this.OooOOO0 = u60Var;
        }

        public OooO00o OooOO0o(String str) {
            this.OooO0Oo = str;
            return this;
        }

        public OooO00o OooOOO(@Nullable b60 b60Var) {
            if (b60Var != null) {
                OooO0o0(b60Var);
            }
            this.OooOO0 = b60Var;
            return this;
        }

        public OooO00o OooOOO0(@Nullable b60 b60Var) {
            if (b60Var != null) {
                OooO0o("networkResponse", b60Var);
            }
            this.OooO0oo = b60Var;
            return this;
        }

        public OooO00o OooOOOO(x50 x50Var) {
            this.OooO0O0 = x50Var;
            return this;
        }

        public OooO00o OooOOOo(long j) {
            this.OooOO0o = j;
            return this;
        }

        public OooO00o OooOOo(long j) {
            this.OooOO0O = j;
            return this;
        }

        public OooO00o OooOOo0(z50 z50Var) {
            this.OooO00o = z50Var;
            return this;
        }

        public OooO00o(b60 b60Var) {
            this.OooO0OO = -1;
            this.OooO00o = b60Var.OooO0Oo;
            this.OooO0O0 = b60Var.OooO0o0;
            this.OooO0OO = b60Var.OooO0o;
            this.OooO0Oo = b60Var.OooO0oO;
            this.OooO0o0 = b60Var.OooO0oo;
            this.OooO0o = b60Var.OooO.OooO0o();
            this.OooO0oO = b60Var.OooOO0;
            this.OooO0oo = b60Var.OooOO0O;
            this.OooO = b60Var.OooOO0o;
            this.OooOO0 = b60Var.OooOOO0;
            this.OooOO0O = b60Var.OooOOO;
            this.OooOO0o = b60Var.OooOOOO;
            this.OooOOO0 = b60Var.OooOOOo;
        }
    }
}
