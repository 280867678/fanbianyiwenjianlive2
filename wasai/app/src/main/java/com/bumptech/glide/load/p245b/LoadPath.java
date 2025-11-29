package com.bumptech.glide.load.p245b;

import android.support.p025v4.p033f.C0357k;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataRewinder;
import com.bumptech.glide.load.p245b.DecodePath;
import com.bumptech.glide.p241g.C2725j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b.t */
/* loaded from: classes.dex */
public class LoadPath<Data, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<Data> f14048a;

    /* renamed from: b */
    private final C0357k.AbstractC0358a<List<Throwable>> f14049b;

    /* renamed from: c */
    private final List<? extends DecodePath<Data, ResourceType, Transcode>> f14050c;

    /* renamed from: d */
    private final String f14051d;

    public LoadPath(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<DecodePath<Data, ResourceType, Transcode>> list, C0357k.AbstractC0358a<List<Throwable>> aVar) {
        this.f14048a = cls;
        this.f14049b = aVar;
        this.f14050c = (List) C2725j.m11211a(list);
        this.f14051d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: a */
    public Resource<Transcode> m10813a(DataRewinder<Data> eVar, Options jVar, int i, int i2, DecodePath.AbstractC2789a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) C2725j.m11214a(this.f14049b.mo11247a());
        try {
            return m10812a(eVar, jVar, i, i2, aVar, list);
        } finally {
            this.f14049b.mo11246a(list);
        }
    }

    /* renamed from: a */
    private Resource<Transcode> m10812a(DataRewinder<Data> eVar, Options jVar, int i, int i2, DecodePath.AbstractC2789a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f14050c.size();
        Resource<Transcode> vVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                vVar = ((DecodePath) this.f14050c.get(i3)).m10885a(eVar, i, i2, jVar, aVar);
            } catch (GlideException e) {
                list.add(e);
            }
            if (vVar != null) {
                break;
            }
        }
        if (vVar != null) {
            return vVar;
        }
        throw new GlideException(this.f14051d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f14050c.toArray()) + '}';
    }
}
