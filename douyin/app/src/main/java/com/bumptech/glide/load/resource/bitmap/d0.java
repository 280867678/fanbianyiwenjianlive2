package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.engine.z.b;
import com.bumptech.glide.load.engine.z.e;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.util.d;
import com.bumptech.glide.util.i;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: StreamBitmapDecoder.java */
/* loaded from: classes.dex */
public class d0 implements g<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final o f4085a;

    /* renamed from: b  reason: collision with root package name */
    private final b f4086b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamBitmapDecoder.java */
    /* loaded from: classes.dex */
    public static class a implements o.b {

        /* renamed from: a  reason: collision with root package name */
        private final z f4087a;

        /* renamed from: b  reason: collision with root package name */
        private final d f4088b;

        a(z zVar, d dVar) {
            this.f4087a = zVar;
            this.f4088b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o.b
        public void a() {
            this.f4087a.Q();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.o.b
        public void a(e eVar, Bitmap bitmap) throws IOException {
            IOException Q = this.f4088b.Q();
            if (Q != null) {
                if (bitmap != null) {
                    eVar.a(bitmap);
                }
                throw Q;
            }
        }
    }

    public d0(o oVar, b bVar) {
        this.f4085a = oVar;
        this.f4086b = bVar;
    }

    public boolean a(@NonNull InputStream inputStream, @NonNull f fVar) {
        return this.f4085a.a(inputStream);
    }

    public u<Bitmap> a(@NonNull InputStream inputStream, int i, int i2, @NonNull f fVar) throws IOException {
        z zVar;
        boolean z;
        if (inputStream instanceof z) {
            zVar = (z) inputStream;
            z = false;
        } else {
            zVar = new z(inputStream, this.f4086b);
            z = true;
        }
        d b2 = d.b(zVar);
        try {
            return this.f4085a.a(new i(b2), i, i2, fVar, new a(zVar, b2));
        } finally {
            b2.R();
            if (z) {
                zVar.R();
            }
        }
    }
}
