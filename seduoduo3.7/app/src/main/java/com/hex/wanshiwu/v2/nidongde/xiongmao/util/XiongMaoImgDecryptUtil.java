package com.hex.wanshiwu.v2.nidongde.xiongmao.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgDecryptUtil */
/* loaded from: classes2.dex */
public class XiongMaoImgDecryptUtil {
    /* renamed from: a */
    public static byte[] m9758a(byte[] bArr) {
        byte[] bArr2;
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        boolean z = (b == -1 && b2 == -40) ? false : true;
        if (b == -119 && b2 == 80 && b3 == 78) {
            z = false;
        }
        if (b == 82 && b2 == 73 && b3 == 70) {
            z = false;
        }
        if (b == 71 && b2 == 73 && b3 == 70) {
            z = false;
        }
        if (z) {
            byte b4 = bArr[0];
            int i = length - 1;
            byte[] bArr3 = new byte[i];
            for (int i2 = 1; i2 < length; i2++) {
                bArr3[i2 - 1] = (byte) (bArr[i2] ^ b4);
            }
            byteArrayOutputStream.write(bArr3, 0, i);
        } else {
            byteArrayOutputStream2.write(bArr, 0, length);
        }
        if (z) {
            bArr2 = byteArrayOutputStream.toByteArray();
        } else {
            bArr2 = byteArrayOutputStream2.toByteArray();
        }
        try {
            byteArrayOutputStream.close();
            byteArrayOutputStream2.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return bArr2;
    }
}
