package tencent.p522q2;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p118d3.ByteBufferUtil;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;

/* renamed from: tencent.q2.g */
/* loaded from: classes.dex */
public class ByteBufferBitmapDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {

    /* renamed from: a */
    public final Downsampler f17583a;

    public ByteBufferBitmapDecoder(Downsampler nVar) {
        this.f17583a = nVar;
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo3134a(ByteBuffer byteBuffer, int i, int i2, Options oVar) {
        AtomicReference<byte[]> atomicReference = ByteBufferUtil.f7187a;
        return this.f17583a.m4763b(new ByteBufferUtil.C1474a(byteBuffer), i, i2, oVar, Downsampler.f17608k);
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public boolean mo3133b(ByteBuffer byteBuffer, Options oVar) {
        Objects.requireNonNull(this.f17583a);
        return true;
    }
}
