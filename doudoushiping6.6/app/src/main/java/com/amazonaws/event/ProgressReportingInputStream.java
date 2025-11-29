package com.amazonaws.event;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class ProgressReportingInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private static final int f6230a = 1024;

    /* renamed from: b */
    private static final int f6231b = 8;

    /* renamed from: c */
    private int f6232c = 8192;

    /* renamed from: d */
    private final ProgressListenerCallbackExecutor f6233d;

    /* renamed from: e */
    private int f6234e;

    /* renamed from: f */
    private boolean f6235f;

    public ProgressReportingInputStream(InputStream inputStream, ProgressListenerCallbackExecutor progressListenerCallbackExecutor) {
        super(inputStream);
        this.f6233d = progressListenerCallbackExecutor;
    }

    /* renamed from: a */
    public void m66024a(int i) {
        this.f6232c = i * 1024;
    }

    /* renamed from: a */
    public void m66023a(boolean z) {
        this.f6235f = z;
    }

    /* renamed from: a */
    public boolean m66025a() {
        return this.f6235f;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            m66022b();
        } else {
            m66021b(1);
        }
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        ProgressEvent progressEvent = new ProgressEvent(this.f6234e);
        progressEvent.m66038a(32);
        this.f6233d.m66034a(progressEvent);
        this.f6234e = 0;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read == -1) {
            m66022b();
        }
        if (read != -1) {
            m66021b(read);
        }
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i = this.f6234e;
        if (i > 0) {
            this.f6233d.m66034a(new ProgressEvent(i));
            this.f6234e = 0;
        }
        super.close();
    }

    /* renamed from: b */
    private void m66022b() {
        if (this.f6235f) {
            ProgressEvent progressEvent = new ProgressEvent(this.f6234e);
            progressEvent.m66038a(4);
            this.f6234e = 0;
            this.f6233d.m66034a(progressEvent);
        }
    }

    /* renamed from: b */
    private void m66021b(int i) {
        this.f6234e += i;
        int i2 = this.f6234e;
        if (i2 >= this.f6232c) {
            this.f6233d.m66034a(new ProgressEvent(i2));
            this.f6234e = 0;
        }
    }
}
