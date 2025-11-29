package p063c.p118i.p119a.p120a.p129i2;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p129i2.p130e0.C1879b;
import p063c.p118i.p119a.p120a.p129i2.p131f0.C1886d;
import p063c.p118i.p119a.p120a.p129i2.p132g0.C1890c;
import p063c.p118i.p119a.p120a.p129i2.p133h0.C1896a;
import p063c.p118i.p119a.p120a.p129i2.p134i0.C1910e;
import p063c.p118i.p119a.p120a.p129i2.p135j0.C1923f;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1947i;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1951k;
import p063c.p118i.p119a.p120a.p129i2.p137l0.C1970d;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1987b0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C1995f;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2000h;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2001h0;
import p063c.p118i.p119a.p120a.p129i2.p139n0.C2010j;
import p063c.p118i.p119a.p120a.p129i2.p140o0.C2040b;
import p063c.p118i.p119a.p120a.p165p2.C2475p;

/* renamed from: c.i.a.a.i2.h */
/* loaded from: classes.dex */
public final class C1895h implements AbstractC2038o {

    /* renamed from: b */
    private static final int[] f8120b = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 14};

    /* renamed from: c */
    private static final Constructor<? extends AbstractC1917j> f8121c;

    /* renamed from: d */
    private boolean f8122d;

    /* renamed from: e */
    private int f8123e;

    /* renamed from: f */
    private int f8124f;

    /* renamed from: g */
    private int f8125g;

    /* renamed from: h */
    private int f8126h;

    /* renamed from: i */
    private int f8127i;

    /* renamed from: j */
    private int f8128j;

    /* renamed from: k */
    private int f8129k;

    /* renamed from: m */
    private int f8131m;

    /* renamed from: l */
    private int f8130l = 1;

    /* renamed from: n */
    private int f8132n = 112800;

    static {
        Constructor<? extends AbstractC1917j> constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(AbstractC1917j.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        f8121c = constructor;
    }

    /* renamed from: c */
    private void m19465c(int i, List<AbstractC1917j> list) {
        AbstractC1917j c1995f;
        switch (i) {
            case 0:
                c1995f = new C1995f();
                break;
            case 1:
                c1995f = new C2000h();
                break;
            case 2:
                c1995f = new C2010j(this.f8123e | (this.f8122d ? 1 : 0));
                break;
            case 3:
                c1995f = new C1879b(this.f8124f | (this.f8122d ? 1 : 0));
                break;
            case 4:
                Constructor<? extends AbstractC1917j> constructor = f8121c;
                if (constructor == null) {
                    c1995f = new C1886d(this.f8125g);
                    break;
                } else {
                    try {
                        list.add(constructor.newInstance(Integer.valueOf(this.f8125g)));
                        return;
                    } catch (Exception e) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
                    }
                }
            case 5:
                c1995f = new C1890c();
                break;
            case 6:
                c1995f = new C1910e(this.f8126h);
                break;
            case 7:
                c1995f = new C1923f(this.f8129k | (this.f8122d ? 1 : 0));
                break;
            case 8:
                list.add(new C1947i(this.f8128j));
                c1995f = new C1951k(this.f8127i);
                break;
            case 9:
                c1995f = new C1970d();
                break;
            case 10:
                c1995f = new C1987b0();
                break;
            case 11:
                c1995f = new C2001h0(this.f8130l, this.f8131m, this.f8132n);
                break;
            case 12:
                c1995f = new C2040b();
                break;
            case 13:
            default:
                return;
            case 14:
                c1995f = new C1896a();
                break;
        }
        list.add(c1995f);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2038o
    /* renamed from: a */
    public synchronized AbstractC1917j[] mo18949a() {
        return mo18948b(Uri.EMPTY, new HashMap());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2038o
    /* renamed from: b */
    public synchronized AbstractC1917j[] mo18948b(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        int[] iArr;
        arrayList = new ArrayList(14);
        int m17457b = C2475p.m17457b(map);
        if (m17457b != -1) {
            m19465c(m17457b, arrayList);
        }
        int m17456c = C2475p.m17456c(uri);
        if (m17456c != -1 && m17456c != m17457b) {
            m19465c(m17456c, arrayList);
        }
        for (int i : f8120b) {
            if (i != m17457b && i != m17456c) {
                m19465c(i, arrayList);
            }
        }
        return (AbstractC1917j[]) arrayList.toArray(new AbstractC1917j[arrayList.size()]);
    }
}
