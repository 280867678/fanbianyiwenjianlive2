package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaDrm;
import java.util.UUID;

/* loaded from: classes.dex */
public final class LocalMediaDrmCallback implements MediaDrmCallback {

    /* renamed from: a */
    public final byte[] f14992a;

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo29423a(UUID uuid, ExoMediaDrm.ProvisionRequest provisionRequest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.drm.MediaDrmCallback
    /* renamed from: a */
    public byte[] mo29424a(UUID uuid, ExoMediaDrm.KeyRequest keyRequest) {
        return this.f14992a;
    }
}
