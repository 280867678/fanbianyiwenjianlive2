package p063c.p118i.p119a.p120a.p124e2;

import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* renamed from: c.i.a.a.e2.f */
/* loaded from: classes.dex */
public class C1748f extends AbstractC1741a {

    /* renamed from: b */
    public final C1742b f7722b;

    /* renamed from: c */
    public ByteBuffer f7723c;

    /* renamed from: d */
    public boolean f7724d;

    /* renamed from: e */
    public long f7725e;

    /* renamed from: f */
    public ByteBuffer f7726f;

    /* renamed from: g */
    private final int f7727g;

    /* renamed from: h */
    private final int f7728h;

    /* renamed from: c.i.a.a.e2.f$a */
    /* loaded from: classes.dex */
    public static final class C1749a extends IllegalStateException {

        /* renamed from: a */
        public final int f7729a;

        /* renamed from: b */
        public final int f7730b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C1749a(int i, int i2) {
            super(r0.toString());
            StringBuilder sb = new StringBuilder(44);
            sb.append("Buffer too small (");
            sb.append(i);
            sb.append(" < ");
            sb.append(i2);
            sb.append(")");
            this.f7729a = i;
            this.f7730b = i2;
        }
    }

    public C1748f(int i) {
        this(i, 0);
    }

    public C1748f(int i, int i2) {
        this.f7722b = new C1742b();
        this.f7727g = i;
        this.f7728h = i2;
    }

    /* renamed from: n */
    private ByteBuffer m8465n(int i) {
        int i2 = this.f7727g;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f7723c;
        throw new C1749a(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    /* renamed from: s */
    public static C1748f m8466s() {
        return new C1748f(0);
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1741a
    /* renamed from: f */
    public void mo7377f() {
        super.mo7377f();
        ByteBuffer byteBuffer = this.f7723c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f7726f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f7724d = false;
    }

    @EnsuresNonNull({"data"})
    /* renamed from: o */
    public void mo7395o(int i) {
        int i2 = i + this.f7728h;
        ByteBuffer byteBuffer = this.f7723c;
        if (byteBuffer == null) {
            this.f7723c = m8465n(i2);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i3 = i2 + position;
        if (capacity >= i3) {
            this.f7723c = byteBuffer;
            return;
        }
        ByteBuffer m8465n = m8465n(i3);
        m8465n.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            m8465n.put(byteBuffer);
        }
        this.f7723c = m8465n;
    }

    /* renamed from: p */
    public final void mo7396p() {
        ByteBuffer byteBuffer = this.f7723c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f7726f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* renamed from: q */
    public final boolean mo7397q() {
        return mo7379h(1073741824);
    }

    /* renamed from: r */
    public final boolean mo7398r() {
        return this.f7723c == null && this.f7727g == 0;
    }

    @EnsuresNonNull({"supplementalData"})
    /* renamed from: t */
    public void mo7399t(int i) {
        ByteBuffer byteBuffer = this.f7726f;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f7726f = ByteBuffer.allocate(i);
        } else {
            this.f7726f.clear();
        }
    }
}
