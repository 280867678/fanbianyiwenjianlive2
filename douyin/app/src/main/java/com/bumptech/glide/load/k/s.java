package com.bumptech.glide.load.k;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.k.n;
import java.io.InputStream;

/* compiled from: ResourceLoader.java */
/* loaded from: classes.dex */
public class s<Data> implements n<Integer, Data> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f3981c = "ResourceLoader";

    /* renamed from: a  reason: collision with root package name */
    private final n<Uri, Data> f3982a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f3983b;

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f3984a;

        public a(Resources resources) {
            this.f3984a = resources;
        }

        @Override // com.bumptech.glide.load.k.o
        public n<Integer, AssetFileDescriptor> a(r rVar) {
            return new s(this.f3984a, rVar.a(Uri.class, AssetFileDescriptor.class));
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f3985a;

        public b(Resources resources) {
            this.f3985a = resources;
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Integer, ParcelFileDescriptor> a(r rVar) {
            return new s(this.f3985a, rVar.a(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class c implements o<Integer, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f3986a;

        public c(Resources resources) {
            this.f3986a = resources;
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Integer, InputStream> a(r rVar) {
            return new s(this.f3986a, rVar.a(Uri.class, InputStream.class));
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* loaded from: classes.dex */
    public static class d implements o<Integer, Uri> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f3987a;

        public d(Resources resources) {
            this.f3987a = resources;
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<Integer, Uri> a(r rVar) {
            return new s(this.f3987a, v.a());
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f3983b = resources;
        this.f3982a = nVar;
    }

    @Nullable
    private Uri b(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f3983b.getResourcePackageName(num.intValue()) + '/' + this.f3983b.getResourceTypeName(num.intValue()) + '/' + this.f3983b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable(f3981c, 5)) {
                return null;
            }
            Log.w(f3981c, "Received invalid resource id: " + num, e);
            return null;
        }
    }

    public boolean a(@NonNull Integer num) {
        return true;
    }

    public n.a<Data> a(@NonNull Integer num, int i, int i2, @NonNull f fVar) {
        Uri b2 = b(num);
        if (b2 == null) {
            return null;
        }
        return this.f3982a.a(b2, i, i2, fVar);
    }
}
