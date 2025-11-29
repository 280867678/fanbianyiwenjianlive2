package com.bumptech.glide.load.k;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.i;
import com.bumptech.glide.load.j.o;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.n.e;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: UriLoader.java */
/* loaded from: classes.dex */
public class w<Data> implements n<Uri, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f3993b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", FirebaseAnalytics.b.N)));

    /* renamed from: a  reason: collision with root package name */
    private final c<Data> f3994a;

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f3995a;

        public a(ContentResolver contentResolver) {
            this.f3995a = contentResolver;
        }

        @Override // com.bumptech.glide.load.k.o
        public n<Uri, AssetFileDescriptor> a(r rVar) {
            return new w(this);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }

        @Override // com.bumptech.glide.load.k.w.c
        public com.bumptech.glide.load.j.d<AssetFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.j.a(this.f3995a, uri);
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f3996a;

        public b(ContentResolver contentResolver) {
            this.f3996a = contentResolver;
        }

        @Override // com.bumptech.glide.load.k.w.c
        public com.bumptech.glide.load.j.d<ParcelFileDescriptor> a(Uri uri) {
            return new i(this.f3996a, uri);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Uri, ParcelFileDescriptor> a(r rVar) {
            return new w(this);
        }
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public interface c<Data> {
        com.bumptech.glide.load.j.d<Data> a(Uri uri);
    }

    /* compiled from: UriLoader.java */
    /* loaded from: classes.dex */
    public static class d implements o<Uri, InputStream>, c<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f3997a;

        public d(ContentResolver contentResolver) {
            this.f3997a = contentResolver;
        }

        @Override // com.bumptech.glide.load.k.w.c
        public com.bumptech.glide.load.j.d<InputStream> a(Uri uri) {
            return new o(this.f3997a, uri);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Uri, InputStream> a(r rVar) {
            return new w(this);
        }
    }

    public w(c<Data> cVar) {
        this.f3994a = cVar;
    }

    public n.a<Data> a(@NonNull Uri uri, int i, int i2, @NonNull f fVar) {
        return new n.a<>(new e(uri), this.f3994a.a(uri));
    }

    public boolean a(@NonNull Uri uri) {
        return f3993b.contains(uri.getScheme());
    }
}
