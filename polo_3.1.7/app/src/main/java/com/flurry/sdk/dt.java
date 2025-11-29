package com.flurry.sdk;

import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class dt implements ds<String> {
    @Override // com.flurry.sdk.ds
    public final /* synthetic */ void a(OutputStream outputStream, String str) throws IOException {
        String str2 = str;
        if (outputStream != null && str2 != null) {
            byte[] bytes = str2.getBytes(EncryptUtil.CHARSET);
            outputStream.write(bytes, 0, bytes.length);
        }
    }

    @Override // com.flurry.sdk.ds
    public final /* synthetic */ String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        dz.a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toString();
    }
}
