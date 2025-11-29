package tencent.p429n2;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import tencent.p085c2.Priority;
import tencent.p086c3.ObjectKey;
import tencent.p212g2.DataSource;
import tencent.p212g2.Options;
import tencent.p243h2.DataFetcher;
import tencent.p429n2.ModelLoader;

/* renamed from: tencent.n2.b */
/* loaded from: classes.dex */
public class ByteArrayLoader<Data> implements ModelLoader<byte[], Data> {

    /* renamed from: a */
    public final AbstractC3340b<Data> f14184a;

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: tencent.n2.b$a */
    /* loaded from: classes.dex */
    public static class C3338a implements ModelLoaderFactory<byte[], ByteBuffer> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: tencent.n2.b$a$a */
        /* loaded from: classes.dex */
        public class C3339a implements AbstractC3340b<ByteBuffer> {
            public C3339a(C3338a aVar) {
            }

            @Override // tencent.p429n2.ByteArrayLoader.AbstractC3340b
            /* renamed from: a */
            public Class<ByteBuffer> mo6902a() {
                return ByteBuffer.class;
            }

            @Override // tencent.p429n2.ByteArrayLoader.AbstractC3340b
            /* renamed from: b */
            public ByteBuffer mo6901b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<byte[], ByteBuffer> mo97b(MultiModelLoaderFactory rVar) {
            return new ByteArrayLoader(new C3339a(this));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: tencent.n2.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC3340b<Data> {
        /* renamed from: a */
        Class<Data> mo6902a();

        /* renamed from: b */
        Data mo6901b(byte[] bArr);
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: tencent.n2.b$c */
    /* loaded from: classes.dex */
    public static class C3341c<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        public final byte[] f14185a;

        /* renamed from: b */
        public final AbstractC3340b<Data> f14186b;

        public C3341c(byte[] bArr, AbstractC3340b<Data> bVar) {
            this.f14185a = bArr;
            this.f14186b = bVar;
        }

        @Override // tencent.p243h2.DataFetcher
        /* renamed from: a */
        public Class<Data> mo102a() {
            return this.f14186b.mo6902a();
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
        public void mo100e(Priority gVar, DataFetcher.AbstractC2222a<? super Data> aVar) {
            aVar.mo6886d((Data) this.f14186b.mo6901b(this.f14185a));
        }

        @Override // tencent.p243h2.DataFetcher
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: tencent.n2.b$d */
    /* loaded from: classes.dex */
    public static class C3342d implements ModelLoaderFactory<byte[], InputStream> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: tencent.n2.b$d$a */
        /* loaded from: classes.dex */
        public class C3343a implements AbstractC3340b<InputStream> {
            public C3343a(C3342d dVar) {
            }

            @Override // tencent.p429n2.ByteArrayLoader.AbstractC3340b
            /* renamed from: a */
            public Class<InputStream> mo6902a() {
                return InputStream.class;
            }

            @Override // tencent.p429n2.ByteArrayLoader.AbstractC3340b
            /* renamed from: b */
            public InputStream mo6901b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: b */
        public ModelLoader<byte[], InputStream> mo97b(MultiModelLoaderFactory rVar) {
            return new ByteArrayLoader(new C3343a(this));
        }

        @Override // tencent.p429n2.ModelLoaderFactory
        /* renamed from: c */
        public void mo96c() {
        }
    }

    public ByteArrayLoader(AbstractC3340b<Data> bVar) {
        this.f14184a = bVar;
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: a */
    public ModelLoader.C3364a mo99a(byte[] bArr, int i, int i2, Options oVar) {
        byte[] bArr2 = bArr;
        return new ModelLoader.C3364a(new ObjectKey(bArr2), new C3341c(bArr2, this.f14184a));
    }

    @Override // tencent.p429n2.ModelLoader
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo98b(byte[] bArr) {
        return true;
    }
}
