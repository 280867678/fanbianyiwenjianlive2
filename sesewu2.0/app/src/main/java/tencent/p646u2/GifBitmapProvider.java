package tencent.p646u2;

import tencent.p149e2.GifDecoder;
import tencent.p336k2.ArrayPool;
import tencent.p336k2.BitmapPool;

/* renamed from: tencent.u2.b */
/* loaded from: classes.dex */
public final class GifBitmapProvider implements GifDecoder.AbstractC1687a {

    /* renamed from: a */
    public final BitmapPool f20986a;

    /* renamed from: b */
    public final ArrayPool f20987b;

    public GifBitmapProvider(BitmapPool dVar, ArrayPool bVar) {
        this.f20986a = dVar;
        this.f20987b = bVar;
    }

    /* renamed from: a */
    public byte[] m3152a(int i) {
        ArrayPool bVar = this.f20987b;
        if (bVar == null) {
            return new byte[i];
        }
        return (byte[]) bVar.mo7537e(i, byte[].class);
    }
}
