package e.j.a.a.t0;

import e.j.a.a.c0;
import e.j.a.a.w0.i0;

/* compiled from: TrackSelectorResult.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f10616a;

    /* renamed from: b  reason: collision with root package name */
    public final c0[] f10617b;

    /* renamed from: c  reason: collision with root package name */
    public final g f10618c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f10619d;

    public i(c0[] c0VarArr, f[] fVarArr, Object obj) {
        this.f10617b = c0VarArr;
        this.f10618c = new g(fVarArr);
        this.f10619d = obj;
        this.f10616a = c0VarArr.length;
    }

    public boolean a(int i2) {
        return this.f10617b[i2] != null;
    }

    public boolean a(i iVar) {
        if (iVar == null || iVar.f10618c.f10612a != this.f10618c.f10612a) {
            return false;
        }
        for (int i2 = 0; i2 < this.f10618c.f10612a; i2++) {
            if (!a(iVar, i2)) {
                return false;
            }
        }
        return true;
    }

    public boolean a(i iVar, int i2) {
        return iVar != null && i0.a(this.f10617b[i2], iVar.f10617b[i2]) && i0.a(this.f10618c.a(i2), iVar.f10618c.a(i2));
    }
}
