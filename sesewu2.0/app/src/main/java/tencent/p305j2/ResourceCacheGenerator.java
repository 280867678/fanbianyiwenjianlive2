package tencent.p305j2;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import tencent.p085c2.Registry;
import tencent.p118d3.MultiClassKey;
import tencent.p212g2.DataSource;
import tencent.p212g2.Key;
import tencent.p212g2.Transformation;
import tencent.p243h2.DataFetcher;
import tencent.p305j2.DataFetcherGenerator;
import tencent.p429n2.ModelLoader;
import tencent.p429n2.ModelLoaderRegistry;
import tencent.p583s1.outline;
import tencent.p770y2.ModelToResourceClassCache;

/* renamed from: tencent.j2.x */
/* loaded from: classes.dex */
public class ResourceCacheGenerator implements DataFetcherGenerator, DataFetcher.AbstractC2222a<Object> {

    /* renamed from: a */
    public final DataFetcherGenerator.AbstractC2538a f11342a;

    /* renamed from: b */
    public final DecodeHelper<?> f11343b;

    /* renamed from: c */
    public int f11344c;

    /* renamed from: d */
    public int f11345d = -1;

    /* renamed from: e */
    public Key f11346e;

    /* renamed from: f */
    public List<ModelLoader<File, ?>> f11347f;

    /* renamed from: g */
    public int f11348g;

    /* renamed from: h */
    public volatile ModelLoader.C3364a<?> f11349h;

    /* renamed from: i */
    public File f11350i;

    /* renamed from: j */
    public ResourceCacheKey f11351j;

    public ResourceCacheGenerator(DecodeHelper<?> hVar, DataFetcherGenerator.AbstractC2538a aVar) {
        this.f11343b = hVar;
        this.f11342a = aVar;
    }

    @Override // tencent.p243h2.DataFetcher.AbstractC2222a
    /* renamed from: c */
    public void mo6887c(Exception exc) {
        this.f11342a.mo7941b(this.f11351j, exc, this.f11349h.f14224c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // tencent.p305j2.DataFetcherGenerator
    public void cancel() {
        ModelLoader.C3364a<?> aVar = this.f11349h;
        if (aVar != null) {
            aVar.f14224c.cancel();
        }
    }

    @Override // tencent.p243h2.DataFetcher.AbstractC2222a
    /* renamed from: d */
    public void mo6886d(Object obj) {
        this.f11342a.mo7940f(this.f11346e, obj, this.f11349h.f14224c, DataSource.RESOURCE_DISK_CACHE, this.f11351j);
    }

    @Override // tencent.p305j2.DataFetcherGenerator
    /* renamed from: e */
    public boolean mo7890e() {
        List<Class<?>> orDefault;
        List<Class<?>> e;
        List<Key> a = this.f11343b.m7949a();
        if (a.isEmpty()) {
            return false;
        }
        DecodeHelper<?> hVar = this.f11343b;
        Registry hVar2 = hVar.f11184c.f6443b;
        Class<?> cls = hVar.f11185d.getClass();
        Class<?> cls2 = hVar.f11188g;
        Class<?> cls3 = hVar.f11192k;
        ModelToResourceClassCache dVar = hVar2.f6466h;
        MultiClassKey andSet = dVar.f26252a.getAndSet(null);
        if (andSet == null) {
            andSet = new MultiClassKey(cls, cls2, cls3);
        } else {
            andSet.f7209a = cls;
            andSet.f7210b = cls2;
            andSet.f7211c = cls3;
        }
        synchronized (dVar.f26253b) {
            orDefault = dVar.f26253b.getOrDefault(andSet, null);
        }
        dVar.f26252a.set(andSet);
        ArrayList arrayList = orDefault;
        if (orDefault == null) {
            ArrayList arrayList2 = new ArrayList();
            ModelLoaderRegistry pVar = hVar2.f6459a;
            synchronized (pVar) {
                e = pVar.f14225a.m6880e(cls);
            }
            Iterator it = ((ArrayList) e).iterator();
            while (it.hasNext()) {
                Iterator it2 = ((ArrayList) hVar2.f6461c.m759b((Class) it.next(), cls2)).iterator();
                while (it2.hasNext()) {
                    Class cls4 = (Class) it2.next();
                    if (!((ArrayList) hVar2.f6464f.m2855a(cls4, cls3)).isEmpty() && !arrayList2.contains(cls4)) {
                        arrayList2.add(cls4);
                    }
                }
            }
            ModelToResourceClassCache dVar2 = hVar2.f6466h;
            List<Class<?>> unmodifiableList = Collections.unmodifiableList(arrayList2);
            synchronized (dVar2.f26253b) {
                dVar2.f26253b.put(new MultiClassKey(cls, cls2, cls3), unmodifiableList);
            }
            arrayList = arrayList2;
        }
        if (!arrayList.isEmpty()) {
            while (true) {
                List<ModelLoader<File, ?>> list = this.f11347f;
                if (list != null) {
                    if (this.f11348g < list.size()) {
                        this.f11349h = null;
                        boolean z = false;
                        while (!z) {
                            if (!(this.f11348g < this.f11347f.size())) {
                                break;
                            }
                            List<ModelLoader<File, ?>> list2 = this.f11347f;
                            int i = this.f11348g;
                            this.f11348g = i + 1;
                            File file = this.f11350i;
                            DecodeHelper<?> hVar3 = this.f11343b;
                            this.f11349h = list2.get(i).mo99a(file, hVar3.f11186e, hVar3.f11187f, hVar3.f11190i);
                            if (this.f11349h != null && this.f11343b.m7943g(this.f11349h.f14224c.mo102a())) {
                                this.f11349h.f14224c.mo100e(this.f11343b.f11196o, this);
                                z = true;
                            }
                        }
                        return z;
                    }
                }
                int i2 = this.f11345d + 1;
                this.f11345d = i2;
                if (i2 >= arrayList.size()) {
                    int i3 = this.f11344c + 1;
                    this.f11344c = i3;
                    if (i3 >= a.size()) {
                        return false;
                    }
                    this.f11345d = 0;
                }
                Key mVar = a.get(this.f11344c);
                Class<?> cls5 = arrayList.get(this.f11345d);
                Transformation<Z> f = this.f11343b.m7944f(cls5);
                DecodeHelper<?> hVar4 = this.f11343b;
                this.f11351j = new ResourceCacheKey(hVar4.f11184c.f6442a, mVar, hVar4.f11195n, hVar4.f11186e, hVar4.f11187f, f, cls5, hVar4.f11190i);
                File b = hVar4.m7948b().mo7254b(this.f11351j);
                this.f11350i = b;
                if (b != null) {
                    this.f11346e = mVar;
                    this.f11347f = this.f11343b.f11184c.f6443b.m9543f(b);
                    this.f11348g = 0;
                }
            }
        } else if (File.class.equals(this.f11343b.f11192k)) {
            return false;
        } else {
            StringBuilder T = outline.m3646T("Failed to find any load path from ");
            T.append(this.f11343b.f11185d.getClass());
            T.append(" to ");
            T.append(this.f11343b.f11192k);
            throw new IllegalStateException(T.toString());
        }
    }
}
