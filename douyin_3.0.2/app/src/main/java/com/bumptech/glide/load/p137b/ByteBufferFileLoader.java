package com.bumptech.glide.load.p137b;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.p134d.ObjectKey;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.b.d */
/* loaded from: classes.dex */
public class ByteBufferFileLoader implements ModelLoader<File, ByteBuffer> {

    /* renamed from: a */
    private static final String f11564a = "ByteBufferFileLoader";

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull File file) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<ByteBuffer> mo9389a(@NonNull File file, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C1814a<>(new ObjectKey(file), new C1794a(file));
    }

    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.d$b */
    /* loaded from: classes.dex */
    public static class C1795b implements ModelLoaderFactory<File, ByteBuffer> {
        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<File, ByteBuffer> mo9387a(@NonNull MultiModelLoaderFactory rVar) {
            return new ByteBufferFileLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: com.bumptech.glide.load.b.d$a */
    /* loaded from: classes.dex */
    public static final class C1794a implements DataFetcher<ByteBuffer> {

        /* renamed from: a */
        private final File f11565a;

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: b */
        public void mo9395b() {
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: c */
        public void mo9394c() {
        }

        C1794a(File file) {
            this.f11565a = file;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: a */
        public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super ByteBuffer> aVar) {
            try {
                aVar.mo24792a((DataFetcher.AbstractC1760a<? super ByteBuffer>) ByteBufferUtil.m24253a(this.f11565a));
            } catch (IOException e) {
                if (Log.isLoggable(ByteBufferFileLoader.f11564a, 3)) {
                    Log.d(ByteBufferFileLoader.f11564a, "Failed to obtain ByteBuffer for file", e);
                }
                aVar.mo24793a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo9397a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo9393d() {
            return DataSource.LOCAL;
        }
    }
}
