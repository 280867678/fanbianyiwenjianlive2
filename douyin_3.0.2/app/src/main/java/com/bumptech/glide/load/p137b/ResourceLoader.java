package com.bumptech.glide.load.p137b;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p137b.ModelLoader;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.s */
/* loaded from: classes.dex */
public class ResourceLoader<Data> implements ModelLoader<Integer, Data> {

    /* renamed from: a */
    private static final String f11636a = "ResourceLoader";

    /* renamed from: b */
    private final ModelLoader<Uri, Data> f11637b;

    /* renamed from: c */
    private final Resources f11638c;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull Integer num) {
        return true;
    }

    public ResourceLoader(Resources resources, ModelLoader<Uri, Data> nVar) {
        this.f11638c = resources;
        this.f11637b = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<Data> mo9389a(@NonNull Integer num, int i, int i2, @NonNull Options fVar) {
        Uri b = m25158b(num);
        if (b == null) {
            return null;
        }
        return this.f11637b.mo9389a(b, i, i2, fVar);
    }

    @Nullable
    /* renamed from: b */
    private Uri m25158b(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f11638c.getResourcePackageName(num.intValue()) + '/' + this.f11638c.getResourceTypeName(num.intValue()) + '/' + this.f11638c.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable(f11636a, 5)) {
                return null;
            }
            Log.w(f11636a, "Received invalid resource id: " + num, e);
            return null;
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.b.s$c */
    /* loaded from: classes.dex */
    public static class C1823c implements ModelLoaderFactory<Integer, InputStream> {

        /* renamed from: a */
        private final Resources f11641a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1823c(Resources resources) {
            this.f11641a = resources;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Integer, InputStream> mo9387a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f11641a, rVar.m25166b(Uri.class, InputStream.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.b.s$b */
    /* loaded from: classes.dex */
    public static class C1822b implements ModelLoaderFactory<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        private final Resources f11640a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1822b(Resources resources) {
            this.f11640a = resources;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Integer, ParcelFileDescriptor> mo9387a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f11640a, rVar.m25166b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.b.s$a */
    /* loaded from: classes.dex */
    public static final class C1821a implements ModelLoaderFactory<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        private final Resources f11639a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1821a(Resources resources) {
            this.f11639a = resources;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Integer, AssetFileDescriptor> mo9387a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f11639a, rVar.m25166b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.b.s$d */
    /* loaded from: classes.dex */
    public static class C1824d implements ModelLoaderFactory<Integer, Uri> {

        /* renamed from: a */
        private final Resources f11642a;

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        public C1824d(Resources resources) {
            this.f11642a = resources;
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Integer, Uri> mo9387a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f11642a, UnitModelLoader.m25152a());
        }
    }
}
