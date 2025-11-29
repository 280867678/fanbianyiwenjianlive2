package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.c50;
import java.io.IOException;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* loaded from: classes6.dex */
public final class xa0<T> implements na0<T> {
    @GuardedBy("this")
    @Nullable
    public c50 OooO;
    public final cb0 OooO0Oo;
    public final c50.OooO00o OooO0o;
    public final Object[] OooO0o0;
    public final ra0<c60, T> OooO0oO;
    public volatile boolean OooO0oo;
    @GuardedBy("this")
    @Nullable
    public Throwable OooOO0;
    @GuardedBy("this")
    public boolean OooOO0O;

    /* loaded from: classes6.dex */
    public class OooO00o implements d50 {
        public final /* synthetic */ pa0 OooO0Oo;

        public OooO00o(pa0 pa0Var) {
            this.OooO0Oo = pa0Var;
        }

        public final void OooO00o(Throwable th) {
            try {
                this.OooO0Oo.OooO00o(xa0.this, th);
            } catch (Throwable th2) {
                ib0.OooOOoo(th2);
                th2.printStackTrace();
            }
        }

        @Override // com.google.android.exoplayer2.util.d50
        public void onFailure(c50 c50Var, IOException iOException) {
            OooO00o(iOException);
        }

        @Override // com.google.android.exoplayer2.util.d50
        public void onResponse(c50 c50Var, b60 b60Var) {
            try {
                try {
                    this.OooO0Oo.OooO0O0(xa0.this, xa0.this.OooO(b60Var));
                } catch (Throwable th) {
                    ib0.OooOOoo(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                ib0.OooOOoo(th2);
                OooO00o(th2);
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends c60 {
        public final BufferedSource OooO0o;
        public final c60 OooO0o0;
        @Nullable
        public IOException OooO0oO;

        /* loaded from: classes6.dex */
        public class OooO00o extends ForwardingSource {
            public OooO00o(Source source) {
                super(source);
            }

            @Override // okio.ForwardingSource, okio.Source
            public long read(Buffer buffer, long j) throws IOException {
                try {
                    return super.read(buffer, j);
                } catch (IOException e) {
                    OooO0O0.this.OooO0oO = e;
                    throw e;
                }
            }
        }

        public OooO0O0(c60 c60Var) {
            this.OooO0o0 = c60Var;
            this.OooO0o = Okio.buffer(new OooO00o(c60Var.OooOOOO()));
        }

        @Override // com.google.android.exoplayer2.util.c60
        public long OooO0oo() {
            return this.OooO0o0.OooO0oo();
        }

        @Override // com.google.android.exoplayer2.util.c60
        public u50 OooOO0() {
            return this.OooO0o0.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.c60
        public BufferedSource OooOOOO() {
            return this.OooO0o;
        }

        public void OooOOo0() throws IOException {
            IOException iOException = this.OooO0oO;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // com.google.android.exoplayer2.util.c60, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.OooO0o0.close();
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0OO extends c60 {
        public final long OooO0o;
        @Nullable
        public final u50 OooO0o0;

        public OooO0OO(@Nullable u50 u50Var, long j) {
            this.OooO0o0 = u50Var;
            this.OooO0o = j;
        }

        @Override // com.google.android.exoplayer2.util.c60
        public long OooO0oo() {
            return this.OooO0o;
        }

        @Override // com.google.android.exoplayer2.util.c60
        public u50 OooOO0() {
            return this.OooO0o0;
        }

        @Override // com.google.android.exoplayer2.util.c60
        public BufferedSource OooOOOO() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public xa0(cb0 cb0Var, Object[] objArr, c50.OooO00o oooO00o, ra0<c60, T> ra0Var) {
        this.OooO0Oo = cb0Var;
        this.OooO0o0 = objArr;
        this.OooO0o = oooO00o;
        this.OooO0oO = ra0Var;
    }

    /* JADX WARN: Finally extract failed */
    public db0<T> OooO(b60 b60Var) throws IOException {
        c60 OooO00o2 = b60Var.OooO00o();
        b60.OooO00o OooOOO = b60Var.OooOOO();
        OooOOO.OooO0O0(new OooO0OO(OooO00o2.OooOO0(), OooO00o2.OooO0oo()));
        b60 OooO0OO2 = OooOOO.OooO0OO();
        int OooO0OO3 = OooO0OO2.OooO0OO();
        if (OooO0OO3 < 200 || OooO0OO3 >= 300) {
            try {
                db0<T> OooO0OO4 = db0.OooO0OO(ib0.OooO00o(OooO00o2), OooO0OO2);
                OooO00o2.close();
                return OooO0OO4;
            } catch (Throwable th) {
                OooO00o2.close();
                throw th;
            }
        } else if (OooO0OO3 == 204 || OooO0OO3 == 205) {
            OooO00o2.close();
            return db0.OooO0o(null, OooO0OO2);
        } else {
            OooO0O0 oooO0O0 = new OooO0O0(OooO00o2);
            try {
                return db0.OooO0o(this.OooO0oO.OooO00o(oooO0O0), OooO0OO2);
            } catch (RuntimeException e) {
                oooO0O0.OooOOo0();
                throw e;
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.na0
    public synchronized z50 OooO00o() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return OooO0oo().OooO00o();
    }

    @Override // com.google.android.exoplayer2.util.na0
    public boolean OooO0O0() {
        boolean z = true;
        if (this.OooO0oo) {
            return true;
        }
        synchronized (this) {
            if (this.OooO == null || !this.OooO.OooO0O0()) {
                z = false;
            }
        }
        return z;
    }

    @Override // com.google.android.exoplayer2.util.na0
    public void OooO0Oo(pa0<T> pa0Var) {
        c50 c50Var;
        Throwable th;
        Objects.requireNonNull(pa0Var, "callback == null");
        synchronized (this) {
            if (!this.OooOO0O) {
                this.OooOO0O = true;
                c50Var = this.OooO;
                th = this.OooOO0;
                if (c50Var == null && th == null) {
                    c50 OooO0oO = OooO0oO();
                    this.OooO = OooO0oO;
                    c50Var = OooO0oO;
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th != null) {
            pa0Var.OooO00o(this, th);
            return;
        }
        if (this.OooO0oo) {
            c50Var.cancel();
        }
        c50Var.OooO0OO(new OooO00o(pa0Var));
    }

    /* renamed from: OooO0o */
    public xa0<T> clone() {
        return new xa0<>(this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO0oO);
    }

    public final c50 OooO0oO() throws IOException {
        c50 OooO0o = this.OooO0o.OooO0o(this.OooO0Oo.OooO00o(this.OooO0o0));
        if (OooO0o != null) {
            return OooO0o;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    @GuardedBy("this")
    public final c50 OooO0oo() throws IOException {
        c50 c50Var = this.OooO;
        if (c50Var != null) {
            return c50Var;
        }
        Throwable th = this.OooOO0;
        if (th == null) {
            try {
                c50 OooO0oO = OooO0oO();
                this.OooO = OooO0oO;
                return OooO0oO;
            } catch (IOException | Error | RuntimeException e) {
                ib0.OooOOoo(e);
                this.OooOO0 = e;
                throw e;
            }
        } else if (th instanceof IOException) {
            throw ((IOException) th);
        } else if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        } else {
            throw ((Error) th);
        }
    }

    @Override // com.google.android.exoplayer2.util.na0
    public void cancel() {
        c50 c50Var;
        this.OooO0oo = true;
        synchronized (this) {
            c50Var = this.OooO;
        }
        if (c50Var != null) {
            c50Var.cancel();
        }
    }
}
