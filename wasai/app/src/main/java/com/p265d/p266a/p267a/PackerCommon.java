package com.p265d.p266a.p267a;

import com.p265d.p266a.p269c.p270a.Support;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.d.a.a.a */
/* loaded from: classes.dex */
public class PackerCommon {
    /* renamed from: a */
    public static String m10263a(File file) throws IOException {
        return m10261a(file, "CHANNEL", 2054712097);
    }

    /* renamed from: a */
    static String m10261a(File file, String str, int i) throws IOException {
        Map<String, String> a = m10262a(file, i);
        if (a == null || a.isEmpty()) {
            return null;
        }
        return a.get(str);
    }

    /* renamed from: a */
    public static Map<String, String> m10262a(File file, int i) throws IOException {
        return m10260a(m10259b(file, i));
    }

    /* renamed from: b */
    public static String m10259b(File file, int i) throws IOException {
        byte[] c = m10258c(file, i);
        if (c == null || c.length == 0) {
            return null;
        }
        return new String(c, "UTF-8");
    }

    /* renamed from: c */
    public static byte[] m10258c(File file, int i) throws IOException {
        return m10257d(file, i);
    }

    /* renamed from: d */
    static byte[] m10257d(File file, int i) throws IOException {
        int i2;
        ByteBuffer a = Support.m10241a(file, i);
        if (a == null) {
            return null;
        }
        byte[] bytes = "Packer Ng Sig V2".getBytes("UTF-8");
        byte[] bArr = new byte[bytes.length];
        a.get(bArr);
        if (Arrays.equals(bytes, bArr) && (i2 = a.getInt()) > 0) {
            byte[] bArr2 = new byte[i2];
            a.get(bArr2);
            if (a.getInt() == i2) {
                return bArr2;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Map<String, String> m10260a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("∙")) {
            String[] split = str2.split("∘");
            if (split.length == 2) {
                hashMap.put(split[0], split[1]);
            }
        }
        return hashMap;
    }
}
