package d.b.a.q.q;

import a.b.a.g0;
import d.b.a.i;
import d.b.a.q.k;
import d.b.a.q.o.d;
import d.b.a.q.q.n;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: ByteArrayLoader.java */
/* loaded from: classes.dex */
public class b<Data> implements n<byte[], Data> {

    /* renamed from: a  reason: collision with root package name */
    private final AbstractC0176b<Data> f6819a;

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class a implements o<byte[], ByteBuffer> {

        /* compiled from: ByteArrayLoader.java */
        /* renamed from: d.b.a.q.q.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0175a implements AbstractC0176b<ByteBuffer> {
            C0175a() {
            }

            @Override // d.b.a.q.q.b.AbstractC0176b
            public ByteBuffer a(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }

            @Override // d.b.a.q.q.b.AbstractC0176b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<byte[], ByteBuffer> a(@g0 r rVar) {
            return new b(new C0175a());
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    /* compiled from: ByteArrayLoader.java */
    /* renamed from: d.b.a.q.q.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0176b<Data> {
        Class<Data> a();

        Data a(byte[] bArr);
    }

    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class d implements o<byte[], InputStream> {

        /* compiled from: ByteArrayLoader.java */
        /* loaded from: classes.dex */
        class a implements AbstractC0176b<InputStream> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // d.b.a.q.q.b.AbstractC0176b
            public InputStream a(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }

            @Override // d.b.a.q.q.b.AbstractC0176b
            public Class<InputStream> a() {
                return InputStream.class;
            }
        }

        @Override // d.b.a.q.q.o
        @g0
        public n<byte[], InputStream> a(@g0 r rVar) {
            return new b(new a());
        }

        @Override // d.b.a.q.q.o
        public void a() {
        }
    }

    public b(AbstractC0176b<Data> bVar) {
        this.f6819a = bVar;
    }

    public boolean a(@g0 byte[] bArr) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ByteArrayLoader.java */
    /* loaded from: classes.dex */
    public static class c<Data> implements d.b.a.q.o.d<Data> {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f6821a;

        /* renamed from: b  reason: collision with root package name */
        private final AbstractC0176b<Data> f6822b;

        c(byte[] bArr, AbstractC0176b<Data> bVar) {
            this.f6821a = bArr;
            this.f6822b = bVar;
        }

        @Override // d.b.a.q.o.d
        public void a(@g0 i iVar, @g0 d.a<? super Data> aVar) {
            aVar.a((d.a<? super Data>) ((Data) this.f6822b.a(this.f6821a)));
        }

        @Override // d.b.a.q.o.d
        public void b() {
        }

        @Override // d.b.a.q.o.d
        @g0
        public d.b.a.q.a c() {
            return d.b.a.q.a.LOCAL;
        }

        @Override // d.b.a.q.o.d
        public void cancel() {
        }

        @Override // d.b.a.q.o.d
        @g0
        public Class<Data> a() {
            return this.f6822b.a();
        }
    }

    public n.a<Data> a(@g0 byte[] bArr, int i2, int i3, @g0 k kVar) {
        return new n.a<>(new d.b.a.v.d(bArr), new c(bArr, this.f6819a));
    }
}
