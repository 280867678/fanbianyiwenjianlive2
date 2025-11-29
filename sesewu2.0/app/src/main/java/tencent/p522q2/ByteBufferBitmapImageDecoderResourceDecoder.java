package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;

/* renamed from: tencent.q2.h */
/* loaded from: classes.dex */
public final class ByteBufferBitmapImageDecoderResourceDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {

    /* renamed from: a */
    public final BitmapImageDecoderResourceDecoder f17584a = new BitmapImageDecoderResourceDecoder();

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo3134a(ByteBuffer byteBuffer, int i, int i2, Options oVar) {
        return this.f17584a.mo3134a(ImageDecoder.createSource(byteBuffer), i, i2, oVar);
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo3133b(ByteBuffer byteBuffer, Options oVar) {
        return true;
    }
}
