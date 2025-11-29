package p063c.p118i.p119a.p120a.p124e2;

import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* renamed from: c.i.a.a.e2.f */
/* loaded from: classes.dex */
public class C1766f extends AbstractC1759a {

    /* renamed from: b */
    public final C1760b f7728b;

    /* renamed from: c */
    public ByteBuffer f7729c;

    /* renamed from: d */
    public boolean f7730d;

    /* renamed from: e */
    public long f7731e;

    /* renamed from: f */
    public ByteBuffer f7732f;

    /* renamed from: g */
    private final int f7733g;

    /* renamed from: h */
    private final int f7734h;

    /* renamed from: c.i.a.a.e2.f$a */
    /* loaded from: classes.dex */
    public static final class C1767a extends IllegalStateException {

        /* renamed from: a */
        public final int f7735a;

        /* renamed from: b */
        public final int f7736b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1767a(int i, int i2) {
            super(r0.toString());
            StringBuilder sb = new StringBuilder(44);
            sb.append("Buffer too small (");
            sb.append(i);
            sb.append(" < ");
            sb.append(i2);
            sb.append(")");
            this.f7735a = i;
            this.f7736b = i2;
        }
    }

    public C1766f(int i) {
        this(i, 0);
    }

    public C1766f(int i, int i2) {
        this.f7728b = new C1760b();
        this.f7733g = i;
        this.f7734h = i2;
    }

    /* renamed from: n */
    private ByteBuffer m19832n(int i) {
        int i2 = this.f7733g;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f7729c;
        throw new C1767a(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    /* renamed from: s */
    public static C1766f m19827s() {
        return new C1766f(0);
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1759a
    /* renamed from: f */
    public void mo18113f() {
        super.mo18113f();
        ByteBuffer byteBuffer = this.f7729c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f7732f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f7730d = false;
    }

    @EnsuresNonNull({"data"})
    /* renamed from: o */
    public void m19831o(int i) {
        int i2 = i + this.f7734h;
        ByteBuffer byteBuffer = this.f7729c;
        if (byteBuffer == null) {
            this.f7729c = m19832n(i2);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i3 = i2 + position;
        if (capacity >= i3) {
            this.f7729c = byteBuffer;
            return;
        }
        ByteBuffer m19832n = m19832n(i3);
        m19832n.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            m19832n.put(byteBuffer);
        }
        this.f7729c = m19832n;
    }

    /* renamed from: p */
    public final void m19830p() {
        ByteBuffer byteBuffer = this.f7729c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f7732f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* renamed from: q */
    public final boolean m19829q() {
        return m19846h(1073741824);
    }

    /* renamed from: r */
    public final boolean m19828r() {
        return this.f7729c == null && this.f7733g == 0;
    }

    @EnsuresNonNull({"supplementalData"})
    /* renamed from: t */
    public void m19826t(int i) {
        ByteBuffer byteBuffer = this.f7732f;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f7732f = ByteBuffer.allocate(i);
        } else {
            this.f7732f.clear();
        }
    }
}
