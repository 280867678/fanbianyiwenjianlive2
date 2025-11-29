package com;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import arm.f9;
import arm.o9;
import java.util.concurrent.locks.Lock;

/* compiled from: ۢۢۖۖۖۖۢۢۖۢۖۖۢۖۖۖۢۢۖۢۢۖۖۢۖۖۢۢۖۖ */
/* renamed from: com.cL */
/* loaded from: classes6.dex */
public final class C3945cL {

    /* renamed from: a */
    public static final AbstractC3942cI f11621a = new C3944cK();

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static f9<Bitmap> m57221a(o9 o9Var, Drawable drawable, int i, int i2) {
        StringBuilder sb;
        String str;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        Bitmap bitmap = null;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (!(current instanceof Animatable)) {
            if (i != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i2 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i2 = current.getIntrinsicHeight();
                    }
                    Lock lock = C8041lK.f26179d;
                    lock.lock();
                    Bitmap a = o9Var.mo34251a(i, i2, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(a);
                        current.setBounds(0, 0, i, i2);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = a;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    sb = new StringBuilder();
                    sb.append("Unable to draw ");
                    sb.append(current);
                    str = " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height";
                    sb.append(str);
                    sb.toString();
                }
                z = true;
            } else {
                if (Log.isLoggable("DrawableToBitmap", 5)) {
                    sb = new StringBuilder();
                    sb.append("Unable to draw ");
                    sb.append(current);
                    str = " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width";
                    sb.append(str);
                    sb.toString();
                }
                z = true;
            }
        }
        if (!z) {
            o9Var = f11621a;
        }
        return C11209pF.m34235a(bitmap, o9Var);
    }
}
