package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p279o.p280a0.C3633f;
import java.util.concurrent.locks.Lock;

/* renamed from: com.bumptech.glide.load.q.d.o */
/* loaded from: classes.dex */
final class C3872o {

    /* renamed from: a */
    private static final AbstractC3632e f14770a = new C3873a();

    /* renamed from: com.bumptech.glide.load.q.d.o$a */
    /* loaded from: classes.dex */
    class C3873a extends C3633f {
        C3873a() {
        }

        @Override // com.bumptech.glide.load.p279o.p280a0.C3633f, com.bumptech.glide.load.p279o.p280a0.AbstractC3632e
        /* renamed from: c */
        public void mo14369c(Bitmap bitmap) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3731v<Bitmap> m14371a(AbstractC3632e abstractC3632e, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            bitmap = m14370b(abstractC3632e, current, i, i2);
            z = true;
        } else {
            bitmap = null;
        }
        if (!z) {
            abstractC3632e = f14770a;
        }
        return C3848e.m14419d(bitmap, abstractC3632e);
    }

    /* renamed from: b */
    private static Bitmap m14370b(AbstractC3632e abstractC3632e, Drawable drawable, int i, int i2) {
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
            Lock m14448i = C3831a0.m14448i();
            m14448i.lock();
            Bitmap mo14780d = abstractC3632e.mo14780d(i, i2, Bitmap.Config.ARGB_8888);
            try {
                Canvas canvas = new Canvas(mo14780d);
                drawable.setBounds(0, 0, i, i2);
                drawable.draw(canvas);
                canvas.setBitmap(null);
                return mo14780d;
            } finally {
                m14448i.unlock();
            }
        }
    }
}
