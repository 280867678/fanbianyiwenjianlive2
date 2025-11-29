package org.eclipse.jetty.http;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20594f;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.http.r */
/* loaded from: classes.dex */
public class C20560r {

    /* renamed from: S */
    private static final int f63780S = 1;

    /* renamed from: T */
    private static final int f63781T = 2;

    /* renamed from: U */
    private static final int f63782U = 3;

    /* renamed from: V */
    private static final int f63783V = 4;

    /* renamed from: W */
    private static final int f63784W = 5;

    /* renamed from: X */
    private static final int f63785X = 6;

    /* renamed from: Y */
    private static final int f63786Y = 7;

    /* renamed from: Z */
    private static final int f63787Z = 8;

    /* renamed from: a */
    public static final String f63788a = "application/x-www-form-urlencoded";

    /* renamed from: aa */
    private static final int f63789aa = 9;

    /* renamed from: ab */
    private static final int f63790ab = 10;

    /* renamed from: ac */
    private static final int f63791ac = 11;

    /* renamed from: ad */
    private static final int f63792ad = 12;

    /* renamed from: ae */
    private static final int f63793ae = 13;

    /* renamed from: af */
    private static final int f63794af = 14;

    /* renamed from: d */
    public static final String f63800d = "text/html";

    /* renamed from: e */
    public static final String f63801e = "text/plain";

    /* renamed from: f */
    public static final String f63802f = "text/xml";

    /* renamed from: aj */
    private Map f63823aj;

    /* renamed from: K */
    private static final AbstractC20904e f63772K = C20902d.m3444a(C20560r.class);

    /* renamed from: ag */
    private static int f63795ag = 15;

    /* renamed from: o */
    public static final C20594f f63811o = new C20594f();

    /* renamed from: p */
    public static final C20594f.C20595a f63812p = f63811o.m5431a("application/x-www-form-urlencoded", 1);

    /* renamed from: b */
    public static final String f63798b = "message/http";

    /* renamed from: q */
    public static final C20594f.C20595a f63813q = f63811o.m5431a(f63798b, 2);

    /* renamed from: c */
    public static final String f63799c = "multipart/byteranges";

    /* renamed from: r */
    public static final C20594f.C20595a f63814r = f63811o.m5431a(f63799c, 3);

    /* renamed from: s */
    public static final C20594f.C20595a f63815s = f63811o.m5431a("text/html", 4);

    /* renamed from: t */
    public static final C20594f.C20595a f63816t = f63811o.m5431a("text/plain", 5);

    /* renamed from: u */
    public static final C20594f.C20595a f63817u = f63811o.m5431a("text/xml", 6);

    /* renamed from: g */
    public static final String f63803g = "text/json";

    /* renamed from: v */
    public static final C20594f.C20595a f63818v = f63811o.m5431a(f63803g, 7);

    /* renamed from: h */
    public static final String f63804h = "text/html;charset=ISO-8859-1";

    /* renamed from: w */
    public static final C20594f.C20595a f63819w = f63811o.m5431a(f63804h, 8);

    /* renamed from: i */
    public static final String f63805i = "text/plain;charset=ISO-8859-1";

    /* renamed from: x */
    public static final C20594f.C20595a f63820x = f63811o.m5431a(f63805i, 9);

    /* renamed from: j */
    public static final String f63806j = "text/xml;charset=ISO-8859-1";

    /* renamed from: y */
    public static final C20594f.C20595a f63821y = f63811o.m5431a(f63806j, 10);

    /* renamed from: k */
    public static final String f63807k = "text/html;charset=UTF-8";

    /* renamed from: z */
    public static final C20594f.C20595a f63822z = f63811o.m5431a(f63807k, 11);

    /* renamed from: l */
    public static final String f63808l = "text/plain;charset=UTF-8";

    /* renamed from: A */
    public static final C20594f.C20595a f63762A = f63811o.m5431a(f63808l, 12);

    /* renamed from: m */
    public static final String f63809m = "text/xml;charset=UTF-8";

    /* renamed from: B */
    public static final C20594f.C20595a f63763B = f63811o.m5431a(f63809m, 13);

    /* renamed from: n */
    public static final String f63810n = "text/json;charset=UTF-8";

    /* renamed from: C */
    public static final C20594f.C20595a f63764C = f63811o.m5431a(f63810n, 14);

    /* renamed from: L */
    private static final String f63773L = "text/html; charset=ISO-8859-1";

    /* renamed from: D */
    public static final C20594f.C20595a f63765D = f63811o.m5431a(f63773L, 8);

    /* renamed from: M */
    private static final String f63774M = "text/plain; charset=ISO-8859-1";

    /* renamed from: E */
    public static final C20594f.C20595a f63766E = f63811o.m5431a(f63774M, 9);

    /* renamed from: N */
    private static final String f63775N = "text/xml; charset=ISO-8859-1";

    /* renamed from: F */
    public static final C20594f.C20595a f63767F = f63811o.m5431a(f63775N, 10);

    /* renamed from: O */
    private static final String f63776O = "text/html; charset=UTF-8";

    /* renamed from: G */
    public static final C20594f.C20595a f63768G = f63811o.m5431a(f63776O, 11);

    /* renamed from: P */
    private static final String f63777P = "text/plain; charset=UTF-8";

