package com.google.android.exoplayer2.text.p210b;

import com.google.android.exoplayer2.text.AbstractC6632e;
import com.google.android.exoplayer2.text.C6610b;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.b.c */
/* loaded from: classes4.dex */
final class C6624c implements AbstractC6632e {

    /* renamed from: a */
    private final List<C6610b> f21431a;

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public int mo48454a(long j) {
        return -1;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: a */
    public long mo48455a(int i) {
        return 0L;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public int mo48452b() {
        return 1;
    }

    public C6624c(List<C6610b> list) {
        this.f21431a = list;
    }

    @Override // com.google.android.exoplayer2.text.AbstractC6632e
    /* renamed from: b */
    public List<C6610b> mo48451b(long j) {
        return this.f21431a;
    }
}
