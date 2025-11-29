package tencent.p429n2;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import tencent.p212g2.Options;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.u */
/* loaded from: classes.dex */
public class StringLoader<Data> implements ModelLoader<String, Data> {

    /* renamed from: a */
    public final ModelLoader<Uri, Data> f14254a;

    /* compiled from: StringLoader.java */
    /* renamed from: tencent.n2.u$a */
    /* loaded from: classes.dex */
    public static final class C3375a implements ModelLoaderFactory<String, AssetFileDescriptor> {
        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, AssetFileDescriptor> mo97b(MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m6882c(Uri.class, AssetFileDescriptor.class));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: tencent.n2.u$b */
    /* loaded from: classes.dex */
    public static class C3376b implements ModelLoaderFactory<String, ParcelFileDescriptor> {
        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, ParcelFileDescriptor> mo97b(MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m6882c(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: tencent.n2.u$c */
    /* loaded from: classes.dex */
    public static class C3377c implements ModelLoaderFactory<String, InputStream> {
        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<String, InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m6882c(Uri.class, InputStream.class));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public StringLoader(ModelLoader<Uri, Data> nVar) {
        this.f14254a = nVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a mo99a(String str, int i, int i2, Options oVar) {
        Uri uri;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            uri = null;
        } else if (str2.charAt(0) == '/') {
            uri = Uri.fromFile(new File(str2));
        } else {
            Uri parse = Uri.parse(str2);
            uri = parse.getScheme() == null ? Uri.fromFile(new File(str2)) : parse;
        }
        if (uri == null || !this.f14254a.mo98b(uri)) {
            return null;
        }
        return this.f14254a.mo99a(uri, i, i2, oVar);
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo98b(String str) {
        return true;
    }
}
