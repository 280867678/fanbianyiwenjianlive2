package tencent.p803z4;

import java.nio.ByteBuffer;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* renamed from: tencent.z4.f */
/* loaded from: classes.dex */
public class DecoderInputBuffer extends AbstractC7123a {

    /* renamed from: c */
    public ByteBuffer f26955c;

    /* renamed from: d */
    public boolean f26956d;

    /* renamed from: e */
    public long f26957e;

    /* renamed from: f */
    public ByteBuffer f26958f;

    /* renamed from: g */
    public final int f26959g;

    /* renamed from: b */
    public final CryptoInfo f26954b = new CryptoInfo();

    /* renamed from: h */
    public final int f26960h = 0;

    /* compiled from: DecoderInputBuffer.java */
    /* renamed from: tencent.z4.f$a */
    /* loaded from: classes.dex */
    public static final class C7126a extends IllegalStateException {
        public final int currentCapacity;
        public final int requiredCapacity;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C7126a(int r3, int r4) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 44
                r0.<init>(r1)
                java.lang.String r1 = "Buffer too small ("
                r0.append(r1)
                r0.append(r3)
                java.lang.String r1 = " < "
                r0.append(r1)
                r0.append(r4)
                java.lang.String r1 = ")"
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r2.<init>(r0)
                r2.currentCapacity = r3
                r2.requiredCapacity = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p803z4.DecoderInputBuffer.C7126a.<init>(int, int):void");
        }
    }

    public DecoderInputBuffer(int i) {
        this.f26959g = i;
    }

    /* renamed from: n */
    public void mo375n() {
        this.f26930a = 0;
        ByteBuffer byteBuffer = this.f26955c;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f26958f;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f26956d = false;
    }

    /* renamed from: o */
    public final ByteBuffer m374o(int i) {
        int i2 = this.f26959g;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.f26955c;
        throw new C7126a(byteBuffer == null ? 0 : byteBuffer.capacity(), i);
    }

    @EnsuresNonNull({"data"})
    /* renamed from: p */
    public void m373p(int i) {
        int i2 = i + this.f26960h;
        ByteBuffer byteBuffer = this.f26955c;
        if (byteBuffer == null) {
            this.f26955c = m374o(i2);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i3 = i2 + position;
        if (capacity >= i3) {
            this.f26955c = byteBuffer;
            return;
        }
        ByteBuffer o = m374o(i3);
        o.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            o.put(byteBuffer);
        }
        this.f26955c = o;
    }

    /* renamed from: q */
    public final void m372q() {
        ByteBuffer byteBuffer = this.f26955c;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f26958f;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* renamed from: r */
    public final boolean m371r() {
        return m380i(1073741824);
    }
}
