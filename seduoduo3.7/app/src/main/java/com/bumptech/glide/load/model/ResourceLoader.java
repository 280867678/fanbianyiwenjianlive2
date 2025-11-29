package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.InputStream;

/* loaded from: classes.dex */
public class ResourceLoader<Data> implements ModelLoader<Integer, Data> {

    /* renamed from: a */
    public final ModelLoader<Uri, Data> f11883a;

    /* renamed from: b */
    public final Resources f11884b;

    /* loaded from: classes.dex */
    public static final class AssetFileDescriptorFactory implements ModelLoaderFactory<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        public final Resources f11885a;

        public AssetFileDescriptorFactory(Resources resources) {
            this.f11885a = resources;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Integer, AssetFileDescriptor> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new ResourceLoader(this.f11885a, multiModelLoaderFactory.m32630a(Uri.class, AssetFileDescriptor.class));
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }
    }

    /* loaded from: classes.dex */
    public static class FileDescriptorFactory implements ModelLoaderFactory<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        public final Resources f11886a;

        public FileDescriptorFactory(Resources resources) {
            this.f11886a = resources;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Integer, ParcelFileDescriptor> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new ResourceLoader(this.f11886a, multiModelLoaderFactory.m32630a(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }
    }

    /* loaded from: classes.dex */
    public static class StreamFactory implements ModelLoaderFactory<Integer, InputStream> {

        /* renamed from: a */
        public final Resources f11887a;

        public StreamFactory(Resources resources) {
            this.f11887a = resources;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Integer, InputStream> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new ResourceLoader(this.f11887a, multiModelLoaderFactory.m32630a(Uri.class, InputStream.class));
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }
    }

    /* loaded from: classes.dex */
    public static class UriFactory implements ModelLoaderFactory<Integer, Uri> {

        /* renamed from: a */
        public final Resources f11888a;

        public UriFactory(Resources resources) {
            this.f11888a = resources;
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Integer, Uri> mo14521a(MultiModelLoaderFactory multiModelLoaderFactory) {
            return new ResourceLoader(this.f11888a, UnitModelLoader.m32611a());
        }

        @Override // com.bumptech.glide.load.model.ModelLoaderFactory
        /* renamed from: a */
        public void mo14522a() {
        }
    }

    public ResourceLoader(Resources resources, ModelLoader<Uri, Data> modelLoader) {
        this.f11884b = resources;
        this.f11883a = modelLoader;
    }

    /* renamed from: b */
    public boolean mo14526a(@NonNull Integer num) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.LoadData<Data> mo14525a(@NonNull Integer num, int i, int i2, @NonNull Options options) {
        Uri a = m32619a(num);
        if (a == null) {
            return null;
        }
        return this.f11883a.mo14525a(a, i, i2, options);
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final Uri m32619a(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f11884b.getResourcePackageName(num.intValue()) + '/' + this.f11884b.getResourceTypeName(num.intValue()) + '/' + this.f11884b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }
}
