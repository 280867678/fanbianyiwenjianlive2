package org.apache.commons.codec.binary;

import java.nio.charset.Charset;
import org.apache.commons.codec.Charsets;

/* loaded from: classes3.dex */
public class StringUtils {
    /* renamed from: a */
    public static String m2384a(byte[] bArr, Charset charset) {
        if (bArr == null) {
            return null;
        }
        return new String(bArr, charset);
    }

    /* renamed from: b */
    public static String m2383b(byte[] bArr) {
        return m2384a(bArr, Charsets.f42264f);
    }

    /* renamed from: a */
    public static String m2385a(byte[] bArr) {
        return m2384a(bArr, Charsets.f42260b);
    }
}
