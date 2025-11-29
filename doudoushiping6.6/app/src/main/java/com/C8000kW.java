package com;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import arm.ed;
import arm.f9;
import arm.l7;
import arm.o9;
import arm.qd;

/* compiled from: ۢۢۖۢۢۖۢۖۖۖۖۖۖۖۖۖۖۢۢۢۢۖۢۖۖۢۖۢۢۖ */
/* renamed from: com.kW */
/* loaded from: classes6.dex */
public final class C8000kW implements qd<Drawable, byte[]> {

    /* renamed from: a */
    public final AbstractC3942cI f26110a;

    /* renamed from: b */
    public final qd<Bitmap, byte[]> f26111b;

    /* renamed from: c */
    public final qd<ed, byte[]> f26112c;

    public C8000kW(o9 o9Var, qd<Bitmap, byte[]> qdVar, qd<ed, byte[]> qdVar2) {
        this.f26110a = o9Var;
        this.f26111b = qdVar;
        this.f26112c = qdVar2;
    }

    /* renamed from: a */
    public f9<byte[]> m43630a(f9<Drawable> f9Var, l7 l7Var) {
        Drawable drawable = (Drawable) f9Var.mo67801d();
        if (drawable instanceof BitmapDrawable) {
            return this.f26111b.m44022a(C11209pF.m34235a(((BitmapDrawable) drawable).getBitmap(), this.f26110a), l7Var);
        }
        if (drawable instanceof C4366dF) {
            return this.f26112c.m44022a(f9Var, l7Var);
        }
        return null;
    }
}
