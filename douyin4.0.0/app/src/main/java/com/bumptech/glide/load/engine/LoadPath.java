package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.p032h.C0534h;
import com.alipay.sdk.util.C1705g;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.p142a.DataRewinder;
import com.bumptech.glide.util.C2280k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.bumptech.glide.load.engine.s */
/* loaded from: classes.dex */
public class LoadPath<Data, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<Data> f13781a;

    /* renamed from: b */
    private final C0534h.AbstractC0535a<List<Throwable>> f13782b;

    /* renamed from: c */
    private final List<? extends DecodePath<Data, ResourceType, Transcode>> f13783c;

    /* renamed from: d */
    private final String f13784d;

    public LoadPath(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<DecodePath<Data, ResourceType, Transcode>> list, C0534h.AbstractC0535a<List<Throwable>> aVar) {
        this.f13781a = cls;
        this.f13782b = aVar;
        this.f13783c = (List) C2280k.m27319a(list);
        this.f13784d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + C1705g.f11538d;
    }

    /* renamed from: a */
    public Resource<Transcode> m27947a(DataRewinder<Data> eVar, @NonNull Options fVar, int i, int i2, DecodePath.AbstractC2180a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) C2280k.m27322a(this.f13782b.mo27369a());
        try {
            return m27946a(eVar, fVar, i, i2, aVar, list);
        } finally {
            this.f13782b.mo27368a(list);
        }
    }

    /* renamed from: a */
    private Resource<Transcode> m27946a(DataRewinder<Data> eVar, @NonNull Options fVar, int i, int i2, DecodePath.AbstractC2180a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f13783c.size();
        Resource<Transcode> uVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                uVar = ((DecodePath) this.f13783c.get(i3)).m28015a(eVar, i, i2, fVar, aVar);
            } catch (GlideException e) {
                list.add(e);
            }
            if (uVar != null) {
                break;
            }
        }
        if (uVar != null) {
            return uVar;
        }
        throw new GlideException(this.f13784d, new ArrayList(list));
    }

    /* renamed from: a */
    public Class<Data> m27948a() {
        return this.f13781a;
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f13783c.toArray()) + '}';
    }
}
