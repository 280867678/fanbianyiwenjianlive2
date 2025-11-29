package tencent.p522q2;

import android.graphics.Bitmap;
import tencent.p118d3.C1479j;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;

/* renamed from: tencent.q2.c0 */
/* loaded from: classes.dex */
public final class UnitBitmapDecoder implements ResourceDecoder<Bitmap, Bitmap> {

    /* compiled from: UnitBitmapDecoder.java */
    /* renamed from: tencent.q2.c0$a */
    /* loaded from: classes.dex */
    public static final class C4428a implements Resource<Bitmap> {

        /* renamed from: a */
        public final Bitmap f17570a;

        public C4428a(Bitmap bitmap) {
            this.f17570a = bitmap;
        }

        @Override // tencent.p305j2.Resource
        /* renamed from: b */
        public Class<Bitmap> mo3144b() {
            return Bitmap.class;
        }

        @Override // tencent.p305j2.Resource
        /* renamed from: c */
        public void mo3143c() {
        }

        @Override // tencent.p305j2.Resource
        public Bitmap get() {
            return this.f17570a;
        }

        @Override // tencent.p305j2.Resource
        public int getSize() {
            return C1479j.m9253d(this.f17570a);
        }
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo3134a(Bitmap bitmap, int i, int i2, Options oVar) {
        return new C4428a(bitmap);
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo3133b(Bitmap bitmap, Options oVar) {
        return true;
    }
}
