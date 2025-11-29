package com.google.android.exoplayer2.drm;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.g;
import com.google.android.exoplayer2.util.a;
import java.io.IOException;
import java.util.UUID;

/* compiled from: LocalMediaDrmCallback.java */
/* loaded from: classes.dex */
public final class k implements l {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f4605a;

    public k(byte[] bArr) {
        this.f4605a = (byte[]) a.a(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.l
    public byte[] a(UUID uuid, g.h hVar) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.drm.l
    public byte[] a(UUID uuid, g.d dVar, @Nullable String str) throws Exception {
        return this.f4605a;
    }
}
