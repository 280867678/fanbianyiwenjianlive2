package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaDrm.ProvisionRequest;

public final class ExoMediaDrm$DefaultProvisionRequest implements ProvisionRequest {
    private final byte[] data;
    private final String defaultUrl;

    public ExoMediaDrm$DefaultProvisionRequest(byte[] bArr, String str) {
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
