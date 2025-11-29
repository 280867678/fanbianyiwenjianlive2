package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaDrm.KeyRequest;

public final class ExoMediaDrm$DefaultKeyRequest implements KeyRequest {
    private final byte[] data;
    private final String defaultUrl;

    public ExoMediaDrm$DefaultKeyRequest(byte[] bArr, String str) {
        this.data = bArr;
        this.defaultUrl = str;
    }

    public byte[] getData() {
        return this.data;
    }

    public String getDefaultUrl() {
        return this.defaultUrl;
    }
}
