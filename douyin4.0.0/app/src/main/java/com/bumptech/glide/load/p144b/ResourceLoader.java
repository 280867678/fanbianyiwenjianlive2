package com.bumptech.glide.load.p144b;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p144b.ModelLoader;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.s */
/* loaded from: classes.dex */
public class ResourceLoader<Data> implements ModelLoader<Integer, Data> {

    /* renamed from: a */
    private static final String f13380a = "ResourceLoader";

    /* renamed from: b */
    private final ModelLoader<Uri, Data> f13381b;

    /* renamed from: c */
    private final Resources f13382c;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull Integer num) {
        return true;
    }

    public ResourceLoader(Resources resources, ModelLoader<Uri, Data> nVar) {
        this.f13382c = resources;
        this.f13381b = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<Data> mo11769a(@NonNull Integer num, int i, int i2, @NonNull Options fVar) {
        Uri b = m28291b(num);
        if (b == null) {
            return null;
        }
        return this.f13381b.mo11769a(b, i, i2, fVar);
    }

    @Nullable
    /* renamed from: b */
    private Uri m28291b(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f13382c.getResourcePackageName(num.intValue()) + '/' + this.f13382c.getResourceTypeName(num.intValue()) + '/' + this.f13382c.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable(f13380a, 5)) {
                return null;
            }
            Log.w(f13380a, "Received invalid resource id: " + num, e);
            return null;
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.b.s$c */
    /* loaded from: classes.dex */
    public static class C2107c implements ModelLoaderFactory<Integer, InputStream> {

        /* renamed from: a */
        private final Resources f13385a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2107c(Resources resources) {
            this.f13385a = resources;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Integer, InputStream> mo11767a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f13385a, rVar.m28299b(Uri.class, InputStream.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.b.s$b */
    /* loaded from: classes.dex */
    public static class C2106b implements ModelLoaderFactory<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        private final Resources f13384a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2106b(Resources resources) {
            this.f13384a = resources;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Integer, ParcelFileDescriptor> mo11767a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f13384a, rVar.m28299b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.b.s$a */
    /* loaded from: classes.dex */
    public static final class C2105a implements ModelLoaderFactory<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        private final Resources f13383a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2105a(Resources resources) {
            this.f13383a = resources;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Integer, AssetFileDescriptor> mo11767a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f13383a, rVar.m28299b(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.b.s$d */
    /* loaded from: classes.dex */
    public static class C2108d implements ModelLoaderFactory<Integer, Uri> {

        /* renamed from: a */
        private final Resources f13386a;

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        public C2108d(Resources resources) {
            this.f13386a = resources;
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<Integer, Uri> mo11767a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f13386a, UnitModelLoader.m28285a());
        }
    }
}
