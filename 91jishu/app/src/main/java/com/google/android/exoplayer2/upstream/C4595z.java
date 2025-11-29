package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.upstream.z */
/* loaded from: classes.dex */
public final class C4595z implements AbstractC4576o {

    /* renamed from: b */
    public static final C4595z f17645b = new C4595z();

    /* renamed from: c */
    public static final AbstractC4576o.AbstractC4577a f17646c = C4497c.f17341a;

    private C4595z() {
    }

    /* renamed from: p */
    public static /* synthetic */ C4595z m10946p() {
        return new C4595z();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    public long mo7225a(C4580r c4580r) {
        throw new IOException("DummyDataSource cannot be opened");
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: d */
    public void mo10947d(AbstractC4539l0 abstractC4539l0) {
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public /* synthetic */ Map mo7224j() {
        return C4544n.m11184a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
