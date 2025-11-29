package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.umeng.analytics.pro.cg */
/* loaded from: classes.dex */
public class C6515cg extends AbstractC6517ci {

    /* renamed from: a */
    protected InputStream f24271a;

    /* renamed from: b */
    protected OutputStream f24272b;

    protected C6515cg() {
        this.f24271a = null;
        this.f24272b = null;
    }

    public C6515cg(InputStream inputStream) {
        this.f24271a = null;
        this.f24272b = null;
        this.f24271a = inputStream;
    }

    public C6515cg(InputStream inputStream, OutputStream outputStream) {
        this.f24271a = null;
        this.f24272b = null;
        this.f24271a = inputStream;
        this.f24272b = outputStream;
    }

    public C6515cg(OutputStream outputStream) {
        this.f24271a = null;
        this.f24272b = null;
        this.f24272b = outputStream;
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: a */
    public int mo23739a(byte[] bArr, int i, int i2) {
        InputStream inputStream = this.f24271a;
        if (inputStream != null) {
            try {
                int read = inputStream.read(bArr, i, i2);
                if (read < 0) {
                    throw new C6518cj(4);
                }
                return read;
            } catch (IOException e) {
                throw new C6518cj(0, e);
            }
        }
        throw new C6518cj(1, "Cannot read from null inputStream");
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: a */
    public boolean mo23740a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: b */
    public void mo23741b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: b */
    public void mo23742b(byte[] bArr, int i, int i2) {
        OutputStream outputStream = this.f24272b;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i, i2);
                return;
            } catch (IOException e) {
                throw new C6518cj(0, e);
            }
        }
        throw new C6518cj(1, "Cannot write to null outputStream");
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: c */
    public void mo23743c() {
        InputStream inputStream = this.f24271a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f24271a = null;
        }
        OutputStream outputStream = this.f24272b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.f24272b = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6517ci
    /* renamed from: d */
    public void mo23744d() {
        OutputStream outputStream = this.f24272b;
        if (outputStream != null) {
            try {
                outputStream.flush();
                return;
            } catch (IOException e) {
                throw new C6518cj(0, e);
            }
        }
        throw new C6518cj(1, "Cannot flush null outputStream");
    }
}
