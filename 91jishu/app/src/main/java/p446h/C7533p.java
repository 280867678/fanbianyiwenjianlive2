package p446h;

import java.nio.charset.Charset;
import p421f.p435x.p437c.C7261l;
import p460i.C7589i;

/* renamed from: h.p */
/* loaded from: classes2.dex */
public final class C7533p {

    /* renamed from: a */
    public static final C7533p f30149a = new C7533p();

    private C7533p() {
    }

    /* renamed from: a */
    public static final String m829a(String str, String str2, Charset charset) {
        C7261l.m1863e(str, "username");
        C7261l.m1863e(str2, "password");
        C7261l.m1863e(charset, "charset");
        String mo498a = C7589i.f30253b.m592c(str + ':' + str2, charset).mo498a();
        return "Basic " + mo498a;
    }
}
