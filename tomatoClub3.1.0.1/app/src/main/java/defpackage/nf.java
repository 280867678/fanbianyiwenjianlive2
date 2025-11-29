package defpackage;

import com.google.android.exoplayer2.text.b;
import com.google.android.exoplayer2.text.e;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.a0;
import java.util.Collections;
import java.util.List;

/* compiled from: SubripSubtitle.java */
/* renamed from: nf  reason: default package */
/* loaded from: classes.dex */
final class nf implements e {
    private final b[] a;
    private final long[] b;

    public nf(b[] bVarArr, long[] jArr) {
        this.a = bVarArr;
        this.b = jArr;
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a(long j) {
        int a = a0.a(this.b, j, false, false);
        if (a < this.b.length) {
            return a;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.e
    public List<b> b(long j) {
        int b = a0.b(this.b, j, true, false);
        if (b != -1) {
            b[] bVarArr = this.a;
            if (bVarArr[b] != null) {
                return Collections.singletonList(bVarArr[b]);
            }
        }
        return Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a() {
        return this.b.length;
    }

    @Override // com.google.android.exoplayer2.text.e
    public long a(int i) {
        boolean z = true;
        a.a(i >= 0);
        if (i >= this.b.length) {
            z = false;
        }
        a.a(z);
        return this.b[i];
    }
}
