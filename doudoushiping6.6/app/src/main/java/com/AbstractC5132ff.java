package com;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import arm.b9;
import arm.f9;

/* compiled from: ۢۖۢۢۢۖۢۖۢۖۢۢۢۖۢۖۢۢۖۖۖۖۖۢۢۢۖۢۢۖ */
/* renamed from: com.ff */
/* loaded from: classes6.dex */
public abstract class AbstractC5132ff<T extends Drawable> implements f9<T>, b9 {

    /* renamed from: a */
    public final T f15148a;

    public AbstractC5132ff(T t) {
        C11458rl.m33503a(t, "Argument must not be null");
        this.f15148a = t;
    }

    /* renamed from: a */
    public void m52499a() {
        Bitmap b;
        T t = this.f15148a;
        if (t instanceof BitmapDrawable) {
            b = ((BitmapDrawable) t).getBitmap();
        } else if (t instanceof C4366dF) {
            b = ((C4366dF) t).m56005b();
        } else {
            return;
        }
        b.prepareToDraw();
    }

    /* renamed from: d */
    public Object m52498d() {
        Drawable.ConstantState constantState = this.f15148a.getConstantState();
        return constantState == null ? this.f15148a : constantState.newDrawable();
    }
}
