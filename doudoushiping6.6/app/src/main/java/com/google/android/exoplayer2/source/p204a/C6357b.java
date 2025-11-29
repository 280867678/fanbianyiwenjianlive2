package com.google.android.exoplayer2.source.p204a;

import android.util.Log;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6114d;
import com.google.android.exoplayer2.source.C6585w;
import com.google.android.exoplayer2.source.p204a.C6359d;

/* renamed from: com.google.android.exoplayer2.source.a.b */
/* loaded from: classes4.dex */
public final class C6357b implements C6359d.AbstractC6361b {

    /* renamed from: a */
    private static final String f19913a = "BaseMediaChunkOutput";

    /* renamed from: b */
    private final int[] f19914b;

    /* renamed from: c */
    private final C6585w[] f19915c;

    public C6357b(int[] iArr, C6585w[] wVarArr) {
        this.f19914b = iArr;
        this.f19915c = wVarArr;
    }

    @Override // com.google.android.exoplayer2.source.p204a.C6359d.AbstractC6361b
    /* renamed from: a */
    public AbstractC6234o mo49618a(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f19914b;
            if (i3 >= iArr.length) {
                Log.e(f19913a, "Unmatched track of type: " + i2);
                return new C6114d();
            } else if (i2 == iArr[i3]) {
                return this.f19915c[i3];
            } else {
                i3++;
            }
        }
    }

    /* renamed from: a */
    public int[] m49625a() {
        int[] iArr = new int[this.f19915c.length];
        int i = 0;
        while (true) {
            C6585w[] wVarArr = this.f19915c;
            if (i >= wVarArr.length) {
                return iArr;
            }
            if (wVarArr[i] != null) {
                iArr[i] = wVarArr[i].m48795c();
            }
            i++;
        }
    }

    /* renamed from: a */
    public void m49624a(long j) {
        C6585w[] wVarArr;
        for (C6585w wVar : this.f19915c) {
            if (wVar != null) {
                wVar.m48813a(j);
            }
        }
    }
}
