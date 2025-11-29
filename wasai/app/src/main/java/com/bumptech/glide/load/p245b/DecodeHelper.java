package com.bumptech.glide.load.p245b;

import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.DecodeJob;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.load.p245b.p247b.DiskCache;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.load.p252d.UnitTransformation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.g */
/* loaded from: classes.dex */
public final class DecodeHelper<Transcode> {

    /* renamed from: a */
    private final List<ModelLoader.C2845a<?>> f13884a = new ArrayList();

    /* renamed from: b */
    private final List<Key> f13885b = new ArrayList();

    /* renamed from: c */
    private GlideContext f13886c;

    /* renamed from: d */
    private Object f13887d;

    /* renamed from: e */
    private int f13888e;

    /* renamed from: f */
    private int f13889f;

    /* renamed from: g */
    private Class<?> f13890g;

    /* renamed from: h */
    private DecodeJob.AbstractC2785d f13891h;

    /* renamed from: i */
    private Options f13892i;

    /* renamed from: j */
    private Map<Class<?>, Transformation<?>> f13893j;

    /* renamed from: k */
    private Class<Transcode> f13894k;

    /* renamed from: l */
    private boolean f13895l;

    /* renamed from: m */
    private boolean f13896m;

    /* renamed from: n */
    private Key f13897n;

    /* renamed from: o */
    private Priority f13898o;

    /* renamed from: p */
    private DiskCacheStrategy f13899p;

    /* renamed from: q */
    private boolean f13900q;

    /* renamed from: r */
    private boolean f13901r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <R> void m10943a(GlideContext eVar, Object obj, Key gVar, int i, int i2, DiskCacheStrategy jVar, Class<?> cls, Class<R> cls2, Priority gVar2, Options jVar2, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, DecodeJob.AbstractC2785d dVar) {
        this.f13886c = eVar;
        this.f13887d = obj;
        this.f13897n = gVar;
        this.f13888e = i;
        this.f13889f = i2;
        this.f13899p = jVar;
        this.f13890g = cls;
        this.f13891h = dVar;
        this.f13894k = cls2;
        this.f13898o = gVar2;
        this.f13892i = jVar2;
        this.f13893j = map;
        this.f13900q = z;
        this.f13901r = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10944a() {
        this.f13886c = null;
        this.f13887d = null;
        this.f13897n = null;
        this.f13890g = null;
        this.f13894k = null;
        this.f13892i = null;
        this.f13898o = null;
        this.f13893j = null;
        this.f13899p = null;
        this.f13884a.clear();
        this.f13895l = false;
        this.f13885b.clear();
        this.f13896m = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public DiskCache m10937b() {
        return this.f13891h.mo10867a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public DiskCacheStrategy m10934c() {
        return this.f13899p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Priority m10932d() {
        return this.f13898o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public Options m10931e() {
        return this.f13892i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public Key m10930f() {
        return this.f13897n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m10929g() {
        return this.f13888e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m10928h() {
        return this.f13889f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public ArrayPool m10927i() {
        return this.f13886c.m11423f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public Class<?> m10926j() {
        return (Class<Transcode>) this.f13894k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public Class<?> m10925k() {
        return this.f13887d.getClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public List<Class<?>> m10924l() {
        return this.f13886c.m11425d().m11174b(this.f13887d.getClass(), this.f13890g, this.f13894k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public boolean m10939a(Class<?> cls) {
        return m10935b(cls) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public <Data> LoadPath<Data, ?, Transcode> m10935b(Class<Data> cls) {
        return this.f13886c.m11425d().m11179a(cls, this.f13890g, this.f13894k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public boolean m10923m() {
        return this.f13901r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public <Z> Transformation<Z> m10933c(Class<Z> cls) {
        Transformation<Z> mVar = (Transformation<Z>) this.f13893j.get(cls);
        if (mVar == null) {
            Iterator<Map.Entry<Class<?>, Transformation<?>>> it2 = this.f13893j.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, Transformation<?>> next = it2.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    mVar = (Transformation<Z>) next.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (!this.f13893j.isEmpty() || !this.f13900q) {
            return UnitTransformation.m10589a();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m10942a(Resource<?> vVar) {
        return this.f13886c.m11425d().m11185a(vVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public <Z> ResourceEncoder<Z> m10936b(Resource<Z> vVar) {
        return this.f13886c.m11425d().m11175b((Resource) vVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public List<ModelLoader<File, ?>> m10940a(File file) throws Registry.C2730c {
        return this.f13886c.m11425d().m11171c(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m10941a(Key gVar) {
        List<ModelLoader.C2845a<?>> n = m10922n();
        int size = n.size();
        for (int i = 0; i < size; i++) {
            if (n.get(i).f14149a.equals(gVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public List<ModelLoader.C2845a<?>> m10922n() {
        if (!this.f13895l) {
            this.f13895l = true;
            this.f13884a.clear();
            List c = this.f13886c.m11425d().m11171c(this.f13887d);
            int size = c.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.C2845a<?> a = ((ModelLoader) c.get(i)).mo10693a(this.f13887d, this.f13888e, this.f13889f, this.f13892i);
                if (a != null) {
                    this.f13884a.add(a);
                }
            }
        }
        return this.f13884a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public List<Key> m10921o() {
        if (!this.f13896m) {
            this.f13896m = true;
            this.f13885b.clear();
            List<ModelLoader.C2845a<?>> n = m10922n();
            int size = n.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.C2845a<?> aVar = n.get(i);
                if (!this.f13885b.contains(aVar.f14149a)) {
                    this.f13885b.add(aVar.f14149a);
                }
                for (int i2 = 0; i2 < aVar.f14150b.size(); i2++) {
                    if (!this.f13885b.contains(aVar.f14150b.get(i2))) {
                        this.f13885b.add(aVar.f14150b.get(i2));
                    }
                }
            }
        }
        return this.f13885b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public <X> Encoder<X> m10938a(X x) throws Registry.C2732e {
        return this.f13886c.m11425d().m11178a((Registry) x);
    }
}
