package com.gg.ssp.net.x.e;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.gg.ssp.net.x.n.cache.LruCache;

/* compiled from: ImageLoader */
final class g extends LruCache<p, Drawable> {
    private boolean a = false;

    g(int i) {
        super(i);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public int sizeOf(p pVar, Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap == null) {
                return 0;
            }
            return bitmap.getByteCount();
        } else if (drawable instanceof b) {
            return ((b) drawable).a();
        } else {
            return super.sizeOf(pVar, drawable);
        }
    }

    @Override // com.gg.ssp.net.x.n.cache.LruCache
    public void trimToSize(int i) {
        if (i < 0) {
            this.a = true;
        }
        super.trimToSize(i);
        this.a = false;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void entryRemoved(boolean z, p pVar, Drawable drawable, Drawable drawable2) {
        super.entryRemoved(z, pVar, drawable, drawable2);
        if (z && this.a && (drawable instanceof r)) {
            ((r) drawable).a(null);
        }
    }
}
