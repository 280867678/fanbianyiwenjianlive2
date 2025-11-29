package d.b.a.q.p;

import a.b.a.g0;
import a.b.v.l.p;
import d.b.a.q.k;
import d.b.a.q.o.e;
import d.b.a.q.p.h;
import d.b.a.w.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: LoadPath.java */
/* loaded from: classes.dex */
public class s<Data, ResourceType, Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<Data> f6714a;

    /* renamed from: b  reason: collision with root package name */
    private final p.a<List<Throwable>> f6715b;

    /* renamed from: c  reason: collision with root package name */
    private final List<? extends h<Data, ResourceType, Transcode>> f6716c;

    /* renamed from: d  reason: collision with root package name */
    private final String f6717d;

    public s(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<h<Data, ResourceType, Transcode>> list, p.a<List<Throwable>> aVar) {
        this.f6714a = cls;
        this.f6715b = aVar;
        this.f6716c = (List) j.a(list);
        this.f6717d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public u<Transcode> a(e<Data> eVar, @g0 k kVar, int i2, int i3, h.a<ResourceType> aVar) throws p {
        List<Throwable> list = (List) j.a(this.f6715b.a());
        try {
            return a(eVar, kVar, i2, i3, aVar, list);
        } finally {
            this.f6715b.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f6716c.toArray()) + '}';
    }

    private u<Transcode> a(e<Data> eVar, @g0 k kVar, int i2, int i3, h.a<ResourceType> aVar, List<Throwable> list) throws p {
        int size = this.f6716c.size();
        u<Transcode> uVar = null;
        for (int i4 = 0; i4 < size; i4++) {
            try {
                uVar = ((h) this.f6716c.get(i4)).a(eVar, i2, i3, kVar, aVar);
            } catch (p e2) {
                list.add(e2);
            }
            if (uVar != null) {
                break;
            }
        }
        if (uVar != null) {
            return uVar;
        }
        throw new p(this.f6717d, new ArrayList(list));
    }

    public Class<Data> a() {
        return this.f6714a;
    }
}
