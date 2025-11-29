package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.umeng.analytics.pro.cg */
/* loaded from: classes2.dex */
public class C6884cg extends AbstractC6886ci {

    /* renamed from: a */
    protected InputStream f27190a;

    /* renamed from: b */
    protected OutputStream f27191b;

    protected C6884cg() {
        this.f27190a = null;
        this.f27191b = null;
    }

    public C6884cg(InputStream inputStream) {
        this.f27190a = null;
        this.f27191b = null;
        this.f27190a = inputStream;
    }

    public C6884cg(InputStream inputStream, OutputStream outputStream) {
        this.f27190a = null;
        this.f27191b = null;
        this.f27190a = inputStream;
        this.f27191b = outputStream;
    }

    public C6884cg(OutputStream outputStream) {
        this.f27190a = null;
        this.f27191b = null;
        this.f27191b = outputStream;
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: a */
    public int mo3840a(byte[] bArr, int i, int i2) {
        InputStream inputStream = this.f27190a;
        if (inputStream != null) {
            try {
                int read = inputStream.read(bArr, i, i2);
                if (read < 0) {
                    throw new C6887cj(4);
                }
                return read;
            } catch (IOException e) {
                throw new C6887cj(0, e);
            }
        }
        throw new C6887cj(1, "Cannot read from null inputStream");
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: a */
    public boolean mo3842a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: b */
    public void mo3839b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: b */
    public void mo3837b(byte[] bArr, int i, int i2) {
        OutputStream outputStream = this.f27191b;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i, i2);
                return;
            } catch (IOException e) {
                throw new C6887cj(0, e);
            }
        }
        throw new C6887cj(1, "Cannot write to null outputStream");
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: c */
    public void mo3836c() {
        InputStream inputStream = this.f27190a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f27190a = null;
        }
        OutputStream outputStream = this.f27191b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.f27191b = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6886ci
    /* renamed from: d */
    public void mo3835d() {
        OutputStream outputStream = this.f27191b;
        if (outputStream != null) {
            try {
                outputStream.flush();
                return;
            } catch (IOException e) {
                throw new C6887cj(0, e);
            }
        }
        throw new C6887cj(1, "Cannot flush null outputStream");
    }
}
