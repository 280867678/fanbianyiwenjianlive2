package com.bumptech.glide.load.p281q.p284f;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.p275o.AbstractC3635r;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p281q.p286h.C3813c;
import com.bumptech.glide.p296t.C3938j;

/* renamed from: com.bumptech.glide.load.q.f.b */
/* loaded from: classes.dex */
public abstract class AbstractC3802b<T extends Drawable> implements AbstractC3640v<T>, AbstractC3635r {

    /* renamed from: a */
    protected final T f14631a;

    public AbstractC3802b(T t) {
        this.f14631a = (T) C3938j.m17439d(t);
    }

    /* renamed from: a */
    public void mo6935a() {
        Bitmap mo13444e;
        T t = this.f14631a;
        if (t instanceof BitmapDrawable) {
            mo13444e = ((BitmapDrawable) t).getBitmap();
        } else if (!(t instanceof C3813c)) {
            return;
        } else {
            mo13444e = ((C3813c) t).mo13444e();
        }
        mo13444e.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: b */
    public final T get() {
        Drawable.ConstantState constantState = this.f14631a.getConstantState();
        return constantState == null ? this.f14631a : (T) constantState.newDrawable();
    }
}
