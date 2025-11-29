package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;

/* loaded from: classes3.dex */
public class UnitDrawableDecoder implements ResourceDecoder<Drawable, Drawable> {
    public boolean handles(@AbstractC0208af Drawable drawable, @AbstractC0208af Options options) {
        return true;
    }

    @AbstractC0209ag
    public Resource<Drawable> decode(@AbstractC0208af Drawable drawable, int i, int i2, @AbstractC0208af Options options) {
        return NonOwnedDrawableResource.newInstance(drawable);
    }
}
