package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.umeng.analytics.pro.cg */
/* loaded from: classes.dex */
public class C6542cg extends AbstractC6544ci {

    /* renamed from: a */
    protected InputStream f26432a;

    /* renamed from: b */
    protected OutputStream f26433b;

    protected C6542cg() {
        this.f26432a = null;
        this.f26433b = null;
    }

    public C6542cg(InputStream inputStream) {
        this.f26432a = null;
        this.f26433b = null;
        this.f26432a = inputStream;
    }

    public C6542cg(InputStream inputStream, OutputStream outputStream) {
        this.f26432a = null;
        this.f26433b = null;
        this.f26432a = inputStream;
        this.f26433b = outputStream;
    }

    public C6542cg(OutputStream outputStream) {
        this.f26432a = null;
        this.f26433b = null;
        this.f26433b = outputStream;
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: a */
    public int mo3711a(byte[] bArr, int i, int i2) {
        InputStream inputStream = this.f26432a;
        if (inputStream != null) {
            try {
                int read = inputStream.read(bArr, i, i2);
                if (read < 0) {
                    throw new C6545cj(4);
                }
                return read;
            } catch (IOException e) {
                throw new C6545cj(0, e);
            }
        }
        throw new C6545cj(1, "Cannot read from null inputStream");
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: a */
    public boolean mo3713a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: b */
    public void mo3710b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: b */
    public void mo3708b(byte[] bArr, int i, int i2) {
        OutputStream outputStream = this.f26433b;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i, i2);
                return;
            } catch (IOException e) {
                throw new C6545cj(0, e);
            }
        }
        throw new C6545cj(1, "Cannot write to null outputStream");
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: c */
    public void mo3707c() {
        InputStream inputStream = this.f26432a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f26432a = null;
        }
        OutputStream outputStream = this.f26433b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.f26433b = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6544ci
    /* renamed from: d */
    public void mo3706d() {
        OutputStream outputStream = this.f26433b;
        if (outputStream != null) {
            try {
                outputStream.flush();
                return;
            } catch (IOException e) {
                throw new C6545cj(0, e);
            }
        }
        throw new C6545cj(1, "Cannot flush null outputStream");
    }
}
