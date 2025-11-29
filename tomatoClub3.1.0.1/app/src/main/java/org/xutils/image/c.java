package org.xutils.image;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* compiled from: ReusableBitmapDrawable.java */
/* loaded from: classes2.dex */
final class c extends BitmapDrawable implements d {
    private b a;

    public c(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // org.xutils.image.d
    public b getMemCacheKey() {
        return this.a;
    }

    @Override // org.xutils.image.d
    public void setMemCacheKey(b bVar) {
        this.a = bVar;
    }
}
