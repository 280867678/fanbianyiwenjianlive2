package p448h;

import java.nio.charset.Charset;
import p423f.p437x.p439c.C7234l;
import p462i.C7562i;

/* renamed from: h.p */
/* loaded from: classes2.dex */
public final class C7506p {

    /* renamed from: a */
    public static final C7506p f27300a = new C7506p();

    private C7506p() {
    }

    /* renamed from: a */
    public static final String m31838a(String str, String str2, Charset charset) {
        C7234l.m30617e(str, "username");
        C7234l.m30617e(str2, "password");
        C7234l.m30617e(charset, "charset");
        String mo26052a = C7562i.f27404b.mo26081c(str + ':' + str2, charset).mo26052a();
        return "Basic " + mo26052a;
    }
}
