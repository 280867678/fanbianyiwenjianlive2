package com.bumptech.glide.load.p245b;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p245b.p247b.DiskCache;
import java.io.File;

/* renamed from: com.bumptech.glide.load.b.e */
/* loaded from: classes.dex */
class DataCacheWriter<DataType> implements DiskCache.AbstractC2762b {

    /* renamed from: a */
    private final Encoder<DataType> f13881a;

    /* renamed from: b */
    private final DataType f13882b;

    /* renamed from: c */
    private final Options f13883c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataCacheWriter(Encoder<DataType> dVar, DataType datatype, Options jVar) {
        this.f13881a = dVar;
        this.f13882b = datatype;
        this.f13883c = jVar;
    }

    @Override // com.bumptech.glide.load.p245b.p247b.DiskCache.AbstractC2762b
    /* renamed from: a */
    public boolean mo10945a(File file) {
        return this.f13881a.mo10531a(this.f13882b, file, this.f13883c);
    }
}
