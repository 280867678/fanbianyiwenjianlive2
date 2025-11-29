package com.google.android.exoplayer2.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

/* renamed from: com.google.android.exoplayer2.util.gs */
/* loaded from: classes5.dex */
public class C1440gs extends AbstractC1405fs {
    public static int OooO0OO = 25;
    public static int OooO0Oo = 1;
    public int OooO00o;
    public int OooO0O0;

    public C1440gs() {
        this(OooO0OO, OooO0Oo);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1405fs
    public Bitmap OooO0O0(@NonNull Context context, @NonNull BitmapPool bitmapPool, @NonNull Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = this.OooO0O0;
        Bitmap bitmap2 = bitmapPool.get(width / i3, height / i3, Bitmap.Config.ARGB_8888);
        OooO00o(bitmap, bitmap2);
        Canvas canvas = new Canvas(bitmap2);
        int i4 = this.OooO0O0;
        canvas.scale(1.0f / i4, 1.0f / i4);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return C1474hs.OooO00o(bitmap2, this.OooO00o, true);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof C1440gs) {
            C1440gs gsVar = (C1440gs) obj;
            if (gsVar.OooO00o == this.OooO00o && gsVar.OooO0O0 == this.OooO0O0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return 737513610 + (this.OooO00o * 1000) + (this.OooO0O0 * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.OooO00o + ", sampling=" + this.OooO0O0 + ")";
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.OooO00o + this.OooO0O0).getBytes(Key.CHARSET));
    }

    public C1440gs(int i, int i2) {
        this.OooO00o = i;
        this.OooO0O0 = i2;
    }
}
