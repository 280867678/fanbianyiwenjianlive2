package okhttp3;

import com.xiaomi.mipush.sdk.C16737c;
import java.nio.charset.Charset;
import okhttp3.internal.C20026c;
import okio.ByteString;

/* renamed from: okhttp3.o */
/* loaded from: classes.dex */
public final class C20143o {
    private C20143o() {
    }

    /* renamed from: a */
    public static String m7810a(String str, String str2) {
        return m7809a(str, str2, C20026c.f61679f);
    }

    /* renamed from: a */
    public static String m7809a(String str, String str2, Charset charset) {
        String base64 = ByteString.encodeString(str + C16737c.f52579I + str2, charset).base64();
        return "Basic " + base64;
    }
}
