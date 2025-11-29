package com;

import arm.eh;
import arm.fh;
import arm.gj;
import arm.og;
import com.alipay.sdk.util.C2794j;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: ۢۢۢۢۖۖۢۢۖۖۖۖۖۢۢۢۢۖۖۢۢۢۖۢۢۢۖۖۖۖ */
/* renamed from: com.kZ */
/* loaded from: classes6.dex */
public final class C8003kZ {

    /* renamed from: h */
    public static final gj<?> f26115h = new C5138fl(Object.class);

    /* renamed from: c */
    public final C8087mD f26118c;

    /* renamed from: d */
    public final C7714jG f26119d;

    /* renamed from: e */
    public final List<fh> f26120e;

    /* renamed from: a */
    public final ThreadLocal<Map<gj<?>, og.a<?>>> f26116a = new ThreadLocal<>();

    /* renamed from: b */
    public final Map<gj<?>, eh<?>> f26117b = new ConcurrentHashMap();

    /* renamed from: f */
    public final boolean f26121f = false;

    /* renamed from: g */
    public final boolean f26122g = false;

    public C8003kZ() {
        C11498sY sYVar = C11498sY.f39336f;
        EnumC4672fN fNVar = EnumC4672fN.IDENTITY;
        Map emptyMap = Collections.emptyMap();
        EnumC3479bT bTVar = EnumC3479bT.DEFAULT;
        Collections.emptyList();
        Collections.emptyList();
        List emptyList = Collections.emptyList();
        this.f26118c = new C8087mD(emptyMap);
        ArrayList arrayList = new ArrayList();
        arrayList.add(C11478sE.f39256Y);
        arrayList.add(C8089mF.f26302b);
        arrayList.add(sYVar);
        arrayList.addAll(emptyList);
        arrayList.add(C11478sE.f39235D);
        arrayList.add(C11478sE.f39270m);
        arrayList.add(C11478sE.f39264g);
        arrayList.add(C11478sE.f39266i);
        arrayList.add(C11478sE.f39268k);
        eh<Number> iVVar = bTVar == EnumC3479bT.DEFAULT ? C11478sE.f39277t : new C7656iV();
        arrayList.add(new C12067tJ(Long.TYPE, Long.class, iVVar));
        arrayList.add(new C12067tJ(Double.TYPE, Double.class, new C7602hm(this)));
        arrayList.add(new C12067tJ(Float.TYPE, Float.class, new C7688ih(this)));
        arrayList.add(C11478sE.f39281x);
        arrayList.add(C11478sE.f39272o);
        arrayList.add(C11478sE.f39274q);
        arrayList.add(new C11499sZ(AtomicLong.class, new C3957cX(new C7712jE(iVVar))));
        arrayList.add(new C11499sZ(AtomicLongArray.class, new C3957cX(new C8022ks(iVVar))));
        arrayList.add(C11478sE.f39276s);
        arrayList.add(C11478sE.f39283z);
        arrayList.add(C11478sE.f39237F);
        arrayList.add(C11478sE.f39239H);
        arrayList.add(new C11499sZ(BigDecimal.class, C11478sE.f39233B));
        arrayList.add(new C11499sZ(BigInteger.class, C11478sE.f39234C));
        arrayList.add(C11478sE.f39241J);
        arrayList.add(C11478sE.f39243L);
        arrayList.add(C11478sE.f39247P);
        arrayList.add(C11478sE.f39249R);
        arrayList.add(C11478sE.f39254W);
        arrayList.add(C11478sE.f39245N);
        arrayList.add(C11478sE.f39261d);
        arrayList.add(C7659iY.f25479b);
        arrayList.add(C11478sE.f39252U);
        arrayList.add(C11400qg.f39030b);
        arrayList.add(C8584oR.f27671b);
        arrayList.add(C11478sE.f39250S);
        arrayList.add(C7605hp.f25356c);
        arrayList.add(C11478sE.f39259b);
        arrayList.add(new C7694in(this.f26118c));
        arrayList.add(new C8049lS(this.f26118c, false));
        C7714jG jGVar = new C7714jG(this.f26118c);
        this.f26119d = jGVar;
        arrayList.add(jGVar);
        arrayList.add(C11478sE.f39257Z);
        arrayList.add(new C8595oc(this.f26118c, fNVar, sYVar, this.f26119d));
        this.f26120e = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public static void m43627a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: a */
    public <T> eh<T> m43626a(fh fhVar, gj<T> gjVar) {
        if (!this.f26120e.contains(fhVar)) {
            fhVar = this.f26119d;
        }
        boolean z = false;
        for (AbstractC2409ac acVar : this.f26120e) {
            if (z) {
                AbstractC2405aY a = acVar.mo31479a(this, gjVar);
                if (a != null) {
                    return a;
                }
            } else if (acVar == fhVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + gjVar);
    }

    /* renamed from: a */
    public <T> eh<T> m43625a(gj<T> gjVar) {
        AbstractC2405aY aYVar = this.f26117b.get(gjVar == null ? f26115h : gjVar);
        if (aYVar != null) {
            return aYVar;
        }
        Map<gj<?>, og.a<?>> map = this.f26116a.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f26116a.set(map);
            z = true;
        }
        C8002kY kYVar = map.get(gjVar);
        if (kYVar != null) {
            return kYVar;
        }
        try {
            C8002kY kYVar2 = new C8002kY();
            map.put(gjVar, kYVar2);
            Iterator<fh> it2 = this.f26120e.iterator();
            while (it2.hasNext()) {
                AbstractC2405aY a = it2.next().mo31479a(this, gjVar);
                if (a != null) {
                    if (kYVar2.f26114a == null) {
                        kYVar2.f26114a = a;
                        this.f26117b.put(gjVar, a);
                        return a;
                    }
                    throw new AssertionError();
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + gjVar);
        } finally {
            map.remove(gjVar);
            if (z) {
                this.f26116a.remove();
            }
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f26121f + ",factories:" + this.f26120e + ",instanceCreators:" + this.f26118c + C2794j.f5766d;
    }
}
