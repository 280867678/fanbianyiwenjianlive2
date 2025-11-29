package com.hex.wanshiwu.v2.core.glide.p346bl;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.text.Charsets;

/* renamed from: com.hex.wanshiwu.v2.core.glide.bl.BLImageUtil */
/* loaded from: classes2.dex */
public class BLImageUtil {

    /* renamed from: a */
    public static final int f29041a = 9;

    /* renamed from: a */
    public static String m14592a(String str) {
        return "BL210526:" + str;
    }

    /* renamed from: b */
    public static String m14590b(String str) {
        return str.substring(f29041a);
    }

    /* renamed from: a */
    public static byte[] m14593a(InputStream inputStream) throws IOException {
        String str = new String(m14591b(inputStream), Charsets.f40906a);
        return Base64.decode(str.substring(32, str.length()), 16);
    }

    /* renamed from: b */
    public static byte[] m14591b(InputStream inputStream) throws IOException {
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
