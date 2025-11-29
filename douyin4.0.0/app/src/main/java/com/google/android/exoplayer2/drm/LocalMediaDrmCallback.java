package com.google.android.exoplayer2.drm;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.ExoMediaDrm;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.drm.k */
/* loaded from: classes.dex */
public final class LocalMediaDrmCallback implements MediaDrmCallback {

    /* renamed from: a */
    private final byte[] f15841a;

    public LocalMediaDrmCallback(byte[] bArr) {
        this.f15841a = (byte[]) Assertions.m22991a(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo25857a(UUID uuid, ExoMediaDrm.AbstractC2499h hVar) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo25858a(UUID uuid, ExoMediaDrm.AbstractC2495d dVar, @Nullable String str) throws Exception {
        return this.f15841a;
    }
}
