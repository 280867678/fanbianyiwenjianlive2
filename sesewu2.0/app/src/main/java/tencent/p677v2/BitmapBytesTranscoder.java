package tencent.p677v2;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import tencent.p212g2.Options;
import tencent.p305j2.Resource;
import tencent.p553r2.BytesResource;

/* renamed from: tencent.v2.a */
/* loaded from: classes.dex */
public class BitmapBytesTranscoder implements ResourceTranscoder<Bitmap, byte[]> {

    /* renamed from: a */
    public final Bitmap.CompressFormat f21686a = Bitmap.CompressFormat.JPEG;

    /* renamed from: b */
    public final int f21687b = 100;

    @Override // tencent.p677v2.ResourceTranscoder
    /* renamed from: a */
    public Resource<byte[]> mo2853a(Resource<Bitmap> wVar, Options oVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wVar.get().compress(this.f21686a, this.f21687b, byteArrayOutputStream);
        wVar.mo3143c();
        return new BytesResource(byteArrayOutputStream.toByteArray());
    }
}
