package com.bumptech.glide.load.p135a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.p135a.DataRewinder;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.a.k */
/* loaded from: classes.dex */
public final class InputStreamRewinder implements DataRewinder<InputStream> {

    /* renamed from: a */
    private static final int f11498a = 5242880;

    /* renamed from: b */
    private final RecyclableBufferedInputStream f11499b;

    public InputStreamRewinder(InputStream inputStream, ArrayPool bVar) {
        this.f11499b = new RecyclableBufferedInputStream(inputStream, bVar);
        this.f11499b.mark(f11498a);
    }

    @NonNull
    /* renamed from: c */
    public InputStream mo24785a() throws IOException {
        this.f11499b.reset();
        return this.f11499b;
    }

    @Override // com.bumptech.glide.load.p135a.DataRewinder
    /* renamed from: b */
    public void mo24784b() {
        this.f11499b.m24612b();
    }

    /* renamed from: d */
    public void m25290d() {
        this.f11499b.m24614a();
    }

    /* compiled from: InputStreamRewinder.java */
    /* renamed from: com.bumptech.glide.load.a.k$a */
    /* loaded from: classes.dex */
    public static final class C1766a implements DataRewinder.AbstractC1761a<InputStream> {

        /* renamed from: a */
        private final ArrayPool f11500a;

        public C1766a(ArrayPool bVar) {
            this.f11500a = bVar;
        }

        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DataRewinder<InputStream> mo24781a(InputStream inputStream) {
            return new InputStreamRewinder(inputStream, this.f11500a);
        }

        @Override // com.bumptech.glide.load.p135a.DataRewinder.AbstractC1761a
        @NonNull
        /* renamed from: a */
        public Class<InputStream> mo24782a() {
            return InputStream.class;
        }
    }
}
