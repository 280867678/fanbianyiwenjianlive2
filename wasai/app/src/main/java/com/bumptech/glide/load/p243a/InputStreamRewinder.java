package com.bumptech.glide.load.p243a;

import com.bumptech.glide.load.p243a.DataRewinder;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.load.p252d.p253a.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.a.k */
/* loaded from: classes.dex */
public final class InputStreamRewinder implements DataRewinder<InputStream> {

    /* renamed from: a */
    private final RecyclableBufferedInputStream f13751a;

    InputStreamRewinder(InputStream inputStream, ArrayPool bVar) {
        this.f13751a = new RecyclableBufferedInputStream(inputStream, bVar);
        this.f13751a.mark(5242880);
    }

    /* renamed from: c */
    public InputStream mo10588a() throws IOException {
        this.f13751a.reset();
        return this.f13751a;
    }

    @Override // com.bumptech.glide.load.p243a.DataRewinder
    /* renamed from: b */
    public void mo10587b() {
        this.f13751a.m10627b();
    }

    /* compiled from: InputStreamRewinder.java */
    /* renamed from: com.bumptech.glide.load.a.k$a */
    /* loaded from: classes.dex */
    public static final class C2745a implements DataRewinder.AbstractC2740a<InputStream> {

        /* renamed from: a */
        private final ArrayPool f13752a;

        public C2745a(ArrayPool bVar) {
            this.f13752a = bVar;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public DataRewinder<InputStream> mo10584a(InputStream inputStream) {
            return new InputStreamRewinder(inputStream, this.f13752a);
        }

        @Override // com.bumptech.glide.load.p243a.DataRewinder.AbstractC2740a
        /* renamed from: a */
        public Class<InputStream> mo10585a() {
            return InputStream.class;
        }
    }
}
