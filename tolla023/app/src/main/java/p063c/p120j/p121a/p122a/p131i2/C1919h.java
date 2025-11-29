package p063c.p120j.p121a.p122a.p131i2;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p131i2.p132e0.C1903b;
import p063c.p120j.p121a.p122a.p131i2.p133f0.C1910d;
import p063c.p120j.p121a.p122a.p131i2.p134g0.C1914c;
import p063c.p120j.p121a.p122a.p131i2.p135h0.C1920a;
import p063c.p120j.p121a.p122a.p131i2.p136i0.C1934e;
import p063c.p120j.p121a.p122a.p131i2.p137j0.C1947f;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1971i;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1975k;
import p063c.p120j.p121a.p122a.p131i2.p139l0.C1994d;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2011b0;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2019f;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2024h;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2025h0;
import p063c.p120j.p121a.p122a.p131i2.p141n0.C2034j;
import p063c.p120j.p121a.p122a.p131i2.p142o0.C2064b;
import p063c.p120j.p121a.p122a.p167p2.C2499p;

/* renamed from: c.j.a.a.i2.h */
/* loaded from: classes.dex */
public final class C1919h implements AbstractC2062o {

    /* renamed from: b */
    private static final int[] f8148b = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* renamed from: c */
    private static final Constructor<? extends AbstractC1941j> f8149c;

    /* renamed from: d */
    private boolean f8150d;

    /* renamed from: e */
    private int f8151e;

    /* renamed from: f */
    private int f8152f;

    /* renamed from: g */
    private int f8153g;

    /* renamed from: h */
    private int f8154h;

    /* renamed from: i */
    private int f8155i;

    /* renamed from: j */
    private int f8156j;

    /* renamed from: k */
    private int f8157k;

    /* renamed from: m */
    private int f8159m;

    /* renamed from: l */
    private int f8158l = 1;

    /* renamed from: n */
    private int f8160n = 112800;

    static {
        Constructor<? extends AbstractC1941j> constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(AbstractC1941j.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f8149c = constructor;
    }

    /* renamed from: c */
    private void m20472c(int i, List<AbstractC1941j> list) {
        AbstractC1941j c2019f;
        switch (i) {
            case 0:
                c2019f = new C2019f();
                break;
            case 1:
                c2019f = new C2024h();
                break;
            case 2:
                c2019f = new C2034j(this.f8151e | (this.f8150d ? 1 : 0));
                break;
            case 3:
                c2019f = new C1903b(this.f8152f | (this.f8150d ? 1 : 0));
                break;
            case 4:
                Constructor<? extends AbstractC1941j> constructor = f8149c;
                if (constructor == null) {
                    c2019f = new C1910d(this.f8153g);
                    break;
                } else {
                    try {
                        list.add(constructor.newInstance(Integer.valueOf(this.f8153g)));
                        return;
                    } catch (Exception e) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
                    }
                }
            case 5:
                c2019f = new C1914c();
                break;
            case 6:
                c2019f = new C1934e(this.f8154h);
                break;
            case 7:
                c2019f = new C1947f(this.f8157k | (this.f8150d ? 1 : 0));
                break;
            case 8:
                list.add(new C1971i(this.f8156j));
                c2019f = new C1975k(this.f8155i);
                break;
            case 9:
                c2019f = new C1994d();
                break;
            case 10:
                c2019f = new C2011b0();
                break;
            case 11:
                c2019f = new C2025h0(this.f8158l, this.f8159m, this.f8160n);
                break;
            case 12:
                c2019f = new C2064b();
                break;
            case 13:
            default:
                return;
            case 14:
                c2019f = new C1920a();
                break;
        }
        list.add(c2019f);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2062o
    /* renamed from: a */
    public synchronized AbstractC1941j[] mo19956a() {
        return mo19955b(Uri.EMPTY, new HashMap());
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2062o
    /* renamed from: b */
    public synchronized AbstractC1941j[] mo19955b(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        int[] iArr;
        arrayList = new ArrayList(14);
        int m18464b = C2499p.m18464b(map);
        if (m18464b != -1) {
            m20472c(m18464b, arrayList);
        }
        int m18463c = C2499p.m18463c(uri);
        if (m18463c != -1 && m18463c != m18464b) {
            m20472c(m18463c, arrayList);
        }
        for (int i : f8148b) {
            if (i != m18464b && i != m18463c) {
                m20472c(i, arrayList);
            }
        }
        return (AbstractC1941j[]) arrayList.toArray(new AbstractC1941j[arrayList.size()]);
    }
}
