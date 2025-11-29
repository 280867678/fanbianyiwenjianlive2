package com.bumptech.glide.load.k.y;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.p.b;
import com.bumptech.glide.load.j.p.c;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.load.k.o;
import com.bumptech.glide.load.k.r;
import com.bumptech.glide.load.resource.bitmap.h0;
import java.io.InputStream;

/* compiled from: MediaStoreVideoThumbLoader.java */
/* loaded from: classes.dex */
public class e implements n<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4009a;

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f4010a;

        public a(Context context) {
            this.f4010a = context;
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Uri, InputStream> a(r rVar) {
            return new e(this.f4010a);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    public e(Context context) {
        this.f4009a = context.getApplicationContext();
    }

    @Nullable
    public n.a<InputStream> a(@NonNull Uri uri, int i, int i2, @NonNull f fVar) {
        if (!b.a(i, i2) || !a(fVar)) {
            return null;
        }
        return new n.a<>(new com.bumptech.glide.n.e(uri), c.b(this.f4009a, uri));
    }

    private boolean a(f fVar) {
        Long l = (Long) fVar.a(h0.g);
        return l != null && l.longValue() == -1;
    }

    public boolean a(@NonNull Uri uri) {
        return b.c(uri);
    }
}
