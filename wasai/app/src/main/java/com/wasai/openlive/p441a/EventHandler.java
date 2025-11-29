package com.wasai.openlive.p441a;

import io.agora.rtc.IRtcEngineEventHandler;

/* renamed from: com.wasai.openlive.a.c */
/* loaded from: classes2.dex */
public interface EventHandler {
    void onError(int i);

    void onFirstRemoteVideoDecoded(int i, int i2, int i3, int i4);

    void onJoinChannelSuccess(String str, int i, int i2);

    void onLastmileProbeResult(IRtcEngineEventHandler.LastmileProbeResult lastmileProbeResult);

    void onLastmileQuality(int i);

    void onLeaveChannel(IRtcEngineEventHandler.RtcStats rtcStats);

    void onLocalVideoStats(IRtcEngineEventHandler.LocalVideoStats localVideoStats);

    void onNetworkQuality(int i, int i2, int i3);

    void onRemoteAudioStats(IRtcEngineEventHandler.RemoteAudioStats remoteAudioStats);

    void onRemoteVideoStats(IRtcEngineEventHandler.RemoteVideoStats remoteVideoStats);

    void onRtcStats(IRtcEngineEventHandler.RtcStats rtcStats);

    void onUserEnableVideo(int i, boolean z);

    void onUserJoined(int i, int i2);

    void onUserOffline(int i, int i2);
}
