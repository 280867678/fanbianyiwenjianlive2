package com.niming.weipa.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.niming.weipa.utils.g */
/* loaded from: classes2.dex */
public class Byte2InputStream {
    /* renamed from: a */
    public static InputStream m6563a(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    /* renamed from: a */
    public static byte[] m6564a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[100];
        while (true) {
            int read = inputStream.read(bArr, 0, 100);
            if (read <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }
}
