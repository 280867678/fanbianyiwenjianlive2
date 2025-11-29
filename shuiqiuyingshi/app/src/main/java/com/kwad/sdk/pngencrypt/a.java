package com.kwad.sdk.pngencrypt;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class a implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    static final /* synthetic */ boolean f3661a = true;

    /* renamed from: b  reason: collision with root package name */
    private InputStream f3662b;
    private byte[] c;
    private int d;
    private int e;
    private boolean f;
    private boolean g;
    private long h;

    public a(InputStream inputStream) {
        this(inputStream, 16384);
    }

    private a(InputStream inputStream, int i) {
        this.f = false;
        this.g = true;
        this.h = 0L;
        this.f3662b = inputStream;
        this.c = new byte[16384];
    }

    private void a() {
        if (this.d > 0 || this.f) {
            return;
        }
        try {
            this.e = 0;
            int read = this.f3662b.read(this.c);
            this.d = read;
            if (read == 0) {
                com.kwad.sdk.core.d.b.a(new PngjException("This should not happen: stream.read(buf) returned 0"));
            } else if (read < 0) {
                close();
            } else {
                this.h += read;
            }
        } catch (IOException e) {
            com.kwad.sdk.core.d.b.a(new PngjException(e));
        }
    }

    private int b(f fVar, int i) {
        a();
        if (i <= 0 || i >= this.d) {
            i = this.d;
        }
        if (i <= 0) {
            if (!this.f) {
                com.kwad.sdk.core.d.b.a(new PngjException("This should not happen"));
            }
            return fVar.b() ? -1 : 0;
        }
        int a2 = fVar.a(this.c, this.e, i);
        if (a2 > 0) {
            this.e += a2;
            int i2 = this.d - a2;
            this.d = i2;
            if (!f3661a && i2 < 0) {
                throw new AssertionError();
            }
        }
        if (a2 > 0) {
            return a2;
        }
        if (!fVar.b()) {
            com.kwad.sdk.core.d.b.a(new PngjException("This should not happen!"));
        }
        return -1;
    }

    public final int a(f fVar) {
        return b(fVar, Integer.MAX_VALUE);
    }

    public final int a(f fVar, int i) {
        int i2 = 36;
        while (i2 > 0) {
            int b2 = b(fVar, i2);
            if (b2 <= 0) {
                return b2;
            }
            i2 -= b2;
        }
        if (f3661a || i2 == 0) {
            return 36;
        }
        throw new AssertionError();
    }

    public final void a(boolean z) {
        this.g = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f = true;
        this.c = null;
        this.d = 0;
        this.e = 0;
        InputStream inputStream = this.f3662b;
        if (inputStream != null && this.g) {
            com.kwad.sdk.crash.utils.b.a(inputStream);
        }
        this.f3662b = null;
    }
}
