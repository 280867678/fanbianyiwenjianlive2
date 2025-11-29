package defpackage;

import com.google.android.exoplayer2.text.b;
import com.google.android.exoplayer2.text.e;
import com.google.android.exoplayer2.util.a;
import java.util.Collections;
import java.util.List;

/* compiled from: Tx3gSubtitle.java */
/* renamed from: vf  reason: default package */
/* loaded from: classes.dex */
final class vf implements e {
    public static final vf b = new vf();
    private final List<b> a;

    public vf(b bVar) {
        this.a = Collections.singletonList(bVar);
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

    private vf() {
        this.a = Collections.emptyList();
    }
}
