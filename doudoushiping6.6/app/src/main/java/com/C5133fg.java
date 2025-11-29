package com;

import android.graphics.Bitmap;
import arm.b9;
import arm.ed;
import arm.jf;
import arm.wc;

/* compiled from: ۢۢۢۖۖۢۖۢۖۖۖۢۢۢۢۖۖۖۖۖۢۖۢۢۖۢۖۢۢۖ */
/* renamed from: com.fg */
/* loaded from: classes6.dex */
public class C5133fg extends wc<ed> implements b9 {
    public C5133fg(C4366dF dFVar) {
        super(dFVar);
    }

    /* renamed from: a */
    public void m52497a() {
        ((C4366dF) this.f15148a).m56005b().prepareToDraw();
    }

    /* renamed from: b */
    public int m52496b() {
        C5172gC gCVar = ((C4366dF) this.f15148a).f12802a.f12801a;
        return gCVar.f15385a.mo57240c() + gCVar.f15399o;
    }

    /* renamed from: c */
    public Class<ed> m52495c() {
        return C4366dF.class;
    }

    /* renamed from: e */
    public void m52494e() {
        ((C4366dF) this.f15148a).stop();
        C4366dF dFVar = (C4366dF) this.f15148a;
        dFVar.f12805d = true;
        C5172gC gCVar = dFVar.f12802a.f12801a;
        gCVar.f15387c.clear();
        Bitmap bitmap = gCVar.f15397m;
        if (bitmap != null) {
            gCVar.f15389e.mo34249a(bitmap);
            gCVar.f15397m = null;
        }
        gCVar.f15390f = false;
        jf<?> jfVar = gCVar.f15394j;
        if (jfVar != null) {
            gCVar.f15388d.m34058a(jfVar);
            gCVar.f15394j = null;
        }
        jf<?> jfVar2 = gCVar.f15396l;
        if (jfVar2 != null) {
            gCVar.f15388d.m34058a(jfVar2);
            gCVar.f15396l = null;
        }
        jf<?> jfVar3 = gCVar.f15398n;
        if (jfVar3 != null) {
            gCVar.f15388d.m34058a(jfVar3);
            gCVar.f15398n = null;
        }
        gCVar.f15385a.clear();
        gCVar.f15395k = true;
    }
}
