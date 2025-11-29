package com.umeng.commonsdk.proguard;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.umeng.commonsdk.proguard.at */
/* loaded from: classes.dex */
public class TIOStreamTransport extends TTransport {

    /* renamed from: a */
    public InputStream f4287a;

    /* renamed from: b */
    public OutputStream f4288b;

    public TIOStreamTransport() {
        this.f4287a = null;
        this.f4288b = null;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: a */
    public int mo10691a(byte[] bArr, int i, int i2) {
        InputStream inputStream = this.f4287a;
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
    /* renamed from: a */
    public boolean mo10693a() {
        return true;
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: b */
    public void mo10690b() {
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: b */
    public void mo10688b(byte[] bArr, int i, int i2) {
        OutputStream outputStream = this.f4288b;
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

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: c */
    public void mo10687c() {
        InputStream inputStream = this.f4287a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f4287a = null;
        }
        OutputStream outputStream = this.f4288b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.f4288b = null;
        }
    }

    @Override // com.umeng.commonsdk.proguard.TTransport
    /* renamed from: d */
    public void mo10686d() {
        OutputStream outputStream = this.f4288b;
        if (outputStream != null) {
            try {
                outputStream.flush();
            } catch (IOException e) {
                throw new TTransportException(0, e);
            }
        } else {
            throw new TTransportException(1, "Cannot flush null outputStream");
        }
    }

    public TIOStreamTransport(InputStream inputStream) {
        this.f4287a = null;
        this.f4288b = null;
        this.f4287a = inputStream;
    }

    public TIOStreamTransport(OutputStream outputStream) {
        this.f4287a = null;
        this.f4288b = null;
        this.f4288b = outputStream;
    }

    public TIOStreamTransport(InputStream inputStream, OutputStream outputStream) {
        this.f4287a = null;
        this.f4288b = null;
        this.f4287a = inputStream;
        this.f4288b = outputStream;
    }
}
