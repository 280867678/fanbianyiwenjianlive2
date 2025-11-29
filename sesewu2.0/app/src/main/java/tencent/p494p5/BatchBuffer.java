package tencent.p494p5;

import tencent.p803z4.DecoderInputBuffer;

/* renamed from: tencent.p5.p */
/* loaded from: classes.dex */
public final class BatchBuffer extends DecoderInputBuffer {

    /* renamed from: i */
    public long f17000i;

    /* renamed from: j */
    public int f17001j;

    /* renamed from: k */
    public int f17002k = 32;

    public BatchBuffer() {
        super(2);
    }

    @Override // tencent.p803z4.DecoderInputBuffer
    /* renamed from: n */
    public void mo375n() {
        super.mo375n();
        this.f17001j = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
        if ((r0.remaining() + r3.position()) > 3072000) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m5018s(tencent.p803z4.DecoderInputBuffer r5) {
        /*
            r4 = this;
            boolean r0 = r5.m371r()
            r1 = 1
            r0 = r0 ^ r1
            tencent.p681v6.C5817h0.m2460f(r0)
            boolean r0 = r5.m379j()
            r0 = r0 ^ r1
            tencent.p681v6.C5817h0.m2460f(r0)
            boolean r0 = r5.m377l()
            r0 = r0 ^ r1
            tencent.p681v6.C5817h0.m2460f(r0)
            boolean r0 = r4.m5017t()
            r2 = 0
            if (r0 != 0) goto L22
        L20:
            r0 = r1
            goto L4c
        L22:
            int r0 = r4.f17001j
            int r3 = r4.f17002k
            if (r0 < r3) goto L2a
        L28:
            r0 = r2
            goto L4c
        L2a:
            boolean r0 = r5.m378k()
            boolean r3 = r4.m378k()
            if (r0 == r3) goto L35
            goto L28
        L35:
            java.nio.ByteBuffer r0 = r5.f26955c
            if (r0 == 0) goto L20
            java.nio.ByteBuffer r3 = r4.f26955c
            if (r3 == 0) goto L20
            int r3 = r3.position()
            int r0 = r0.remaining()
            int r0 = r0 + r3
            r3 = 3072000(0x2ee000, float:4.304789E-39)
            if (r0 <= r3) goto L20
            goto L28
        L4c:
            if (r0 != 0) goto L4f
            return r2
        L4f:
            int r0 = r4.f17001j
            int r2 = r0 + 1
            r4.f17001j = r2
            if (r0 != 0) goto L63
            long r2 = r5.f26957e
            r4.f26957e = r2
            boolean r0 = r5.m376m()
            if (r0 == 0) goto L63
            r4.f26930a = r1
        L63:
            boolean r0 = r5.m378k()
            if (r0 == 0) goto L6d
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4.f26930a = r0
        L6d:
            java.nio.ByteBuffer r0 = r5.f26955c
            if (r0 == 0) goto L7d
            int r2 = r0.remaining()
            r4.m373p(r2)
            java.nio.ByteBuffer r2 = r4.f26955c
            r2.put(r0)
        L7d:
            long r2 = r5.f26957e
            r4.f17000i = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p494p5.BatchBuffer.m5018s(tencent.z4.f):boolean");
    }

    /* renamed from: t */
    public boolean m5017t() {
        return this.f17001j > 0;
    }
}
