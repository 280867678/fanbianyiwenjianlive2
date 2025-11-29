package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.C6808a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.d */
/* loaded from: classes4.dex */
public final class C6777d implements AbstractC6780g {

    /* renamed from: a */
    private ByteArrayOutputStream f22334a;

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g
    /* renamed from: a */
    public void mo47911a(C6785j jVar) throws IOException {
        if (jVar.f22355g == -1) {
            this.f22334a = new ByteArrayOutputStream();
            return;
        }
        C6808a.m47824a(jVar.f22355g <= 2147483647L);
        this.f22334a = new ByteArrayOutputStream((int) jVar.f22355g);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g
    /* renamed from: a */
    public void mo47912a() throws IOException {
        this.f22334a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6780g
    /* renamed from: a */
    public void mo47910a(byte[] bArr, int i, int i2) throws IOException {
        this.f22334a.write(bArr, i, i2);
    }

    /* renamed from: b */
    public byte[] m47913b() {
        ByteArrayOutputStream byteArrayOutputStream = this.f22334a;
        if (byteArrayOutputStream == null) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }
}
