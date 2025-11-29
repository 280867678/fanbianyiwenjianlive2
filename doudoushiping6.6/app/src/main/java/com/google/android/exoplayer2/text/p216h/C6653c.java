package com.google.android.exoplayer2.text.p216h;

import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6808a;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.h.c */
/* loaded from: classes4.dex */
final class C6653c implements AbstractC6632e {

    /* renamed from: a */
    private final List<C6610b> f21626a;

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

    public C6653c(List<C6610b> list) {
        this.f21626a = Collections.unmodifiableList(list);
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
        return j >= 0 ? this.f21626a : Collections.emptyList();
    }
}
