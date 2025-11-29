package defpackage;

import com.google.android.exoplayer2.text.b;
import com.google.android.exoplayer2.text.e;
import java.util.List;

/* compiled from: DvbSubtitle.java */
/* renamed from: hf  reason: default package */
/* loaded from: classes.dex */
final class hf implements e {
    private final List<b> a;

    public hf(List<b> list) {
        this.a = list;
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.text.e
    public int a(long j) {
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.e
    public long a(int i) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.e
    public List<b> b(long j) {
        return this.a;
    }
}
