package com;

import android.graphics.Bitmap;
import arm.b9;
import arm.f9;

/* compiled from: ۢۖۢۖۖۖۖۢۢۖۢۖۖۢۖۖۖۖۢۖۖۢۖۖۖۖۖۢۢۖ */
/* renamed from: com.pF */
/* loaded from: classes6.dex */
public class C11209pF implements f9<Bitmap>, b9 {

    /* renamed from: a */
    public final Bitmap f38353a;

    /* renamed from: b */
    public final AbstractC3942cI f38354b;

    public C11209pF(Bitmap bitmap, AbstractC3942cI cIVar) {
        C11458rl.m33503a(bitmap, "Bitmap must not be null");
        this.f38353a = bitmap;
        C11458rl.m33503a(cIVar, "BitmapPool must not be null");
        this.f38354b = cIVar;
    }

    /* renamed from: a */
    public static C11209pF m34235a(Bitmap bitmap, AbstractC3942cI cIVar) {
        if (bitmap == null) {
            return null;
        }
        return new C11209pF(bitmap, cIVar);
    }

    /* renamed from: a */
    public void m34236a() {
        this.f38353a.prepareToDraw();
    }

    /* renamed from: b */
    public int m34234b() {
        return C12065tH.m31487a(this.f38353a);
    }

    /* renamed from: c */
    public Class<Bitmap> m34233c() {
        return Bitmap.class;
    }

    /* renamed from: d */
    public Object m34232d() {
        return this.f38353a;
    }

    /* renamed from: e */
    public void m34231e() {
        this.f38354b.mo34249a(this.f38353a);
    }
}
