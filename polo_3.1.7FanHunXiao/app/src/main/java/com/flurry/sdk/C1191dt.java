package com.flurry.sdk;

import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.flurry.sdk.dt */
/* loaded from: classes.dex */
public final class C1191dt implements AbstractC1190ds<String> {
    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final /* synthetic */ void mo19524a(OutputStream outputStream, String str) throws IOException {
        String str2 = str;
        if (outputStream != null && str2 != null) {
            byte[] bytes = str2.getBytes(EncryptUtil.CHARSET);
            outputStream.write(bytes, 0, bytes.length);
        }
    }

    @Override // com.flurry.sdk.AbstractC1190ds
    /* renamed from: a */
    public final /* synthetic */ String mo19525a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C1200dz.m19509a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toString();
    }
}
