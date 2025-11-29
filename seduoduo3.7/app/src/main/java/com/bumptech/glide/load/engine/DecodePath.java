package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DecodePath<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    public final Class<DataType> f11554a;

    /* renamed from: b */
    public final List<? extends ResourceDecoder<DataType, ResourceType>> f11555b;

    /* renamed from: c */
    public final ResourceTranscoder<ResourceType, Transcode> f11556c;

    /* renamed from: d */
    public final Pools.Pool<List<Throwable>> f11557d;

    /* renamed from: e */
    public final String f11558e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface DecodeCallback<ResourceType> {
        @NonNull
        /* renamed from: a */
        Resource<ResourceType> mo32901a(@NonNull Resource<ResourceType> resource);
    }

    public DecodePath(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends ResourceDecoder<DataType, ResourceType>> list, ResourceTranscoder<ResourceType, Transcode> resourceTranscoder, Pools.Pool<List<Throwable>> pool) {
        this.f11554a = cls;
        this.f11555b = list;
        this.f11556c = resourceTranscoder;
        this.f11557d = pool;
        this.f11558e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: a */
    public Resource<Transcode> m32903a(DataRewinder<DataType> dataRewinder, int i, int i2, @NonNull Options options, DecodeCallback<ResourceType> decodeCallback) throws GlideException {
        return this.f11556c.mo32364a(decodeCallback.mo32901a(m32904a(dataRewinder, i, i2, options)), options);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f11554a + ", decoders=" + this.f11555b + ", transcoder=" + this.f11556c + '}';
    }

    @NonNull
    /* renamed from: a */
    public final Resource<ResourceType> m32904a(DataRewinder<DataType> dataRewinder, int i, int i2, @NonNull Options options) throws GlideException {
        List<Throwable> a = this.f11557d.mo32039a();
        Preconditions.m32081a(a);
        List<Throwable> list = a;
        try {
            return m32902a(dataRewinder, i, i2, options, list);
        } finally {
            this.f11557d.mo32038a(list);
        }
    }

    @NonNull
    /* renamed from: a */
    public final Resource<ResourceType> m32902a(DataRewinder<DataType> dataRewinder, int i, int i2, @NonNull Options options, List<Throwable> list) throws GlideException {
        int size = this.f11555b.size();
        Resource<ResourceType> resource = null;
        for (int i3 = 0; i3 < size; i3++) {
            ResourceDecoder<DataType, ResourceType> resourceDecoder = this.f11555b.get(i3);
            try {
                if (resourceDecoder.mo32371a(dataRewinder.mo32455a(), options)) {
                    resource = resourceDecoder.mo32372a(dataRewinder.mo32455a(), i, i2, options);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + resourceDecoder, e);
                }
                list.add(e);
            }
            if (resource != null) {
                break;
            }
        }
        if (resource != null) {
            return resource;
        }
        throw new GlideException(this.f11558e, new ArrayList(list));
    }
}
