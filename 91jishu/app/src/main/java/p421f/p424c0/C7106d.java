package p421f.p424c0;

import com.arialyy.aria.util.CommonUtil;
import java.nio.charset.Charset;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.c0.d */
/* loaded from: classes2.dex */
public final class C7106d {

    /* renamed from: a */
    public static final Charset f29104a;

    /* renamed from: b */
    public static final Charset f29105b;

    /* renamed from: c */
    public static final Charset f29106c;

    /* renamed from: d */
    public static final Charset f29107d;

    /* renamed from: e */
    public static final Charset f29108e;

    /* renamed from: f */
    public static final Charset f29109f;

    /* renamed from: g */
    private static Charset f29110g;

    /* renamed from: h */
    private static Charset f29111h;

    /* renamed from: i */
    public static final C7106d f29112i = new C7106d();

    static {
        Charset forName = Charset.forName("UTF-8");
        C7261l.m1864d(forName, "Charset.forName(\"UTF-8\")");
        f29104a = forName;
        Charset forName2 = Charset.forName("UTF-16");
        C7261l.m1864d(forName2, "Charset.forName(\"UTF-16\")");
        f29105b = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        C7261l.m1864d(forName3, "Charset.forName(\"UTF-16BE\")");
        f29106c = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        C7261l.m1864d(forName4, "Charset.forName(\"UTF-16LE\")");
        f29107d = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        C7261l.m1864d(forName5, "Charset.forName(\"US-ASCII\")");
        f29108e = forName5;
        Charset forName6 = Charset.forName(CommonUtil.SERVER_CHARSET);
        C7261l.m1864d(forName6, "Charset.forName(\"ISO-8859-1\")");
        f29109f = forName6;
    }

    private C7106d() {
    }

    /* renamed from: a */
    public final Charset m2198a() {
        Charset charset = f29111h;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32BE");
        C7261l.m1864d(forName, "Charset.forName(\"UTF-32BE\")");
        f29111h = forName;
        return forName;
    }

    /* renamed from: b */
    public final Charset m2197b() {
        Charset charset = f29110g;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32LE");
        C7261l.m1864d(forName, "Charset.forName(\"UTF-32LE\")");
        f29110g = forName;
        return forName;
    }
}
