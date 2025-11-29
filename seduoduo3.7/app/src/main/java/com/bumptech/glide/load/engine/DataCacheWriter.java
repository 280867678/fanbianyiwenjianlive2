package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.cache.DiskCache;
import java.io.File;

/* loaded from: classes.dex */
public class DataCacheWriter<DataType> implements DiskCache.Writer {

    /* renamed from: a */
    public final Encoder<DataType> f11480a;

    /* renamed from: b */
    public final DataType f11481b;

    /* renamed from: c */
    public final Options f11482c;

    public DataCacheWriter(Encoder<DataType> encoder, DataType datatype, Options options) {
        this.f11480a = encoder;
        this.f11481b = datatype;
        this.f11482c = options;
    }

    @Override // com.bumptech.glide.load.engine.cache.DiskCache.Writer
    /* renamed from: a */
    public boolean mo32745a(@NonNull File file) {
        return this.f11480a.mo32405a(this.f11481b, file, this.f11482c);
    }
}
