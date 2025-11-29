package com.google.android.exoplayer2.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.fb */
/* loaded from: classes6.dex */
public final class C1390fb implements AbstractC1529jb<byte[]> {
    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public final /* synthetic */ byte[] OooO00o(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C1780qb.OooO00o(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1529jb
    public final /* synthetic */ void OooO0O0(OutputStream outputStream, byte[] bArr) throws IOException {
        byte[] bArr2 = bArr;
        if (outputStream != null && bArr2 != null) {
            outputStream.write(bArr2, 0, bArr2.length);
        }
    }
}
