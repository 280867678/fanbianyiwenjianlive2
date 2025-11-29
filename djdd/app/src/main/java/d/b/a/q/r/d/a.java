package d.b.a.q.r.d;

import a.b.a.g0;
import d.b.a.q.o.e;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferRewinder.java */
/* loaded from: classes.dex */
public class a implements e<ByteBuffer> {

    /* renamed from: a  reason: collision with root package name */
    private final ByteBuffer f7018a;

    /* compiled from: ByteBufferRewinder.java */
    /* renamed from: d.b.a.q.r.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0178a implements e.a<ByteBuffer> {
        @g0
        public e<ByteBuffer> a(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }

        @Override // d.b.a.q.o.e.a
        @g0
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f7018a = byteBuffer;
    }

    @Override // d.b.a.q.o.e
    public void b() {
    }

    @Override // d.b.a.q.o.e
    @g0
    public ByteBuffer a() {
        this.f7018a.position(0);
        return this.f7018a;
    }
}
