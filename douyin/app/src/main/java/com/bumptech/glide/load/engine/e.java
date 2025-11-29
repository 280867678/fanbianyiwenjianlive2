package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.a0.a;
import com.bumptech.glide.load.f;
import java.io.File;

/* compiled from: DataCacheWriter.java */
/* loaded from: classes.dex */
class e<DataType> implements a.b {

    /* renamed from: a  reason: collision with root package name */
    private final com.bumptech.glide.load.a<DataType> f3806a;

    /* renamed from: b  reason: collision with root package name */
    private final DataType f3807b;

    /* renamed from: c  reason: collision with root package name */
    private final f f3808c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(com.bumptech.glide.load.a<DataType> aVar, DataType datatype, f fVar) {
        this.f3806a = aVar;
        this.f3807b = datatype;
        this.f3808c = fVar;
    }

    @Override // com.bumptech.glide.load.engine.a0.a.b
    public boolean a(@NonNull File file) {
        return this.f3806a.a(this.f3807b, file, this.f3808c);
    }
}
