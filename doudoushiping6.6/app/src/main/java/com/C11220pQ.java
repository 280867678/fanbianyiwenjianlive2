package com;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: ۖۖۖۖۖۖۢۖۖۖۢۢۢۖۖۢۖۢۢۖۖۖۢۢۢۖۢۖۖۖ */
/* renamed from: com.pQ */
/* loaded from: classes6.dex */
public class C11220pQ implements AbstractC11194or {

    /* renamed from: a */
    public Drawable f38362a;

    /* renamed from: b */
    public final /* synthetic */ C11221pR f38363b;

    public C11220pQ(C11221pR pRVar) {
        this.f38363b = pRVar;
    }

    /* renamed from: a */
    public void m34220a(int i, int i2, int i3, int i4) {
        this.f38363b.f38370f.set(i, i2, i3, i4);
        C11221pR pRVar = this.f38363b;
        Rect rect = pRVar.f38369e;
        C11220pQ.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    /* renamed from: a */
    public boolean m34221a() {
        return this.f38363b.getPreventCornerOverlap();
    }
}
