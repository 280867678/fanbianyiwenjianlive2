package tencent.p306j3;

import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* renamed from: tencent.j3.o */
/* loaded from: classes.dex */
public class ProxyCacheUtils {
    /* renamed from: a */
    public static void m7862a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                HttpProxyCacheDebuger.m7885a("Error closing resource", e);
            }
        }
    }

    /* renamed from: b */
    public static String m7861b(String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error decoding url", e);
        }
    }
}
