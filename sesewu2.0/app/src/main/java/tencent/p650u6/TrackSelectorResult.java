package tencent.p650u6;

import tencent.p679v4.RendererConfiguration;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.u6.n */
/* loaded from: classes.dex */
public final class TrackSelectorResult {

    /* renamed from: a */
    public final int f21207a;

    /* renamed from: b */
    public final RendererConfiguration[] f21208b;

    /* renamed from: c */
    public final ExoTrackSelection[] f21209c;

    /* renamed from: d */
    public final Object f21210d;

    public TrackSelectorResult(RendererConfiguration[] u1VarArr, ExoTrackSelection[] gVarArr, Object obj) {
        this.f21208b = u1VarArr;
        this.f21209c = (ExoTrackSelection[]) gVarArr.clone();
        this.f21210d = obj;
        this.f21207a = u1VarArr.length;
    }

    /* renamed from: a */
    public boolean m3079a(TrackSelectorResult nVar, int i) {
        return nVar != null && C6958m0.m628a(this.f21208b[i], nVar.f21208b[i]) && C6958m0.m628a(this.f21209c[i], nVar.f21209c[i]);
    }

    /* renamed from: b */
    public boolean m3078b(int i) {
        return this.f21208b[i] != null;
    }
}
