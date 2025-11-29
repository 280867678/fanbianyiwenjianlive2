package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.xiaomi.push.hd */
/* loaded from: classes3.dex */
public class C17020hd extends AbstractC17061ir {

    /* renamed from: a */
    protected InputStream f53544a;

    /* renamed from: b */
    protected OutputStream f53545b;

    protected C17020hd() {
        this.f53544a = null;
        this.f53545b = null;
    }

    public C17020hd(OutputStream outputStream) {
        this.f53544a = null;
        this.f53545b = null;
        this.f53545b = outputStream;
    }

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: a */
    public int mo19716a(byte[] bArr, int i, int i2) {
        InputStream inputStream = this.f53544a;
        if (inputStream != null) {
            try {
                int read = inputStream.read(bArr, i, i2);
                if (read >= 0) {
                    return read;
                }
                throw new C17085jm(4);
            } catch (IOException e) {
                throw new C17085jm(0, e);
            }
        } else {
            throw new C17085jm(1, "Cannot read from null inputStream");
        }
    }

    @Override // com.xiaomi.push.AbstractC17061ir
    /* renamed from: b */
    public void mo19714b(byte[] bArr, int i, int i2) {
        OutputStream outputStream = this.f53545b;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i, i2);
            } catch (IOException e) {
                throw new C17085jm(0, e);
            }
        } else {
            throw new C17085jm(1, "Cannot write to null outputStream");
        }
    }
}
