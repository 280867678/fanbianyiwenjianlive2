package com.squareup.okhttp;

import com.squareup.okhttp.internal.C11892i;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import okio.AbstractC20178e;

/* renamed from: com.squareup.okhttp.v */
/* loaded from: classes5.dex */
public abstract class AbstractC11961v implements Closeable {

    /* renamed from: a */
    private Reader f40719a;

    /* renamed from: a */
    public abstract C11945o mo31889a();

    /* renamed from: b */
    public abstract long mo31888b();

    /* renamed from: c */
    public abstract AbstractC20178e mo31887c();

    /* renamed from: d */
    public final InputStream m31886d() {
        return mo31887c().mo7341g();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    public final byte[] m31885e() throws IOException {
        long b = mo31888b();
        if (b <= 2147483647L) {
            AbstractC20178e c = mo31887c();
            try {
                byte[] w = c.mo7324w();
                C11892i.m32366a(c);
                if (b == -1 || b == w.length) {
                    return w;
                }
                throw new IOException("Content-Length and stream length disagree");
            } catch (Throwable th) {
                C11892i.m32366a(c);
                throw th;
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + b);
        }
    }

    /* renamed from: f */
    public final Reader m31884f() {
        Reader reader = this.f40719a;
        if (reader != null) {
            return reader;
        }
        InputStreamReader inputStreamReader = new InputStreamReader(m31886d(), m31882h());
        this.f40719a = inputStreamReader;
        return inputStreamReader;
    }

    /* renamed from: g */
    public final String m31883g() throws IOException {
        return new String(m31885e(), m31882h().name());
    }

    /* renamed from: h */
    private Charset m31882h() {
        C11945o a = mo31889a();
        return a != null ? a.m32060a(C11892i.f40402d) : C11892i.f40402d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo31887c().close();
    }
}
