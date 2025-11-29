package com.umeng.commonsdk.proguard;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.umeng.commonsdk.proguard.at */
/* loaded from: classes2.dex */
public class TIOStreamTransport extends TTransport {

    /* renamed from: a */
    public InputStream f34548a;

    /* renamed from: b */
    public OutputStream f34549b;

    public TIOStreamTransport() {
        this.f34548a = null;
        this.f34549b = null;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: a */
    public int mo6887a(byte[] bArr, int i, int i2) throws TTransportException {
        InputStream inputStream = this.f34548a;
        if (inputStream != null) {
            try {
                int read = inputStream.read(bArr, i, i2);
                if (read >= 0) {
                    return read;
                }
                throw new TTransportException(4);
            } catch (IOException e) {
                throw new TTransportException(0, e);
            }
        } else {
            throw new TTransportException(1, "Cannot read from null inputStream");
        }
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: b */
    public void mo6885b(byte[] bArr, int i, int i2) throws TTransportException {
        OutputStream outputStream = this.f34549b;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i, i2);
            } catch (IOException e) {
                throw new TTransportException(0, e);
            }
        } else {
            throw new TTransportException(1, "Cannot write to null outputStream");
        }
    }

    public TIOStreamTransport(OutputStream outputStream) {
        this.f34548a = null;
        this.f34549b = null;
        this.f34549b = outputStream;
    }
}
