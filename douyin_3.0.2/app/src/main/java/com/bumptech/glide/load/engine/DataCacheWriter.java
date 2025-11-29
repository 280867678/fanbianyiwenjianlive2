package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.p140b.DiskCache;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.e */
/* loaded from: classes.dex */
class DataCacheWriter<DataType> implements DiskCache.AbstractC1857b {

    /* renamed from: a */
    private final Encoder<DataType> f11873a;

    /* renamed from: b */
    private final DataType f11874b;

    /* renamed from: c */
    private final Options f11875c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheWriter(Encoder<DataType> aVar, DataType datatype, Options fVar) {
        this.f11873a = aVar;
        this.f11874b = datatype;
        this.f11875c = fVar;
    }

    @Override // com.bumptech.glide.load.engine.p140b.DiskCache.AbstractC1857b
    /* renamed from: a */
    public boolean mo24942a(@NonNull File file) {
        return this.f11873a.mo24570a(this.f11874b, file, this.f11875c);
    }
}
