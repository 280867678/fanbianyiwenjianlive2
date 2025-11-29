package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.trackselection.i */
/* loaded from: classes.dex */
public final class TrackSelectorResult {

    /* renamed from: a */
    public final int f19726a;

    /* renamed from: b */
    public final RendererConfiguration[] f19727b;

    /* renamed from: c */
    public final TrackSelectionArray f19728c;

    /* renamed from: d */
    public final Object f19729d;

    public TrackSelectorResult(RendererConfiguration[] yVarArr, TrackSelection[] fVarArr, Object obj) {
        this.f19727b = yVarArr;
        this.f19728c = new TrackSelectionArray(fVarArr);
        this.f19729d = obj;
        this.f19726a = yVarArr.length;
    }

    /* renamed from: a */
    public boolean m23475a(int i) {
        return this.f19727b[i] != null;
    }

    /* renamed from: a */
    public boolean m23474a(TrackSelectorResult iVar) {
        if (iVar == null || iVar.f19728c.f19722a != this.f19728c.f19722a) {
            return false;
        }
        for (int i = 0; i < this.f19728c.f19722a; i++) {
            if (!m23473a(iVar, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public boolean m23473a(TrackSelectorResult iVar, int i) {
        return iVar != null && C2855ab.m22955a(this.f19727b[i], iVar.f19727b[i]) && C2855ab.m22955a(this.f19728c.m23481a(i), iVar.f19728c.m23481a(i));
    }
}
