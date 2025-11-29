package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.p147b.DiskCache;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.e */
/* loaded from: classes.dex */
class DataCacheWriter<DataType> implements DiskCache.AbstractC2142b {

    /* renamed from: a */
    private final Encoder<DataType> f13617a;

    /* renamed from: b */
    private final DataType f13618b;

    /* renamed from: c */
    private final Options f13619c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheWriter(Encoder<DataType> aVar, DataType datatype, Options fVar) {
        this.f13617a = aVar;
        this.f13618b = datatype;
        this.f13619c = fVar;
    }

    @Override // com.bumptech.glide.load.engine.p147b.DiskCache.AbstractC2142b
    /* renamed from: a */
    public boolean mo28075a(@NonNull File file) {
        return this.f13617a.mo27703a(this.f13618b, file, this.f13619c);
    }
}
