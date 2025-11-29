package com;

import android.content.Context;
import android.graphics.Bitmap;
import arm.ed;
import arm.f9;
import arm.p7;
import java.security.MessageDigest;

/* compiled from: ۢۢۢۢۢۖۢۖۖۖۖۖۖۢۖۢۖۢۖۢۖۢۢۢۢۖۖۖۖۢ */
/* renamed from: com.fG */
/* loaded from: classes6.dex */
public class C4665fG implements p7<ed> {

    /* renamed from: b */
    public final p7<Bitmap> f13567b;

    public C4665fG(p7<Bitmap> p7Var) {
        C11458rl.m33503a(p7Var, "Argument must not be null");
        this.f13567b = p7Var;
    }

    /* renamed from: a */
    public f9<ed> m55169a(Context context, f9<ed> f9Var, int i, int i2) {
        C4366dF dFVar = (C4366dF) f9Var.mo67801d();
        C11209pF pFVar = new C11209pF(dFVar.m56005b(), ComponentCallbacks2C7966jp.m43692a(context).f26026a);
        AbstractC2394aN a = this.f13567b.m56009a(context, pFVar, i, i2);
        if (!pFVar.equals(a)) {
            pFVar.mo67800e();
        }
        p7<Bitmap> p7Var = this.f13567b;
        dFVar.f12802a.f12801a.m52389a(p7Var, (Bitmap) a.mo67801d());
        return f9Var;
    }

    /* renamed from: a */
    public void m55168a(MessageDigest messageDigest) {
        this.f13567b.mo33573a(messageDigest);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C4665fG) {
            return this.f13567b.equals(((C4665fG) obj).f13567b);
        }
        return false;
    }

    public int hashCode() {
        return this.f13567b.hashCode();
    }
}
