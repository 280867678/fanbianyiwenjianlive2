package defpackage;

import android.util.Log;
import com.google.android.exoplayer2.source.m;
import defpackage.vd;

/* compiled from: BaseMediaChunkOutput.java */
/* renamed from: td  reason: default package */
/* loaded from: classes.dex */
public final class td implements vd.b {
    private final int[] a;
    private final m[] b;

    public td(int[] iArr, m[] mVarArr) {
        this.a = iArr;
        this.b = mVarArr;
    }

    @Override // defpackage.vd.b
    public ub a(int i, int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                Log.e("BaseMediaChunkOutput", "Unmatched track of type: " + i2);
                return new jb();
            } else if (i2 == iArr[i3]) {
                return this.b[i3];
            } else {
                i3++;
            }
        }
    }

    public int[] a() {
        int[] iArr = new int[this.b.length];
        int i = 0;
        while (true) {
            m[] mVarArr = this.b;
            if (i >= mVarArr.length) {
                return iArr;
            }
            if (mVarArr[i] != null) {
                iArr[i] = mVarArr[i].i();
            }
            i++;
        }
    }
}
