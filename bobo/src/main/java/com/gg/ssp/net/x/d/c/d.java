package com.gg.ssp.net.x.d.c;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicLong;

/* access modifiers changed from: package-private */
/* compiled from: MultipartBody */
public class d extends OutputStream {
    final AtomicLong a = new AtomicLong(0);
    final /* synthetic */ c b;

    public d(c cVar) {
        this.b = cVar;
    }

    public void a(File file) {
        if (this.a.get() != -1) {
            this.a.addAndGet(file.length());
        }
    }

    public void a(InputStream inputStream) {
        if (this.a.get() != -1) {
            long a2 = b.a(inputStream);
            if (a2 > 0) {
                this.a.addAndGet(a2);
            } else {
                this.a.set(-1);
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        if (this.a.get() != -1) {
            this.a.incrementAndGet();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        if (this.a.get() != -1) {
            this.a.addAndGet((long) bArr.length);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        if (this.a.get() != -1) {
            this.a.addAndGet((long) i2);
        }
    }
}
