package com.bumptech.glide.load.k.y;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.j;
import com.bumptech.glide.load.k.g;
import com.bumptech.glide.load.k.m;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.load.k.o;
import com.bumptech.glide.load.k.r;
import java.io.InputStream;

/* compiled from: HttpGlideUrlLoader.java */
/* loaded from: classes.dex */
public class b implements n<g, InputStream> {

    /* renamed from: b  reason: collision with root package name */
    public static final e<Integer> f4002b = e.a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", Integer.valueOf((int) com.google.android.exoplayer2.e.m));
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final m<g, g> f4003a;

    /* compiled from: HttpGlideUrlLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<g, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final m<g, g> f4004a = new m<>(500);

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<g, InputStream> a(r rVar) {
            return new b(this.f4004a);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    public b() {
        this(null);
    }

    public boolean a(@NonNull g gVar) {
        return true;
    }

    public b(@Nullable m<g, g> mVar) {
        this.f4003a = mVar;
    }

    public n.a<InputStream> a(@NonNull g gVar, int i, int i2, @NonNull f fVar) {
        m<g, g> mVar = this.f4003a;
        if (mVar != null) {
            g a2 = mVar.a(gVar, 0, 0);
            if (a2 == null) {
                this.f4003a.a(gVar, 0, 0, gVar);
            } else {
                gVar = a2;
            }
        }
        return new n.a<>(gVar, new j(gVar, ((Integer) fVar.a(f4002b)).intValue()));
    }
}
