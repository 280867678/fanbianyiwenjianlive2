package tencent.p305j2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p085c2.GlideContext;
import tencent.p085c2.Priority;
import tencent.p085c2.Registry;
import tencent.p118d3.MultiClassKey;
import tencent.p212g2.Key;
import tencent.p212g2.Options;
import tencent.p212g2.Transformation;
import tencent.p305j2.DecodeJob;
import tencent.p305j2.Engine;
import tencent.p367l2.DiskCache;
import tencent.p429n2.ModelLoader;
import tencent.p491p2.UnitTransformation;
import tencent.p677v2.ResourceTranscoder;
import tencent.p677v2.TranscoderRegistry;
import tencent.p677v2.UnitTranscoder;
import tencent.p770y2.LoadPathCache;
import tencent.p770y2.ResourceDecoderRegistry;

/* renamed from: tencent.j2.h */
/* loaded from: classes.dex */
public final class DecodeHelper<Transcode> {

    /* renamed from: a */
    public final List<ModelLoader.C3364a<?>> f11182a = new ArrayList();

    /* renamed from: b */
    public final List<Key> f11183b = new ArrayList();

    /* renamed from: c */
    public GlideContext f11184c;

    /* renamed from: d */
    public Object f11185d;

    /* renamed from: e */
    public int f11186e;

    /* renamed from: f */
    public int f11187f;

    /* renamed from: g */
    public Class<?> f11188g;

    /* renamed from: h */
    public DecodeJob.AbstractC2542d f11189h;

    /* renamed from: i */
    public Options f11190i;

    /* renamed from: j */
    public Map<Class<?>, Transformation<?>> f11191j;

    /* renamed from: k */
    public Class<Transcode> f11192k;

    /* renamed from: l */
    public boolean f11193l;

    /* renamed from: m */
    public boolean f11194m;

    /* renamed from: n */
    public Key f11195n;

    /* renamed from: o */
    public Priority f11196o;

    /* renamed from: p */
    public DiskCacheStrategy f11197p;

    /* renamed from: q */
    public boolean f11198q;

    /* renamed from: r */
    public boolean f11199r;

