package com.bumptech.glide.load.p144b;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.p141d.ObjectKey;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.b.d */
/* loaded from: classes.dex */
public class ByteBufferFileLoader implements ModelLoader<File, ByteBuffer> {

    /* renamed from: a */
    private static final String f13308a = "ByteBufferFileLoader";

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull File file) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<ByteBuffer> mo11769a(@NonNull File file, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C2098a<>(new ObjectKey(file), new C2078a(file));
    }

    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.d$b */
    /* loaded from: classes.dex */
    public static class C2079b implements ModelLoaderFactory<File, ByteBuffer> {
        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<File, ByteBuffer> mo11767a(@NonNull MultiModelLoaderFactory rVar) {
            return new ByteBufferFileLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.d$a */
    /* loaded from: classes.dex */
    public static final class C2078a implements DataFetcher<ByteBuffer> {

        /* renamed from: a */
        private final File f13309a;

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: b */
        public void mo11775b() {
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: c */
        public void mo11774c() {
        }

        C2078a(File file) {
            this.f13309a = file;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: a */
        public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super ByteBuffer> aVar) {
            try {
                aVar.mo27925a((DataFetcher.AbstractC2044a<? super ByteBuffer>) ByteBufferUtil.m27386a(this.f13309a));
            } catch (IOException e) {
                if (Log.isLoggable(ByteBufferFileLoader.f13308a, 3)) {
                    Log.d(ByteBufferFileLoader.f13308a, "Failed to obtain ByteBuffer for file", e);
                }
                aVar.mo27926a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo11777a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo11773d() {
            return DataSource.LOCAL;
        }
    }
}
