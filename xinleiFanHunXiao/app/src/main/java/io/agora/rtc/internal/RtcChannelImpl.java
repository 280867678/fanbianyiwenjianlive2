package io.agora.rtc.internal;

import io.agora.rtc.IMetadataObserver;
import io.agora.rtc.RtcChannel;
import io.agora.rtc.internal.RtcEngineMessage;
import io.agora.rtc.live.LiveInjectStreamConfig;
import io.agora.rtc.live.LiveTranscoding;
import io.agora.rtc.mediaio.AgoraDefaultRender;
import io.agora.rtc.mediaio.IVideoSink;
import io.agora.rtc.models.ChannelMediaOptions;
import io.agora.rtc.models.ClientRoleOptions;
import io.agora.rtc.video.ChannelMediaInfo;
import io.agora.rtc.video.ChannelMediaRelayConfiguration;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public class RtcChannelImpl extends RtcChannel {
    private long mNativeHandle = 0;
    private boolean mInitialized = false;
    private RtcEngineImpl mRtcEngineImpl = null;
    private boolean mJoined = false;

    private native int nativeRtcChannelAddInjectStreamUrl(long j, String str, byte[] bArr);

    private native int nativeRtcChannelAddPublishStreamUrl(long j, String str, boolean z);

    private native int nativeRtcChannelAddRemoteVideoRender(long j, int i, IVideoSink iVideoSink, int i2);

    private native int nativeRtcChannelAdjustUserPlaybackSignalVolume(long j, int i, int i2);

    private native String nativeRtcChannelChannelId(long j);

    private native int nativeRtcChannelCreateDataStream(long j, boolean z, boolean z2);

    private native int nativeRtcChannelEnableEncryption(long j, boolean z, int i, String str);

    private native int nativeRtcChannelEnableRemoteSuperResolution(long j, int i, boolean z);

    private native String nativeRtcChannelGetCallId(long j);

    private native int nativeRtcChannelGetConncetionState(long j);

    private native int nativeRtcChannelJoinChannel(long j, String str, String str2, int i, Object obj);

    private native int nativeRtcChannelJoinChannelWithUserAccount(long j, String str, String str2, Object obj);

    private native int nativeRtcChannelLeaveChannel(long j);

    private native int nativeRtcChannelMuteAllRemoteAudioStreams(long j, boolean z);

    private native int nativeRtcChannelMuteAllRemoteVideoStreams(long j, boolean z);

    private native int nativeRtcChannelMuteRemoteAudioStream(long j, int i, boolean z);

    private native int nativeRtcChannelMuteRemoteVideoStream(long j, int i, boolean z);

    private native int nativeRtcChannelPublish(long j);

    private native int nativeRtcChannelRegisterMediaMetadataObserver(long j, Object obj, int i);

    private native int nativeRtcChannelRemoveInjectStreamUrl(long j, String str);

    private native int nativeRtcChannelRemovePublishStreamUrl(long j, String str);

    private native int nativeRtcChannelRenewToken(long j, String str);

    private native int nativeRtcChannelSendStreamMessage(long j, int i, byte[] bArr);

    private native int nativeRtcChannelSetClientRole(long j, int i);

    private native int nativeRtcChannelSetClientRoleOptions(long j, int i, Object obj);

    private native int nativeRtcChannelSetDefaultMuteAllRemoteAudioStreams(long j, boolean z);

    private native int nativeRtcChannelSetDefaultMuteAllRemoteVideoStreams(long j, boolean z);

    private native int nativeRtcChannelSetEncryptionMode(long j, String str);

    private native int nativeRtcChannelSetEncryptionSecret(long j, String str);

    private native int nativeRtcChannelSetLiveTranscoding(long j, byte[] bArr);

    private native int nativeRtcChannelSetRemoteDefaultVideoStreamType(long j, int i);

    private native int nativeRtcChannelSetRemoteRenderMode(long j, int i, int i2);

    private native int nativeRtcChannelSetRemoteRenderModeWithMirrorMode(long j, int i, int i2, int i3);

    private native int nativeRtcChannelSetRemoteUserPriority(long j, int i, int i2);

    private native int nativeRtcChannelSetRemoteVideoStreamType(long j, int i, int i2);

    private native int nativeRtcChannelSetRemoteVoicePosition(long j, int i, double d, double d2);

    private native int nativeRtcChannelStartChannelMediaRelay(long j, byte[] bArr);

    private native int nativeRtcChannelStopChannelMediaRelay(long j);

    private native int nativeRtcChannelUnpublish(long j);

    private native int nativeRtcChannelUpdateChannelMediaRelay(long j, byte[] bArr);

    public boolean isInitialized() {
        return this.mInitialized;
    }

    public boolean hasJoined() {
        return this.mJoined;
    }

    public long getNativeHandle() {
        return this.mNativeHandle;
    }

    public int initialize(RtcEngineImpl rtcEngineImpl, long j) {
        this.mRtcEngineImpl = rtcEngineImpl;
        this.mNativeHandle = j;
        this.mInitialized = true;
        return 0;
    }

    @Override // io.agora.rtc.RtcChannel
    public String channelId() {
        return !this.mInitialized ? "" : nativeRtcChannelChannelId(this.mNativeHandle);
    }

    @Override // io.agora.rtc.RtcChannel
    public String getCallId() {
        return !this.mInitialized ? "" : nativeRtcChannelGetCallId(this.mNativeHandle);
    }

    @Override // io.agora.rtc.RtcChannel
    public int destroy() {
        if (!this.mInitialized) {
            return -7;
        }
        int destroyRtcChannel = this.mRtcEngineImpl.destroyRtcChannel(channelId());
        this.mInitialized = false;
        return destroyRtcChannel;
    }

    @Override // io.agora.rtc.RtcChannel
    public int getConnectionState() {
        if (!this.mInitialized) {
            return 1;
        }
        return nativeRtcChannelGetConncetionState(this.mNativeHandle);
    }

    @Override // io.agora.rtc.RtcChannel
    public int enableRemoteSuperResolution(int i, boolean z) {
        if (!this.mInitialized) {
            return 1;
        }
        return nativeRtcChannelEnableRemoteSuperResolution(this.mNativeHandle, i, z);
    }

    @Override // io.agora.rtc.RtcChannel
    public int joinChannel(String str, String str2, int i, ChannelMediaOptions channelMediaOptions) {
        if (!this.mInitialized || this.mRtcEngineImpl.getContext() == null) {
            return -7;
        }
        if (channelMediaOptions == null) {
            return -2;
        }
        this.mRtcEngineImpl.onRtcChannelJoinChannel();
        this.mJoined = true;
        return nativeRtcChannelJoinChannel(this.mNativeHandle, str, str2, i, channelMediaOptions);
    }

    @Override // io.agora.rtc.RtcChannel
    public int joinChannelWithUserAccount(String str, String str2, ChannelMediaOptions channelMediaOptions) {
        if (!this.mInitialized || this.mRtcEngineImpl.getContext() == null) {
            return -7;
        }
        if (channelMediaOptions == null) {
            return -2;
        }
        this.mRtcEngineImpl.onRtcChannelJoinChannel();
        this.mJoined = true;
        return nativeRtcChannelJoinChannelWithUserAccount(this.mNativeHandle, str, str2, channelMediaOptions);
    }

    @Override // io.agora.rtc.RtcChannel
    public int leaveChannel() {
        if (!this.mInitialized) {
            return -7;
        }
        this.mJoined = false;
        this.mRtcEngineImpl.onRtcChannelLeaveChannel();
        return nativeRtcChannelLeaveChannel(this.mNativeHandle);
    }

    @Override // io.agora.rtc.RtcChannel
    public int publish() {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelPublish(this.mNativeHandle);
    }

    @Override // io.agora.rtc.RtcChannel
    public int unpublish() {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelUnpublish(this.mNativeHandle);
    }

    @Override // io.agora.rtc.RtcChannel
    public int renewToken(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRenewToken(this.mNativeHandle, str);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setEncryptionSecret(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetEncryptionSecret(this.mNativeHandle, str);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setEncryptionMode(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetEncryptionMode(this.mNativeHandle, str);
    }

    @Override // io.agora.rtc.RtcChannel
    public int enableEncryption(boolean z, EncryptionConfig encryptionConfig) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelEnableEncryption(this.mNativeHandle, z, encryptionConfig.encryptionMode.getValue(), encryptionConfig.encryptionKey);
    }

    @Override // io.agora.rtc.RtcChannel
    public int registerMediaMetadataObserver(IMetadataObserver iMetadataObserver, int i) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRegisterMediaMetadataObserver(this.mNativeHandle, iMetadataObserver, i);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setClientRole(int i) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetClientRole(this.mNativeHandle, i);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setClientRole(int i, ClientRoleOptions clientRoleOptions) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetClientRoleOptions(this.mNativeHandle, i, clientRoleOptions);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setRemoteUserPriority(int i, int i2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteUserPriority(this.mNativeHandle, i, i2);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setRemoteVoicePosition(int i, double d, double d2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteVoicePosition(this.mNativeHandle, i, d, d2);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setRemoteRenderMode(int i, int i2, int i3) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteRenderModeWithMirrorMode(this.mNativeHandle, i, i2, i3);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setDefaultMuteAllRemoteAudioStreams(boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetDefaultMuteAllRemoteAudioStreams(this.mNativeHandle, z);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setDefaultMuteAllRemoteVideoStreams(boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetDefaultMuteAllRemoteVideoStreams(this.mNativeHandle, z);
    }

    @Override // io.agora.rtc.RtcChannel
    public int muteAllRemoteAudioStreams(boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteAllRemoteAudioStreams(this.mNativeHandle, z);
    }

    @Override // io.agora.rtc.RtcChannel
    public int muteRemoteAudioStream(int i, boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteRemoteAudioStream(this.mNativeHandle, i, z);
    }

    @Override // io.agora.rtc.RtcChannel
    public int adjustUserPlaybackSignalVolume(int i, int i2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelAdjustUserPlaybackSignalVolume(this.mNativeHandle, i, i2);
    }

    @Override // io.agora.rtc.RtcChannel
    public int muteAllRemoteVideoStreams(boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteAllRemoteVideoStreams(this.mNativeHandle, z);
    }

    @Override // io.agora.rtc.RtcChannel
    public int muteRemoteVideoStream(int i, boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteRemoteVideoStream(this.mNativeHandle, i, z);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setRemoteVideoStreamType(int i, int i2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteVideoStreamType(this.mNativeHandle, i, i2);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setRemoteDefaultVideoStreamType(int i) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteDefaultVideoStreamType(this.mNativeHandle, i);
    }

    @Override // io.agora.rtc.RtcChannel
    public int createDataStream(boolean z, boolean z2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelCreateDataStream(this.mNativeHandle, z, z2);
    }

    @Override // io.agora.rtc.RtcChannel
    public int sendStreamMessage(int i, byte[] bArr) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSendStreamMessage(this.mNativeHandle, i, bArr);
    }

    @Override // io.agora.rtc.RtcChannel
    public int addPublishStreamUrl(String str, boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelAddPublishStreamUrl(this.mNativeHandle, str, z);
    }

    @Override // io.agora.rtc.RtcChannel
    public int removePublishStreamUrl(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRemovePublishStreamUrl(this.mNativeHandle, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    @Override // io.agora.rtc.RtcChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int setLiveTranscoding(LiveTranscoding liveTranscoding) {
        if (!this.mInitialized) {
            return -7;
        }
        if (liveTranscoding == null) {
            return -2;
        }
        if (liveTranscoding.getUsers() != null) {
            Iterator<LiveTranscoding.TranscodingUser> it2 = liveTranscoding.getUsers().iterator();
            while (it2.hasNext()) {
                LiveTranscoding.TranscodingUser next = it2.next();
                if (next.width <= 0 || next.height <= 0) {
                    throw new IllegalArgumentException("transcoding user's width and height must be >0");
                }
                while (it2.hasNext()) {
                }
            }
        }
        return nativeRtcChannelSetLiveTranscoding(this.mNativeHandle, new RtcEngineMessage.PLiveTranscoding().marshall(liveTranscoding));
    }

    @Override // io.agora.rtc.RtcChannel
    public int addInjectStreamUrl(String str, LiveInjectStreamConfig liveInjectStreamConfig) {
        if (!this.mInitialized) {
            return -7;
        }
        if (str == null || liveInjectStreamConfig == null) {
            return -2;
        }
        return nativeRtcChannelAddInjectStreamUrl(this.mNativeHandle, str, new RtcEngineMessage.PInjectStreamConfig().marshall(liveInjectStreamConfig));
    }

    @Override // io.agora.rtc.RtcChannel
    public int removeInjectStreamUrl(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRemoveInjectStreamUrl(this.mNativeHandle, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    @Override // io.agora.rtc.RtcChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int startChannelMediaRelay(ChannelMediaRelayConfiguration channelMediaRelayConfiguration) {
        if (!this.mInitialized) {
            return -7;
        }
        if (channelMediaRelayConfiguration == null || channelMediaRelayConfiguration.getDestChannelMediaInfos().size() == 0 || channelMediaRelayConfiguration.getSrcChannelMediaInfo() == null) {
            return -2;
        }
        for (Map.Entry<String, ChannelMediaInfo> entry : channelMediaRelayConfiguration.getDestChannelMediaInfos().entrySet()) {
            if (entry.getValue().channelName == null || entry.getValue().channelName.length() == 0) {
                return -2;
            }
            while (r1.hasNext()) {
            }
        }
        return nativeRtcChannelStartChannelMediaRelay(this.mNativeHandle, new RtcEngineMessage.PChannelMediaRelayConfiguration().marshall(channelMediaRelayConfiguration));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    @Override // io.agora.rtc.RtcChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int updateChannelMediaRelay(ChannelMediaRelayConfiguration channelMediaRelayConfiguration) {
        if (!this.mInitialized) {
            return -7;
        }
        if (channelMediaRelayConfiguration == null || channelMediaRelayConfiguration.getDestChannelMediaInfos().size() == 0 || channelMediaRelayConfiguration.getSrcChannelMediaInfo() == null) {
            return -2;
        }
        for (Map.Entry<String, ChannelMediaInfo> entry : channelMediaRelayConfiguration.getDestChannelMediaInfos().entrySet()) {
            if (entry.getValue().channelName == null || entry.getValue().channelName.length() == 0) {
                return -2;
            }
            while (r1.hasNext()) {
            }
        }
        return nativeRtcChannelUpdateChannelMediaRelay(this.mNativeHandle, new RtcEngineMessage.PChannelMediaRelayConfiguration().marshall(channelMediaRelayConfiguration));
    }

    @Override // io.agora.rtc.RtcChannel
    public int stopChannelMediaRelay() {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelStopChannelMediaRelay(this.mNativeHandle);
    }

    @Override // io.agora.rtc.RtcChannel
    public int setRemoteVideoRenderer(int i, IVideoSink iVideoSink) {
        int i2;
        if (!this.mInitialized) {
            return -7;
        }
        if (iVideoSink == null) {
            i2 = 0;
        } else {
            i2 = iVideoSink instanceof AgoraDefaultRender ? 1 : 2;
        }
        return nativeRtcChannelAddRemoteVideoRender(this.mNativeHandle, i, iVideoSink, i2);
    }
}
