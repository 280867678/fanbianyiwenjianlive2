package p067e.p170j.p171a.p172a.p214t0;

import p067e.p170j.p171a.p172a.RendererConfiguration;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.t0.i */
/* loaded from: classes.dex */
public final class TrackSelectorResult {

    /* renamed from: a */
    public final int f16108a;

    /* renamed from: b */
    public final RendererConfiguration[] f16109b;

    /* renamed from: c */
    public final TrackSelectionArray f16110c;

    /* renamed from: d */
    public final Object f16111d;

    public TrackSelectorResult(RendererConfiguration[] c0VarArr, AbstractC4604f[] fVarArr, Object obj) {
        this.f16109b = c0VarArr;
        this.f16110c = new TrackSelectionArray(fVarArr);
        this.f16111d = obj;
        this.f16108a = c0VarArr.length;
    }

    /* renamed from: a */
    public boolean m6630a(int i) {
        return this.f16109b[i] != null;
    }

    /* renamed from: a */
    public boolean m6629a(TrackSelectorResult iVar) {
        if (iVar == null || iVar.f16110c.f16104a != this.f16110c.f16104a) {
            return false;
        }
        for (int i = 0; i < this.f16110c.f16104a; i++) {
            if (!m6628a(iVar, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public boolean m6628a(TrackSelectorResult iVar, int i) {
        return iVar != null && C4643i0.m6264a(this.f16109b[i], iVar.f16109b[i]) && C4643i0.m6264a(this.f16110c.m6635a(i), iVar.f16110c.m6635a(i));
    }
}
