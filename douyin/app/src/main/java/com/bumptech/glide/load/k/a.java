package com.bumptech.glide.load.k;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.j.h;
import com.bumptech.glide.load.j.n;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.n.e;
import java.io.InputStream;

/* compiled from: AssetUriLoader.java */
/* loaded from: classes.dex */
public class a<Data> implements n<Uri, Data> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f3927c = "android_asset";

    /* renamed from: d  reason: collision with root package name */
    private static final String f3928d = "file:///android_asset/";
    private static final int e = 22;

    /* renamed from: a  reason: collision with root package name */
    private final AssetManager f3929a;

    /* renamed from: b  reason: collision with root package name */
    private final AbstractC0149a<Data> f3930b;

    /* compiled from: AssetUriLoader.java */
    /* renamed from: com.bumptech.glide.load.k.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0149a<Data> {
        d<Data> a(AssetManager assetManager, String str);
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes.dex */
    public static class b implements o<Uri, ParcelFileDescriptor>, AbstractC0149a<ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f3931a;

        public b(AssetManager assetManager) {
            this.f3931a = assetManager;
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Uri, ParcelFileDescriptor> a(r rVar) {
            return new a(this.f3931a, this);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }

        @Override // com.bumptech.glide.load.k.a.AbstractC0149a
        public d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new h(assetManager, str);
        }
    }

    /* compiled from: AssetUriLoader.java */
    /* loaded from: classes.dex */
    public static class c implements o<Uri, InputStream>, AbstractC0149a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f3932a;

        public c(AssetManager assetManager) {
            this.f3932a = assetManager;
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Uri, InputStream> a(r rVar) {
            return new a(this.f3932a, this);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }

        @Override // com.bumptech.glide.load.k.a.AbstractC0149a
        public d<InputStream> a(AssetManager assetManager, String str) {
            return new n(assetManager, str);
        }
    }

    public a(AssetManager assetManager, AbstractC0149a<Data> aVar) {
        this.f3929a = assetManager;
        this.f3930b = aVar;
    }

    public n.a<Data> a(@NonNull Uri uri, int i, int i2, @NonNull f fVar) {
        return new n.a<>(new e(uri), this.f3930b.a(this.f3929a, uri.toString().substring(e)));
    }

    public boolean a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && f3927c.equals(uri.getPathSegments().get(0));
    }
}
