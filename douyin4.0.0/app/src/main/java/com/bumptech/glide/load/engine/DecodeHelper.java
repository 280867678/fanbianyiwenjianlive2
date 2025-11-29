package com.bumptech.glide.load.engine;

import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import com.bumptech.glide.load.p144b.ModelLoader;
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
    private final List<ModelLoader.C2098a<?>> f13620a = new ArrayList();

    /* renamed from: b */
    private final List<AbstractC2119c> f13621b = new ArrayList();

    /* renamed from: c */
    private GlideContext f13622c;

    /* renamed from: d */
    private Object f13623d;

    /* renamed from: e */
    private int f13624e;

    /* renamed from: f */
    private int f13625f;

    /* renamed from: g */
    private Class<?> f13626g;

    /* renamed from: h */
    private DecodeJob.AbstractC2176d f13627h;

    /* renamed from: i */
    private Options f13628i;

    /* renamed from: j */
    private Map<Class<?>, Transformation<?>> f13629j;

    /* renamed from: k */
    private Class<Transcode> f13630k;

    /* renamed from: l */
    private boolean f13631l;

    /* renamed from: m */
    private boolean f13632m;

    /* renamed from: n */
    private AbstractC2119c f13633n;

    /* renamed from: o */
    private Priority f13634o;

    /* renamed from: p */
    private DiskCacheStrategy f13635p;

    /* renamed from: q */
    private boolean f13636q;

    /* renamed from: r */
    private boolean f13637r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <R> void m28073a(GlideContext eVar, Object obj, AbstractC2119c cVar, int i, int i2, DiskCacheStrategy jVar, Class<?> cls, Class<R> cls2, Priority priority, Options fVar, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, DecodeJob.AbstractC2176d dVar) {
        this.f13622c = eVar;
        this.f13623d = obj;
        this.f13633n = cVar;
        this.f13624e = i;
        this.f13625f = i2;
        this.f13635p = jVar;
        this.f13626g = cls;
        this.f13627h = dVar;
        this.f13630k = cls2;
        this.f13634o = priority;
        this.f13628i = fVar;
        this.f13629j = map;
        this.f13636q = z;
        this.f13637r = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m28074a() {
        this.f13622c = null;
        this.f13623d = null;
        this.f13633n = null;
        this.f13626g = null;
        this.f13630k = null;
        this.f13628i = null;
        this.f13634o = null;
        this.f13629j = null;
        this.f13635p = null;
        this.f13620a.clear();
        this.f13631l = false;
        this.f13621b.clear();
        this.f13632m = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public DiskCache m28067b() {
        return this.f13627h.mo27992a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public DiskCacheStrategy m28064c() {
        return this.f13635p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Priority m28062d() {
        return this.f13634o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Options m28061e() {
        return this.f13628i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public AbstractC2119c m28060f() {
        return this.f13633n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m28059g() {
        return this.f13624e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m28058h() {
        return this.f13625f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public ArrayPool m28057i() {
        return this.f13622c.m28565f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public Class<?> m28056j() {
        return (Class<Transcode>) this.f13630k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public Class<?> m28055k() {
        return this.f13623d.getClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public List<Class<?>> m28054l() {
        return this.f13622c.m28567d().m28744b(this.f13623d.getClass(), this.f13626g, this.f13630k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public boolean m28069a(Class<?> cls) {
        return m28065b(cls) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public <Data> LoadPath<Data, ?, Transcode> m28065b(Class<Data> cls) {
        return this.f13622c.m28567d().m28753a(cls, this.f13626g, this.f13630k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public boolean m28053m() {
        return this.f13637r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public <Z> Transformation<Z> m28063c(Class<Z> cls) {
        Transformation<Z> iVar = (Transformation<Z>) this.f13629j.get(cls);
        if (iVar == null) {
            Iterator<Map.Entry<Class<?>, Transformation<?>>> it = this.f13629j.entrySet().iterator();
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
        if (!this.f13629j.isEmpty() || !this.f13636q) {
            return UnitTransformation.m27743a();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m28071a(Resource<?> uVar) {
        return this.f13622c.m28567d().m28759a(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public <Z> ResourceEncoder<Z> m28066b(Resource<Z> uVar) {
        return this.f13622c.m28567d().m28749b((Resource) uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<ModelLoader<File, ?>> m28070a(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f13622c.m28567d().m28737c(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m28072a(AbstractC2119c cVar) {
        List<ModelLoader.C2098a<?>> n = m28052n();
        int size = n.size();
        for (int i = 0; i < size; i++) {
            if (n.get(i).f13355a.equals(cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public List<ModelLoader.C2098a<?>> m28052n() {
        if (!this.f13631l) {
            this.f13631l = true;
            this.f13620a.clear();
            List c = this.f13622c.m28567d().m28737c(this.f13623d);
            int size = c.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.C2098a<?> a = ((ModelLoader) c.get(i)).mo11769a(this.f13623d, this.f13624e, this.f13625f, this.f13628i);
                if (a != null) {
                    this.f13620a.add(a);
                }
            }
        }
        return this.f13620a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public List<AbstractC2119c> m28051o() {
        if (!this.f13632m) {
            this.f13632m = true;
            this.f13621b.clear();
            List<ModelLoader.C2098a<?>> n = m28052n();
            int size = n.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.C2098a<?> aVar = n.get(i);
                if (!this.f13621b.contains(aVar.f13355a)) {
                    this.f13621b.add(aVar.f13355a);
                }
                for (int i2 = 0; i2 < aVar.f13356b.size(); i2++) {
                    if (!this.f13621b.contains(aVar.f13356b.get(i2))) {
                        this.f13621b.add(aVar.f13356b.get(i2));
                    }
                }
            }
        }
        return this.f13621b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public <X> Encoder<X> m28068a(X x) throws Registry.NoSourceEncoderAvailableException {
        return this.f13622c.m28567d().m28752a((Registry) x);
    }
}
