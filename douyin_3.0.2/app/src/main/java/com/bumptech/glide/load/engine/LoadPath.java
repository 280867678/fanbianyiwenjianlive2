package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.p029h.C0414h;
import com.alipay.sdk.util.C1493g;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.p135a.DataRewinder;
import com.bumptech.glide.util.C1995k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.bumptech.glide.load.engine.s */
/* loaded from: classes.dex */
public class LoadPath<Data, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<Data> f12037a;

    /* renamed from: b */
    private final C0414h.AbstractC0415a<List<Throwable>> f12038b;

    /* renamed from: c */
    private final List<? extends DecodePath<Data, ResourceType, Transcode>> f12039c;

    /* renamed from: d */
    private final String f12040d;

    public LoadPath(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<DecodePath<Data, ResourceType, Transcode>> list, C0414h.AbstractC0415a<List<Throwable>> aVar) {
        this.f12037a = cls;
        this.f12038b = aVar;
        this.f12039c = (List) C1995k.m24186a(list);
        this.f12040d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + C1493g.f10008d;
    }

    /* renamed from: a */
    public Resource<Transcode> m24814a(DataRewinder<Data> eVar, @NonNull Options fVar, int i, int i2, DecodePath.AbstractC1895a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) C1995k.m24189a(this.f12038b.mo24236a());
        try {
            return m24813a(eVar, fVar, i, i2, aVar, list);
        } finally {
            this.f12038b.mo24235a(list);
        }
    }

    /* renamed from: a */
    private Resource<Transcode> m24813a(DataRewinder<Data> eVar, @NonNull Options fVar, int i, int i2, DecodePath.AbstractC1895a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f12039c.size();
        Resource<Transcode> uVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                uVar = ((DecodePath) this.f12039c.get(i3)).m24882a(eVar, i, i2, fVar, aVar);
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
        throw new GlideException(this.f12040d, new ArrayList(list));
    }

    /* renamed from: a */
    public Class<Data> m24815a() {
        return this.f12037a;
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f12039c.toArray()) + '}';
    }
}
