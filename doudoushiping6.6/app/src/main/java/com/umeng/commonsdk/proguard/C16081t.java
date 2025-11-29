package com.umeng.commonsdk.proguard;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.umeng.commonsdk.proguard.t */
/* loaded from: classes3.dex */
public class C16081t extends AbstractC16029af {

    /* renamed from: a */
    protected InputStream f50009a;

    /* renamed from: b */
    protected OutputStream f50010b;

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: a */
    public boolean mo24209a() {
        return true;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: b */
    public void mo24205b() throws C16055az {
    }

    protected C16081t() {
        this.f50009a = null;
        this.f50010b = null;
    }

    public C16081t(InputStream inputStream) {
        this.f50009a = null;
        this.f50010b = null;
        this.f50009a = inputStream;
    }

    public C16081t(OutputStream outputStream) {
        this.f50009a = null;
        this.f50010b = null;
        this.f50010b = outputStream;
    }

    public C16081t(InputStream inputStream, OutputStream outputStream) {
        this.f50009a = null;
        this.f50010b = null;
        this.f50009a = inputStream;
        this.f50010b = outputStream;
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: c */
    public void mo24203c() {
        InputStream inputStream = this.f50009a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f50009a = null;
        }
        OutputStream outputStream = this.f50010b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.f50010b = null;
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: a */
    public int mo24206a(byte[] bArr, int i, int i2) throws C16055az {
        InputStream inputStream = this.f50009a;
        if (inputStream != null) {
            try {
                int read = inputStream.read(bArr, i, i2);
                if (read >= 0) {
                    return read;
                }
                throw new C16055az(4);
            } catch (IOException e) {
                throw new C16055az(0, e);
            }
        } else {
            throw new C16055az(1, "Cannot read from null inputStream");
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: b */
    public void mo24204b(byte[] bArr, int i, int i2) throws C16055az {
        OutputStream outputStream = this.f50010b;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i, i2);
            } catch (IOException e) {
                throw new C16055az(0, e);
            }
        } else {
            throw new C16055az(1, "Cannot write to null outputStream");
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16029af
    /* renamed from: d */
    public void mo24210d() throws C16055az {
        OutputStream outputStream = this.f50010b;
        if (outputStream != null) {
            try {
                outputStream.flush();
            } catch (IOException e) {
                throw new C16055az(0, e);
            }
        } else {
            throw new C16055az(1, "Cannot flush null outputStream");
        }
    }
}
