package tencent.p332jt;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;
import tencent.p363kt.C3002e;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.C5969f;

/* compiled from: ResponseBody.java */
/* renamed from: tencent.jt.k0 */
/* loaded from: classes.dex */
public abstract class AbstractC2797k0 implements Closeable {
    @Nullable

    /* renamed from: a */
    public Reader f12204a;

    /* compiled from: ResponseBody.java */
    /* renamed from: tencent.jt.k0$a */
    /* loaded from: classes.dex */
    public static final class C2798a extends Reader {

        /* renamed from: a */
        public final BufferedSource f12205a;

        /* renamed from: b */
        public final Charset f12206b;

        /* renamed from: c */
        public boolean f12207c;
        @Nullable

        /* renamed from: d */
        public Reader f12208d;

        public C2798a(BufferedSource hVar, Charset charset) {
            this.f12205a = hVar;
            this.f12206b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f12207c = true;
            Reader reader = this.f12208d;
            if (reader != null) {
                reader.close();
            } else {
                this.f12205a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            if (!this.f12207c) {
                Reader reader = this.f12208d;
                if (reader == null) {
                    InputStreamReader inputStreamReader = new InputStreamReader(this.f12205a.mo2070i0(), C3002e.m7307a(this.f12205a, this.f12206b));
                    this.f12208d = inputStreamReader;
                    reader = inputStreamReader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    /* renamed from: S */
    public static AbstractC2797k0 m7635S(@Nullable MediaType yVar, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (yVar != null && (charset = yVar.m7570a(null)) == null) {
            charset = StandardCharsets.UTF_8;
            yVar = MediaType.m7568c(yVar + "; charset=utf-8");
        }
        C5969f D0 = new C5969f().m2134D0(str, 0, str.length(), charset);
        return new ResponseBody(yVar, D0.f22791b, D0);
    }

    /* renamed from: b */
    public static /* synthetic */ void m7633b(Throwable th, AutoCloseable autoCloseable) {
        if (th != null) {
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
        } else {
            autoCloseable.close();
        }
    }

    @Nullable
    /* renamed from: Q */
    public abstract MediaType mo5351Q();

    /* renamed from: T */
    public abstract BufferedSource mo5350T();

    /* renamed from: W */
    public final String m7634W() {
        BufferedSource T = mo5350T();
        try {
            MediaType Q = mo5351Q();
            String h0 = T.mo2071h0(C3002e.m7307a(T, Q != null ? Q.m7570a(StandardCharsets.UTF_8) : StandardCharsets.UTF_8));
            m7633b(null, T);
            return h0;
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C3002e.m7303e(mo5350T());
    }

    /* renamed from: q */
    public final InputStream m7632q() {
        return mo5350T().mo2070i0();
    }

    /* renamed from: s */
    public abstract long mo5349s();
}
