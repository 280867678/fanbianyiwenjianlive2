package tencent.p305j2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import tencent.p212g2.Options;
import tencent.p243h2.DataRewinder;
import tencent.p305j2.DecodePath;
import tencent.p427n0.Pools;
import tencent.p583s1.outline;

/* renamed from: tencent.j2.u */
/* loaded from: classes.dex */
public class LoadPath<Data, ResourceType, Transcode> {

    /* renamed from: a */
    public final Pools<List<Throwable>> f11334a;

    /* renamed from: b */
    public final List<? extends DecodePath<Data, ResourceType, Transcode>> f11335b;

    /* renamed from: c */
    public final String f11336c;

    public LoadPath(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<DecodePath<Data, ResourceType, Transcode>> list, Pools<List<Throwable>> cVar) {
        this.f11334a = cVar;
        if (!list.isEmpty()) {
            this.f11335b = list;
            StringBuilder T = outline.m3646T("Failed LoadPath{");
            T.append(cls.getSimpleName());
            T.append("->");
            T.append(cls2.getSimpleName());
            T.append("->");
            T.append(cls3.getSimpleName());
            T.append("}");
            this.f11336c = T.toString();
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    /* renamed from: a */
    public Resource<Transcode> m7893a(DataRewinder<Data> eVar, Options oVar, int i, int i2, DecodePath.AbstractC2546a<ResourceType> aVar) {
        List<Throwable> b = this.f11334a.mo6910b();
        Objects.requireNonNull(b, "Argument must not be null");
        List<Throwable> list = b;
        try {
            int size = this.f11335b.size();
            Resource<Transcode> wVar = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    wVar = this.f11335b.get(i3).m7927a(eVar, i, i2, oVar, aVar);
                } catch (GlideException e) {
                    list.add(e);
                }
                if (wVar != null) {
                    break;
                }
            }
            if (wVar != null) {
                return wVar;
            }
            throw new GlideException(this.f11336c, new ArrayList(list));
        } finally {
            this.f11334a.mo6911a(list);
        }
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LoadPath{decodePaths=");
        T.append(Arrays.toString(this.f11335b.toArray()));
        T.append('}');
        return T.toString();
    }
}
