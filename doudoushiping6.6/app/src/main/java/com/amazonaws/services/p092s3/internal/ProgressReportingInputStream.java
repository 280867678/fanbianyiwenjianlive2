package com.amazonaws.services.p092s3.internal;

import com.amazonaws.internal.SdkFilterInputStream;
import com.amazonaws.services.p092s3.model.ProgressEvent;
import com.amazonaws.services.p092s3.model.ProgressListener;
import java.io.IOException;
import java.io.InputStream;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.ProgressReportingInputStream */
/* loaded from: classes2.dex */
public class ProgressReportingInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private static final int f8410a = 8192;

    /* renamed from: b */
    private final ProgressListener f8411b;

    /* renamed from: c */
    private int f8412c;

    /* renamed from: d */
    private boolean f8413d;

    public ProgressReportingInputStream(InputStream inputStream, ProgressListener progressListener) {
        super(inputStream);
        this.f8411b = progressListener;
    }

    /* renamed from: a */
    public void m63290a(boolean z) {
        this.f8413d = z;
    }

    /* renamed from: a */
    public boolean m63292a() {
        return this.f8413d;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            m63289b();
        }
        if (read != -1) {
            m63291a(1);
        }
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        ProgressEvent progressEvent = new ProgressEvent(this.f8412c);
        progressEvent.m66038a(32);
        this.f8411b.m62640a(progressEvent);
        this.f8412c = 0;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read == -1) {
            m63289b();
        }
        if (read != -1) {
            m63291a(read);
        }
        return read;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i = this.f8412c;
        if (i > 0) {
            this.f8411b.m62640a(new ProgressEvent(i));
            this.f8412c = 0;
        }
        super.close();
    }

    /* renamed from: b */
    private void m63289b() {
        if (this.f8413d) {
            ProgressEvent progressEvent = new ProgressEvent(this.f8412c);
            progressEvent.m66038a(4);
            this.f8412c = 0;
            this.f8411b.m62640a(progressEvent);
        }
    }

    /* renamed from: a */
    private void m63291a(int i) {
        this.f8412c += i;
        int i2 = this.f8412c;
        if (i2 >= 8192) {
            this.f8411b.m62640a(new ProgressEvent(i2));
            this.f8412c = 0;
        }
    }
}
