package com.bumptech.glide.load.p142a;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.load.p142a.DataRewinder;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.a.k */
/* loaded from: classes.dex */
public final class InputStreamRewinder implements DataRewinder<InputStream> {

    /* renamed from: a */
    private static final int f13242a = 5242880;

    /* renamed from: b */
    private final RecyclableBufferedInputStream f13243b;

    public InputStreamRewinder(InputStream inputStream, ArrayPool bVar) {
        this.f13243b = new RecyclableBufferedInputStream(inputStream, bVar);
        this.f13243b.mark(f13242a);
    }

    @NonNull
    /* renamed from: c */
    public InputStream mo27918a() throws IOException {
        this.f13243b.reset();
        return this.f13243b;
    }

    @Override // com.bumptech.glide.load.p142a.DataRewinder
    /* renamed from: b */
    public void mo27917b() {
        this.f13243b.m27745b();
    }

    /* renamed from: d */
    public void m28423d() {
        this.f13243b.m27747a();
    }

    /* compiled from: InputStreamRewinder.java */
    /* renamed from: com.bumptech.glide.load.a.k$a */
    /* loaded from: classes.dex */
    public static final class C2050a implements DataRewinder.AbstractC2045a<InputStream> {

        /* renamed from: a */
        private final ArrayPool f13244a;

        public C2050a(ArrayPool bVar) {
            this.f13244a = bVar;
        }

        @NonNull
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DataRewinder<InputStream> mo27914a(InputStream inputStream) {
            return new InputStreamRewinder(inputStream, this.f13244a);
        }

        @Override // com.bumptech.glide.load.p142a.DataRewinder.AbstractC2045a
        @NonNull
        /* renamed from: a */
        public Class<InputStream> mo27915a() {
            return InputStream.class;
        }
    }
}
