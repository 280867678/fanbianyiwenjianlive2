package com.google.android.exoplayer2.source.d0;

import android.util.Log;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.source.d0.d;
import com.google.android.exoplayer2.source.w;

/* compiled from: BaseMediaChunkOutput.java */
/* loaded from: classes.dex */
public final class b implements d.b {

    /* renamed from: c  reason: collision with root package name */
    private static final String f5091c = "BaseMediaChunkOutput";

    /* renamed from: a  reason: collision with root package name */
    private final int[] f5092a;

    /* renamed from: b  reason: collision with root package name */
    private final w[] f5093b;

    public b(int[] iArr, w[] wVarArr) {
        this.f5092a = iArr;
        this.f5093b = wVarArr;
    }

    @Override // com.google.android.exoplayer2.source.d0.d.b
    public o a(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.f5092a;
            if (i3 >= iArr.length) {
                Log.e(f5091c, "Unmatched track of type: " + i2);
                return new com.google.android.exoplayer2.e0.d();
            } else if (i2 == iArr[i3]) {
                return this.f5093b[i3];
            } else {
                i3++;
            }
        }
    }

    public int[] a() {
        int[] iArr = new int[this.f5093b.length];
        int i = 0;
        while (true) {
            w[] wVarArr = this.f5093b;
            if (i >= wVarArr.length) {
                return iArr;
            }
            if (wVarArr[i] != null) {
                iArr[i] = wVarArr[i].i();
            }
            i++;
        }
    }

    public void a(long j) {
        w[] wVarArr;
        for (w wVar : this.f5093b) {
            if (wVar != null) {
                wVar.a(j);
            }
        }
    }
}
