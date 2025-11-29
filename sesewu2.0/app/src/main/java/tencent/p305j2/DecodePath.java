package tencent.p305j2;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p085c2.Registry;
import tencent.p212g2.DataSource;
import tencent.p212g2.EncodeStrategy;
import tencent.p212g2.Key;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p212g2.ResourceEncoder;
import tencent.p212g2.Transformation;
import tencent.p243h2.DataRewinder;
import tencent.p305j2.DecodeJob;
import tencent.p427n0.Pools;
import tencent.p429n2.ModelLoader;
import tencent.p583s1.outline;
import tencent.p677v2.ResourceTranscoder;

/* renamed from: tencent.j2.j */
/* loaded from: classes.dex */
public class DecodePath<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    public final Class<DataType> f11250a;

    /* renamed from: b */
    public final List<? extends ResourceDecoder<DataType, ResourceType>> f11251b;

    /* renamed from: c */
    public final ResourceTranscoder<ResourceType, Transcode> f11252c;

    /* renamed from: d */
    public final Pools<List<Throwable>> f11253d;

    /* renamed from: e */
    public final String f11254e;

    /* compiled from: DecodePath.java */
    /* renamed from: tencent.j2.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC2546a<ResourceType> {
    }

    public DecodePath(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends ResourceDecoder<DataType, ResourceType>> list, ResourceTranscoder<ResourceType, Transcode> eVar, Pools<List<Throwable>> cVar) {
        this.f11250a = cls;
        this.f11251b = list;
        this.f11252c = eVar;
        this.f11253d = cVar;
        StringBuilder T = outline.m3646T("Failed DecodePath{");
        T.append(cls.getSimpleName());
        T.append("->");
        T.append(cls2.getSimpleName());
        T.append("->");
        T.append(cls3.getSimpleName());
        T.append("}");
        this.f11254e = T.toString();
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public Resource<Transcode> m7927a(DataRewinder<DataType> eVar, int i, int i2, Options oVar, AbstractC2546a<ResourceType> aVar) {
        Resource<ResourceType> wVar;
        Transformation sVar;
        EncodeStrategy cVar;
        Key mVar;
        List<Throwable> b = this.f11253d.mo6910b();
        Objects.requireNonNull(b, "Argument must not be null");
        List<Throwable> list = b;
        try {
            Resource<ResourceType> b2 = m7926b(eVar, i, i2, oVar, list);
            this.f11253d.mo6911a(list);
            DecodeJob.C2540b bVar = (DecodeJob.C2540b) aVar;
            DecodeJob iVar = DecodeJob.this;
            DataSource aVar2 = bVar.f11232a;
            Objects.requireNonNull(iVar);
            Class<?> cls = b2.get().getClass();
            ResourceEncoder rVar = null;
            if (aVar2 != DataSource.RESOURCE_DISK_CACHE) {
                Transformation f = iVar.f11206a.m7944f(cls);
                sVar = f;
                wVar = f.mo3142a(iVar.f11213h, b2, iVar.f11217l, iVar.f11218m);
            } else {
                wVar = b2;
                sVar = null;
            }
            if (!b2.equals(wVar)) {
                b2.mo3143c();
            }
            boolean z = false;
            if (iVar.f11206a.f11184c.f6443b.f6462d.m757a(wVar.mo3144b()) != null) {
                rVar = iVar.f11206a.f11184c.f6443b.f6462d.m757a(wVar.mo3144b());
                if (rVar != null) {
                    cVar = rVar.mo3146b(iVar.f11220o);
                } else {
                    throw new Registry.C1234d(wVar.mo3144b());
                }
            } else {
                cVar = EncodeStrategy.NONE;
            }
            ResourceEncoder rVar2 = rVar;
            DecodeHelper<R> hVar = iVar.f11206a;
            Key mVar2 = iVar.f11229x;
            List<ModelLoader.C3364a<?>> c = hVar.m7947c();
            int size = c.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                } else if (c.get(i3).f14222a.equals(mVar2)) {
                    z = true;
                    break;
                } else {
                    i3++;
                }
            }
            Resource<ResourceType> wVar2 = wVar;
            if (iVar.f11219n.mo7922d(!z, aVar2, cVar)) {
                if (rVar2 != null) {
                    int ordinal = cVar.ordinal();
                    if (ordinal == 0) {
                        mVar = new DataCacheKey(iVar.f11229x, iVar.f11214i);
                    } else if (ordinal == 1) {
                        mVar = new ResourceCacheKey(iVar.f11206a.f11184c.f6442a, iVar.f11229x, iVar.f11214i, iVar.f11217l, iVar.f11218m, sVar, cls, iVar.f11220o);
                    } else {
                        throw new IllegalArgumentException("Unknown strategy: " + cVar);
                    }
                    LockedResource<Z> a = LockedResource.m7892a(wVar);
                    DecodeJob.C2541c<?> cVar2 = iVar.f11211f;
                    cVar2.f11233a = mVar;
                    cVar2.f11234b = rVar2;
                    cVar2.f11235c = a;
                    wVar2 = a;
                } else {
                    throw new Registry.C1234d(wVar.get().getClass());
                }
            }
            return this.f11252c.mo2853a(wVar2, oVar);
        } catch (Throwable th) {
            this.f11253d.mo6911a(list);
            throw th;
        }
    }

    /* renamed from: b */
    public final Resource<ResourceType> m7926b(DataRewinder<DataType> eVar, int i, int i2, Options oVar, List<Throwable> list) {
        int size = this.f11251b.size();
        Resource<ResourceType> wVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            ResourceDecoder<DataType, ResourceType> qVar = this.f11251b.get(i3);
            try {
                if (qVar.mo3133b(eVar.mo4444a(), oVar)) {
                    wVar = qVar.mo3134a(eVar.mo4444a(), i, i2, oVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + qVar, e);
                }
                list.add(e);
            }
            if (wVar != null) {
                break;
            }
        }
        if (wVar != null) {
            return wVar;
        }
        throw new GlideException(this.f11254e, new ArrayList(list));
    }

    public String toString() {
        StringBuilder T = outline.m3646T("DecodePath{ dataClass=");
        T.append(this.f11250a);
        T.append(", decoders=");
        T.append(this.f11251b);
        T.append(", transcoder=");
        T.append(this.f11252c);
        T.append('}');
        return T.toString();
    }
}
