package p423f.p426c0;

import com.arialyy.aria.util.CommonUtil;
import java.nio.charset.Charset;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.c0.d */
/* loaded from: classes2.dex */
public final class C7079d {

    /* renamed from: a */
    public static final Charset f26255a;

    /* renamed from: b */
    public static final Charset f26256b;

    /* renamed from: c */
    public static final Charset f26257c;

    /* renamed from: d */
    public static final Charset f26258d;

    /* renamed from: e */
    public static final Charset f26259e;

    /* renamed from: f */
    public static final Charset f26260f;

    /* renamed from: g */
    private static Charset f26261g;

    /* renamed from: h */
    private static Charset f26262h;

    /* renamed from: i */
    public static final C7079d f26263i = new C7079d();

    static {
        Charset forName = Charset.forName("UTF-8");
        C7234l.m30616d(forName, "Charset.forName(\"UTF-8\")");
        f26255a = forName;
        Charset forName2 = Charset.forName("UTF-16");
        C7234l.m30616d(forName2, "Charset.forName(\"UTF-16\")");
        f26256b = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        C7234l.m30616d(forName3, "Charset.forName(\"UTF-16BE\")");
        f26257c = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        C7234l.m30616d(forName4, "Charset.forName(\"UTF-16LE\")");
        f26258d = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        C7234l.m30616d(forName5, "Charset.forName(\"US-ASCII\")");
        f26259e = forName5;
        Charset forName6 = Charset.forName(CommonUtil.SERVER_CHARSET);
        C7234l.m30616d(forName6, "Charset.forName(\"ISO-8859-1\")");
        f26260f = forName6;
    }

    private C7079d() {
    }

    /* renamed from: a */
    public final Charset mo24805a() {
        Charset charset = f26262h;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32BE");
        C7234l.m30616d(forName, "Charset.forName(\"UTF-32BE\")");
        f26262h = forName;
        return forName;
    }

    /* renamed from: b */
    public final Charset mo24806b() {
        Charset charset = f26261g;
        if (charset != null) {
            return charset;
        }
        Charset forName = Charset.forName("UTF-32LE");
        C7234l.m30616d(forName, "Charset.forName(\"UTF-32LE\")");
        f26261g = forName;
        return forName;
    }
}
