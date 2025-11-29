package com.bumptech.glide.load.p144b;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.p142a.DataFetcher;
import com.bumptech.glide.load.p144b.ModelLoader;
import com.bumptech.glide.p141d.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.b.b */
/* loaded from: classes.dex */
public class ByteArrayLoader<Data> implements ModelLoader<byte[], Data> {

    /* renamed from: a */
    private final AbstractC2074b<Data> f13302a;

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.b.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC2074b<Data> {
        /* renamed from: a */
        Class<Data> mo28371a();

        /* renamed from: b */
        Data mo28369b(byte[] bArr);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo11770a(@NonNull byte[] bArr) {
        return true;
    }

    public ByteArrayLoader(AbstractC2074b<Data> bVar) {
        this.f13302a = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ModelLoader.C2098a<Data> mo11769a(@NonNull byte[] bArr, int i, int i2, @NonNull Options fVar) {
        return new ModelLoader.C2098a<>(new ObjectKey(bArr), new C2075c(bArr, this.f13302a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.b.b$c */
    /* loaded from: classes.dex */
    public static class C2075c<Data> implements DataFetcher<Data> {

        /* renamed from: a */
        private final byte[] f13304a;

        /* renamed from: b */
        private final AbstractC2074b<Data> f13305b;

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: b */
        public void mo11775b() {
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: c */
        public void mo11774c() {
        }

        C2075c(byte[] bArr, AbstractC2074b<Data> bVar) {
            this.f13304a = bArr;
            this.f13305b = bVar;
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        /* renamed from: a */
        public void mo11776a(@NonNull Priority priority, @NonNull DataFetcher.AbstractC2044a<? super Data> aVar) {
            aVar.mo27925a((DataFetcher.AbstractC2044a<? super Data>) ((Data) this.f13305b.mo28369b(this.f13304a)));
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: a */
        public Class<Data> mo11777a() {
            return this.f13305b.mo28371a();
        }

        @Override // com.bumptech.glide.load.p142a.DataFetcher
        @NonNull
        /* renamed from: d */
        public DataSource mo11773d() {
            return DataSource.LOCAL;
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.b.b$a */
    /* loaded from: classes.dex */
    public static class C2072a implements ModelLoaderFactory<byte[], ByteBuffer> {
        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<byte[], ByteBuffer> mo11767a(@NonNull MultiModelLoaderFactory rVar) {
            return new ByteArrayLoader(new AbstractC2074b<ByteBuffer>() { // from class: com.bumptech.glide.load.b.b.a.1
                /* renamed from: a */
                public ByteBuffer mo28369b(byte[] bArr) {
                    return ByteBuffer.wrap(bArr);
                }

                @Override // com.bumptech.glide.load.p144b.ByteArrayLoader.AbstractC2074b
                /* renamed from: a */
                public Class<ByteBuffer> mo28371a() {
                    return ByteBuffer.class;
                }
            });
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.b.b$d */
    /* loaded from: classes.dex */
    public static class C2076d implements ModelLoaderFactory<byte[], InputStream> {
        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        /* renamed from: a */
        public void mo11768a() {
        }

        @Override // com.bumptech.glide.load.p144b.ModelLoaderFactory
        @NonNull
        /* renamed from: a */
        public ModelLoader<byte[], InputStream> mo11767a(@NonNull MultiModelLoaderFactory rVar) {
            return new ByteArrayLoader(new AbstractC2074b<InputStream>() { // from class: com.bumptech.glide.load.b.b.d.1
                /* renamed from: a */
                public InputStream mo28369b(byte[] bArr) {
                    return new ByteArrayInputStream(bArr);
                }

                @Override // com.bumptech.glide.load.p144b.ByteArrayLoader.AbstractC2074b
                /* renamed from: a */
                public Class<InputStream> mo28371a() {
                    return InputStream.class;
                }
            });
        }
    }
}
