package com;

import arm.bb;
import arm.xa;
import arm.y;
import arm.ya;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: ۢۢۢۢۖۢۖۖۢۖۖۢۢۖۢۢۖۢۢۢۖۢۢۖۖۢۢۖۢۢ */
/* renamed from: com.aG */
/* loaded from: classes6.dex */
public class C2387aG {

    /* renamed from: e */
    public static final C2386aF f4485e = new C2386aF();

    /* renamed from: f */
    public static final xa<Object, Object> f4486f = new C2384aD();

    /* renamed from: b */
    public final C2386aF f4488b;

    /* renamed from: d */
    public final y<List<Throwable>> f4490d;

    /* renamed from: a */
    public final List<bb.b<?, ?>> f4487a = new ArrayList();

    /* renamed from: c */
    public final Set<bb.b<?, ?>> f4489c = new HashSet();

    public C2387aG(y<List<Throwable>> yVar) {
        C2386aF aFVar = f4485e;
        this.f4490d = yVar;
        this.f4488b = aFVar;
    }

    /* renamed from: a */
    public synchronized <Model, Data> void m67807a(Class<Model> cls, Class<Data> cls2, ya<? extends Model, ? extends Data> yaVar) {
        bb.b<?, ?> aEVar = new C2385aE<>(cls, cls2, yaVar);
        List<bb.b<?, ?>> list = this.f4487a;
        list.add(list.size(), aEVar);
    }

    /* renamed from: b */
    public synchronized List<Class<?>> m67806b(Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C2385aE aEVar : this.f4487a) {
            if (!arrayList.contains(aEVar.f4483b) && aEVar.f4482a.isAssignableFrom(cls)) {
                arrayList.add(aEVar.f4483b);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public final <Model, Data> xa<Model, Data> m67810a(bb.b<?, ?> bVar) {
        AbstractC2020H a = bVar.f4484c.m60365a(this);
        C11458rl.m33503a(a, "Argument must not be null");
        return a;
    }

    /* renamed from: a */
    public synchronized <Model, Data> xa<Model, Data> m67808a(Class<Model> cls, Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (bb.b<?, ?> bVar : this.f4487a) {
                if (this.f4489c.contains(bVar)) {
                    z = true;
                } else if (bVar.f4482a.isAssignableFrom(cls) && bVar.f4483b.isAssignableFrom(cls2)) {
                    this.f4489c.add(bVar);
                    arrayList.add(m67810a(bVar));
                    this.f4489c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                C2386aF aFVar = this.f4488b;
                y<List<Throwable>> yVar = this.f4490d;
                if (aFVar != null) {
                    return new C2021I(arrayList, yVar);
                }
                throw null;
            } else if (arrayList.size() == 1) {
                return (AbstractC2020H) arrayList.get(0);
            } else if (z) {
                return (xa<Model, Data>) f4486f;
            } else {
                throw new C8525nL((Class<?>) cls, (Class<?>) cls2);
            }
        } catch (Throwable th) {
            this.f4489c.clear();
            throw th;
        }
    }

    /* renamed from: a */
    public synchronized <Model> List<xa<Model, ?>> m67809a(Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (bb.b<?, ?> bVar : this.f4487a) {
                if (!this.f4489c.contains(bVar) && bVar.f4482a.isAssignableFrom(cls)) {
                    this.f4489c.add(bVar);
                    AbstractC2020H a = bVar.f4484c.m60365a(this);
                    C11458rl.m33503a(a, "Argument must not be null");
                    arrayList.add(a);
                    this.f4489c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f4489c.clear();
            throw th;
        }
        return arrayList;
    }
}
