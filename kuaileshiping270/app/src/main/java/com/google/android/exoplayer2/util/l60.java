package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.n60;
import com.google.android.exoplayer2.util.r50;
import com.google.android.exoplayer2.util.t50;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* loaded from: classes5.dex */
public final class l60 implements t50 {
    @Nullable
    public final q60 OooO00o;

    /* loaded from: classes5.dex */
    public class OooO00o implements Source {
        public boolean OooO0Oo;
        public final /* synthetic */ m60 OooO0o;
        public final /* synthetic */ BufferedSource OooO0o0;
        public final /* synthetic */ BufferedSink OooO0oO;

        public OooO00o(l60 l60Var, BufferedSource bufferedSource, m60 m60Var, BufferedSink bufferedSink) {
            this.OooO0o0 = bufferedSource;
            this.OooO0o = m60Var;
            this.OooO0oO = bufferedSink;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.OooO0Oo && !j60.OooOOOO(this, 100, TimeUnit.MILLISECONDS)) {
                this.OooO0Oo = true;
                this.OooO0o.OooO00o();
            }
            this.OooO0o0.close();
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            try {
                long read = this.OooO0o0.read(buffer, j);
                if (read == -1) {
                    if (!this.OooO0Oo) {
                        this.OooO0Oo = true;
                        this.OooO0oO.close();
                    }
                    return -1L;
                }
                buffer.copyTo(this.OooO0oO.buffer(), buffer.size() - read, read);
                this.OooO0oO.emitCompleteSegments();
                return read;
            } catch (IOException e) {
                if (!this.OooO0Oo) {
                    this.OooO0Oo = true;
                    this.OooO0o.OooO00o();
                }
                throw e;
            }
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.OooO0o0.timeout();
        }
    }

    public l60(@Nullable q60 q60Var) {
        this.OooO00o = q60Var;
    }

    public static r50 OooO0OO(r50 r50Var, r50 r50Var2) {
        r50.OooO00o oooO00o = new r50.OooO00o();
        int OooO0oo = r50Var.OooO0oo();
        for (int i = 0; i < OooO0oo; i++) {
            String OooO0o0 = r50Var.OooO0o0(i);
            String OooO = r50Var.OooO(i);
            if ((!"Warning".equalsIgnoreCase(OooO0o0) || !OooO.startsWith("1")) && (OooO0Oo(OooO0o0) || !OooO0o0(OooO0o0) || r50Var2.OooO0OO(OooO0o0) == null)) {
                h60.OooO00o.OooO0O0(oooO00o, OooO0o0, OooO);
            }
        }
        int OooO0oo2 = r50Var2.OooO0oo();
        for (int i2 = 0; i2 < OooO0oo2; i2++) {
            String OooO0o02 = r50Var2.OooO0o0(i2);
            if (!OooO0Oo(OooO0o02) && OooO0o0(OooO0o02)) {
                h60.OooO00o.OooO0O0(oooO00o, OooO0o02, r50Var2.OooO(i2));
            }
        }
        return oooO00o.OooO0Oo();
    }

    public static boolean OooO0Oo(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }

    public static b60 OooO0o(b60 b60Var) {
        if (b60Var == null || b60Var.OooO00o() == null) {
            return b60Var;
        }
        b60.OooO00o OooOOO = b60Var.OooOOO();
        OooOOO.OooO0O0(null);
        return OooOOO.OooO0OO();
    }

    public static boolean OooO0o0(String str) {
        return !"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    @Override // com.google.android.exoplayer2.util.t50
    public b60 OooO00o(t50.OooO00o oooO00o) throws IOException {
        q60 q60Var = this.OooO00o;
        b60 OooO0o0 = q60Var != null ? q60Var.OooO0o0(oooO00o.OooO00o()) : null;
        n60 OooO0OO = new n60.OooO00o(System.currentTimeMillis(), oooO00o.OooO00o(), OooO0o0).OooO0OO();
        z50 z50Var = OooO0OO.OooO00o;
        b60 b60Var = OooO0OO.OooO0O0;
        q60 q60Var2 = this.OooO00o;
        if (q60Var2 != null) {
            q60Var2.OooO0O0(OooO0OO);
        }
        if (OooO0o0 != null && b60Var == null) {
            j60.OooO0o(OooO0o0.OooO00o());
        }
        if (z50Var == null && b60Var == null) {
            b60.OooO00o oooO00o2 = new b60.OooO00o();
            oooO00o2.OooOOo0(oooO00o.OooO00o());
            oooO00o2.OooOOOO(x50.HTTP_1_1);
            oooO00o2.OooO0oO(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED);
            oooO00o2.OooOO0o("Unsatisfiable Request (only-if-cached)");
            oooO00o2.OooO0O0(j60.OooO0Oo);
            oooO00o2.OooOOo(-1L);
            oooO00o2.OooOOOo(System.currentTimeMillis());
            return oooO00o2.OooO0OO();
        } else if (z50Var == null) {
            b60.OooO00o OooOOO = b60Var.OooOOO();
            OooOOO.OooO0Oo(OooO0o(b60Var));
            return OooOOO.OooO0OO();
        } else {
            try {
                b60 OooO0o02 = oooO00o.OooO0o0(z50Var);
                if (OooO0o02 == null && OooO0o0 != null) {
                }
                if (b60Var != null) {
                    if (OooO0o02.OooO0OO() == 304) {
                        b60.OooO00o OooOOO2 = b60Var.OooOOO();
                        OooOOO2.OooOO0(OooO0OO(b60Var.OooOO0(), OooO0o02.OooOO0()));
                        OooOOO2.OooOOo(OooO0o02.OooOOoo());
                        OooOOO2.OooOOOo(OooO0o02.OooOOo0());
                        OooOOO2.OooO0Oo(OooO0o(b60Var));
                        OooOOO2.OooOOO0(OooO0o(OooO0o02));
                        b60 OooO0OO2 = OooOOO2.OooO0OO();
                        OooO0o02.OooO00o().close();
                        this.OooO00o.OooO00o();
                        this.OooO00o.OooO0o(b60Var, OooO0OO2);
                        return OooO0OO2;
                    }
                    j60.OooO0o(b60Var.OooO00o());
                }
                b60.OooO00o OooOOO3 = OooO0o02.OooOOO();
                OooOOO3.OooO0Oo(OooO0o(b60Var));
                OooOOO3.OooOOO0(OooO0o(OooO0o02));
                b60 OooO0OO3 = OooOOO3.OooO0OO();
                if (this.OooO00o != null) {
                    if (g70.OooO0OO(OooO0OO3) && n60.OooO00o(OooO0OO3, z50Var)) {
                        return OooO0O0(this.OooO00o.OooO0Oo(OooO0OO3), OooO0OO3);
                    }
                    if (h70.OooO00o(z50Var.OooO0oO())) {
                        try {
                            this.OooO00o.OooO0OO(z50Var);
                        } catch (IOException unused) {
                        }
                    }
                }
                return OooO0OO3;
            } finally {
                if (OooO0o0 != null) {
                    j60.OooO0o(OooO0o0.OooO00o());
                }
            }
        }
    }

    public final b60 OooO0O0(m60 m60Var, b60 b60Var) throws IOException {
        Sink OooO0O0;
        if (m60Var == null || (OooO0O0 = m60Var.OooO0O0()) == null) {
            return b60Var;
        }
        OooO00o oooO00o = new OooO00o(this, b60Var.OooO00o().OooOOOO(), m60Var, Okio.buffer(OooO0O0));
        String OooO0o0 = b60Var.OooO0o0("Content-Type");
        long OooO0oo = b60Var.OooO00o().OooO0oo();
        b60.OooO00o OooOOO = b60Var.OooOOO();
        OooOOO.OooO0O0(new j70(OooO0o0, OooO0oo, Okio.buffer(oooO00o)));
        return OooOOO.OooO0OO();
    }
}
