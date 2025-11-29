package com.bumptech.glide.load.p137b;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p135a.DataFetcher;
import com.bumptech.glide.load.p137b.ModelLoader;
import com.bumptech.glide.p134d.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.b.b */
/* loaded from: classes.dex */
public class ByteArrayLoader<Data> implements ModelLoader<byte[], Data> {

    /* renamed from: a */
    private final AbstractC1790b<Data> f11558a;

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.b.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC1790b<Data> {
        /* renamed from: a */
        Class<Data> mo25238a();

        /* renamed from: b */
        Data mo25236b(byte[] bArr);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo9390a(@NonNull byte[] bArr) {
        return true;
    }

    public ByteArrayLoader(AbstractC1790b<Data> bVar) {
        this.f11558a = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C1814a<Data> mo9389a(@NonNull byte[] bArr, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C1814a<>(new ObjectKey(bArr), new C1791c(bArr, this.f11558a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.b.b$c */
    /* loaded from: classes.dex */
    public static class C1791c<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        private final byte[] f11560a;

        /* renamed from: b */
        private final AbstractC1790b<Data> f11561b;

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: b */
        public void mo9395b() {
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: c */
        public void mo9394c() {
        }

        C1791c(byte[] bArr, AbstractC1790b<Data> bVar) {
            this.f11560a = bArr;
            this.f11561b = bVar;
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        /* renamed from: a */
        public void mo9396a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC1760a<? super Data> aVar) {
            aVar.mo24792a((DataFetcher.AbstractC1760a<? super Data>) ((Data) this.f11561b.mo25236b(this.f11560a)));
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo9397a() {
            return this.f11561b.mo25238a();
        }

        @Override // com.bumptech.glide.load.p135a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo9393d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.b.b$a */
    /* loaded from: classes.dex */
    public static class C1788a implements ModelLoaderFactory<byte[], ByteBuffer> {
        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<byte[], ByteBuffer> mo9387a(@NonNull MultiModelLoaderFactory rVar) {
            return new ByteArrayLoader(new AbstractC1790b<ByteBuffer>() { // from class: com.bumptech.glide.load.b.b.a.1
                /* renamed from: a */
                public ByteBuffer mo25236b(byte[] bArr) {
                    return ByteBuffer.wrap(bArr);
                }

                @Override // com.bumptech.glide.load.p137b.ByteArrayLoader.AbstractC1790b
                /* renamed from: a */
                public Class<ByteBuffer> mo25238a() {
                    return ByteBuffer.class;
                }
            });
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.b.b$d */
    /* loaded from: classes.dex */
    public static class C1792d implements ModelLoaderFactory<byte[], InputStream> {
        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        /* renamed from: a */
        public void mo9388a() {
        }

        @Override // com.bumptech.glide.load.p137b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<byte[], InputStream> mo9387a(@NonNull MultiModelLoaderFactory rVar) {
            return new ByteArrayLoader(new AbstractC1790b<InputStream>() { // from class: com.bumptech.glide.load.b.b.d.1
                /* renamed from: a */
                public InputStream mo25236b(byte[] bArr) {
                    return new ByteArrayInputStream(bArr);
                }

                @Override // com.bumptech.glide.load.p137b.ByteArrayLoader.AbstractC1790b
                /* renamed from: a */
                public Class<InputStream> mo25238a() {
                    return InputStream.class;
                }
            });
        }
    }
}
