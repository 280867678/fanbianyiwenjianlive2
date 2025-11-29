package com;

import android.content.Context;
import android.graphics.Bitmap;
import arm.f9;
import arm.p7;

/* compiled from: ۖۢۖۢۖۖۢۢۢۢۢۖۢۖۢۢۖۖۢۖۖۢۢۖۖۢۖۢۖۢ */
/* renamed from: com.fd */
/* loaded from: classes6.dex */
public abstract class AbstractC5130fd implements p7<Bitmap> {
    /* renamed from: a */
    public abstract Bitmap mo31497a(AbstractC3942cI cIVar, Bitmap bitmap, int i, int i2);

    /* renamed from: a */
    public final f9<Bitmap> m52501a(Context context, f9<Bitmap> f9Var, int i, int i2) {
        if (C12065tH.m31489a(i, i2)) {
            AbstractC3942cI cIVar = ComponentCallbacks2C7966jp.m43692a(context).f26026a;
            Bitmap bitmap = (Bitmap) f9Var.mo67801d();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap a = mo31497a(cIVar, bitmap, i, i2);
            return bitmap.equals(a) ? f9Var : C11209pF.m34235a(a, cIVar);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }
}
