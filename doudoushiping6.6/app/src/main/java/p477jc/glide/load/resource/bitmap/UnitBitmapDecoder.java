package p477jc.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import p477jc.glide.load.Options;
import p477jc.glide.load.ResourceDecoder;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.util.Util;

/* renamed from: jc.glide.load.resource.bitmap.UnitBitmapDecoder */
/* loaded from: classes.dex */
public final class UnitBitmapDecoder implements ResourceDecoder<Bitmap, Bitmap> {
    public boolean handles(@AbstractC0208af Bitmap bitmap, @AbstractC0208af Options options) {
        return true;
    }

    public Resource<Bitmap> decode(@AbstractC0208af Bitmap bitmap, int i, int i2, @AbstractC0208af Options options) {
        return new NonOwnedBitmapResource(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jc.glide.load.resource.bitmap.UnitBitmapDecoder$NonOwnedBitmapResource */
    /* loaded from: classes.dex */
    public static final class NonOwnedBitmapResource implements Resource<Bitmap> {
        private final Bitmap bitmap;

        @Override // p477jc.glide.load.engine.Resource
        public void recycle() {
        }

        NonOwnedBitmapResource(@AbstractC0208af Bitmap bitmap) {
            this.bitmap = bitmap;
        }

        @Override // p477jc.glide.load.engine.Resource
        @AbstractC0208af
        public Class<Bitmap> getResourceClass() {
            return Bitmap.class;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p477jc.glide.load.engine.Resource
        @AbstractC0208af
        public Bitmap get() {
            return this.bitmap;
        }

        @Override // p477jc.glide.load.engine.Resource
        public int getSize() {
            return Util.getBitmapByteSize(this.bitmap);
        }
    }
}
