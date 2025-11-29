package com.dlna.upnp;

/* loaded from: classes7.dex */
public class Config {
    public static final boolean DLAN_DEBUG = false;
    public static final long REQUEST_GET_INFO_INTERVAL = 2000;
    private static Config mInstance;
    private boolean hasRelTimePosCallback;

    public static Config getInstance() {
        if (mInstance == null) {
            mInstance = new Config();
        }
        return mInstance;
    }

    public boolean getHasRelTimePosCallback() {
        return this.hasRelTimePosCallback;
    }

    public void setHasRelTimePosCallback(boolean z) {
        this.hasRelTimePosCallback = z;
    }
}
