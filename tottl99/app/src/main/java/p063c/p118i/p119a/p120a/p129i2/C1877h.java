package p063c.p118i.p119a.p120a.p129i2;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p129i2.p130e0.C1861b;
import p063c.p118i.p119a.p120a.p129i2.p131f0.C1868d;
import p063c.p118i.p119a.p120a.p129i2.p132g0.C1872c;
import p063c.p118i.p119a.p120a.p129i2.p133h0.C1878a;
import p063c.p118i.p119a.p120a.p129i2.p134i0.C1892e;
import p063c.p118i.p119a.p120a.p129i2.p135j0.C1905f;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1929i;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1933k;
import p063c.p118i.p119a.p120a.p129i2.p137l0.C1952d;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1969b0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1977f;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1982h;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1983h0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1992j;
import p063c.p118i.p119a.p120a.p129i2.p140o0.C2022b;
import p063c.p118i.p119a.p120a.p165p2.C2457p;

/* renamed from: c.i.a.a.i2.h */
/* loaded from: classes.dex */
public final class C1877h implements AbstractC2020o {

    /* renamed from: b */
    private static final int[] f8114b = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* renamed from: c */
    private static final Constructor<? extends AbstractC1899j> f8115c;

    /* renamed from: d */
    private boolean f8116d;

    /* renamed from: e */
    private int f8117e;

    /* renamed from: f */
    private int f8118f;

    /* renamed from: g */
    private int f8119g;

    /* renamed from: h */
    private int f8120h;

    /* renamed from: i */
    private int f8121i;

    /* renamed from: j */
    private int f8122j;

    /* renamed from: k */
    private int f8123k;

    /* renamed from: m */
    private int f8125m;

    /* renamed from: l */
    private int f8124l = 1;

    /* renamed from: n */
    private int f8126n = 112800;

    static {
        Constructor<? extends AbstractC1899j> constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(AbstractC1899j.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f8115c = constructor;
    }

    /* renamed from: c */
    private void m9009c(int i, List<AbstractC1899j> list) {
        AbstractC1899j c1977f;
        switch (i) {
            case 0:
                c1977f = new C1977f();
                break;
            case 1:
                c1977f = new C1982h();
                break;
            case 2:
                c1977f = new C1992j(this.f8117e | (this.f8116d ? 1 : 0));
                break;
            case 3:
                c1977f = new C1861b(this.f8118f | (this.f8116d ? 1 : 0));
                break;
            case 4:
                Constructor<? extends AbstractC1899j> constructor = f8115c;
                if (constructor == null) {
                    c1977f = new C1868d(this.f8119g);
                    break;
                } else {
                    try {
                        list.add(constructor.newInstance(Integer.valueOf(this.f8119g)));
                        return;
                    } catch (Exception e) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
                    }
                }
            case 5:
                c1977f = new C1872c();
                break;
            case 6:
                c1977f = new C1892e(this.f8120h);
                break;
            case 7:
                c1977f = new C1905f(this.f8123k | (this.f8116d ? 1 : 0));
                break;
            case 8:
                list.add(new C1929i(this.f8122j));
                c1977f = new C1933k(this.f8121i);
                break;
            case 9:
                c1977f = new C1952d();
                break;
            case 10:
                c1977f = new C1969b0();
                break;
            case 11:
                c1977f = new C1983h0(this.f8124l, this.f8125m, this.f8126n);
                break;
            case 12:
                c1977f = new C2022b();
                break;
            case 13:
            default:
                return;
            case 14:
                c1977f = new C1878a();
                break;
        }
        list.add(c1977f);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2020o
    /* renamed from: a */
    public synchronized AbstractC1899j[] mo7604a() {
        return mo7605b(Uri.EMPTY, new HashMap());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2020o
    /* renamed from: b */
    public synchronized AbstractC1899j[] mo7605b(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        int[] iArr;
        arrayList = new ArrayList(14);
        int m11892b = C2457p.m11892b(map);
        if (m11892b != -1) {
            m9009c(m11892b, arrayList);
        }
        int m11893c = C2457p.m11893c(uri);
        if (m11893c != -1 && m11893c != m11892b) {
            m9009c(m11893c, arrayList);
        }
        for (int i : f8114b) {
            if (i != m11892b && i != m11893c) {
                m9009c(i, arrayList);
            }
        }
        return (AbstractC1899j[]) arrayList.toArray(new AbstractC1899j[arrayList.size()]);
    }
}
