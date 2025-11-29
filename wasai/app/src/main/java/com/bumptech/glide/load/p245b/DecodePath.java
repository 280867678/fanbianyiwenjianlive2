package com.bumptech.glide.load.p245b;

import android.support.p025v4.p033f.C0357k;
import android.util.Log;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p243a.DataRewinder;
import com.bumptech.glide.load.p252d.p258f.ResourceTranscoder;
import com.bumptech.glide.p241g.C2725j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.b.i */
/* loaded from: classes.dex */
public class DecodePath<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    private final Class<DataType> f13955a;

    /* renamed from: b */
    private final List<? extends ResourceDecoder<DataType, ResourceType>> f13956b;

    /* renamed from: c */
    private final ResourceTranscoder<ResourceType, Transcode> f13957c;

    /* renamed from: d */
    private final C0357k.AbstractC0358a<List<Throwable>> f13958d;

    /* renamed from: e */
    private final String f13959e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodePath.java */
    /* renamed from: com.bumptech.glide.load.b.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC2789a<ResourceType> {
        /* renamed from: a */
        Resource<ResourceType> mo10883a(Resource<ResourceType> vVar);
    }

    public DecodePath(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends ResourceDecoder<DataType, ResourceType>> list, ResourceTranscoder<ResourceType, Transcode> eVar, C0357k.AbstractC0358a<List<Throwable>> aVar) {
        this.f13955a = cls;
        this.f13956b = list;
        this.f13957c = eVar;
        this.f13958d = aVar;
        this.f13959e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: a */
    public Resource<Transcode> m10885a(DataRewinder<DataType> eVar, int i, int i2, Options jVar, AbstractC2789a<ResourceType> aVar) throws GlideException {
        return this.f13957c.mo10491a(aVar.mo10883a(m10886a(eVar, i, i2, jVar)), jVar);
    }

    /* renamed from: a */
    private Resource<ResourceType> m10886a(DataRewinder<DataType> eVar, int i, int i2, Options jVar) throws GlideException {
        List<Throwable> list = (List) C2725j.m11214a(this.f13958d.mo11247a());
        try {
            return m10884a(eVar, i, i2, jVar, list);
        } finally {
            this.f13958d.mo11246a(list);
        }
    }

    /* renamed from: a */
    private Resource<ResourceType> m10884a(DataRewinder<DataType> eVar, int i, int i2, Options jVar, List<Throwable> list) throws GlideException {
        int size = this.f13956b.size();
        Resource<ResourceType> vVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            ResourceDecoder kVar = (ResourceDecoder) this.f13956b.get(i3);
            try {
                if (kVar.mo10474a(eVar.mo10588a(), jVar)) {
                    vVar = kVar.mo10475a(eVar.mo10588a(), i, i2, jVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + kVar, e);
                }
                list.add(e);
            }
            if (vVar != null) {
                break;
            }
        }
        if (vVar != null) {
            return vVar;
        }
        throw new GlideException(this.f13959e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f13955a + ", decoders=" + this.f13956b + ", transcoder=" + this.f13957c + '}';
    }
}
