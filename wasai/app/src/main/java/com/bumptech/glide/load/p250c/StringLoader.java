package com.bumptech.glide.load.p250c;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p250c.ModelLoader;
import java.io.File;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.c.u */
/* loaded from: classes.dex */
public class StringLoader<Data> implements ModelLoader<String, Data> {

    /* renamed from: a */
    private final ModelLoader<Uri, Data> f14181a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(String str) {
        return true;
    }

    public StringLoader(ModelLoader<Uri, Data> nVar) {
        this.f14181a = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<Data> mo10693a(String str, int i, int i2, Options jVar) {
        Uri b = m10708b(str);
        if (b == null || !this.f14181a.mo10694a(b)) {
            return null;
        }
        return this.f14181a.mo10693a(b, i, i2, jVar);
    }

    /* renamed from: b */
    private static Uri m10708b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m10707c(str);
        }
        Uri parse = Uri.parse(str);
        return parse.getScheme() == null ? m10707c(str) : parse;
    }

    /* renamed from: c */
    private static Uri m10707c(String str) {
        return Uri.fromFile(new File(str));
    }

    /* compiled from: StringLoader.java */
    /* renamed from: com.bumptech.glide.load.c.u$c */
    /* loaded from: classes.dex */
    public static class C2858c implements ModelLoaderFactory<String, InputStream> {
        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m10721a(Uri.class, InputStream.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: com.bumptech.glide.load.c.u$b */
    /* loaded from: classes.dex */
    public static class C2857b implements ModelLoaderFactory<String, ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, ParcelFileDescriptor> mo10692a(MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m10721a(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: com.bumptech.glide.load.c.u$a */
    /* loaded from: classes.dex */
    public static final class C2856a implements ModelLoaderFactory<String, AssetFileDescriptor> {
        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, AssetFileDescriptor> mo10692a(MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m10721a(Uri.class, AssetFileDescriptor.class));
        }
    }
}
