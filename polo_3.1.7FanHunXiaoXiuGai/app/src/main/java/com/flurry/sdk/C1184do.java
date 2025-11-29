package com.flurry.sdk;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.flurry.sdk.do */
/* loaded from: classes.dex */
public final class C1184do implements AbstractC1190ds<byte[]> {
    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final /* synthetic */ void mo19524a(OutputStream outputStream, byte[] bArr) throws IOException {
        byte[] bArr2 = bArr;
        if (outputStream != null && bArr2 != null) {
            outputStream.write(bArr2, 0, bArr2.length);
        }
    }

    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final /* synthetic */ byte[] mo19525a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C1200dz.m19509a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
