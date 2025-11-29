package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.trackselection.i */
/* loaded from: classes.dex */
public final class TrackSelectorResult {

    /* renamed from: a */
    public final int f17700a;

    /* renamed from: b */
    public final RendererConfiguration[] f17701b;

    /* renamed from: c */
    public final TrackSelectionArray f17702c;

    /* renamed from: d */
    public final Object f17703d;

    public TrackSelectorResult(RendererConfiguration[] yVarArr, TrackSelection[] fVarArr, Object obj) {
        this.f17701b = yVarArr;
        this.f17702c = new TrackSelectionArray(fVarArr);
        this.f17703d = obj;
        this.f17700a = yVarArr.length;
    }

    /* renamed from: a */
    public boolean m20890a(int i) {
        return this.f17701b[i] != null;
    }

    /* renamed from: a */
    public boolean m20889a(TrackSelectorResult iVar) {
        if (iVar == null || iVar.f17702c.f17696a != this.f17702c.f17696a) {
            return false;
        }
        for (int i = 0; i < this.f17702c.f17696a; i++) {
            if (!m20888a(iVar, i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public boolean m20888a(TrackSelectorResult iVar, int i) {
        return iVar != null && C2493ab.m20370a(this.f17701b[i], iVar.f17701b[i]) && C2493ab.m20370a(this.f17702c.m20896a(i), iVar.f17702c.m20896a(i));
    }
}
