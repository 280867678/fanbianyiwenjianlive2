package com.bumptech.glide.load.p250c;

import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p240f.ObjectKey;
import com.bumptech.glide.p241g.ByteBufferUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.c.d */
/* loaded from: classes.dex */
public class ByteBufferFileLoader implements ModelLoader<File, ByteBuffer> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(File file) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<ByteBuffer> mo10693a(File file, int i, int i2, Options jVar) {
        return new ModelLoader.C2845a<>(new ObjectKey(file), new C2824a(file));
    }

    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: com.bumptech.glide.load.c.d$b */
    /* loaded from: classes.dex */
    public static class C2825b implements ModelLoaderFactory<File, ByteBuffer> {
        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<File, ByteBuffer> mo10692a(MultiModelLoaderFactory rVar) {
            return new ByteBufferFileLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: com.bumptech.glide.load.c.d$a */
    /* loaded from: classes.dex */
    public static final class C2824a implements DataFetcher<ByteBuffer> {

        /* renamed from: a */
        private final File f14109a;

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: b */
        public void mo10702b() {
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: c */
        public void mo10701c() {
        }

        C2824a(File file) {
            this.f14109a = file;
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super ByteBuffer> aVar) {
            try {
                aVar.mo10726a((DataFetcher.AbstractC2739a<? super ByteBuffer>) ByteBufferUtil.m11260a(this.f14109a));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                aVar.mo10727a((Exception) e);
            }
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public Class<ByteBuffer> mo10704a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: d */
        public DataSource mo10700d() {
            return DataSource.LOCAL;
        }
    }
}
