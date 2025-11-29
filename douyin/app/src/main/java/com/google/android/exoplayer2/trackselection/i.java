package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.w;

/* compiled from: TrackSelectorResult.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f5468a;

    /* renamed from: b  reason: collision with root package name */
    public final w[] f5469b;

    /* renamed from: c  reason: collision with root package name */
    public final g f5470c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f5471d;

    public i(w[] wVarArr, f[] fVarArr, Object obj) {
        this.f5469b = wVarArr;
        this.f5470c = new g(fVarArr);
        this.f5471d = obj;
        this.f5468a = wVarArr.length;
    }

    public boolean a(int i) {
        return this.f5469b[i] != null;
    }

    public boolean a(i iVar) {
        if (iVar == null || iVar.f5470c.f5464a != this.f5470c.f5464a) {
            return false;
        }
        for (int i = 0; i < this.f5470c.f5464a; i++) {
            if (!a(iVar, i)) {
                return false;
            }
        }
        return true;
    }

    public boolean a(i iVar, int i) {
        return iVar != null && b0.a(this.f5469b[i], iVar.f5469b[i]) && b0.a(this.f5470c.a(i), iVar.f5470c.a(i));
    }
}
