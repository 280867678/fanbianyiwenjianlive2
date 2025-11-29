package p477jc.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.Options;
import p477jc.glide.load.ResourceDecoder;
import p477jc.glide.load.engine.Resource;

/* renamed from: jc.glide.load.resource.drawable.UnitDrawableDecoder */
/* loaded from: classes.dex */
public class UnitDrawableDecoder implements ResourceDecoder<Drawable, Drawable> {
    public boolean handles(@AbstractC0208af Drawable drawable, @AbstractC0208af Options options) {
        return true;
    }

    @AbstractC0209ag
    public Resource<Drawable> decode(@AbstractC0208af Drawable drawable, int i, int i2, @AbstractC0208af Options options) {
        return NonOwnedDrawableResource.newInstance(drawable);
    }
}
