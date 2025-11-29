package okhttp3;

import java.nio.charset.Charset;
import okhttp3.i0.c;
import okio.ByteString;

/* compiled from: Credentials.java */
/* loaded from: classes2.dex */
public final class o {
    private o() {
    }

    public static String a(String str, String str2) {
        return a(str, str2, c.k);
    }

    public static String a(String str, String str2, Charset charset) {
        String base64 = ByteString.encodeString(str + ":" + str2, charset).base64();
        return "Basic " + base64;
    }
}
