package com.tomatolive.library.p400ui.interfaces;

import io.agora.rtc.video.VideoCanvas;

/* renamed from: com.tomatolive.library.ui.interfaces.RTCCallBack */
/* loaded from: classes5.dex */
public interface RTCCallBack {
    void onJoinChannelFail(int i);

    void onJoinFailure();

    void onJoinSuccess(String str);

    VideoCanvas onRemoteUserJoinSuccess(int i);

    void onRtcInitError();

    void onUserDropped(int i);

    void onUserQuit(int i);
}
