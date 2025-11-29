package com;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import arm.n7;

/* compiled from: ۢۢۢۢۖۢۖۢۢۢۢۢۖۖۢۖۢۢۖۖۖۖۢۢۢۢۖۢۖۢ */
/* renamed from: com.kp */
/* loaded from: classes6.dex */
public class C8019kp implements n7<Uri, Bitmap> {

    /* renamed from: a */
    public final C11492sS f26155a;

    /* renamed from: b */
    public final AbstractC3942cI f26156b;

    public C8019kp(C11492sS sSVar, AbstractC3942cI cIVar) {
        this.f26155a = sSVar;
        this.f26156b = cIVar;
    }

    /* renamed from: a */
    public AbstractC2394aN m43609a(Object obj, int i, int i2, C7637iC iCVar) {
        AbstractC2394aN a = this.f26155a.m33441a((Uri) obj);
        if (a == null) {
            return null;
        }
        return C3945cL.m57221a(this.f26156b, (Drawable) a.mo67801d(), i, i2);
    }

    /* renamed from: a */
    public boolean m43608a(Object obj, C7637iC iCVar) {
        return "android.resource".equals(((Uri) obj).getScheme());
    }
}