    /* renamed from: H */
    public static final C20594f.C20595a f63769H = f63811o.m5431a(f63777P, 12);

    /* renamed from: Q */
    private static final String f63778Q = "text/xml; charset=UTF-8";

    /* renamed from: I */
    public static final C20594f.C20595a f63770I = f63811o.m5431a(f63778Q, 13);

    /* renamed from: R */
    private static final String f63779R = "text/json; charset=UTF-8";

    /* renamed from: J */
    public static final C20594f.C20595a f63771J = f63811o.m5431a(f63779R, 14);

    /* renamed from: ah */
    private static final Map f63796ah = new HashMap();

    /* renamed from: ai */
    private static final Map f63797ai = new HashMap();

    static {
        try {
            ResourceBundle bundle = ResourceBundle.getBundle("org/eclipse/jetty/http/mime");
            Enumeration<String> keys = bundle.getKeys();
            while (keys.hasMoreElements()) {
                String nextElement = keys.nextElement();
                f63796ah.put(C20975u.m2973a(nextElement), m5600b(bundle.getString(nextElement)));
            }
        } catch (MissingResourceException e) {
            f63772K.mo3414a(e.toString(), new Object[0]);
            f63772K.mo3393c(e);
        }
        try {
            ResourceBundle bundle2 = ResourceBundle.getBundle("org/eclipse/jetty/http/encoding");
            Enumeration<String> keys2 = bundle2.getKeys();
            while (keys2.hasMoreElements()) {
                AbstractC20592e b = m5600b(keys2.nextElement());
                f63797ai.put(b, bundle2.getString(b.toString()));
            }
        } catch (MissingResourceException e2) {
            f63772K.mo3414a(e2.toString(), new Object[0]);
            f63772K.mo3393c(e2);
        }
        f63815s.m5420a(C20975u.f65395d, f63819w);
        f63815s.m5420a("ISO_8859_1", f63819w);
        f63815s.m5420a("iso-8859-1", f63819w);
        f63816t.m5420a(C20975u.f65395d, f63820x);
        f63816t.m5420a("ISO_8859_1", f63820x);
        f63816t.m5420a("iso-8859-1", f63820x);
        f63817u.m5420a(C20975u.f65395d, f63821y);
        f63817u.m5420a("ISO_8859_1", f63821y);
        f63817u.m5420a("iso-8859-1", f63821y);
        f63815s.m5420a("UTF-8", f63822z);
        f63815s.m5420a("UTF8", f63822z);
        f63815s.m5420a("utf8", f63822z);
        f63815s.m5420a("utf-8", f63822z);
        f63816t.m5420a("UTF-8", f63762A);
        f63816t.m5420a("UTF8", f63762A);
        f63816t.m5420a("utf8", f63762A);
        f63816t.m5420a("utf-8", f63762A);
        f63817u.m5420a("UTF-8", f63763B);
        f63817u.m5420a("UTF8", f63763B);
        f63817u.m5420a("utf8", f63763B);
        f63817u.m5420a("utf-8", f63763B);
        f63818v.m5420a("UTF-8", f63764C);
        f63818v.m5420a("UTF8", f63764C);
        f63818v.m5420a("utf8", f63764C);
        f63818v.m5420a("utf-8", f63764C);
    }

    /* renamed from: a */
    public synchronized Map m5605a() {
        return this.f63823aj;
    }

    /* renamed from: a */
    public void m5602a(Map map) {
        if (map == null) {
            this.f63823aj = null;
            return;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            hashMap.put(entry.getKey(), m5600b(entry.getValue().toString()));
        }
        this.f63823aj = hashMap;
    }

    /* renamed from: a */
    public AbstractC20592e m5604a(String str) {
        AbstractC20592e eVar = null;
        if (str != null) {
            int i = -1;
            while (eVar == null) {
                i = str.indexOf(".", i + 1);
                if (i < 0 || i >= str.length()) {
                    break;
                }
                String a = C20975u.m2973a(str.substring(i + 1));
                Map map = this.f63823aj;
                if (map != null) {
                    eVar = (AbstractC20592e) map.get(a);
                }
                if (eVar == null) {
                    eVar = (AbstractC20592e) f63796ah.get(a);
                }
            }
        }
        if (eVar != null) {
            return eVar;
        }
        Map map2 = this.f63823aj;
        if (map2 != null) {
            eVar = (AbstractC20592e) map2.get("*");
        }
        return eVar == null ? (AbstractC20592e) f63796ah.get("*") : eVar;
    }

    /* renamed from: a */
    public void m5603a(String str, String str2) {
        if (this.f63823aj == null) {
            this.f63823aj = new HashMap();
        }
        this.f63823aj.put(C20975u.m2973a(str), m5600b(str2));
    }

    /* renamed from: b */
    private static synchronized AbstractC20592e m5600b(String str) {
        C20594f.C20595a a;
        synchronized (C20560r.class) {
            a = f63811o.m5432a(str);
            if (a == null) {
                C20594f fVar = f63811o;
                int i = f63795ag;
                f63795ag = i + 1;
                a = fVar.m5431a(str, i);
            }
        }
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x00a8, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m5601a(org.eclipse.jetty.p561io.AbstractC20592e r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.http.C20560r.m5601a(org.eclipse.jetty.io.e):java.lang.String");
    }
}
