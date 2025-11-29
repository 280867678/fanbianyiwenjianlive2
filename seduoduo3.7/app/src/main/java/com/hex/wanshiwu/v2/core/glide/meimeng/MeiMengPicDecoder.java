package com.hex.wanshiwu.v2.core.glide.meimeng;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.hex.wanshiwu.v2.core.glide.meimeng.MeiMengPicDecoder */
/* loaded from: classes2.dex */
public class MeiMengPicDecoder {
    /* renamed from: a */
    public static byte[] m14561a(byte[] bArr) {
        try {
            byte[] bArr2 = new byte[bArr.length];
            byte[] bytes = "s48d5155xxx@2xx222".getBytes("UTF-8");
            int length = bArr.length;
            for (int i = 0; i < length; i++) {
                bArr2[i] = (byte) (bytes[i % bytes.length] ^ bArr[i]);
            }
            return bArr2;
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m14562a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }
}
