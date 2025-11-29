package d.b.a.q.o;

import a.b.a.g0;
import d.b.a.q.o.e;
import d.b.a.q.p.z.b;
import d.b.a.q.r.c.u;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: InputStreamRewinder.java */
/* loaded from: classes.dex */
public final class k implements e<InputStream> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f6446b = 5242880;

    /* renamed from: a  reason: collision with root package name */
    private final u f6447a;

    /* compiled from: InputStreamRewinder.java */
    /* loaded from: classes.dex */
    public static final class a implements e.a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final b f6448a;

        public a(b bVar) {
            this.f6448a = bVar;
        }

        @g0
        public e<InputStream> a(InputStream inputStream) {
            return new k(inputStream, this.f6448a);
        }

        @Override // d.b.a.q.o.e.a
        @g0
        public Class<InputStream> a() {
            return InputStream.class;
        }
    }

    k(InputStream inputStream, b bVar) {
        this.f6447a = new u(inputStream, bVar);
        this.f6447a.mark(f6446b);
    }

    @Override // d.b.a.q.o.e
    public void b() {
        this.f6447a.A();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.q.o.e
    @g0
    public InputStream a() throws IOException {
        this.f6447a.reset();
        return this.f6447a;
    }
}
