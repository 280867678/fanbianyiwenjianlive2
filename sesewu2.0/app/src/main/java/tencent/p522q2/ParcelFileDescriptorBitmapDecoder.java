package tencent.p522q2;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import java.util.Objects;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;
import tencent.p522q2.ImageReader;

/* renamed from: tencent.q2.w */
/* loaded from: classes.dex */
public final class ParcelFileDescriptorBitmapDecoder implements ResourceDecoder<ParcelFileDescriptor, Bitmap> {

    /* renamed from: a */
    public final Downsampler f17640a;

    public ParcelFileDescriptorBitmapDecoder(Downsampler nVar) {
        this.f17640a = nVar;
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo3134a(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, Options oVar) {
        Downsampler nVar = this.f17640a;
        return nVar.m4764a(new ImageReader.C4452b(parcelFileDescriptor, nVar.f17614d, nVar.f17613c), i, i2, oVar, Downsampler.f17608k);
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public boolean mo3133b(ParcelFileDescriptor parcelFileDescriptor, Options oVar) {
        Objects.requireNonNull(this.f17640a);
        return true;
    }
}