    /* renamed from: a */
    public List<Key> m7949a() {
        if (!this.f11194m) {
            this.f11194m = true;
            this.f11183b.clear();
            List<ModelLoader.C3364a<?>> c = m7947c();
            int size = c.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.C3364a<?> aVar = c.get(i);
                if (!this.f11183b.contains(aVar.f14222a)) {
                    this.f11183b.add(aVar.f14222a);
                }
                for (int i2 = 0; i2 < aVar.f14223b.size(); i2++) {
                    if (!this.f11183b.contains(aVar.f14223b.get(i2))) {
                        this.f11183b.add(aVar.f14223b.get(i2));
                    }
                }
            }
        }
        return this.f11183b;
    }

    /* renamed from: b */
    public DiskCache m7948b() {
        return ((Engine.C2555c) this.f11189h).m7915a();
    }

    /* renamed from: c */
    public List<ModelLoader.C3364a<?>> m7947c() {
        if (!this.f11193l) {
            this.f11193l = true;
            this.f11182a.clear();
            List f = this.f11184c.f6443b.m9543f(this.f11185d);
            int size = f.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.C3364a<?> a = ((ModelLoader) f.get(i)).mo99a(this.f11185d, this.f11186e, this.f11187f, this.f11190i);
                if (a != null) {
                    this.f11182a.add(a);
                }
            }
        }
        return this.f11182a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public <Data> LoadPath<Data, ?, Transcode> m7946d(Class<Data> cls) {
        LoadPath<Data, ?, Transcode> uVar;
        ArrayList arrayList;
        ResourceTranscoder eVar;
        Registry hVar = this.f11184c.f6443b;
        Class<?> cls2 = this.f11188g;
        Class cls3 = (Class<Transcode>) this.f11192k;
        LoadPathCache cVar = hVar.f6467i;
        MultiClassKey andSet = cVar.f26251b.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey();
        }
        andSet.f7209a = cls;
        andSet.f7210b = cls2;
        andSet.f7211c = cls3;
        synchronized (cVar.f26250a) {
            uVar = (LoadPath<Data, ?, Transcode>) cVar.f26250a.getOrDefault(andSet, null);
        }
        cVar.f26251b.set(andSet);
        Objects.requireNonNull(hVar.f6467i);
        if (LoadPathCache.f26249c.equals(uVar)) {
            return null;
        }
        if (uVar != null) {
            return uVar;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((ArrayList) hVar.f6461c.m759b(cls, cls2)).iterator();
        while (it.hasNext()) {
            Class<?> cls4 = (Class) it.next();
            Iterator it2 = ((ArrayList) hVar.f6464f.m2855a(cls4, cls3)).iterator();
            while (it2.hasNext()) {
                Class<?> cls5 = (Class) it2.next();
                ResourceDecoderRegistry eVar2 = hVar.f6461c;
                synchronized (eVar2) {
                    arrayList = new ArrayList();
                    for (String str : eVar2.f26254a) {
                        List<ResourceDecoderRegistry.C6935a<?, ?>> list = eVar2.f26255b.get(str);
                        if (list != null) {
                            for (ResourceDecoderRegistry.C6935a<?, ?> aVar : list) {
                                if (aVar.m758a(cls, cls4)) {
                                    arrayList.add(aVar.f26258c);
                                }
                            }
                        }
                    }
                }
                TranscoderRegistry fVar = hVar.f6464f;
                synchronized (fVar) {
                    if (cls5.isAssignableFrom(cls4)) {
                        eVar = UnitTranscoder.f21696a;
                    } else {
                        for (TranscoderRegistry.C5710a<?, ?> aVar2 : fVar.f21692a) {
                            if (aVar2.m2854a(cls4, cls5)) {
                                eVar = aVar2.f21695c;
                            }
                        }
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls4 + " to " + cls5);
                    }
                }
                arrayList2.add(new DecodePath(cls, cls4, cls5, arrayList, eVar, hVar.f6468j));
            }
        }
        LoadPath<Data, ?, Transcode> uVar2 = arrayList2.isEmpty() ? null : new LoadPath<>(cls, cls2, cls3, arrayList2, hVar.f6468j);
        LoadPathCache cVar2 = hVar.f6467i;
        synchronized (cVar2.f26250a) {
            cVar2.f26250a.put(new MultiClassKey(cls, cls2, cls3), uVar2 != null ? uVar2 : LoadPathCache.f26249c);
        }
        return uVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
        r1 = (tencent.p212g2.AbstractC2086d<X>) r3.f26247b;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <X> tencent.p212g2.AbstractC2086d<X> m7945e(X r6) {
        /*
            r5 = this;
            tencent.c2.e r0 = r5.f11184c
            tencent.c2.h r0 = r0.f6443b
            tencent.y2.a r0 = r0.f6460b
            java.lang.Class r1 = r6.getClass()
            monitor-enter(r0)
            java.util.List<tencent.y2.a$a<?>> r2 = r0.f26245a     // Catch: java.lang.Throwable -> L38
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L38
        L11:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L38
            if (r3 == 0) goto L29
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L38
            tencent.y2.a$a r3 = (tencent.p770y2.EncoderRegistry.C6934a) r3     // Catch: java.lang.Throwable -> L38
            java.lang.Class<T> r4 = r3.f26246a     // Catch: java.lang.Throwable -> L38
            boolean r4 = r4.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> L38
            if (r4 == 0) goto L11
            tencent.g2.d<T> r1 = r3.f26247b     // Catch: java.lang.Throwable -> L38
            monitor-exit(r0)
            goto L2b
        L29:
            r1 = 0
            monitor-exit(r0)
        L2b:
            if (r1 == 0) goto L2e
            return r1
        L2e:
            tencent.c2.h$e r0 = new tencent.c2.h$e
            java.lang.Class r6 = r6.getClass()
            r0.<init>(r6)
            throw r0
        L38:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p305j2.DecodeHelper.m7945e(java.lang.Object):tencent.g2.d");
    }

    /* renamed from: f */
    public <Z> Transformation<Z> m7944f(Class<Z> cls) {
        Transformation<Z> sVar = (Transformation<Z>) this.f11191j.get(cls);
        if (sVar == null) {
            Iterator<Map.Entry<Class<?>, Transformation<?>>> it = this.f11191j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, Transformation<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    sVar = (Transformation<Z>) next.getValue();
                    break;
                }
            }
        }
        if (sVar != null) {
            return sVar;
        }
        if (!this.f11191j.isEmpty() || !this.f11198q) {
            return (UnitTransformation) UnitTransformation.f16883b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public boolean m7943g(Class<?> cls) {
        return m7946d(cls) != null;
    }
}
