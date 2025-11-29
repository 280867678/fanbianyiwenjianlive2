package com.bumptech.glide.load.k.y;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.p.b;
import com.bumptech.glide.load.j.p.c;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.load.k.o;
import com.bumptech.glide.load.k.r;
import com.bumptech.glide.n.e;
import java.io.InputStream;

/* compiled from: MediaStoreImageThumbLoader.java */
/* loaded from: classes.dex */
public class d implements n<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f4007a;

    /* compiled from: MediaStoreImageThumbLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f4008a;

        public a(Context context) {
            this.f4008a = context;
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Uri, InputStream> a(r rVar) {
            return new d(this.f4008a);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    public d(Context context) {
        this.f4007a = context.getApplicationContext();
    }

    public n.a<InputStream> a(@NonNull Uri uri, int i, int i2, @NonNull f fVar) {
        if (b.a(i, i2)) {
            return new n.a<>(new e(uri), c.a(this.f4007a, uri));
        }
        return null;
    }

    public boolean a(@NonNull Uri uri) {
        return b.a(uri);
    }
}
