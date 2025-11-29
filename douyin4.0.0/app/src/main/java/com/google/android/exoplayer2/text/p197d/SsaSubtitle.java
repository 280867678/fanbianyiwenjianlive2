package com.google.android.exoplayer2.text.p197d;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.d.b */
/* loaded from: classes.dex */
final class SsaSubtitle implements Subtitle {

    /* renamed from: a */
    private final Cue[] f19346a;

    /* renamed from: b */
    private final long[] f19347b;

    public SsaSubtitle(Cue[] cueArr, long[] jArr) {
        this.f19346a = cueArr;
        this.f19347b = jArr;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public int mo23605a(long j) {
        int b = C2855ab.m22923b(this.f19347b, j, false, false);
        if (b < this.f19347b.length) {
            return b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public int mo23604b() {
        return this.f19347b.length;
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: a */
    public long mo23606a(int i) {
        boolean z = true;
        Assertions.m22987a(i >= 0);
        if (i >= this.f19347b.length) {
            z = false;
        }
        Assertions.m22987a(z);
        return this.f19347b[i];
    }

    @Override // com.google.android.exoplayer2.text.Subtitle
    /* renamed from: b */
    public List<Cue> mo23603b(long j) {
        int a = C2855ab.m22939a(this.f19347b, j, true, false);
        if (a != -1) {
            Cue[] cueArr = this.f19346a;
            if (cueArr[a] != null) {
                return Collections.singletonList(cueArr[a]);
            }
        }
        return Collections.emptyList();
    }
}
