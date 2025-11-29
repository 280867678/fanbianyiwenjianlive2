package p114io.agora.rtc.internal;

import java.util.Iterator;
import java.util.Map;
import p114io.agora.rtc.IMetadataObserver;
import p114io.agora.rtc.RtcChannel;
import p114io.agora.rtc.internal.RtcEngineMessage;
import p114io.agora.rtc.live.LiveInjectStreamConfig;
import p114io.agora.rtc.live.LiveTranscoding;
import p114io.agora.rtc.mediaio.AgoraDefaultRender;
import p114io.agora.rtc.mediaio.IVideoSink;
import p114io.agora.rtc.models.ChannelMediaOptions;
import p114io.agora.rtc.models.ClientRoleOptions;
import p114io.agora.rtc.video.ChannelMediaInfo;
import p114io.agora.rtc.video.ChannelMediaRelayConfiguration;

/* renamed from: io.agora.rtc.internal.RtcChannelImpl */
public class RtcChannelImpl extends RtcChannel {
    private boolean mInitialized = false;
    private boolean mJoined = false;
    private long mNativeHandle = 0;
    private RtcEngineImpl mRtcEngineImpl = null;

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

    @Override // p114io.agora.rtc.RtcChannel
    public String channelId() {
        if (!this.mInitialized) {
            return "";
        }
        return nativeRtcChannelChannelId(this.mNativeHandle);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public String getCallId() {
        if (!this.mInitialized) {
            return "";
        }
        return nativeRtcChannelGetCallId(this.mNativeHandle);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int destroy() {
        if (!this.mInitialized) {
            return -7;
        }
        int destroyRtcChannel = this.mRtcEngineImpl.destroyRtcChannel(channelId());
        this.mInitialized = false;
        return destroyRtcChannel;
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int getConnectionState() {
        if (!this.mInitialized) {
            return 1;
        }
        return nativeRtcChannelGetConncetionState(this.mNativeHandle);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int enableRemoteSuperResolution(int i, boolean z) {
        if (!this.mInitialized) {
            return 1;
        }
        return nativeRtcChannelEnableRemoteSuperResolution(this.mNativeHandle, i, z);
    }

    @Override // p114io.agora.rtc.RtcChannel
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

    @Override // p114io.agora.rtc.RtcChannel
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

    @Override // p114io.agora.rtc.RtcChannel
    public int leaveChannel() {
        if (!this.mInitialized) {
            return -7;
        }
        this.mJoined = false;
        this.mRtcEngineImpl.onRtcChannelLeaveChannel();
        return nativeRtcChannelLeaveChannel(this.mNativeHandle);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int publish() {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelPublish(this.mNativeHandle);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int unpublish() {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelUnpublish(this.mNativeHandle);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int renewToken(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRenewToken(this.mNativeHandle, str);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setEncryptionSecret(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetEncryptionSecret(this.mNativeHandle, str);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setEncryptionMode(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetEncryptionMode(this.mNativeHandle, str);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int enableEncryption(boolean z, EncryptionConfig encryptionConfig) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelEnableEncryption(this.mNativeHandle, z, encryptionConfig.encryptionMode.getValue(), encryptionConfig.encryptionKey);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int registerMediaMetadataObserver(IMetadataObserver iMetadataObserver, int i) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRegisterMediaMetadataObserver(this.mNativeHandle, iMetadataObserver, i);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setClientRole(int i) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetClientRole(this.mNativeHandle, i);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setClientRole(int i, ClientRoleOptions clientRoleOptions) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetClientRoleOptions(this.mNativeHandle, i, clientRoleOptions);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setRemoteUserPriority(int i, int i2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteUserPriority(this.mNativeHandle, i, i2);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setRemoteVoicePosition(int i, double d, double d2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteVoicePosition(this.mNativeHandle, i, d, d2);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setRemoteRenderMode(int i, int i2, int i3) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteRenderModeWithMirrorMode(this.mNativeHandle, i, i2, i3);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setDefaultMuteAllRemoteAudioStreams(boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetDefaultMuteAllRemoteAudioStreams(this.mNativeHandle, z);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setDefaultMuteAllRemoteVideoStreams(boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetDefaultMuteAllRemoteVideoStreams(this.mNativeHandle, z);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int muteAllRemoteAudioStreams(boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteAllRemoteAudioStreams(this.mNativeHandle, z);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int muteRemoteAudioStream(int i, boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteRemoteAudioStream(this.mNativeHandle, i, z);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int adjustUserPlaybackSignalVolume(int i, int i2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelAdjustUserPlaybackSignalVolume(this.mNativeHandle, i, i2);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int muteAllRemoteVideoStreams(boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteAllRemoteVideoStreams(this.mNativeHandle, z);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int muteRemoteVideoStream(int i, boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelMuteRemoteVideoStream(this.mNativeHandle, i, z);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setRemoteVideoStreamType(int i, int i2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteVideoStreamType(this.mNativeHandle, i, i2);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int setRemoteDefaultVideoStreamType(int i) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSetRemoteDefaultVideoStreamType(this.mNativeHandle, i);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int createDataStream(boolean z, boolean z2) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelCreateDataStream(this.mNativeHandle, z, z2);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int sendStreamMessage(int i, byte[] bArr) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelSendStreamMessage(this.mNativeHandle, i, bArr);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int addPublishStreamUrl(String str, boolean z) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelAddPublishStreamUrl(this.mNativeHandle, str, z);
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int removePublishStreamUrl(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRemovePublishStreamUrl(this.mNativeHandle, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001e  */
    @Override // p114io.agora.rtc.RtcChannel
    public int setLiveTranscoding(LiveTranscoding liveTranscoding) {
        if (!this.mInitialized) {
            return -7;
        }
        if (liveTranscoding == null) {
            return -2;
        }
        if (liveTranscoding.getUsers() != null) {
            Iterator<LiveTranscoding.TranscodingUser> it = liveTranscoding.getUsers().iterator();
            while (it.hasNext()) {
                LiveTranscoding.TranscodingUser next = it.next();
                if (next.width <= 0 || next.height <= 0) {
                    throw new IllegalArgumentException("transcoding user's width and height must be >0");
                }
                while (it.hasNext()) {
                }
            }
        }
        return nativeRtcChannelSetLiveTranscoding(this.mNativeHandle, new RtcEngineMessage.PLiveTranscoding().marshall(liveTranscoding));
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int addInjectStreamUrl(String str, LiveInjectStreamConfig liveInjectStreamConfig) {
        if (!this.mInitialized) {
            return -7;
        }
        if (str == null || liveInjectStreamConfig == null) {
            return -2;
        }
        return nativeRtcChannelAddInjectStreamUrl(this.mNativeHandle, str, new RtcEngineMessage.PInjectStreamConfig().marshall(liveInjectStreamConfig));
    }

    @Override // p114io.agora.rtc.RtcChannel
    public int removeInjectStreamUrl(String str) {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelRemoveInjectStreamUrl(this.mNativeHandle, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002c  */
    @Override // p114io.agora.rtc.RtcChannel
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

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002c  */
    @Override // p114io.agora.rtc.RtcChannel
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

    @Override // p114io.agora.rtc.RtcChannel
    public int stopChannelMediaRelay() {
        if (!this.mInitialized) {
            return -7;
        }
        return nativeRtcChannelStopChannelMediaRelay(this.mNativeHandle);
    }

    @Override // p114io.agora.rtc.RtcChannel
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
