package com.google.android.exoplayer2.util;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSource;

/* loaded from: classes5.dex */
public abstract class c60 implements Closeable {
    @Nullable
    public Reader OooO0Oo;

    /* loaded from: classes5.dex */
    public class OooO00o extends c60 {
        public final /* synthetic */ long OooO0o;
        public final /* synthetic */ u50 OooO0o0;
        public final /* synthetic */ BufferedSource OooO0oO;

        public OooO00o(u50 u50Var, long j, BufferedSource bufferedSource) {
            this.OooO0o0 = u50Var;
            this.OooO0o = j;
            this.OooO0oO = bufferedSource;
        }

        @Override // com.google.android.exoplayer2.util.c60
        public long OooO0oo() {
            return this.OooO0o;
        }

        @Override // com.google.android.exoplayer2.util.c60
        @Nullable
        public u50 OooOO0() {
            return this.OooO0o0;
        }

        @Override // com.google.android.exoplayer2.util.c60
        public BufferedSource OooOOOO() {
            return this.OooO0oO;
        }
    }

    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends Reader {
        public final BufferedSource OooO0Oo;
        public boolean OooO0o;
        public final Charset OooO0o0;
        @Nullable
        public Reader OooO0oO;

        public OooO0O0(BufferedSource bufferedSource, Charset charset) {
            this.OooO0Oo = bufferedSource;
            this.OooO0o0 = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.OooO0o = true;
            Reader reader = this.OooO0oO;
            if (reader != null) {
                reader.close();
            } else {
                this.OooO0Oo.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (!this.OooO0o) {
                Reader reader = this.OooO0oO;
                if (reader == null) {
                    InputStreamReader inputStreamReader = new InputStreamReader(this.OooO0Oo.inputStream(), j60.OooO0O0(this.OooO0Oo, this.OooO0o0));
                    this.OooO0oO = inputStreamReader;
                    reader = inputStreamReader;
                }
                return reader.read(cArr, i, i2);
            }
            throw new IOException("Stream closed");
        }
    }

    public static /* synthetic */ void OooO00o(Throwable th, AutoCloseable autoCloseable) {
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

    public static c60 OooOO0o(@Nullable u50 u50Var, long j, BufferedSource bufferedSource) {
        if (bufferedSource != null) {
            return new OooO00o(u50Var, j, bufferedSource);
        }
        throw new NullPointerException("source == null");
    }

    public static c60 OooOOO(@Nullable u50 u50Var, byte[] bArr) {
        return OooOO0o(u50Var, bArr.length, new Buffer().write(bArr));
    }

    public static c60 OooOOO0(@Nullable u50 u50Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        if (u50Var != null && (charset = u50Var.OooO00o()) == null) {
            charset = StandardCharsets.UTF_8;
            u50Var = u50.OooO0Oo(u50Var + "; charset=utf-8");
        }
        Buffer writeString = new Buffer().writeString(str, charset);
        return OooOO0o(u50Var, writeString.size(), writeString);
    }

    public final InputStream OooO0O0() {
        return OooOOOO().inputStream();
    }

    public final byte[] OooO0OO() throws IOException {
        long OooO0oo = OooO0oo();
        if (OooO0oo <= 2147483647L) {
            th = null;
            try {
                byte[] readByteArray = OooOOOO().readByteArray();
                if (OooO0oo == -1 || OooO0oo == readByteArray.length) {
                    return readByteArray;
                }
                throw new IOException("Content-Length (" + OooO0oo + ") and stream length (" + readByteArray.length + ") disagree");
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            throw new IOException("Cannot buffer entire body for content length: " + OooO0oo);
        }
    }

    public final Reader OooO0Oo() {
        Reader reader = this.OooO0Oo;
        if (reader != null) {
            return reader;
        }
        OooO0O0 oooO0O0 = new OooO0O0(OooOOOO(), OooO0o0());
        this.OooO0Oo = oooO0O0;
        return oooO0O0;
    }

    public final Charset OooO0o0() {
        u50 OooOO0 = OooOO0();
        return OooOO0 != null ? OooOO0.OooO0O0(StandardCharsets.UTF_8) : StandardCharsets.UTF_8;
    }

    public abstract long OooO0oo();

    @Nullable
    public abstract u50 OooOO0();

    public abstract BufferedSource OooOOOO();

    public final String OooOOOo() throws IOException {
        BufferedSource OooOOOO = OooOOOO();
        try {
            String readString = OooOOOO.readString(j60.OooO0O0(OooOOOO, OooO0o0()));
            if (OooOOOO != null) {
                OooO00o(null, OooOOOO);
            }
            return readString;
        } finally {
            try {
                throw th;
            } catch (Throwable th) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        j60.OooO0o(OooOOOO());
    }
}
