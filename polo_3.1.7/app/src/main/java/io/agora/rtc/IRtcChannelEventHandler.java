package io.agora.rtc;

import io.agora.rtc.IRtcEngineEventHandler;

/* loaded from: classes2.dex */
public abstract class IRtcChannelEventHandler {
    public void onActiveSpeaker(RtcChannel rtcChannel, int i2) {
    }

    public void onAudioPublishStateChanged(RtcChannel rtcChannel, int i2, int i3, int i4) {
    }

    public void onAudioSubscribeStateChanged(RtcChannel rtcChannel, int i2, int i3, int i4, int i5) {
    }

    public void onChannelError(RtcChannel rtcChannel, int i2) {
    }

    public void onChannelMediaRelayEvent(RtcChannel rtcChannel, int i2) {
    }

    public void onChannelMediaRelayStateChanged(RtcChannel rtcChannel, int i2, int i3) {
    }

    public void onChannelWarning(RtcChannel rtcChannel, int i2) {
    }

    public void onClientRoleChanged(RtcChannel rtcChannel, int i2, int i3) {
    }

    public void onConnectionLost(RtcChannel rtcChannel) {
    }

    public void onConnectionStateChanged(RtcChannel rtcChannel, int i2, int i3) {
    }

    public void onJoinChannelSuccess(RtcChannel rtcChannel, int i2, int i3) {
    }

    public void onLeaveChannel(RtcChannel rtcChannel, IRtcEngineEventHandler.RtcStats rtcStats) {
    }

    public void onLocalPublishFallbackToAudioOnly(RtcChannel rtcChannel, boolean z) {
    }

    public void onNetworkQuality(RtcChannel rtcChannel, int i2, int i3, int i4) {
    }

    public void onRejoinChannelSuccess(RtcChannel rtcChannel, int i2, int i3) {
    }

    public void onRemoteAudioStateChanged(RtcChannel rtcChannel, int i2, int i3, int i4, int i5) {
    }

    public void onRemoteAudioStats(RtcChannel rtcChannel, IRtcEngineEventHandler.RemoteAudioStats remoteAudioStats) {
    }

    public void onRemoteSubscribeFallbackToAudioOnly(RtcChannel rtcChannel, int i2, boolean z) {
    }

    public void onRemoteVideoStateChanged(RtcChannel rtcChannel, int i2, int i3, int i4, int i5) {
    }

    public void onRemoteVideoStats(RtcChannel rtcChannel, IRtcEngineEventHandler.RemoteVideoStats remoteVideoStats) {
    }

    public void onRequestToken(RtcChannel rtcChannel) {
    }

    public void onRtcStats(RtcChannel rtcChannel, IRtcEngineEventHandler.RtcStats rtcStats) {
    }

    public void onRtmpStreamingEvent(RtcChannel rtcChannel, String str, int i2) {
    }

    public void onRtmpStreamingStateChanged(RtcChannel rtcChannel, String str, int i2, int i3) {
    }

    public void onStreamInjectedStatus(RtcChannel rtcChannel, String str, int i2, int i3) {
    }

    public void onStreamMessage(RtcChannel rtcChannel, int i2, int i3, byte[] bArr) {
    }

    public void onStreamMessageError(RtcChannel rtcChannel, int i2, int i3, int i4, int i5, int i6) {
    }

    public void onTokenPrivilegeWillExpire(RtcChannel rtcChannel, String str) {
    }

    public void onTranscodingUpdated(RtcChannel rtcChannel) {
    }

    public void onUserJoined(RtcChannel rtcChannel, int i2, int i3) {
    }

    public void onUserOffline(RtcChannel rtcChannel, int i2, int i3) {
    }

    public void onUserSuperResolutionEnabled(RtcChannel rtcChannel, int i2, boolean z, int i3) {
    }

    public void onVideoPublishStateChanged(RtcChannel rtcChannel, int i2, int i3, int i4) {
    }

    public void onVideoSizeChanged(RtcChannel rtcChannel, int i2, int i3, int i4, int i5) {
    }

    public void onVideoSubscribeStateChanged(RtcChannel rtcChannel, int i2, int i3, int i4, int i5) {
    }
}
