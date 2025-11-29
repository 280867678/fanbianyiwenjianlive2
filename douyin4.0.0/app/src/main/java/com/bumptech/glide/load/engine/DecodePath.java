package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.p032h.C0534h;
import com.alipay.sdk.util.C1705g;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p142a.DataRewinder;
import com.bumptech.glide.load.resource.p154e.ResourceTranscoder;
import com.bumptech.glide.util.C2280k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.engine.i */
/* loaded from: classes.dex */
public class DecodePath<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    private static final String f13692a = "DecodePath";

    /* renamed from: b */
    private final Class<DataType> f13693b;

    /* renamed from: c */
    private final List<? extends ResourceDecoder<DataType, ResourceType>> f13694c;

    /* renamed from: d */
    private final ResourceTranscoder<ResourceType, Transcode> f13695d;

    /* renamed from: e */
    private final C0534h.AbstractC0535a<List<Throwable>> f13696e;

    /* renamed from: f */
    private final String f13697f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodePath.java */
    /* renamed from: com.bumptech.glide.load.engine.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC2180a<ResourceType> {
        @NonNull
        /* renamed from: a */
        Resource<ResourceType> mo28013a(@NonNull Resource<ResourceType> uVar);
    }

    public DecodePath(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends ResourceDecoder<DataType, ResourceType>> list, ResourceTranscoder<ResourceType, Transcode> eVar, C0534h.AbstractC0535a<List<Throwable>> aVar) {
        this.f13693b = cls;
        this.f13694c = list;
        this.f13695d = eVar;
        this.f13696e = aVar;
        this.f13697f = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + C1705g.f11538d;
    }

    /* renamed from: a */
    public Resource<Transcode> m28015a(DataRewinder<DataType> eVar, int i, int i2, @NonNull Options fVar, AbstractC2180a<ResourceType> aVar) throws GlideException {
        return this.f13695d.mo27658a(aVar.mo28013a(m28016a(eVar, i, i2, fVar)), fVar);
    }

    @NonNull
    /* renamed from: a */
    private Resource<ResourceType> m28016a(DataRewinder<DataType> eVar, int i, int i2, @NonNull Options fVar) throws GlideException {
        List<Throwable> list = (List) C2280k.m27322a(this.f13696e.mo27369a());
        try {
            return m28014a(eVar, i, i2, fVar, list);
        } finally {
            this.f13696e.mo27368a(list);
        }
    }

    @NonNull
    /* renamed from: a */
    private Resource<ResourceType> m28014a(DataRewinder<DataType> eVar, int i, int i2, @NonNull Options fVar, List<Throwable> list) throws GlideException {
        int size = this.f13694c.size();
        Resource<ResourceType> uVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            ResourceDecoder gVar = (ResourceDecoder) this.f13694c.get(i3);
            try {
                if (gVar.mo27665a(eVar.mo27918a(), fVar)) {
                    uVar = gVar.mo27666a(eVar.mo27918a(), i, i2, fVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable(f13692a, 2)) {
                    Log.v(f13692a, "Failed to decode data for " + gVar, e);
                }
                list.add(e);
            }
            if (uVar != null) {
                break;
            }
        }
        if (uVar != null) {
            return uVar;
        }
        throw new GlideException(this.f13697f, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f13693b + ", decoders=" + this.f13694c + ", transcoder=" + this.f13695d + '}';
    }
}
