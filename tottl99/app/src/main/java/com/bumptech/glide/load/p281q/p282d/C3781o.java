package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p275o.p276a0.C3542f;
import java.util.concurrent.locks.Lock;

/* renamed from: com.bumptech.glide.load.q.d.o */
/* loaded from: classes.dex */
final class C3781o {

    /* renamed from: a */
    private static final AbstractC3541e f14591a = new C3782a();

    /* renamed from: com.bumptech.glide.load.q.d.o$a */
    /* loaded from: classes.dex */
    class C3782a extends C3542f {
        C3782a() {
        }

        @Override // com.bumptech.glide.load.p275o.p276a0.C3542f, com.bumptech.glide.load.p275o.p276a0.AbstractC3541e
        /* renamed from: c */
        public void mo13046c(Bitmap bitmap) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3640v<Bitmap> m16776a(AbstractC3541e abstractC3541e, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            bitmap = m16777b(abstractC3541e, current, i, i2);
            z = true;
        } else {
            bitmap = null;
        }
        if (!z) {
            abstractC3541e = f14591a;
        }
        return C3757e.m16693d(bitmap, abstractC3541e);
    }

    /* renamed from: b */
    private static Bitmap m16777b(AbstractC3541e abstractC3541e, Drawable drawable, int i, int i2) {
        if (i == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        } else if (i2 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        } else {
            if (drawable.getIntrinsicWidth() > 0) {
                i = drawable.getIntrinsicWidth();
            }
            if (drawable.getIntrinsicHeight() > 0) {
                i2 = drawable.getIntrinsicHeight();
            }
            Lock m16652i = C3740a0.m16652i();
            m16652i.lock();
            Bitmap mo13047d = abstractC3541e.mo13047d(i, i2, Bitmap.Config.ARGB_8888);
            try {
                Canvas canvas = new Canvas(mo13047d);
                drawable.setBounds(0, 0, i, i2);
                drawable.draw(canvas);
                canvas.setBitmap(null);
                return mo13047d;
            } finally {
                m16652i.unlock();
            }
        }
    }
}
