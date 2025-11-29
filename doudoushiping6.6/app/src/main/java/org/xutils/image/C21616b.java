package org.xutils.image;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* renamed from: org.xutils.image.b */
/* loaded from: classes.dex */
final class C21616b extends BitmapDrawable implements AbstractC21617c {

    /* renamed from: a */
    private C21615a f67095a;

    public C21616b(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // org.xutils.image.AbstractC21617c
    public C21615a getMemCacheKey() {
        return this.f67095a;
    }

    @Override // org.xutils.image.AbstractC21617c
    public void setMemCacheKey(C21615a aVar) {
        this.f67095a = aVar;
    }
}
