package com.amazonaws.services.p092s3.internal.crypto;

import com.amazonaws.internal.SdkInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.amazonaws.services.s3.internal.crypto.AdjustedRangeInputStream */
/* loaded from: classes2.dex */
public class AdjustedRangeInputStream extends SdkInputStream {

    /* renamed from: a */
    private InputStream f8446a;

    /* renamed from: b */
    private long f8447b;

    /* renamed from: c */
    private boolean f8448c = false;

    public AdjustedRangeInputStream(InputStream inputStream, long j, long j2) throws IOException {
        this.f8446a = inputStream;
        m63226a(j, j2);
    }

    /* renamed from: a */
    private void m63226a(long j, long j2) throws IOException {
        int i = j < 16 ? (int) j : ((int) (j % 16)) + 16;
        if (i != 0) {
            while (i > 0) {
                this.f8446a.read();
                i--;
            }
        }
        this.f8447b = (j2 - j) + 1;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        m65898e();
        int read = this.f8447b <= 0 ? -1 : this.f8446a.read();
        if (read != -1) {
            this.f8447b--;
        } else {
            close();
            this.f8447b = 0L;
        }
        return read;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        m65898e();
        long j = this.f8447b;
        if (j <= 0) {
            i3 = -1;
        } else {
            if (i2 > j) {
                i2 = j < 2147483647L ? (int) j : Integer.MAX_VALUE;
            }
            i3 = this.f8446a.read(bArr, i, i2);
        }
        if (i3 != -1) {
            this.f8447b -= i3;
        } else {
            close();
            this.f8447b = 0L;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        m65898e();
        int available = this.f8446a.available();
        long j = this.f8447b;
        return ((long) available) < j ? available : (int) j;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f8448c) {
            this.f8448c = true;
            this.f8446a.close();
        }
        m65898e();
    }

    @Override // com.amazonaws.internal.SdkInputStream
    /* renamed from: a */
    protected InputStream mo63227a() {
        return this.f8446a;
    }
}
