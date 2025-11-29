package com.google.android.exoplayer2.text.p212d;

import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.d.b */
/* loaded from: classes4.dex */
final class C6631b implements AbstractC6632e {

    /* renamed from: a */
    private final C6610b[] f21463a;

    /* renamed from: b */
    private final long[] f21464b;

    public C6631b(C6610b[] bVarArr, long[] jArr) {
        this.f21463a = bVarArr;
        this.f21464b = jArr;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public int mo48454a(long j) {
        int b = C6812ad.m47746b(this.f21464b, j, false, false);
        if (b < this.f21464b.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public int mo48452b() {
        return this.f21464b.length;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public long mo48455a(int i) {
        boolean z = true;
        C6808a.m47824a(i >= 0);
        if (i >= this.f21464b.length) {
            z = false;
        }
        C6808a.m47824a(z);
        return this.f21464b[i];
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public List<C6610b> mo48451b(long j) {
        int a = C6812ad.m47762a(this.f21464b, j, true, false);
        if (a != -1) {
            C6610b[] bVarArr = this.f21463a;
            if (bVarArr[a] != null) {
                return Collections.singletonList(bVarArr[a]);
            }
        }
        return Collections.emptyList();
    }
}
