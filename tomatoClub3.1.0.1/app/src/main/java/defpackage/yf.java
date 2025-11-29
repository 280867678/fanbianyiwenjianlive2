package defpackage;

import com.google.android.exoplayer2.text.b;
import com.google.android.exoplayer2.text.e;
import com.google.android.exoplayer2.util.a;
import java.util.Collections;
import java.util.List;

/* compiled from: Mp4WebvttSubtitle.java */
/* renamed from: yf  reason: default package */
/* loaded from: classes.dex */
final class yf implements e {
    private final List<b> a;

    public yf(List<b> list) {
        this.a = Collections.unmodifiableList(list);
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.text.e
    public long a(int i) {
        a.a(i == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.e
    public List<b> b(long j) {
        return j >= 0 ? this.a : Collections.emptyList();
    }
}
