package org.eclipse.jetty.http;

import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20594f;

/* renamed from: org.eclipse.jetty.http.j */
/* loaded from: classes.dex */
public class C20551j extends C20594f {

    /* renamed from: a */
    public static final String f63426a = "close";

    /* renamed from: c */
    public static final String f63428c = "gzip";

    /* renamed from: d */
    public static final String f63429d = "identity";

    /* renamed from: h */
    public static final String f63433h = "TE";

    /* renamed from: k */
    public static final String f63436k = "Upgrade";

    /* renamed from: l */
    public static final int f63437l = 1;

    /* renamed from: m */
    public static final int f63438m = 2;

    /* renamed from: n */
    public static final int f63439n = 3;

    /* renamed from: o */
    public static final int f63440o = 4;

    /* renamed from: p */
    public static final int f63441p = 5;

    /* renamed from: q */
    public static final int f63442q = 6;

    /* renamed from: r */
    public static final int f63443r = 7;

    /* renamed from: s */
    public static final int f63444s = 8;

    /* renamed from: t */
    public static final int f63445t = 9;

    /* renamed from: u */
    public static final int f63446u = 10;

    /* renamed from: v */
    public static final int f63447v = 11;

    /* renamed from: w */
    public static final C20551j f63448w = new C20551j();

    /* renamed from: x */
    public static final AbstractC20592e f63449x = f63448w.m5431a("close", 1);

    /* renamed from: b */
    public static final String f63427b = "chunked";

    /* renamed from: y */
    public static final AbstractC20592e f63450y = f63448w.m5431a(f63427b, 2);

    /* renamed from: z */
    public static final AbstractC20592e f63451z = f63448w.m5431a("gzip", 3);

    /* renamed from: A */
    public static final AbstractC20592e f63418A = f63448w.m5431a("identity", 4);

    /* renamed from: e */
    public static final String f63430e = "keep-alive";

    /* renamed from: B */
    public static final AbstractC20592e f63419B = f63448w.m5431a(f63430e, 5);

    /* renamed from: f */
    public static final String f63431f = "100-continue";

    /* renamed from: C */
    public static final AbstractC20592e f63420C = f63448w.m5431a(f63431f, 6);

    /* renamed from: g */
    public static final String f63432g = "102-processing";

    /* renamed from: D */
    public static final AbstractC20592e f63421D = f63448w.m5431a(f63432g, 7);

    /* renamed from: E */
    public static final AbstractC20592e f63422E = f63448w.m5431a("TE", 8);

    /* renamed from: i */
    public static final String f63434i = "bytes";

    /* renamed from: F */
    public static final AbstractC20592e f63423F = f63448w.m5431a(f63434i, 9);

    /* renamed from: j */
    public static final String f63435j = "no-cache";

    /* renamed from: G */
    public static final AbstractC20592e f63424G = f63448w.m5431a(f63435j, 10);

    /* renamed from: H */
    public static final AbstractC20592e f63425H = f63448w.m5431a("Upgrade", 11);

    /* renamed from: a */
    public static boolean m5647a(int i) {
        return i == 1 || i == 5 || i == 10;
    }
}
