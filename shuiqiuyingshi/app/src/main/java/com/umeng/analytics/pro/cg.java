package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: TIOStreamTransport.java */
/* loaded from: classes6.dex */
public class cg extends ci {

    /* renamed from: a  reason: collision with root package name */
    protected InputStream f5032a;

    /* renamed from: b  reason: collision with root package name */
    protected OutputStream f5033b;

    @Override // com.umeng.analytics.pro.ci
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.ci
    public void b() throws cj {
    }

    protected cg() {
        this.f5032a = null;
        this.f5033b = null;
    }

    public cg(InputStream inputStream) {
        this.f5032a = null;
        this.f5033b = null;
        this.f5032a = inputStream;
    }

    public cg(OutputStream outputStream) {
        this.f5032a = null;
        this.f5033b = null;
        this.f5033b = outputStream;
    }

    public cg(InputStream inputStream, OutputStream outputStream) {
        this.f5032a = null;
        this.f5033b = null;
        this.f5032a = inputStream;
        this.f5033b = outputStream;
    }

    @Override // com.umeng.analytics.pro.ci
    public void c() {
        InputStream inputStream = this.f5032a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f5032a = null;
        }
        OutputStream outputStream = this.f5033b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.f5033b = null;
        }
    }

    @Override // com.umeng.analytics.pro.ci
    public int a(byte[] bArr, int i, int i2) throws cj {
        InputStream inputStream = this.f5032a;
        if (inputStream == null) {
            throw new cj(1, "Cannot read from null inputStream");
        }
        try {
            int read = inputStream.read(bArr, i, i2);
            if (read < 0) {
                throw new cj(4);
            }
            return read;
        } catch (IOException e) {
            throw new cj(0, e);
        }
    }

    @Override // com.umeng.analytics.pro.ci
    public void b(byte[] bArr, int i, int i2) throws cj {
        OutputStream outputStream = this.f5033b;
        if (outputStream == null) {
            throw new cj(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i, i2);
        } catch (IOException e) {
            throw new cj(0, e);
        }
    }

    @Override // com.umeng.analytics.pro.ci
    public void d() throws cj {
        OutputStream outputStream = this.f5033b;
        if (outputStream == null) {
            throw new cj(1, "Cannot flush null outputStream");
        }
        try {
            outputStream.flush();
        } catch (IOException e) {
            throw new cj(0, e);
        }
    }
}
