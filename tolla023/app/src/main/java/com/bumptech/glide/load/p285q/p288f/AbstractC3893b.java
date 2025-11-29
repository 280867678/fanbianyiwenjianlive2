package com.bumptech.glide.load.p285q.p288f;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.p279o.AbstractC3726r;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p285q.p290h.C3904c;
import com.bumptech.glide.p300t.C4029j;

/* renamed from: com.bumptech.glide.load.q.f.b */
/* loaded from: classes.dex */
public abstract class AbstractC3893b<T extends Drawable> implements AbstractC3731v<T>, AbstractC3726r {

    /* renamed from: a */
    protected final T f14810a;

    public AbstractC3893b(T t) {
        this.f14810a = (T) C4029j.m13872d(t);
    }

    /* renamed from: a */
    public void mo14281a() {
        Bitmap m14295e;
        T t = this.f14810a;
        if (t instanceof BitmapDrawable) {
            m14295e = ((BitmapDrawable) t).getBitmap();
        } else if (!(t instanceof C3904c)) {
            return;
        } else {
            m14295e = ((C3904c) t).m14295e();
        }
        m14295e.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: b */
    public final T get() {
        Drawable.ConstantState constantState = this.f14810a.getConstantState();
        return constantState == null ? this.f14810a : (T) constantState.newDrawable();
    }
}
