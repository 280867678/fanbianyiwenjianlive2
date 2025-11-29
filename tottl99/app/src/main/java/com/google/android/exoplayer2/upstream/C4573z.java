package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.upstream.z */
/* loaded from: classes.dex */
public final class C4573z implements AbstractC4554o {

    /* renamed from: b */
    public static final C4573z f17632b = new C4573z();

    /* renamed from: c */
    public static final AbstractC4554o.AbstractC4555a f17633c = C4475c.f17328a;

    private C4573z() {
    }

    /* renamed from: p */
    public static /* synthetic */ C4573z m19830p() {
        return new C4573z();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    public long mo7588a(C4558r c4558r) {
        throw new IOException("DummyDataSource cannot be opened");
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: d */
    public void mo8484d(AbstractC4517l0 abstractC4517l0) {
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public /* synthetic */ Map mo8485j() {
        return C4522n.m19540a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
