package com;

import arm.d9;
import arm.j7;
import arm.p7;
import arm.xa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: ۖۖۖۖۢۖۖۢۖۢۖۖۢۖۢۖۖۢۖۢۖۖۖۢۢۢۢۖۖۖ */
/* renamed from: com.mo */
/* loaded from: classes6.dex */
public final class C8501mo<Transcode> {

    /* renamed from: a */
    public final List<xa.a<?>> f27456a = new ArrayList();

    /* renamed from: b */
    public final List<j7> f27457b = new ArrayList();

    /* renamed from: c */
    public C7986kI f27458c;

    /* renamed from: d */
    public Object f27459d;

    /* renamed from: e */
    public int f27460e;

    /* renamed from: f */
    public int f27461f;

    /* renamed from: g */
    public Class<?> f27462g;

    /* renamed from: h */
    public AbstractC8106mW f27463h;

    /* renamed from: i */
    public C7637iC f27464i;

    /* renamed from: j */
    public Map<Class<?>, p7<?>> f27465j;

    /* renamed from: k */
    public Class<Transcode> f27466k;

    /* renamed from: l */
    public boolean f27467l;

    /* renamed from: m */
    public boolean f27468m;

    /* renamed from: n */
    public AbstractC4545dz f27469n;

    /* renamed from: o */
    public EnumC8499mm f27470o;

    /* renamed from: p */
    public AbstractC11198ov f27471p;

    /* renamed from: q */
    public boolean f27472q;

    /* renamed from: r */
    public boolean f27473r;

    /* renamed from: a */
    public <Data> d9<Data, ?, Transcode> m42232a(Class<Data> cls) {
        C8528nO nOVar = this.f27458c.f26081b;
        Class<?> cls2 = this.f27462g;
        Class<Transcode> cls3 = this.f27466k;
        C3938cE a = nOVar.f27528i.m42146a(cls, cls2, cls3);
        if (nOVar.f27528i == null) {
            throw null;
        } else if (C8556nq.f27602c.equals(a)) {
            return null;
        } else {
            if (a == null) {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = ((ArrayList) nOVar.f27522c.m42102b(cls, cls2)).iterator();
                while (it2.hasNext()) {
                    Class cls4 = (Class) it2.next();
                    Iterator it3 = ((ArrayList) nOVar.f27525f.m42147b(cls4, cls3)).iterator();
                    while (it3.hasNext()) {
                        Class cls5 = (Class) it3.next();
                        arrayList.add(new C8530nQ(cls, cls4, cls5, nOVar.f27522c.m42106a(cls, cls4), nOVar.f27525f.m42149a(cls4, cls5), nOVar.f27529j));
                    }
                }
                a = arrayList.isEmpty() ? null : new C3938cE(cls, cls2, cls3, arrayList, nOVar.f27529j);
                nOVar.f27528i.m42145a(cls, cls2, cls3, a);
            }
            return a;
        }
    }

    /* renamed from: a */
    public List<j7> m42233a() {
        if (!this.f27468m) {
            this.f27468m = true;
            this.f27457b.clear();
            List<xa.a<?>> c = m42229c();
            int size = c.size();
            for (int i = 0; i < size; i++) {
                C11437rQ rQVar = c.get(i);
                if (!this.f27457b.contains(rQVar.f39159a)) {
                    this.f27457b.add(rQVar.f39159a);
                }
                for (int i2 = 0; i2 < rQVar.f39160b.size(); i2++) {
                    if (!this.f27457b.contains(rQVar.f39160b.get(i2))) {
                        this.f27457b.add(rQVar.f39160b.get(i2));
                    }
                }
            }
        }
        return this.f27457b;
    }

    /* renamed from: b */
    public AbstractC3460bA m42231b() {
        return ((C11360pt) this.f27463h).m33750a();
    }

    /* renamed from: b */
    public <Z> p7<Z> m42230b(Class<Z> cls) {
        AbstractC4361dA dAVar = this.f27465j.get(cls);
        if (dAVar == null) {
            Iterator<Map.Entry<Class<?>, p7<?>>> it2 = this.f27465j.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, p7<?>> next = it2.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    dAVar = next.getValue();
                    break;
                }
            }
        }
        if (dAVar != null) {
            return dAVar;
        }
        if (!this.f27465j.isEmpty() || !this.f27472q) {
            return C8039lI.f26175b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* renamed from: c */
    public List<xa.a<?>> m42229c() {
        if (!this.f27467l) {
            this.f27467l = true;
            this.f27456a.clear();
            List a = this.f27458c.f26081b.m42197a(this.f27459d);
            int size = a.size();
            for (int i = 0; i < size; i++) {
                xa.a<?> a2 = ((AbstractC2020H) a.get(i)).m68452a(this.f27459d, this.f27460e, this.f27461f, this.f27464i);
                if (a2 != null) {
                    this.f27456a.add(a2);
                }
            }
        }
        return this.f27456a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public boolean m42228c(Class<?> cls) {
        return m42232a(cls) != 0;
    }
}
