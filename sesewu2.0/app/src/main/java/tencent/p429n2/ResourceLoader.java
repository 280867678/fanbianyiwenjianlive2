package tencent.p429n2;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;
import tencent.p212g2.Options;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.s */
/* loaded from: classes.dex */
public class ResourceLoader<Data> implements ModelLoader<Integer, Data> {

    /* renamed from: a */
    public final ModelLoader<Uri, Data> f14247a;

    /* renamed from: b */
    public final Resources f14248b;

    /* compiled from: ResourceLoader.java */
    /* renamed from: tencent.n2.s$a */
    /* loaded from: classes.dex */
    public static final class C3371a implements ModelLoaderFactory<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        public final Resources f14249a;

        public C3371a(Resources resources) {
            this.f14249a = resources;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Integer, AssetFileDescriptor> mo97b(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f14249a, rVar.m6882c(Uri.class, AssetFileDescriptor.class));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: tencent.n2.s$b */
    /* loaded from: classes.dex */
    public static class C3372b implements ModelLoaderFactory<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        public final Resources f14250a;

        public C3372b(Resources resources) {
            this.f14250a = resources;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Integer, ParcelFileDescriptor> mo97b(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f14250a, rVar.m6882c(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: tencent.n2.s$c */
    /* loaded from: classes.dex */
    public static class C3373c implements ModelLoaderFactory<Integer, InputStream> {

        /* renamed from: a */
        public final Resources f14251a;

        public C3373c(Resources resources) {
            this.f14251a = resources;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Integer, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f14251a, rVar.m6882c(Uri.class, InputStream.class));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: ResourceLoader.java */
    /* renamed from: tencent.n2.s$d */
    /* loaded from: classes.dex */
    public static class C3374d implements ModelLoaderFactory<Integer, Uri> {

        /* renamed from: a */
        public final Resources f14252a;

        public C3374d(Resources resources) {
            this.f14252a = resources;
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<Integer, Uri> mo97b(MultiModelLoaderFactory rVar) {
            return new ResourceLoader(this.f14252a, UnitModelLoader.f14255a);
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public ResourceLoader(Resources resources, ModelLoader<Uri, Data> nVar) {
        this.f14248b = resources;
        this.f14247a = nVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a mo99a(Integer num, int i, int i2, Options oVar) {
        Uri uri;
        Integer num2 = num;
        try {
            uri = Uri.parse("android.resource://" + this.f14248b.getResourcePackageName(num2.intValue()) + '/' + this.f14248b.getResourceTypeName(num2.intValue()) + '/' + this.f14248b.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException e) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f14247a.mo99a(uri, i, i2, oVar);
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo98b(Integer num) {
        return true;
    }
}
