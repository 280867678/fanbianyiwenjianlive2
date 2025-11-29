package com.amazonaws.event;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class ProgressReportingInputStream extends SdkFilterInputStream {
    private int a = 8192;
    private final ProgressListenerCallbackExecutor b;
    private int c;
    private boolean d;

    public ProgressReportingInputStream(InputStream inputStream, ProgressListenerCallbackExecutor progressListenerCallbackExecutor) {
        super(inputStream);
        this.b = progressListenerCallbackExecutor;
    }

    private void c(int i) {
        this.c += i;
        int i2 = this.c;
        if (i2 >= this.a) {
            this.b.a(new ProgressEvent(i2));
            this.c = 0;
        }
    }

    private void q() {
        if (this.d) {
            ProgressEvent progressEvent = new ProgressEvent(this.c);
            progressEvent.a(4);
            this.c = 0;
            this.b.a(progressEvent);
        }
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void b(int i) {
        this.a = i * 1024;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i = this.c;
        if (i > 0) {
            this.b.a(new ProgressEvent(i));
            this.c = 0;
        }
        super.close();
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            q();
        } else {
            c(1);
        }
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        ProgressEvent progressEvent = new ProgressEvent(this.c);
        progressEvent.a(32);
        this.b.a(progressEvent);
        this.c = 0;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read == -1) {
            q();
        }
        if (read != -1) {
            c(read);
        }
        return read;
    }
}
