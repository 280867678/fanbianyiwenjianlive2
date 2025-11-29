package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.C5952ab;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.trackselection.i */
/* loaded from: classes4.dex */
public final class C6692i {

    /* renamed from: a */
    public final int f21843a;

    /* renamed from: b */
    public final C5952ab[] f21844b;

    /* renamed from: c */
    public final C6689g f21845c;

    /* renamed from: d */
    public final Object f21846d;

    public C6692i(C5952ab[] abVarArr, AbstractC6687f[] fVarArr, Object obj) {
        this.f21844b = abVarArr;
        this.f21845c = new C6689g(fVarArr);
        this.f21846d = obj;
        this.f21843a = abVarArr.length;
    }

    /* renamed from: a */
    public boolean m48314a(int i) {
        return this.f21844b[i] != null;
    }

    /* renamed from: a */
    public boolean m48313a(C6692i iVar) {
        if (iVar == null || iVar.f21845c.f21839a != this.f21845c.f21839a) {
            return false;
        }
        for (int i = 0; i < this.f21845c.f21839a; i++) {
            if (!m48312a(iVar, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public boolean m48312a(C6692i iVar, int i) {
        return iVar != null && C6812ad.m47778a(this.f21844b[i], iVar.f21844b[i]) && C6812ad.m47778a(this.f21845c.m48320a(i), iVar.f21845c.m48320a(i));
    }
}
