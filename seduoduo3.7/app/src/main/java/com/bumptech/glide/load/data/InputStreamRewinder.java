package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class InputStreamRewinder implements DataRewinder<InputStream> {

    /* renamed from: a */
    public final RecyclableBufferedInputStream f11437a;

    /* loaded from: classes.dex */
    public static final class Factory implements DataRewinder.Factory<InputStream> {

        /* renamed from: a */
        public final ArrayPool f11438a;

        public Factory(ArrayPool arrayPool) {
            this.f11438a = arrayPool;
        }

        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DataRewinder<InputStream> mo32452a(InputStream inputStream) {
            return new InputStreamRewinder(inputStream, this.f11438a);
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        @NonNull
        /* renamed from: a */
        public Class<InputStream> mo32453a() {
            return InputStream.class;
        }
    }

    public InputStreamRewinder(InputStream inputStream, ArrayPool arrayPool) {
        this.f11437a = new RecyclableBufferedInputStream(inputStream, arrayPool);
        this.f11437a.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.DataRewinder
    /* renamed from: b */
    public void mo32454b() {
        this.f11437a.m32500b();
    }

    /* renamed from: c */
    public void m33000c() {
        this.f11437a.m32502a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.data.DataRewinder
    @NonNull
    /* renamed from: a */
    public InputStream mo32455a() throws IOException {
        this.f11437a.reset();
        return this.f11437a;
    }
}
