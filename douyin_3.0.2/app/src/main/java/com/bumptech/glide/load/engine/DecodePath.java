package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.p029h.C0414h;
import com.alipay.sdk.util.C1493g;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p135a.DataRewinder;
import com.bumptech.glide.load.resource.p147e.ResourceTranscoder;
import com.bumptech.glide.util.C1995k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bumptech.glide.load.engine.i */
/* loaded from: classes.dex */
public class DecodePath<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    private static final String f11948a = "DecodePath";

    /* renamed from: b */
    private final Class<DataType> f11949b;

    /* renamed from: c */
    private final List<? extends ResourceDecoder<DataType, ResourceType>> f11950c;

    /* renamed from: d */
    private final ResourceTranscoder<ResourceType, Transcode> f11951d;

    /* renamed from: e */
    private final C0414h.AbstractC0415a<List<Throwable>> f11952e;

    /* renamed from: f */
    private final String f11953f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DecodePath.java */
    /* renamed from: com.bumptech.glide.load.engine.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC1895a<ResourceType> {
        @NonNull
        /* renamed from: a */
        Resource<ResourceType> mo24880a(@NonNull Resource<ResourceType> uVar);
    }

    public DecodePath(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends ResourceDecoder<DataType, ResourceType>> list, ResourceTranscoder<ResourceType, Transcode> eVar, C0414h.AbstractC0415a<List<Throwable>> aVar) {
        this.f11949b = cls;
        this.f11950c = list;
        this.f11951d = eVar;
        this.f11952e = aVar;
        this.f11953f = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + C1493g.f10008d;
    }

    /* renamed from: a */
    public Resource<Transcode> m24882a(DataRewinder<DataType> eVar, int i, int i2, @NonNull Options fVar, AbstractC1895a<ResourceType> aVar) throws GlideException {
        return this.f11951d.mo24525a(aVar.mo24880a(m24883a(eVar, i, i2, fVar)), fVar);
    }

    @NonNull
    /* renamed from: a */
    private Resource<ResourceType> m24883a(DataRewinder<DataType> eVar, int i, int i2, @NonNull Options fVar) throws GlideException {
        List<Throwable> list = (List) C1995k.m24189a(this.f11952e.mo24236a());
        try {
            return m24881a(eVar, i, i2, fVar, list);
        } finally {
            this.f11952e.mo24235a(list);
        }
    }

    @NonNull
    /* renamed from: a */
    private Resource<ResourceType> m24881a(DataRewinder<DataType> eVar, int i, int i2, @NonNull Options fVar, List<Throwable> list) throws GlideException {
        int size = this.f11950c.size();
        Resource<ResourceType> uVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            ResourceDecoder gVar = (ResourceDecoder) this.f11950c.get(i3);
            try {
                if (gVar.mo24532a(eVar.mo24785a(), fVar)) {
                    uVar = gVar.mo24533a(eVar.mo24785a(), i, i2, fVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable(f11948a, 2)) {
                    Log.v(f11948a, "Failed to decode data for " + gVar, e);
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
        throw new GlideException(this.f11953f, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f11949b + ", decoders=" + this.f11950c + ", transcoder=" + this.f11951d + '}';
    }
}
