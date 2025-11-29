package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p118d3.ByteBufferUtil;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;

/* renamed from: tencent.q2.u */
/* loaded from: classes.dex */
public final class InputStreamBitmapImageDecoderResourceDecoder implements ResourceDecoder<InputStream, Bitmap> {

    /* renamed from: a */
    public final BitmapImageDecoderResourceDecoder f17637a = new BitmapImageDecoderResourceDecoder();

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo3134a(InputStream inputStream, int i, int i2, Options oVar) {
        InputStream inputStream2 = inputStream;
        AtomicReference<byte[]> atomicReference = ByteBufferUtil.f7187a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = ByteBufferUtil.f7187a.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int read = inputStream2.read(andSet);
            if (read >= 0) {
                byteArrayOutputStream.write(andSet, 0, read);
            } else {
                ByteBufferUtil.f7187a.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return this.f17637a.mo3134a(ImageDecoder.createSource((ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0)), i, i2, oVar);
            }
        }
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo3133b(InputStream inputStream, Options oVar) {
        return true;
    }
}
