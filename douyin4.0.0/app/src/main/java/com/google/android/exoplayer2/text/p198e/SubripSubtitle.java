package com.google.android.exoplayer2.text.p198e;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.e.b */
/* loaded from: classes.dex */
final class SubripSubtitle implements Subtitle {

    /* renamed from: a */
    private final Cue[] f19353a;

    /* renamed from: b */
    private final long[] f19354b;

    public SubripSubtitle(Cue[] cueArr, long[] jArr) {
        this.f19353a = cueArr;
        this.f19354b = jArr;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo23605a(long j) {
        int b = C2855ab.m22923b(this.f19354b, j, false, false);
        if (b < this.f19354b.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo23604b() {
        return this.f19354b.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo23606a(int i) {
        boolean z = true;
        Assertions.m22987a(i >= 0);
        if (i >= this.f19354b.length) {
            z = false;
        }
        Assertions.m22987a(z);
        return this.f19354b[i];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo23603b(long j) {
        int a = C2855ab.m22939a(this.f19354b, j, true, false);
        if (a != -1) {
            Cue[] cueArr = this.f19353a;
            if (cueArr[a] != null) {
                return Collections.singletonList(cueArr[a]);
            }
        }
        return Collections.emptyList();
    }
}
