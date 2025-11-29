package com.bumptech.glide.load.p250c;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.c.s */
/* loaded from: classes.dex */
public class ResourceLoader<Data> implements ModelLoader<Integer, Data> {

    /* renamed from: a */
    private final ModelLoader<Uri, Data> f14174a;

    /* renamed from: b */
    private final Resources f14175b;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(Integer num) {
        return true;
    }

    public ResourceLoader(Resources resources, ModelLoader<Uri, Data> nVar) {
        this.f14175b = resources;
        this.f14174a = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<Data> mo10693a(Integer num, int i, int i2, Options jVar) {
        Uri b = m10712b(num);
        if (b == null) {
            return null;
        }
        return this.f14174a.mo10693a(b, i, i2, jVar);
    }

    /* renamed from: b */
    private Uri m10712b(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f14175b.getResourcePackageName(num.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + this.f14175b.getResourceTypeName(num.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + this.f14175b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e);
            return null;
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.c.s$c */
    /* loaded from: classes.dex */
    public static class C2854c implements ModelLoaderFactory<Integer, InputStream> {

        /* renamed from: a */
        private final Resources f14178a;

        public C2854c(Resources resources) {
            this.f14178a = resources;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Integer, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f14178a, rVar.m10721a(Uri.class, InputStream.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.c.s$b */
    /* loaded from: classes.dex */
    public static class C2853b implements ModelLoaderFactory<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        private final Resources f14177a;

        public C2853b(Resources resources) {
            this.f14177a = resources;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Integer, ParcelFileDescriptor> mo10692a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f14177a, rVar.m10721a(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.c.s$a */
    /* loaded from: classes.dex */
    public static final class C2852a implements ModelLoaderFactory<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        private final Resources f14176a;

        public C2852a(Resources resources) {
            this.f14176a = resources;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Integer, AssetFileDescriptor> mo10692a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f14176a, rVar.m10721a(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: com.bumptech.glide.load.c.s$d */
    /* loaded from: classes.dex */
    public static class C2855d implements ModelLoaderFactory<Integer, Uri> {

        /* renamed from: a */
        private final Resources f14179a;

        public C2855d(Resources resources) {
            this.f14179a = resources;
        }

        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<Integer, Uri> mo10692a(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f14179a, UnitModelLoader.m10706a());
        }
    }
}
