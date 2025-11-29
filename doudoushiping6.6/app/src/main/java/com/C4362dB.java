package com;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import arm.f9;
import arm.p7;
import java.security.MessageDigest;

/* compiled from: ۖۖۢۢۢۢۖۢۢۢۖۖۖۢۢۢۢۖۖۖۖۖۖۢۢۢۖۢۖۖ */
/* renamed from: com.dB */
/* loaded from: classes6.dex */
public class C4362dB implements p7<Drawable> {

    /* renamed from: b */
    public final p7<Bitmap> f12799b;

    /* renamed from: c */
    public final boolean f12800c;

    public C4362dB(p7<Bitmap> p7Var, boolean z) {
        this.f12799b = p7Var;
        this.f12800c = z;
    }

    /* renamed from: a */
    public f9<Drawable> m56008a(Context context, f9<Drawable> f9Var, int i, int i2) {
        AbstractC3942cI cIVar = ComponentCallbacks2C7966jp.m43692a(context).f26026a;
        Drawable drawable = (Drawable) f9Var.mo67801d();
        f9<Bitmap> a = C3945cL.m57221a(cIVar, drawable, i, i2);
        if (a != null) {
            AbstractC2394aN a2 = this.f12799b.m56009a(context, a, i, i2);
            if (!a2.equals(a)) {
                return C7684id.m44089a(context.getResources(), a2);
            }
            a2.mo67800e();
            return f9Var;
        } else if (!this.f12800c) {
            return f9Var;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    /* renamed from: a */
    public void m56007a(MessageDigest messageDigest) {
        this.f12799b.mo33573a(messageDigest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C4362dB) {
            return this.f12799b.equals(((C4362dB) obj).f12799b);
        }
        return false;
    }

    public int hashCode() {
        return this.f12799b.hashCode();
    }
}
