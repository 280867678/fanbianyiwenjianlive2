package com.dlna.upnp;

import com.dlna.upnp.entity.ClingDevice;
import org.fourthline.cling.support.model.PositionInfo;

/* loaded from: classes7.dex */
public interface IDeviceListener {
    public static final int STOP_TYPE_AUTO = 11;
    public static final int STOP_TYPE_MANUAL = 12;

    void addDevice(ClingDevice clingDevice);

    void onDeviceError(int i, String str);

    void onPause();

    void onPlay();

    void onPlaying();

    void onStop(int i);

    void playError();

    void playLoading();

    void playSuccess();

    void removeDevice(ClingDevice clingDevice);

    void videoInfo(PositionInfo positionInfo);
}
