package com.bumptech.glide.load.p250c;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p243a.DataFetcher;
import com.bumptech.glide.load.p250c.ModelLoader;
import com.bumptech.glide.p240f.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.c.b */
/* loaded from: classes.dex */
public class ByteArrayLoader<Data> implements ModelLoader<byte[], Data> {

    /* renamed from: a */
    private final AbstractC2820b<Data> f14104a;

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.c.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC2820b<Data> {
        /* renamed from: a */
        Class<Data> mo10777a();

        /* renamed from: b */
        Data mo10775b(byte[] bArr);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10694a(byte[] bArr) {
        return true;
    }

    public ByteArrayLoader(AbstractC2820b<Data> bVar) {
        this.f14104a = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2845a<Data> mo10693a(byte[] bArr, int i, int i2, Options jVar) {
        return new ModelLoader.C2845a<>(new ObjectKey(bArr), new C2821c(bArr, this.f14104a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.c.b$c */
    /* loaded from: classes.dex */
    public static class C2821c<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        private final byte[] f14106a;

        /* renamed from: b */
        private final AbstractC2820b<Data> f14107b;

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: b */
        public void mo10702b() {
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: c */
        public void mo10701c() {
        }

        C2821c(byte[] bArr, AbstractC2820b<Data> bVar) {
            this.f14106a = bArr;
            this.f14107b = bVar;
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public void mo10703a(Priority gVar, DataFetcher.AbstractC2739a<? super Data> aVar) {
            aVar.mo10726a((DataFetcher.AbstractC2739a<? super Data>) ((Data) this.f14107b.mo10775b(this.f14106a)));
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: a */
        public Class<Data> mo10704a() {
            return this.f14107b.mo10777a();
        }

        @Override // com.bumptech.glide.load.p243a.DataFetcher
        /* renamed from: d */
        public DataSource mo10700d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.c.b$a */
    /* loaded from: classes.dex */
    public static class C2818a implements ModelLoaderFactory<byte[], ByteBuffer> {
        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<byte[], ByteBuffer> mo10692a(MultiModelLoaderFactory rVar) {
            return new ByteArrayLoader(new AbstractC2820b<ByteBuffer>() { // from class: com.bumptech.glide.load.c.b.a.1
                /* renamed from: a */
                public ByteBuffer mo10775b(byte[] bArr) {
                    return ByteBuffer.wrap(bArr);
                }

                @Override // com.bumptech.glide.load.p250c.ByteArrayLoader.AbstractC2820b
                /* renamed from: a */
                public Class<ByteBuffer> mo10777a() {
                    return ByteBuffer.class;
                }
            });
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.c.b$d */
    /* loaded from: classes.dex */
    public static class C2822d implements ModelLoaderFactory<byte[], InputStream> {
        @Override // com.bumptech.glide.load.p250c.ModelLoaderFactory
        /* renamed from: a */
        public ModelLoader<byte[], InputStream> mo10692a(MultiModelLoaderFactory rVar) {
            return new ByteArrayLoader(new AbstractC2820b<InputStream>() { // from class: com.bumptech.glide.load.c.b.d.1
                /* renamed from: a */
                public InputStream mo10775b(byte[] bArr) {
                    return new ByteArrayInputStream(bArr);
                }

                @Override // com.bumptech.glide.load.p250c.ByteArrayLoader.AbstractC2820b
                /* renamed from: a */
                public Class<InputStream> mo10777a() {
                    return InputStream.class;
                }
            });
        }
    }
}
