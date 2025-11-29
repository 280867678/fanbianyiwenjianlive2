package com.bumptech.glide.load.p144b;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p144b.ModelLoader;
import java.io.File;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.u */
/* loaded from: classes.dex */
public class StringLoader<Data> implements ModelLoader<String, Data> {

    /* renamed from: a */
    private final ModelLoader<Uri, Data> f13389a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull String str) {
        return true;
    }

    public StringLoader(ModelLoader<Uri, Data> nVar) {
        this.f13389a = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<Data> mo11769a(@NonNull String str, int i, int i2, @NonNull Options fVar) {
        Uri b = m28287b(str);
        if (b == null || !this.f13389a.mo11770a(b)) {
            return null;
        }
        return this.f13389a.mo11769a(b, i, i2, fVar);
    }

    @Nullable
    /* renamed from: b */
    private static Uri m28287b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m28286c(str);
        }
        Uri parse = Uri.parse(str);
        return parse.getScheme() == null ? m28286c(str) : parse;
    }

    /* renamed from: c */
    private static Uri m28286c(String str) {
        return Uri.fromFile(new File(str));
    }

    /* compiled from: StringLoader.java */
    /* renamed from: com.bumptech.glide.load.b.u$c */
    /* loaded from: classes.dex */
    public static class C2111c implements ModelLoaderFactory<String, InputStream> {
        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<String, InputStream> mo11767a(@NonNull MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m28299b(Uri.class, InputStream.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: com.bumptech.glide.load.b.u$b */
    /* loaded from: classes.dex */
    public static class C2110b implements ModelLoaderFactory<String, ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<String, ParcelFileDescriptor> mo11767a(@NonNull MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m28299b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: com.bumptech.glide.load.b.u$a */
    /* loaded from: classes.dex */
    public static final class C2109a implements ModelLoaderFactory<String, AssetFileDescriptor> {
        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, AssetFileDescriptor> mo11767a(@NonNull MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m28299b(Uri.class, AssetFileDescriptor.class));
        }
    }
}
