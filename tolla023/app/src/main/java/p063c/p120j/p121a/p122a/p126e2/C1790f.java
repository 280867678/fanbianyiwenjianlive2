package p063c.p120j.p121a.p122a.p126e2;

import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* renamed from: c.j.a.a.e2.f */
/* loaded from: classes.dex */
public class C1790f extends AbstractC1783a {

    /* renamed from: b */
    public final C1784b f7756b;

    /* renamed from: c */
    public ByteBuffer f7757c;

    /* renamed from: d */
    public boolean f7758d;

    /* renamed from: e */
    public long f7759e;

    /* renamed from: f */
    public ByteBuffer f7760f;

    /* renamed from: g */
    private final int f7761g;

    /* renamed from: h */
    private final int f7762h;

    /* renamed from: c.j.a.a.e2.f$a */
    /* loaded from: classes.dex */
    public static final class C1791a extends IllegalStateException {

        /* renamed from: a */
        public final int f7763a;

        /* renamed from: b */
        public final int f7764b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1791a(int i, int i2) {
            super(r0.toString());
            StringBuilder sb = new StringBuilder(44);
            sb.append("Buffer too small (");
            sb.append(i);
            sb.append(" < ");
            sb.append(i2);
            sb.append(")");
            this.f7763a = i;
            this.f7764b = i2;
        }
    }

    public C1790f(int i) {
        this(i, 0);
    }

    public C1790f(int i, int i2) {
        this.f7756b = new C1784b();
        this.f7761g = i;
        this.f7762h = i2;
    }

    /* renamed from: n */
    private ByteBuffer m20839n(int i) {
        int i2 = this.f7761g;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f7757c;
        throw new C1791a(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    /* renamed from: s */
    public static C1790f m20834s() {
        return new C1790f(0);
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1783a
    /* renamed from: f */
    public void mo19120f() {
        super.mo19120f();
        ByteBuffer byteBuffer = this.f7757c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f7760f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f7758d = false;
    }

    @EnsuresNonNull({"data"})
    /* renamed from: o */
    public void m20838o(int i) {
        int i2 = i + this.f7762h;
        ByteBuffer byteBuffer = this.f7757c;
        if (byteBuffer == null) {
            this.f7757c = m20839n(i2);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i3 = i2 + position;
        if (capacity >= i3) {
            this.f7757c = byteBuffer;
            return;
        }
        ByteBuffer m20839n = m20839n(i3);
        m20839n.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            m20839n.put(byteBuffer);
        }
        this.f7757c = m20839n;
    }

    /* renamed from: p */
    public final void m20837p() {
        ByteBuffer byteBuffer = this.f7757c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f7760f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* renamed from: q */
    public final boolean m20836q() {
        return m20853h(1073741824);
    }

    /* renamed from: r */
    public final boolean m20835r() {
        return this.f7757c == null && this.f7761g == 0;
    }

    @EnsuresNonNull({"supplementalData"})
    /* renamed from: t */
    public void m20833t(int i) {
        ByteBuffer byteBuffer = this.f7760f;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f7760f = ByteBuffer.allocate(i);
        } else {
            this.f7760f.clear();
        }
    }
}
