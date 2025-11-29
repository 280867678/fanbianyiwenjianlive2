package tencent.p336k2;

import android.graphics.Bitmap;

/* renamed from: tencent.k2.e */
/* loaded from: classes.dex */
public class BitmapPoolAdapter implements BitmapPool {
    @Override // tencent.p336k2.BitmapPool
    /* renamed from: a */
    public void mo7530a(int i) {
    }

    @Override // tencent.p336k2.BitmapPool
    /* renamed from: b */
    public void mo7529b() {
    }

    @Override // tencent.p336k2.BitmapPool
    /* renamed from: c */
    public Bitmap mo7528c(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // tencent.p336k2.BitmapPool
    /* renamed from: d */
    public Bitmap mo7527d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // tencent.p336k2.BitmapPool
    /* renamed from: e */
    public void mo4750e(Bitmap bitmap) {
        bitmap.recycle();
    }
}
