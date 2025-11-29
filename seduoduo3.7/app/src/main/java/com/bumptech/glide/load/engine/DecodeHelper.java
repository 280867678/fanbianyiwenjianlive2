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
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.resource.UnitTransformation;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class DecodeHelper<Transcode> {

    /* renamed from: a */
    public final List<ModelLoader.LoadData<?>> f11483a = new ArrayList();

    /* renamed from: b */
    public final List<Key> f11484b = new ArrayList();

    /* renamed from: c */
    public GlideContext f11485c;

    /* renamed from: d */
    public Object f11486d;

    /* renamed from: e */
    public int f11487e;

    /* renamed from: f */
    public int f11488f;

    /* renamed from: g */
    public Class<?> f11489g;

    /* renamed from: h */
    public DecodeJob.DiskCacheProvider f11490h;

    /* renamed from: i */
    public Options f11491i;

    /* renamed from: j */
    public Map<Class<?>, Transformation<?>> f11492j;

    /* renamed from: k */
    public Class<Transcode> f11493k;

    /* renamed from: l */
    public boolean f11494l;

    /* renamed from: m */
    public boolean f11495m;

    /* renamed from: n */
    public Key f11496n;

    /* renamed from: o */
    public Priority f11497o;

    /* renamed from: p */
    public DiskCacheStrategy f11498p;

    /* renamed from: q */
    public boolean f11499q;

    /* renamed from: r */
    public boolean f11500r;

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <R> void m32961a(GlideContext glideContext, Object obj, Key key, int i, int i2, DiskCacheStrategy diskCacheStrategy, Class<?> cls, Class<R> cls2, Priority priority, Options options, Map<Class<?>, Transformation<?>> map, boolean z, boolean z2, DecodeJob.DiskCacheProvider diskCacheProvider) {
        this.f11485c = glideContext;
        this.f11486d = obj;
        this.f11496n = key;
        this.f11487e = i;
        this.f11488f = i2;
        this.f11498p = diskCacheStrategy;
        this.f11489g = cls;
        this.f11490h = diskCacheProvider;
        this.f11493k = cls2;
        this.f11497o = priority;
        this.f11491i = options;
        this.f11492j = map;
        this.f11499q = z;
        this.f11500r = z2;
    }

    /* renamed from: b */
    public ArrayPool m32955b() {
        return this.f11485c.m33194a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public boolean m32951c(Class<?> cls) {
        return m32957a((Class) cls) != null;
    }

    /* renamed from: d */
    public DiskCache m32950d() {
        return this.f11490h.mo32886a();
    }

    /* renamed from: e */
    public DiskCacheStrategy m32949e() {
        return this.f11498p;
    }

    /* renamed from: f */
    public int m32948f() {
        return this.f11488f;
    }

    /* renamed from: g */
    public List<ModelLoader.LoadData<?>> m32947g() {
        if (!this.f11494l) {
            this.f11494l = true;
            this.f11483a.clear();
            List a = this.f11485c.m33186g().m33164a((Registry) this.f11486d);
            int size = a.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.LoadData<?> a2 = ((ModelLoader) a.get(i)).mo14525a(this.f11486d, this.f11487e, this.f11488f, this.f11491i);
                if (a2 != null) {
                    this.f11483a.add(a2);
                }
            }
        }
        return this.f11483a;
    }

    /* renamed from: h */
    public Class<?> m32946h() {
        return this.f11486d.getClass();
    }

    /* renamed from: i */
    public Options m32945i() {
        return this.f11491i;
    }

    /* renamed from: j */
    public Priority m32944j() {
        return this.f11497o;
    }

    /* renamed from: k */
    public List<Class<?>> m32943k() {
        return this.f11485c.m33186g().m33156c(this.f11486d.getClass(), this.f11489g, this.f11493k);
    }

    /* renamed from: l */
    public Key m32942l() {
        return this.f11496n;
    }

    /* renamed from: m */
    public Class<?> m32941m() {
        return (Class<Transcode>) this.f11493k;
    }

    /* renamed from: n */
    public int m32940n() {
        return this.f11487e;
    }

    /* renamed from: o */
    public boolean m32939o() {
        return this.f11500r;
    }

    /* renamed from: b */
    public <Z> Transformation<Z> m32953b(Class<Z> cls) {
        Transformation<Z> transformation = (Transformation<Z>) this.f11492j.get(cls);
        if (transformation == null) {
            Iterator<Map.Entry<Class<?>, Transformation<?>>> it = this.f11492j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, Transformation<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    transformation = (Transformation<Z>) next.getValue();
                    break;
                }
            }
        }
        if (transformation != null) {
            return transformation;
        }
        if (!this.f11492j.isEmpty() || !this.f11499q) {
            return UnitTransformation.m32583a();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* renamed from: c */
    public List<Key> m32952c() {
        if (!this.f11495m) {
            this.f11495m = true;
            this.f11484b.clear();
            List<ModelLoader.LoadData<?>> g = m32947g();
            int size = g.size();
            for (int i = 0; i < size; i++) {
                ModelLoader.LoadData<?> loadData = g.get(i);
                if (!this.f11484b.contains(loadData.f11858a)) {
                    this.f11484b.add(loadData.f11858a);
                }
                for (int i2 = 0; i2 < loadData.f11859b.size(); i2++) {
                    if (!this.f11484b.contains(loadData.f11859b.get(i2))) {
                        this.f11484b.add(loadData.f11859b.get(i2));
                    }
                }
            }
        }
        return this.f11484b;
    }

    /* renamed from: b */
    public boolean m32954b(Resource<?> resource) {
        return this.f11485c.m33186g().m33161b(resource);
    }

    /* renamed from: a */
    public void m32962a() {
        this.f11485c = null;
        this.f11486d = null;
        this.f11496n = null;
        this.f11489g = null;
        this.f11493k = null;
        this.f11491i = null;
        this.f11497o = null;
        this.f11492j = null;
        this.f11498p = null;
        this.f11483a.clear();
        this.f11494l = false;
        this.f11484b.clear();
        this.f11495m = false;
    }

    /* renamed from: a */
    public <Data> LoadPath<Data, ?, Transcode> m32957a(Class<Data> cls) {
        return this.f11485c.m33186g().m33159b(cls, this.f11489g, this.f11493k);
    }

    /* renamed from: a */
    public <Z> ResourceEncoder<Z> m32959a(Resource<Z> resource) {
        return this.f11485c.m33186g().m33171a((Resource) resource);
    }

    /* renamed from: a */
    public List<ModelLoader<File, ?>> m32958a(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f11485c.m33186g().m33164a((Registry) file);
    }

    /* renamed from: a */
    public boolean m32960a(Key key) {
        List<ModelLoader.LoadData<?>> g = m32947g();
        int size = g.size();
        for (int i = 0; i < size; i++) {
            if (g.get(i).f11858a.equals(key)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public <X> Encoder<X> m32956a(X x) throws Registry.NoSourceEncoderAvailableException {
        return this.f11485c.m33186g().m33155c(x);
    }
}
