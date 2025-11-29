package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import java.io.IOException;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.upstream.z */
/* loaded from: classes.dex */
public final class C4668z implements AbstractC4649o {

    /* renamed from: b */
    public static final C4668z f17818b = new C4668z();

    /* renamed from: c */
    public static final AbstractC4649o.AbstractC4650a f17819c = C4570c.f17514a;

    private C4668z() {
    }

    /* renamed from: p */
    public static /* synthetic */ C4668z m11856p() {
        return new C4668z();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    public long mo7986a(C4653r c4653r) {
        throw new IOException("DummyDataSource cannot be opened");
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: d */
    public void mo11857d(AbstractC4612l0 abstractC4612l0) {
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public /* synthetic */ Map mo7985j() {
        return C4617n.m12094a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
