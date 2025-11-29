package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class LoadPath<Data, ResourceType, Transcode> {

    /* renamed from: a */
    public final Class<Data> f11645a;

    /* renamed from: b */
    public final Pools.Pool<List<Throwable>> f11646b;

    /* renamed from: c */
    public final List<? extends DecodePath<Data, ResourceType, Transcode>> f11647c;

    /* renamed from: d */
    public final String f11648d;

    public LoadPath(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<DecodePath<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.f11645a = cls;
        this.f11646b = pool;
        Preconditions.m32078a(list);
        this.f11647c = list;
        this.f11648d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: a */
    public Resource<Transcode> m32836a(DataRewinder<Data> dataRewinder, @NonNull Options options, int i, int i2, DecodePath.DecodeCallback<ResourceType> decodeCallback) throws GlideException {
        List<Throwable> a = this.f11646b.mo32039a();
        Preconditions.m32081a(a);
        List<Throwable> list = a;
        try {
            return m32835a(dataRewinder, options, i, i2, decodeCallback, list);
        } finally {
            this.f11646b.mo32038a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f11647c.toArray()) + '}';
    }

    /* renamed from: a */
    public final Resource<Transcode> m32835a(DataRewinder<Data> dataRewinder, @NonNull Options options, int i, int i2, DecodePath.DecodeCallback<ResourceType> decodeCallback, List<Throwable> list) throws GlideException {
        int size = this.f11647c.size();
        Resource<Transcode> resource = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                resource = this.f11647c.get(i3).m32903a(dataRewinder, i, i2, options, decodeCallback);
            } catch (GlideException e) {
                list.add(e);
            }
            if (resource != null) {
                break;
            }
        }
        if (resource != null) {
            return resource;
        }
        throw new GlideException(this.f11648d, new ArrayList(list));
    }
}
