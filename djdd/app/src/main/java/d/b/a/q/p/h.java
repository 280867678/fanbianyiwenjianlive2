package d.b.a.q.p;

import a.b.a.g0;
import a.b.v.l.p;
import android.util.Log;
import d.b.a.q.k;
import d.b.a.q.l;
import d.b.a.q.r.h.e;
import d.b.a.w.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DecodePath.java */
/* loaded from: classes.dex */
public class h<DataType, ResourceType, Transcode> {

    /* renamed from: f  reason: collision with root package name */
    private static final String f6642f = "DecodePath";

    /* renamed from: a  reason: collision with root package name */
    private final Class<DataType> f6643a;

    /* renamed from: b  reason: collision with root package name */
    private final List<? extends l<DataType, ResourceType>> f6644b;

    /* renamed from: c  reason: collision with root package name */
    private final e<ResourceType, Transcode> f6645c;

    /* renamed from: d  reason: collision with root package name */
    private final p.a<List<Throwable>> f6646d;

    /* renamed from: e  reason: collision with root package name */
    private final String f6647e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodePath.java */
    /* loaded from: classes.dex */
    public interface a<ResourceType> {
        @g0
        u<ResourceType> a(@g0 u<ResourceType> uVar);
    }

    public h(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends l<DataType, ResourceType>> list, e<ResourceType, Transcode> eVar, p.a<List<Throwable>> aVar) {
        this.f6643a = cls;
        this.f6644b = list;
        this.f6645c = eVar;
        this.f6646d = aVar;
        this.f6647e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public u<Transcode> a(d.b.a.q.o.e<DataType> eVar, int i2, int i3, @g0 k kVar, a<ResourceType> aVar) throws p {
        return this.f6645c.a(aVar.a(a(eVar, i2, i3, kVar)), kVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f6643a + ", decoders=" + this.f6644b + ", transcoder=" + this.f6645c + '}';
    }

    @g0
    private u<ResourceType> a(d.b.a.q.o.e<DataType> eVar, int i2, int i3, @g0 k kVar) throws p {
        List<Throwable> list = (List) j.a(this.f6646d.a());
        try {
            return a(eVar, i2, i3, kVar, list);
        } finally {
            this.f6646d.a(list);
        }
    }

    @g0
    private u<ResourceType> a(d.b.a.q.o.e<DataType> eVar, int i2, int i3, @g0 k kVar, List<Throwable> list) throws p {
        int size = this.f6644b.size();
        u<ResourceType> uVar = null;
        for (int i4 = 0; i4 < size; i4++) {
            l lVar = (l) this.f6644b.get(i4);
            try {
                if (lVar.a(eVar.a(), kVar)) {
                    uVar = lVar.a(eVar.a(), i2, i3, kVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e2) {
                if (Log.isLoggable(f6642f, 2)) {
                    Log.v(f6642f, "Failed to decode data for " + lVar, e2);
                }
                list.add(e2);
            }
            if (uVar != null) {
                break;
            }
        }
        if (uVar != null) {
            return uVar;
        }
        throw new p(this.f6647e, new ArrayList(list));
    }
}
