package com.google.android.exoplayer2.text.p215g;

import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6808a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.g.b */
/* loaded from: classes4.dex */
final class C6649b implements AbstractC6632e {

    /* renamed from: a */
    public static final C6649b f21604a = new C6649b();

    /* renamed from: b */
    private final List<C6610b> f21605b;

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public int mo48454a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public int mo48452b() {
        return 1;
    }

    public C6649b(C6610b bVar) {
        this.f21605b = Collections.singletonList(bVar);
    }

    private C6649b() {
        this.f21605b = Collections.emptyList();
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public long mo48455a(int i) {
        C6808a.m47824a(i == 0);
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public List<C6610b> mo48451b(long j) {
        return j >= 0 ? this.f21605b : Collections.emptyList();
    }
}
