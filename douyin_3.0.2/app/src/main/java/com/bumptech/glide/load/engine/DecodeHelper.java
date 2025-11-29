package com.bumptech.glide.load.engine;

import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.load.resource.UnitTransformation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.engine.g */
/* loaded from: classes.dex */
public final class DecodeHelper<Transcode> {

    /* renamed from: a */
    private final List<ModelLoader.C1814a<?>> f11876a = new ArrayList();

    /* renamed from: b */
    private final List<Key> f11877b = new ArrayList();

    /* renamed from: c */
    private GlideContext f11878c;

    /* renamed from: d */
    private Object f11879d;

    /* renamed from: e */
    private int f11880e;

    /* renamed from: f */
    private int f11881f;

    /* renamed from: g */
    private Class<?> f11882g;

    /* renamed from: h */
    private DecodeJob.AbstractC1891d f11883h;

    /* renamed from: i */
    private Options f11884i;

    /* renamed from: j */
    private Map<Class<?>, Transformation<?>> f11885j;

    /* renamed from: k */
    private Class<Transcode> f11886k;

    /* renamed from: l */
    private boolean f11887l;

    /* renamed from: m */
    private boolean f11888m;

    /* renamed from: n */
    private Key f11889n;

    /* renamed from: o */
    private Priority f11890o;

    /* renamed from: p */
    private DiskCacheStrategy f11891p;

    /* renamed from: q */
    private boolean f11892q;

    /* renamed from: r */
    private boolean f11893r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <R> void m24940a(GlideContext eVar, Object obj, Key cVar, int i, int i2, DiskCacheStrategy jVar, Class<?> cls, Class<R> cls2, Priority priority, Options fVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, DecodeJob.AbstractC1891d dVar) {
        this.f11878c = eVar;
        this.f11879d = obj;
        this.f11889n = cVar;
        this.f11880e = i;
        this.f11881f = i2;
        this.f11891p = jVar;
        this.f11882g = cls;
        this.f11883h = dVar;
        this.f11886k = cls2;
        this.f11890o = priority;
        this.f11884i = fVar;
        this.f11885j = map;
        this.f11892q = z;
        this.f11893r = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m24941a() {
        this.f11878c = null;
        this.f11879d = null;
        this.f11889n = null;
        this.f11882g = null;
        this.f11886k = null;
        this.f11884i = null;
        this.f11890o = null;
        this.f11885j = null;
        this.f11891p = null;
        this.f11876a.clear();
        this.f11887l = false;
        this.f11877b.clear();
        this.f11888m = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public DiskCache m24934b() {
        return this.f11883h.mo24859a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public DiskCacheStrategy m24931c() {
        return this.f11891p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Priority m24929d() {
        return this.f11890o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Options m24928e() {
        return this.f11884i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public Key m24927f() {
        return this.f11889n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m24926g() {
        return this.f11880e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m24925h() {
        return this.f11881f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public ArrayPool m24924i() {
        return this.f11878c.m25432f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public Class<?> m24923j() {
        return (Class<Transcode>) this.f11886k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public Class<?> m24922k() {
        return this.f11879d.getClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public List<Class<?>> m24921l() {
        return this.f11878c.m25434d().m25611b(this.f11879d.getClass(), this.f11882g, this.f11886k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public boolean m24936a(Class<?> cls) {
        return m24932b(cls) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public <Data> LoadPath<Data, ?, Transcode> m24932b(Class<Data> cls) {
        return this.f11878c.m25434d().m25620a(cls, this.f11882g, this.f11886k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public boolean m24920m() {
        return this.f11893r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public <Z> Transformation<Z> m24930c(Class<Z> cls) {
        Transformation<Z> iVar = (Transformation<Z>) this.f11885j.get(cls);
        if (iVar == null) {
            Iterator<Map.Entry<Class<?>, Transformation<?>>> it = this.f11885j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, Transformation<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    iVar = (Transformation<Z>) next.getValue();
                    break;
                }
            }
        }
        if (iVar != null) {
            return iVar;
        }
        if (!this.f11885j.isEmpty() || !this.f11892q) {
            return UnitTransformation.m24610a();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m24938a(Resource<?> uVar) {
        return this.f11878c.m25434d().m25626a(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public <Z> ResourceEncoder<Z> m24933b(Resource<Z> uVar) {
        return this.f11878c.m25434d().m25616b((Resource) uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<ModelLoader<File, ?>> m24937a(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f11878c.m25434d().m25604c(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m24939a(Key cVar) {
        List<ModelLoader.C1814a<?>> n = m24919n();
        int size = n.size();
        for (int i = 0; i < size; i++) {
            if (n.get(i).f11611a.equals(cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public List<ModelLoader.C1814a<?>> m24919n() {
        if (!this.f11887l) {
            this.f11887l = true;
            this.f11876a.clear();
            List c = this.f11878c.m25434d().m25604c(this.f11879d);
            int size = c.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.C1814a<?> a = ((ModelLoader) c.get(i)).mo9389a(this.f11879d, this.f11880e, this.f11881f, this.f11884i);
                if (a != null) {
                    this.f11876a.add(a);
                }
            }
        }
        return this.f11876a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public List<Key> m24918o() {
        if (!this.f11888m) {
            this.f11888m = true;
            this.f11877b.clear();
            List<ModelLoader.C1814a<?>> n = m24919n();
            int size = n.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.C1814a<?> aVar = n.get(i);
                if (!this.f11877b.contains(aVar.f11611a)) {
                    this.f11877b.add(aVar.f11611a);
                }
                for (int i2 = 0; i2 < aVar.f11612b.size(); i2++) {
                    if (!this.f11877b.contains(aVar.f11612b.get(i2))) {
                        this.f11877b.add(aVar.f11612b.get(i2));
                    }
                }
            }
        }
        return this.f11877b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public <X> Encoder<X> m24935a(X x) throws Registry.NoSourceEncoderAvailableException {
        return this.f11878c.m25434d().m25619a((Registry) x);
    }
}
