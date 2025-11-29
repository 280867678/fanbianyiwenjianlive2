package com.hex.wanshiwu.v2.nidongde.lsj.util;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.util.LSJImageUtil */
/* loaded from: classes2.dex */
public class LSJImageUtil {
    /* renamed from: a */
    public static byte[] m12455a(InputStream inputStream) throws Exception {
        byte[] bArr = new byte[100];
        int read = inputStream.read(bArr);
        while (read < 100 && read != -1) {
            int read2 = inputStream.read(bArr, read, 100 - read);
            if (read2 != -1) {
                read += read2;
            } else {
                throw new IllegalStateException();
            }
        }
        byte[] a = LSJImageCryptUtils.m12458a(bArr, 100, "2020-zq3-888");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(a, 0, 100);
        while (true) {
            int read3 = inputStream.read(a);
            if (read3 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(a, 0, read3);
        }
    }
}
