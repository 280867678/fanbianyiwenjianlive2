package g;

import g.k0.c;
import h.f;
import java.nio.charset.Charset;

/* compiled from: Credentials.java */
/* loaded from: classes.dex */
public final class o {
    private o() {
    }

    public static String a(String str, String str2) {
        return a(str, str2, c.ISO_8859_1);
    }

    public static String a(String str, String str2, Charset charset) {
        String b2 = f.a(str + ":" + str2, charset).b();
        return "Basic " + b2;
    }
}
