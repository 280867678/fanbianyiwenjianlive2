package com;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import arm.b9;
import arm.f9;

/* compiled from: ۖۖۢۢۢۢۢۢۢۢۢۢۖۢۢۢۢۖۖۖۢۢۖۢۖۢۢۢۢۢ */
/* renamed from: com.id */
/* loaded from: classes6.dex */
public final class C7684id implements f9<BitmapDrawable>, b9 {

    /* renamed from: a */
    public final Resources f25608a;

    /* renamed from: b */
    public final f9<Bitmap> f25609b;

    public C7684id(Resources resources, f9<Bitmap> f9Var) {
        C11458rl.m33503a(resources, "Argument must not be null");
        this.f25608a = resources;
        C11458rl.m33503a(f9Var, "Argument must not be null");
        this.f25609b = f9Var;
    }

    /* renamed from: a */
    public static f9<BitmapDrawable> m44089a(Resources resources, f9<Bitmap> f9Var) {
        if (f9Var == null) {
            return null;
        }
        return new C7684id(resources, f9Var);
    }

    /* renamed from: a */
    public void m44090a() {
        AbstractC3454ax axVar = this.f25609b;
        if (axVar instanceof AbstractC3454ax) {
            axVar.m60410a();
        }
    }

    /* renamed from: b */
    public int m44088b() {
        return this.f25609b.mo67803b();
    }

    /* renamed from: c */
    public Class<BitmapDrawable> m44087c() {
        return BitmapDrawable.class;
    }

    /* renamed from: d */
    public Object m44086d() {
        return new BitmapDrawable(this.f25608a, (Bitmap) this.f25609b.mo67801d());
    }

    /* renamed from: e */
    public void m44085e() {
        this.f25609b.mo67800e();
    }
}
