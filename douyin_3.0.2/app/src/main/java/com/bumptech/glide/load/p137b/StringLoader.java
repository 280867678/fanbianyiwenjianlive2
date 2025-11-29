package com.bumptech.glide.load.p137b;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p137b.ModelLoader;
import java.io.File;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.b.u */
/* loaded from: classes.dex */
public class StringLoader<Data> implements ModelLoader<String, Data> {

    /* renamed from: a */
    private final ModelLoader<Uri, Data> f11645a;

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull String str) {
        return true;
    }

    public StringLoader(ModelLoader<Uri, Data> nVar) {
        this.f11645a = nVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<Data> mo9389a(@NonNull String str, int i, int i2, @NonNull Options fVar) {
        Uri b = m25154b(str);
        if (b == null || !this.f11645a.mo9390a(b)) {
            return null;
        }
        return this.f11645a.mo9389a(b, i, i2, fVar);
    }

    @Nullable
    /* renamed from: b */
    private static Uri m25154b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m25153c(str);
        }
        Uri parse = Uri.parse(str);
        return parse.getScheme() == null ? m25153c(str) : parse;
    }

    /* renamed from: c */
    private static Uri m25153c(String str) {
        return Uri.fromFile(new File(str));
    }

    /* compiled from: StringLoader.java */
    /* renamed from: com.bumptech.glide.load.b.u$c */
    /* loaded from: classes.dex */
    public static class C1827c implements ModelLoaderFactory<String, InputStream> {
        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<String, InputStream> mo9387a(@NonNull MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m25166b(Uri.class, InputStream.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: com.bumptech.glide.load.b.u$b */
    /* loaded from: classes.dex */
    public static class C1826b implements ModelLoaderFactory<String, ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<String, ParcelFileDescriptor> mo9387a(@NonNull MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m25166b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* compiled from: StringLoader.java */
    /* renamed from: com.bumptech.glide.load.b.u$a */
    /* loaded from: classes.dex */
    public static final class C1825a implements ModelLoaderFactory<String, AssetFileDescriptor> {
        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<String, AssetFileDescriptor> mo9387a(@NonNull MultiModelLoaderFactory rVar) {
            return new StringLoader(rVar.m25166b(Uri.class, AssetFileDescriptor.class));
        }
    }
}
