package e.x.a.a;

import android.util.Base64;
import com.youdao.sdk.ydtranslate.TranslateSdk;
import e.x.a.a.j.h;
import e.x.a.b.f;

/* loaded from: classes2.dex */
public class b {
    public static String a(String str) {
        try {
            return h.b(a(), str);
        } catch (Exception e2) {
            f.b("decrypt error", e2);
            return null;
        }
    }

    public static String b(String str) {
        try {
            return a(h.a(a(), str));
        } catch (Exception e2) {
            f.b("encrypt error", e2);
            return null;
        }
    }

    public static String[] c(String str) {
        try {
            return new String[]{a(h.a(a(), str)), "0"};
        } catch (Exception unused) {
            return new String[]{a(str.getBytes()), "1"};
        }
    }

    public static String a() {
        return new TranslateSdk().signKey();
    }

    public static String a(byte[] bArr) {
        return new StringBuffer(Base64.encodeToString(bArr, 2)).toString();
    }
}
