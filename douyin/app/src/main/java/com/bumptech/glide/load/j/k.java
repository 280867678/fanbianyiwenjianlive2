package com.bumptech.glide.load.j;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.z.b;
import com.bumptech.glide.load.j.e;
import com.bumptech.glide.load.resource.bitmap.z;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: InputStreamRewinder.java */
/* loaded from: classes.dex */
public final class k implements e<InputStream> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f3910b = 5242880;

    /* renamed from: a  reason: collision with root package name */
    private final z f3911a;

    /* compiled from: InputStreamRewinder.java */
    /* loaded from: classes.dex */
    public static final class a implements e.a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final b f3912a;

        public a(b bVar) {
            this.f3912a = bVar;
        }

        @NonNull
        public e<InputStream> a(InputStream inputStream) {
            return new k(inputStream, this.f3912a);
        }

        @Override // com.bumptech.glide.load.j.e.a
        @NonNull
        public Class<InputStream> a() {
            return InputStream.class;
        }
    }

    public k(InputStream inputStream, b bVar) {
        this.f3911a = new z(inputStream, bVar);
        this.f3911a.mark(f3910b);
    }

    @Override // com.bumptech.glide.load.j.e
    public void b() {
        this.f3911a.R();
    }

    public void c() {
        this.f3911a.Q();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.load.j.e
    @NonNull
    public InputStream a() throws IOException {
        this.f3911a.reset();
        return this.f3911a;
    }
}
