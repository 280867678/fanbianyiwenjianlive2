package p477jc.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.gifdecoder.GifDecoder;
import p477jc.glide.load.engine.bitmap_recycle.ArrayPool;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;

/* renamed from: jc.glide.load.resource.gif.GifBitmapProvider */
/* loaded from: classes.dex */
public final class GifBitmapProvider implements GifDecoder.BitmapProvider {
    @AbstractC0209ag
    private final ArrayPool arrayPool;
    private final BitmapPool bitmapPool;

    public GifBitmapProvider(BitmapPool bitmapPool) {
        this(bitmapPool, null);
    }

    public GifBitmapProvider(BitmapPool bitmapPool, @AbstractC0209ag ArrayPool arrayPool) {
        this.bitmapPool = bitmapPool;
        this.arrayPool = arrayPool;
    }

    @Override // p477jc.glide.gifdecoder.GifDecoder.BitmapProvider
    @AbstractC0208af
    public Bitmap obtain(int i, int i2, @AbstractC0208af Bitmap.Config config) {
        return this.bitmapPool.getDirty(i, i2, config);
    }

    @Override // p477jc.glide.gifdecoder.GifDecoder.BitmapProvider
    public void release(@AbstractC0208af Bitmap bitmap) {
        this.bitmapPool.put(bitmap);
    }

    @Override // p477jc.glide.gifdecoder.GifDecoder.BitmapProvider
    @AbstractC0208af
    public byte[] obtainByteArray(int i) {
        ArrayPool arrayPool = this.arrayPool;
        if (arrayPool == null) {
            return new byte[i];
        }
        return (byte[]) arrayPool.get(i, byte[].class);
    }

    @Override // p477jc.glide.gifdecoder.GifDecoder.BitmapProvider
    public void release(@AbstractC0208af byte[] bArr) {
        ArrayPool arrayPool = this.arrayPool;
        if (arrayPool != null) {
            arrayPool.put(bArr);
        }
    }

    @Override // p477jc.glide.gifdecoder.GifDecoder.BitmapProvider
    @AbstractC0208af
    public int[] obtainIntArray(int i) {
        ArrayPool arrayPool = this.arrayPool;
        if (arrayPool == null) {
            return new int[i];
        }
        return (int[]) arrayPool.get(i, int[].class);
    }

    @Override // p477jc.glide.gifdecoder.GifDecoder.BitmapProvider
    public void release(@AbstractC0208af int[] iArr) {
        ArrayPool arrayPool = this.arrayPool;
        if (arrayPool != null) {
            arrayPool.put(iArr);
        }
    }
}
