package com.gg.ssp.net.x.e;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* access modifiers changed from: package-private */
/* compiled from: ReusableBitmapDrawable */
public final class q extends BitmapDrawable implements r {
    private p a;

    public q(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // com.gg.ssp.net.x.e.r
    public p a() {
        return this.a;
    }

    @Override // com.gg.ssp.net.x.e.r
    public void a(p pVar) {
        this.a = pVar;
    }
}
