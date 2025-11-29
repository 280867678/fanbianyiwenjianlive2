package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p274o.p275a0.C3560f;
import java.util.concurrent.locks.Lock;

/* renamed from: com.bumptech.glide.load.q.d.o */
/* loaded from: classes.dex */
final class C3799o {

    /* renamed from: a */
    private static final AbstractC3559e f14597a = new C3800a();

    /* renamed from: com.bumptech.glide.load.q.d.o$a */
    /* loaded from: classes.dex */
    class C3800a extends C3560f {
        C3800a() {
        }

        @Override // com.bumptech.glide.load.p274o.p275a0.C3560f, com.bumptech.glide.load.p274o.p275a0.AbstractC3559e
        /* renamed from: c */
        public void mo13458c(Bitmap bitmap) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC3658v<Bitmap> m13460a(AbstractC3559e abstractC3559e, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            bitmap = m13459b(abstractC3559e, current, i, i2);
            z = true;
        } else {
            bitmap = null;
        }
        if (!z) {
            abstractC3559e = f14597a;
        }
        return C3775e.m13508d(bitmap, abstractC3559e);
    }

    /* renamed from: b */
    private static Bitmap m13459b(AbstractC3559e abstractC3559e, Drawable drawable, int i, int i2) {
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
            Lock m13537i = C3758a0.m13537i();
            m13537i.lock();
            Bitmap mo13869d = abstractC3559e.mo13869d(i, i2, Bitmap.Config.ARGB_8888);
            try {
                Canvas canvas = new Canvas(mo13869d);
                drawable.setBounds(0, 0, i, i2);
                drawable.draw(canvas);
                canvas.setBitmap(null);
                return mo13869d;
            } finally {
                m13537i.unlock();
            }
        }
    }
}
