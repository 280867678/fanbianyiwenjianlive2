package org.apache.commons.compress.compressors.p139xz;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.CompressorInputStream;
import org.tukaani.xz.SingleXZInputStream;
import org.tukaani.xz.XZ;
import org.tukaani.xz.XZInputStream;

/* renamed from: org.apache.commons.compress.compressors.xz.XZCompressorInputStream */
/* loaded from: classes12.dex */
public class XZCompressorInputStream extends CompressorInputStream {

    /* renamed from: in */
    private final InputStream f4563in;

    public static boolean matches(byte[] bArr, int i) {
        if (i < XZ.HEADER_MAGIC.length) {
            return false;
        }
        for (int i2 = 0; i2 < XZ.HEADER_MAGIC.length; i2++) {
            if (bArr[i2] != XZ.HEADER_MAGIC[i2]) {
                return false;
            }
        }
        return true;
    }

    public XZCompressorInputStream(InputStream inputStream) throws IOException {
        this(inputStream, false);
    }

    public XZCompressorInputStream(InputStream inputStream, boolean z) throws IOException {
        if (z) {
            this.f4563in = new XZInputStream(inputStream);
        } else {
            this.f4563in = new SingleXZInputStream(inputStream);
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int read = this.f4563in.read();
        int i = -1;
        if (read != -1) {
            i = 1;
        }
        count(i);
        return read;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = this.f4563in.read(bArr, i, i2);
        count(read);
        return read;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        return this.f4563in.skip(j);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f4563in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4563in.close();
    }
}
