package com.slzhibo.library.p095ui.interfaces;

import p114io.agora.rtc.video.VideoCanvas;

/* renamed from: com.slzhibo.library.ui.interfaces.RTCCallBack */
public interface RTCCallBack {
    void onJoinChannelFail(int i);

    void onJoinFailure();

    void onJoinSuccess(String str);

    VideoCanvas onRemoteUserJoinSuccess(int i);

    void onRtcInitError();

    void onUserDropped(int i);

    void onUserQuit(int i);
}
