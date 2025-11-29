package com.bumptech.glide.load.k;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.n.e;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: ByteArrayLoader.java */
/* loaded from: classes.dex */
public class b<Data> implements n<byte[], Data> {

    /* renamed from: a  reason: collision with root package name */
    private final AbstractC0151b<Data> f3933a;

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<byte[], ByteBuffer> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: com.bumptech.glide.load.k.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0150a implements AbstractC0151b<ByteBuffer> {
            C0150a() {
            }

            @Override // com.bumptech.glide.load.k.b.AbstractC0151b
            public ByteBuffer a(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }

            @Override // com.bumptech.glide.load.k.b.AbstractC0151b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<byte[], ByteBuffer> a(@NonNull r rVar) {
            return new b(new C0150a());
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: com.bumptech.glide.load.k.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0151b<Data> {
        Class<Data> a();

        Data a(byte[] bArr);
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class d implements o<byte[], InputStream> {

        /* compiled from: ByteArrayLoader.java */
        /* loaded from: classes.dex */
        class a implements AbstractC0151b<InputStream> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bumptech.glide.load.k.b.AbstractC0151b
            public InputStream a(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }

            @Override // com.bumptech.glide.load.k.b.AbstractC0151b
            public Class<InputStream> a() {
                return InputStream.class;
            }
        }

        @Override // com.bumptech.glide.load.k.o
        @NonNull
        public n<byte[], InputStream> a(@NonNull r rVar) {
            return new b(new a());
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }
    }

    public b(AbstractC0151b<Data> bVar) {
        this.f3933a = bVar;
    }

    public boolean a(@NonNull byte[] bArr) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class c<Data> implements com.bumptech.glide.load.j.d<Data> {
        private final byte[] o0;
        private final AbstractC0151b<Data> p0;

        c(byte[] bArr, AbstractC0151b<Data> bVar) {
            this.o0 = bArr;
            this.p0 = bVar;
        }

        @Override // com.bumptech.glide.load.j.d
        public void a(@NonNull Priority priority, @NonNull d.a<? super Data> aVar) {
            aVar.a((d.a<? super Data>) ((Data) this.p0.a(this.o0)));
        }

        @Override // com.bumptech.glide.load.j.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public DataSource c() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.j.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.j.d
        @NonNull
        public Class<Data> a() {
            return this.p0.a();
        }
    }

    public n.a<Data> a(@NonNull byte[] bArr, int i, int i2, @NonNull f fVar) {
        return new n.a<>(new e(bArr), new c(bArr, this.f3933a));
    }
}
