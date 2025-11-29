package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.xiaomi.push.ji */
/* loaded from: classes2.dex */
public class C6607ji extends AbstractC6610jl {

    /* renamed from: a */
    protected InputStream f25725a;

    /* renamed from: a */
    protected OutputStream f25726a;

    protected C6607ji() {
        this.f25725a = null;
        this.f25726a = null;
    }

    public C6607ji(OutputStream outputStream) {
        this.f25725a = null;
        this.f25726a = null;
        this.f25726a = outputStream;
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: a */
    public int mo26357a(byte[] bArr, int i, int i2) {
        InputStream inputStream = this.f25725a;
        if (inputStream != null) {
            try {
                int read = inputStream.read(bArr, i, i2);
                if (read >= 0) {
                    return read;
                }
                throw new C6611jm(4);
            } catch (IOException e) {
                throw new C6611jm(0, e);
            }
        } else {
            throw new C6611jm(1, "Cannot read from null inputStream");
        }
    }

    @Override // com.xiaomi.push.AbstractC6610jl
    /* renamed from: a  reason: collision with other method in class */
    public void mo26357a(byte[] bArr, int i, int i2) {
        OutputStream outputStream = this.f25726a;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i, i2);
            } catch (IOException e) {
                throw new C6611jm(0, e);
            }
        } else {
            throw new C6611jm(1, "Cannot write to null outputStream");
        }
    }
}
