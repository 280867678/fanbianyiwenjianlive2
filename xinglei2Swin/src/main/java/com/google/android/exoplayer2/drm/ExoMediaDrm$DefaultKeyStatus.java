package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaDrm.KeyStatus;

public final class ExoMediaDrm$DefaultKeyStatus implements KeyStatus {
    private final byte[] keyId;
    private final int statusCode;

    ExoMediaDrm$DefaultKeyStatus(int i, byte[] bArr) {
        this.statusCode = i;
        this.keyId = bArr;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public byte[] getKeyId() {
        return this.keyId;
    }
}
