package p426f.p429c0;

import com.arialyy.aria.util.CommonUtil;
import java.nio.charset.Charset;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.c0.d */
/* loaded from: classes2.dex */
public final class C7448d {

    /* renamed from: a */
    public static final Charset f29862a;

    /* renamed from: b */
    public static final Charset f29863b;

    /* renamed from: c */
    public static final Charset f29864c;

    /* renamed from: d */
    public static final Charset f29865d;

    /* renamed from: e */
    public static final Charset f29866e;

    /* renamed from: f */
    public static final Charset f29867f;

    /* renamed from: g */
    private static Charset f29868g;

    /* renamed from: h */
    private static Charset f29869h;

    /* renamed from: i */
    public static final C7448d f29870i = new C7448d();

    static {
        Charset forName = Charset.forName("UTF-8");
        C7603l.m1981d(forName, "Charset.forName(\"UTF-8\")");
        f29862a = forName;
        Charset forName2 = Charset.forName("UTF-16");
        C7603l.m1981d(forName2, "Charset.forName(\"UTF-16\")");
        f29863b = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        C7603l.m1981d(forName3, "Charset.forName(\"UTF-16BE\")");
        f29864c = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        C7603l.m1981d(forName4, "Charset.forName(\"UTF-16LE\")");
        f29865d = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        C7603l.m1981d(forName5, "Charset.forName(\"US-ASCII\")");
        f29866e = forName5;
        Charset forName6 = Charset.forName(CommonUtil.SERVER_CHARSET);
        C7603l.m1981d(forName6, "Charset.forName(\"ISO-8859-1\")");
        f29867f = forName6;
    }

    private C7448d() {
    }

    /* renamed from: a */
    public final Charset m2327a() {
        Charset charset = f29869h;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32BE");
        C7603l.m1981d(forName, "Charset.forName(\"UTF-32BE\")");
        f29869h = forName;
        return forName;
    }

    /* renamed from: b */
    public final Charset m2326b() {
        Charset charset = f29868g;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32LE");
        C7603l.m1981d(forName, "Charset.forName(\"UTF-32LE\")");
        f29868g = forName;
        return forName;
    }
}
