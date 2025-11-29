package tencent.p429n2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import tencent.p085c2.Priority;
import tencent.p086c3.ObjectKey;
import tencent.p118d3.ByteBufferUtil;
import tencent.p212g2.DataSource;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.d */
/* loaded from: classes.dex */
public class ByteBufferFileLoader implements ModelLoader<File, ByteBuffer> {

    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: tencent.n2.d$a */
    /* loaded from: classes.dex */
    public static final class C3344a implements DataFetcher<ByteBuffer> {

        /* renamed from: a */
        public final File f14187a;

        public C3344a(File file) {
            this.f14187a = file;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: a */
        public Class<ByteBuffer> mo102a() {
            return ByteBuffer.class;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: b */
        public void mo101b() {
        }

        @Override // tencent.p243h2.DataFetcher
        public void cancel() {
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: e */
        public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super ByteBuffer> aVar) {
            try {
                aVar.mo6886d(ByteBufferUtil.m9266a(this.f14187a));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                }
                aVar.mo6887c(e);
            }
        }

        @Override // tencent.p243h2.DataFetcher
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: tencent.n2.d$b */
    /* loaded from: classes.dex */
    public static class C3345b implements ModelLoaderFactory<File, ByteBuffer> {
        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<File, ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new ByteBufferFileLoader();
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a<ByteBuffer> mo99a(File file, int i, int i2, Options oVar) {
        File file2 = file;
        return new ModelLoader.C3364a<>(new ObjectKey(file2), new C3344a(file2));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo98b(File file) {
        return true;
    }
}
