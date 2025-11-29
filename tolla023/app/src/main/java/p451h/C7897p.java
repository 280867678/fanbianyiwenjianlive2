package p451h;

import java.nio.charset.Charset;
import p426f.p440x.p442c.C7603l;
import p466i.C7955i;

/* renamed from: h.p */
/* loaded from: classes2.dex */
public final class C7897p {

    /* renamed from: a */
    public static final C7897p f31011a = new C7897p();

    private C7897p() {
    }

    /* renamed from: a */
    public static final String m877a(String str, String str2, Charset charset) {
        C7603l.m1980e(str, "username");
        C7603l.m1980e(str2, "password");
        C7603l.m1980e(charset, "charset");
        String mo528a = C7955i.f31122b.m630c(str + ':' + str2, charset).mo528a();
        return "Basic " + mo528a;
    }
}
