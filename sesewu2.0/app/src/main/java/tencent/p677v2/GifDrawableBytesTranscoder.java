package tencent.p677v2;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p118d3.ByteBufferUtil;
import tencent.p212g2.Options;
import tencent.p305j2.Resource;
import tencent.p553r2.BytesResource;
import tencent.p646u2.GifDrawable;

/* renamed from: tencent.v2.d */
/* loaded from: classes.dex */
public class GifDrawableBytesTranscoder implements ResourceTranscoder<GifDrawable, byte[]> {
    @Override // tencent.p677v2.ResourceTranscoder
    /* renamed from: a */
    public Resource<byte[]> mo2853a(Resource<GifDrawable> wVar, Options oVar) {
        byte[] bArr;
        ByteBuffer asReadOnlyBuffer = wVar.get().f20988a.f20998a.f21000a.mo8956g().asReadOnlyBuffer();
        AtomicReference<byte[]> atomicReference = ByteBufferUtil.f7187a;
        ByteBufferUtil.C1475b bVar = (asReadOnlyBuffer.isReadOnly() || !asReadOnlyBuffer.hasArray()) ? null : new ByteBufferUtil.C1475b(asReadOnlyBuffer.array(), asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit());
        if (bVar != null && bVar.f7190a == 0 && bVar.f7191b == bVar.f7192c.length) {
            bArr = asReadOnlyBuffer.array();
        } else {
            ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
            asReadOnlyBuffer2.position(0);
            asReadOnlyBuffer2.get(bArr2);
            bArr = bArr2;
        }
        return new BytesResource(bArr);
    }
}
