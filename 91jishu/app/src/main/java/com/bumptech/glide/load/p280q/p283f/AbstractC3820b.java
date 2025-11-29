package com.bumptech.glide.load.p280q.p283f;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.p274o.AbstractC3653r;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p280q.p285h.C3831c;
import com.bumptech.glide.p295t.C3956j;

/* renamed from: com.bumptech.glide.load.q.f.b */
/* loaded from: classes.dex */
public abstract class AbstractC3820b<T extends Drawable> implements AbstractC3658v<T>, AbstractC3653r {

    /* renamed from: a */
    protected final T f14637a;

    public AbstractC3820b(T t) {
        this.f14637a = (T) C3956j.m12961d(t);
    }

    /* renamed from: a */
    public void mo13370a() {
        Bitmap m13384e;
        T t = this.f14637a;
        if (t instanceof BitmapDrawable) {
            m13384e = ((BitmapDrawable) t).getBitmap();
        } else if (!(t instanceof C3831c)) {
            return;
        } else {
            m13384e = ((C3831c) t).m13384e();
        }
        m13384e.prepareToDraw();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: b */
    public final T get() {
        Drawable.ConstantState constantState = this.f14637a.getConstantState();
        return constantState == null ? this.f14637a : (T) constantState.newDrawable();
    }
}
