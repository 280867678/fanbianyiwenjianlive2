package okhttp3;

import java.nio.charset.Charset;
import okhttp3.internal.C6448c;
import okio.ByteString;

/* renamed from: okhttp3.o */
/* loaded from: classes2.dex */
public final class Credentials {
    private Credentials() {
    }

    /* renamed from: a */
    public static String m1125a(String str, String str2) {
        return m1124a(str, str2, C6448c.f33232f);
    }

    /* renamed from: a */
    public static String m1124a(String str, String str2, Charset charset) {
        String base64 = ByteString.encodeString(str + ":" + str2, charset).base64();
        return "Basic " + base64;
    }
}
