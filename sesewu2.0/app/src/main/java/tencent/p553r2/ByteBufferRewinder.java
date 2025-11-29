package tencent.p553r2;

import java.nio.ByteBuffer;
import tencent.p243h2.DataRewinder;

/* renamed from: tencent.r2.a */
/* loaded from: classes.dex */
public class ByteBufferRewinder implements DataRewinder<ByteBuffer> {

    /* renamed from: a */
    public final ByteBuffer f18484a;

    /* compiled from: ByteBufferRewinder.java */
    /* renamed from: tencent.r2.a$a */
    /* loaded from: classes.dex */
    public static class C4726a implements DataRewinder.AbstractC2223a<ByteBuffer> {
        @Override // tencent.p243h2.DataRewinder.AbstractC2223a
        /* renamed from: a */
        public Class<ByteBuffer> mo4442a() {
            return ByteBuffer.class;
        }

        @Override // tencent.p243h2.DataRewinder.AbstractC2223a
        /* renamed from: b */
        public DataRewinder<ByteBuffer> mo4441b(ByteBuffer byteBuffer) {
            return new ByteBufferRewinder(byteBuffer);
        }
    }

    public ByteBufferRewinder(ByteBuffer byteBuffer) {
        this.f18484a = byteBuffer;
    }

    @Override // tencent.p243h2.DataRewinder
    /* renamed from: a */
    public ByteBuffer mo4444a() {
        this.f18484a.position(0);
        return this.f18484a;
    }

    @Override // tencent.p243h2.DataRewinder
    /* renamed from: b */
    public void mo4443b() {
    }
}
