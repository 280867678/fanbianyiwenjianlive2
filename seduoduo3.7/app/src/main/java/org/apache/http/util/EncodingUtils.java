package org.apache.http.util;

import java.io.UnsupportedEncodingException;
import org.apache.http.Consts;

/* loaded from: classes3.dex */
public final class EncodingUtils {
    /* renamed from: a */
    public static byte[] m439a(String str, String str2) {
        Args.m475a(str, "Input");
        Args.m469c(str2, "Charset");
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    /* renamed from: a */
    public static byte[] m440a(String str) {
        Args.m475a(str, "Input");
        return str.getBytes(Consts.f42555b);
    }
}
