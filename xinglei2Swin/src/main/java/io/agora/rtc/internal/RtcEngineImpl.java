package io.agora.rtc.internal;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.hardware.Camera.CameraInfo;
import android.media.AudioManager;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiManager.WifiLock;
import android.os.Build.VERSION;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.seven.movie.search.img.SelectImg;
import com.slzhibo.library.analytics.AopConstants;
import com.yanzhenjie.permission.Permission;
import io.agora.rtc.Constants;
import io.agora.rtc.IAudioEffectManager;
import io.agora.rtc.IAudioFrameObserver;
import io.agora.rtc.IMetadataObserver;
import io.agora.rtc.IRtcChannelEventHandler;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.IRtcEngineEventHandler.AgoraFacePositionInfo;
import io.agora.rtc.IRtcEngineEventHandler.AudioVolumeInfo;
import io.agora.rtc.IRtcEngineEventHandler.RtcStats;
import io.agora.rtc.RtcChannel;
import io.agora.rtc.RtcEngineConfig;
import io.agora.rtc.RtcEngineEx;
import io.agora.rtc.audio.HardwareEarbackController;
import io.agora.rtc.internal.RtcEngineMessage.PApiCallExecuted;
import io.agora.rtc.internal.RtcEngineMessage.PCameraExposureAreaChanged;
import io.agora.rtc.internal.RtcEngineMessage.PCameraFocusAreaChanged;
import io.agora.rtc.internal.RtcEngineMessage.PChannelMediaRelayConfiguration;
import io.agora.rtc.internal.RtcEngineMessage.PCrossChannelEvent;
import io.agora.rtc.internal.RtcEngineMessage.PCrossChannelState;
import io.agora.rtc.internal.RtcEngineMessage.PFaceDetectValue;
import io.agora.rtc.internal.RtcEngineMessage.PFirstLocalAudioFrame;
import io.agora.rtc.internal.RtcEngineMessage.PFirstLocalAudioFramePublished;
import io.agora.rtc.internal.RtcEngineMessage.PFirstLocalVideoFrame;
import io.agora.rtc.internal.RtcEngineMessage.PFirstLocalVideoFramePublished;
import io.agora.rtc.internal.RtcEngineMessage.PFirstRemoteAudioFrame;
import io.agora.rtc.internal.RtcEngineMessage.PFirstRemoteVideoDecoded;
import io.agora.rtc.internal.RtcEngineMessage.PFirstRemoteVideoFrame;
import io.agora.rtc.internal.RtcEngineMessage.PInjectStreamConfig;
import io.agora.rtc.internal.RtcEngineMessage.PLiveTranscoding;
import io.agora.rtc.internal.RtcEngineMessage.PLocalAudioStat;
import io.agora.rtc.internal.RtcEngineMessage.PLocalVideoStat;
import io.agora.rtc.internal.RtcEngineMessage.PMediaResRtcStats;
import io.agora.rtc.internal.RtcEngineMessage.PMediaResSpeakersReport;
import io.agora.rtc.internal.RtcEngineMessage.PMediaResSpeakersReport.Speaker;
import io.agora.rtc.internal.RtcEngineMessage.PPublishAudioState;
import io.agora.rtc.internal.RtcEngineMessage.PPublishVideoState;
import io.agora.rtc.internal.RtcEngineMessage.PRemoteAudioStat;
import io.agora.rtc.internal.RtcEngineMessage.PRemoteAudioState;
import io.agora.rtc.internal.RtcEngineMessage.PRemoteVideoStat;
import io.agora.rtc.internal.RtcEngineMessage.PRemoteVideoStateExt;
import io.agora.rtc.internal.RtcEngineMessage.PStreamMessage;
import io.agora.rtc.internal.RtcEngineMessage.PStreamMessageError;
import io.agora.rtc.internal.RtcEngineMessage.PSubscribeAudioState;
import io.agora.rtc.internal.RtcEngineMessage.PSubscribeVideoState;
import io.agora.rtc.internal.RtcEngineMessage.PUserSuperResolutionEnabled;
import io.agora.rtc.internal.RtcEngineMessage.PVideoSizeChanged;
import io.agora.rtc.live.LiveInjectStreamConfig;
import io.agora.rtc.live.LiveTranscoding;
import io.agora.rtc.mediaio.AgoraDefaultRender;
import io.agora.rtc.mediaio.AgoraDefaultSource;
import io.agora.rtc.mediaio.IVideoSink;
import io.agora.rtc.mediaio.IVideoSource;
import io.agora.rtc.models.ClientRoleOptions;
import io.agora.rtc.models.UserInfo;
import io.agora.rtc.video.AgoraImage;
import io.agora.rtc.video.AgoraVideoFrame;
import io.agora.rtc.video.BeautyOptions;
import io.agora.rtc.video.CameraCapturerConfiguration;
import io.agora.rtc.video.CameraCapturerConfiguration.CAMERA_DIRECTION;
import io.agora.rtc.video.ChannelMediaInfo;
import io.agora.rtc.video.ChannelMediaRelayConfiguration;
import io.agora.rtc.video.VideoCanvas;
import io.agora.rtc.video.VideoEncoderConfiguration;
import io.agora.rtc.video.VideoEncoderConfiguration.VideoDimensions;
import io.agora.rtc.video.WatermarkOptions;
import io.agora.rtc.video.WatermarkOptions.Rectangle;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import javax.microedition.khronos.egl.EGLContext;
import org.bouncycastle.asn1.cmc.BodyPartID;

public class RtcEngineImpl extends RtcEngineEx implements IAudioEffectManager {
    private static final String TAG = "RtcEngine";
    public static final int VIDEO_SOURCE_TYPE_CUSTOMIZED = 2;
    public static final int VIDEO_SOURCE_TYPE_DEFAULT = 1;
    private static final int VIDEO_SOURCE_TYPE_EXTERNAL_DEPRECATED = 3;
    public static final int VIDEO_SOURCE_TYPE_NULL = 0;
    private static boolean sLibLoaded;
    static float[] sMatrix = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    AgoraFacePositionInfo[] faceRectArr;
    private IntentFilter filter = new IntentFilter();
    private long lastOrientationTs = 0;
    private int mChannelProfile = 1;
    private int mClientRole = 2;
    private WeakReference<Context> mContext;
    private RtcChannelImpl mDefaultRtcChannel = null;
    private int mExAudioChannels = 0;
    private int mExAudioSampleRate = 0;
    private boolean mLocalVideoEnabled = false;
    private long mNativeHandle = 0;
    private final LinkedList<RtcChannelImpl> mRtcChannels = new LinkedList();
    private final ConcurrentHashMap<IRtcEngineEventHandler, Integer> mRtcHandlers = new ConcurrentHashMap();
    private RtcStats mRtcStats = null;
    private int mTotalRotation = 1000;
    private BroadcastReceiver mUsbStateChangeReceiver = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            context = intent.getAction();
            intent = "android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(context);
            String str = RtcEngineImpl.TAG;
            if (!(intent == null && "android.hardware.usb.action.USB_ACCESSORY_ATTACHED".equals(context) == null)) {
                Logging.i(str, "device attached");
                RtcEngineImpl.this.refresh_device_list();
            }
            if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(context) != null || "android.hardware.usb.action.USB_ACCESSORY_DETACHED".equals(context) != null) {
                Logging.i(str, "device detached");
                RtcEngineImpl.this.refresh_device_list();
            }
        }
    };
    private boolean mUseLocalView = false;
    private int mVideoSourceType = 1;
    private WifiLock mWifiLock = null;

    private native int deliverFrame(long j, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j2, int i8);

    private native int nativeAddInjectStreamUrl(long j, String str, byte[] bArr);

    private native int nativeAddLocalVideoRender(long j, IVideoSink iVideoSink, int i);

    private native int nativeAddPublishStreamUrl(long j, String str, boolean z);

    private native int nativeAddRemoteVideoRender(long j, int i, IVideoSink iVideoSink, int i2);

    private native int nativeAddVideoCapturer(long j, IVideoSource iVideoSource, int i);

    private native int nativeAddVideoWatermark(long j, String str, boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    private static native int nativeClassInit();

    private native int nativeClearVideoWatermarks(long j);

    private native int nativeComplain(long j, String str, String str2);

    private native int nativeCreateDataStream(long j, boolean z, boolean z2);

    private native long nativeCreateRtcChannel(long j, String str);

    private native int nativeDestroy(long j);

    private static native int nativeDeviceChanged(long j);

    private native int nativeDisableVideo(long j);

    private native int nativeEnableEncryption(long j, boolean z, int i, String str);

    private native int nativeEnableLocalAudio(long j, boolean z);

    private native int nativeEnableRemoteSuperResolution(long j, int i, boolean z);

    private native int nativeEnableVideo(long j);

    private native String nativeGetCallId(long j);

    public static native String nativeGetChatEngineVersion();

    private native int nativeGetConncetionState(long j);

    private native long nativeGetDefaultRtcChannel(long j);

    public static native String nativeGetErrorDescription(int i);

    private native long nativeGetHandle(long j);

    private native int nativeGetIntParameter(long j, String str, String str2);

    private static native byte[] nativeGetOptionsByVideoProfile(long j, int i);

    private native String nativeGetParameter(long j, String str, String str2);

    private native String nativeGetParameters(long j, String str);

    private native String nativeGetProfile(long j);

    public static native String nativeGetSdkVersion();

    private native int nativeGetUserInfoByUid(long j, int i, Object obj);

    private native int nativeGetUserInfoByUserAccount(long j, String str, Object obj);

    private native boolean nativeIsSpeakerphoneEnabled(long j);

    private native int nativeJoinChannel(long j, byte[] bArr, String str, String str2, String str3, int i);

    private native int nativeJoinChannelWithUserAccount(long j, String str, String str2, String str3);

    private native int nativeLeaveChannel(long j);

    static native int nativeLog(int i, String str);

    private native String nativeMakeQualityReportUrl(long j, String str, int i, int i2, int i3);

    private native int nativeMuteAllRemoteVideoStreams(long j, boolean z);

    private native int nativeMuteLocalVideoStream(long j, boolean z);

    private native long nativeObjectInit(Object obj, String str, String str2, String str3, String str4, String str5, String str6, String str7);

    private native long nativeObjectInitWithConfig(Object obj);

    private native int nativePullAudioFrame(long j, byte[] bArr, int i);

    private native int nativePushExternalAudioFrameRawData(long j, byte[] bArr, long j2, int i, int i2);

    private native int nativeRate(long j, String str, int i, String str2);

    private native int nativeRegisterAudioFrameObserver(long j, Object obj);

    private native int nativeRegisterLocalUserAccount(long j, String str, String str2);

    private native int nativeRegisterMediaMetadataObserver(long j, Object obj, int i);

    private native int nativeRemoveInjectStreamUrl(long j, String str);

    private native int nativeRemovePublishStreamUrl(long j, String str);

    private native int nativeRemoveVideoReceiveTrack(long j, int i);

    private native int nativeRenewChannelKey(long j, String str);

    private native int nativeRenewToken(long j, String str);

    private native int nativeRtcChannelRelease(long j);

    private native int nativeSendCustomReportMessage(long j, String str, String str2, String str3, String str4, int i);

    private native int nativeSendStreamMessage(long j, int i, byte[] bArr);

    private native int nativeSetApiCallMode(long j, int i);

    private native int nativeSetAppType(long j, int i);

    private native int nativeSetAudioProfile(long j, int i, int i2);

    private native int nativeSetBeautyEffectOptions(long j, boolean z, int i, float f, float f2, float f3);

    private native int nativeSetChannelProfile(long j, int i);

    private native int nativeSetClientRole(long j, int i);

    private native int nativeSetClientRoleOptions(long j, int i, Object obj);

    private native int nativeSetDefaultAudioRoutetoSpeakerphone(long j, boolean z);

    private native int nativeSetEGL10Context(long j, EGLContext eGLContext);

    private native int nativeSetEGL10TextureId(long j, int i, EGLContext eGLContext, int i2, int i3, int i4, long j2, float[] fArr);

    private native int nativeSetEGL14Context(long j, android.opengl.EGLContext eGLContext);

    private native int nativeSetEGL14TextureId(long j, int i, android.opengl.EGLContext eGLContext, int i2, int i3, int i4, long j2, float[] fArr);

    private native int nativeSetEnableSpeakerphone(long j, boolean z);

    private native int nativeSetEncryptionSecret(long j, String str);

    private native int nativeSetLiveTranscoding(long j, byte[] bArr);

    private native int nativeSetLocalVideoMirrorMode(long j, int i);

    private native int nativeSetParameters(long j, String str);

    private native int nativeSetProfile(long j, String str, boolean z);

    private native int nativeSetRemoteRenderMode(long j, int i, int i2);

    private native int nativeSetRemoteRenderModeWithMirrorMode(long j, int i, int i2, int i3);

    private native int nativeSetRemoteUserPriority(long j, int i, int i2);

    private native int nativeSetScreenCaptureContentHint(long j, int i);

    private native int nativeSetVideoEncoderConfiguration(long j, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9);

    private native int nativeSetVideoProfileEx(long j, int i, int i2, int i3, int i4);

    private native int nativeSetupVideoLocal(long j, View view, int i, int i2);

    private native int nativeSetupVideoRemote(long j, View view, int i, String str, int i2, int i3);

    private native int nativeStartChannelMediaRelay(long j, byte[] bArr);

    private native int nativeStartDumpVideoReceiveTrack(long j, int i, String str);

    private native int nativeStartEchoTest(long j, byte[] bArr);

    private native int nativeStartEchoTestWithInterval(long j, byte[] bArr, int i);

    private native int nativeStartLastmileProbeTest(long j, byte[] bArr, boolean z, boolean z2, int i, int i2);

    private native int nativeStartPreview(long j);

    private native int nativeStopChannelMediaRelay(long j);

    private native int nativeStopDumpVideoReceiveTrack(long j);

    private native int nativeStopEchoTest(long j);

    private native int nativeStopLastmileProbeTest(long j);

    private native int nativeSwitchCamera(long j);

    private native int nativeSwitchCameraByDirection(long j, int i);

    private native int nativeSwitchChannel(long j, String str, String str2);

    private native int nativeUpdateChannelMediaRelay(long j, byte[] bArr);

    private void onLogEvent(int i, String str) {
    }

    private native int setExtVideoSource(long j, int i, int i2);

    public IAudioEffectManager getAudioEffectManager() {
        return this;
    }

    @Deprecated
    public void setPreferHeadset(boolean z) {
    }

    private void checkVoipPermissions(Context context, String str) throws SecurityException {
        if (context == null || context.checkPermission(str, Process.myPid(), Process.myUid()) != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" is not granted");
            throw new SecurityException(stringBuilder.toString());
        }
    }

    private void checkVoipPermissions(Context context) throws SecurityException {
        checkVoipPermissions(context, "android.permission.INTERNET");
        checkVoipPermissions(context, Permission.RECORD_AUDIO);
        checkVoipPermissions(context, "android.permission.MODIFY_AUDIO_SETTINGS");
        if (this.mVideoSourceType == 1 && this.mLocalVideoEnabled) {
            checkVoipPermissions(context, Permission.CAMERA);
        }
    }

    private int checkVoipPermissions(android.content.Context r4, int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = 1;
        r1 = -9;
        r2 = "RtcEngine";
        if (r5 == r0) goto L_0x0018;
    L_0x0007:
        r0 = 2;
        if (r5 == r0) goto L_0x000c;
    L_0x000a:
        r4 = -2;
        return r4;
    L_0x000c:
        r5 = "android.permission.INTERNET";	 Catch:{ SecurityException -> 0x0012 }
        r3.checkVoipPermissions(r4, r5);	 Catch:{ SecurityException -> 0x0012 }
        goto L_0x001b;
    L_0x0012:
        r4 = "Do not have Internet permission!";
        io.agora.rtc.internal.Logging.e(r2, r4);
        return r1;
    L_0x0018:
        r3.checkVoipPermissions(r4);	 Catch:{ SecurityException -> 0x001d }
    L_0x001b:
        r4 = 0;
        return r4;
    L_0x001d:
        r4 = move-exception;
        r5 = "Do not have enough permission! ";
        io.agora.rtc.internal.Logging.e(r2, r5, r4);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcEngineImpl.checkVoipPermissions(android.content.Context, int):int");
    }

    public static synchronized void loadNativeLibrary() {
        synchronized (RtcEngineImpl.class) {
            System.loadLibrary("agora-ffmpeg");
            System.loadLibrary("agora-fdkaac");
            System.loadLibrary("agora-mpg123");
            System.loadLibrary("agora-soundtouch");
            System.loadLibrary("agora-rtc-sdk");
        }
    }

    public static synchronized boolean initializeNativeLibs() {
        boolean z;
        synchronized (RtcEngineImpl.class) {
            if (!sLibLoaded) {
                loadNativeLibrary();
                sLibLoaded = nativeClassInit() == 0;
            }
            z = sLibLoaded;
        }
        return z;
    }

    public static boolean checkIfInUIThread(String str) {
        Thread currentThread = Thread.currentThread();
        Thread thread = Looper.getMainLooper().getThread();
        String str2 = TAG;
        if (currentThread == thread) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" in UI Thread");
            Logging.i(str2, stringBuilder.toString());
            return true;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(" not in UI Thread");
        Logging.i(str2, stringBuilder.toString());
        return null;
    }

    private void refresh_device_list() {
        nativeDeviceChanged(this.mNativeHandle);
    }

    private void initDeviceNotify(Context context) {
        this.filter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        this.filter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        this.filter.addAction("android.hardware.usb.action.USB_ACCESSORY_ATTACHED");
        this.filter.addAction("android.hardware.usb.action.USB_ACCESSORY_DETACHED");
        this.filter.addAction("android.hardware.usb.action.USB_STATE");
        context.registerReceiver(this.mUsbStateChangeReceiver, this.filter);
    }

    private void unRegisterBroadcstReceiver(Context context) {
        context.unregisterReceiver(this.mUsbStateChangeReceiver);
    }

    public RtcEngineImpl(Context context, String str, IRtcEngineEventHandler iRtcEngineEventHandler) throws Exception {
        this.mContext = new WeakReference(context);
        addHandler(iRtcEngineEventHandler);
        HardwareEarbackController.getInstance(context).isHardwareEarbackSupported();
        this.mNativeHandle = nativeObjectInit(context, str, "", "", "", "", "", "");
        initDeviceNotify(context);
    }

    public RtcEngineImpl(RtcEngineConfig rtcEngineConfig) throws Exception {
        this.mContext = new WeakReference(rtcEngineConfig.mContext);
        addHandler(rtcEngineConfig.mEventHandler);
        this.mNativeHandle = nativeObjectInitWithConfig(rtcEngineConfig);
        initDeviceNotify(rtcEngineConfig.mContext);
    }

    public Context getContext() {
        return (Context) this.mContext.get();
    }

    public void doDestroy() {
        try {
            Context context = (Context) this.mContext.get();
            if (context != null) {
                unRegisterBroadcstReceiver(context);
            }
        } catch (Exception e) {
            Logging.e(e.getMessage());
        }
        setExternalVideoSource(false, false, true);
        doStopMonitorSystemEvent();
        nativeDestroy(this.mNativeHandle);
        this.mNativeHandle = 0;
    }

    public void reinitialize(Context context, String str, IRtcEngineEventHandler iRtcEngineEventHandler) {
        addHandler(iRtcEngineEventHandler);
    }

    public void addHandler(IRtcEngineEventHandler iRtcEngineEventHandler) {
        this.mRtcHandlers.put(iRtcEngineEventHandler, Integer.valueOf(0));
    }

    public void removeHandler(IRtcEngineEventHandler iRtcEngineEventHandler) {
        if (this.mRtcHandlers.containsKey(iRtcEngineEventHandler)) {
            this.mRtcHandlers.remove(iRtcEngineEventHandler);
        }
    }

    private void setDeviceOrientation(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.lastOrientationTs >= 100) {
            double d = (double) i;
            Double.isNaN(d);
            int round = ((int) (Math.round(d / 90.0d) * 90)) % 360;
            int i2 = round - i;
            i2 = Math.abs(i2) < 20 ? 1 : Math.abs(i2) < 40 ? 2 : 0;
            if (round == 0 && i > 180) {
                i = 360 - i;
                if (i < 20) {
                    i2 = 1;
                } else if (i < 40) {
                    i2 = 2;
                }
            }
            if (i2 > 0) {
                try {
                    i = new CameraInfo().orientation;
                    if (i2 != 1) {
                        round += 5;
                    }
                    if (this.mTotalRotation != 0) {
                        setVideoRotateCapturedFrames(0, round);
                    }
                    this.mTotalRotation = 0;
                } catch (int i3) {
                    Logging.e(TAG, "Unable to get camera info, ", i3);
                }
            }
            this.lastOrientationTs = currentTimeMillis;
        }
    }

    private int setVideoRotateCapturedFrames(int i, int i2) {
        Object[] objArr = new Object[]{Integer.valueOf(i), Integer.valueOf(i2)};
        return setParameterObject("che.video.local.rotate_video", formatString("{\"degree\":%d,\"rotation\":%d}", objArr));
    }

    public int setupRemoteVideo(VideoCanvas videoCanvas) {
        checkIfInUIThread("setupRemoteVideo");
        if (videoCanvas == null) {
            return -1;
        }
        String str = videoCanvas.channelId;
        if (str != null) {
            return nativeSetupVideoRemote(this.mNativeHandle, videoCanvas.view, videoCanvas.renderMode, str, videoCanvas.uid, videoCanvas.mirrorMode);
        }
        return nativeSetupVideoRemote(this.mNativeHandle, videoCanvas.view, videoCanvas.renderMode, "", videoCanvas.uid, videoCanvas.mirrorMode);
    }

    public int sendCustomReportMessage(String str, String str2, String str3, String str4, int i) {
        return nativeSendCustomReportMessage(this.mNativeHandle, str, str2, str3, str4, i);
    }

    public int setupLocalVideo(VideoCanvas videoCanvas) {
        checkIfInUIThread("setupLocalVideo");
        if (this.mVideoSourceType == 3) {
            return -1;
        }
        if (videoCanvas != null) {
            this.mUseLocalView = true;
            nativeSetupVideoLocal(this.mNativeHandle, videoCanvas.view, videoCanvas.renderMode, videoCanvas.mirrorMode);
        } else {
            this.mUseLocalView = false;
            nativeSetupVideoLocal(this.mNativeHandle, null, 1, 0);
        }
        return 0;
    }

    public int setLocalRenderMode(int i) {
        return setRemoteRenderMode(0, i);
    }

    public int setLocalRenderMode(int i, int i2) {
        return setRemoteRenderMode(0, i, i2);
    }

    public int setRemoteRenderMode(int i, int i2) {
        return nativeSetRemoteRenderMode(this.mNativeHandle, (int) (((long) i) & BodyPartID.bodyIdMax), i2);
    }

    public int setRemoteRenderMode(int i, int i2, int i3) {
        return nativeSetRemoteRenderModeWithMirrorMode(this.mNativeHandle, (int) (((long) i) & BodyPartID.bodyIdMax), i2, i3);
    }

    public int setLocalVideoMirrorMode(int i) {
        return nativeSetLocalVideoMirrorMode(this.mNativeHandle, i);
    }

    private String getAssetsCacheFile(Context context, String str) {
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("wm_");
            stringBuilder.append(str.replace(File.separator, "_"));
            File file = new File(context.getCacheDir(), stringBuilder.toString());
            if (file.exists()) {
                file.delete();
            }
            context = context.getAssets().open(str);
            try {
                str = new FileOutputStream(file);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = context.read(bArr);
                    if (read > 0) {
                        str.write(bArr, 0, read);
                    } else {
                        str.close();
                        context.close();
                        return file.getAbsolutePath();
                    }
                }
            } catch (Throwable th) {
                context.close();
            }
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        }
    }

    public int addVideoWatermark(AgoraImage agoraImage) {
        WatermarkOptions watermarkOptions;
        String str = null;
        if (agoraImage != null) {
            str = agoraImage.url;
            watermarkOptions = new WatermarkOptions();
            watermarkOptions.visibleInPreview = false;
            watermarkOptions.positionInLandscapeMode = new Rectangle(agoraImage.x, agoraImage.y, agoraImage.width, agoraImage.height);
            watermarkOptions.positionInPortraitMode = watermarkOptions.positionInLandscapeMode;
        } else {
            watermarkOptions = null;
        }
        return addVideoWatermark(str, watermarkOptions);
    }

    public int addVideoWatermark(String str, WatermarkOptions watermarkOptions) {
        RtcEngineImpl rtcEngineImpl;
        WatermarkOptions watermarkOptions2 = watermarkOptions;
        if (!(str == null || TextUtils.isEmpty(str))) {
            if (watermarkOptions2 != null) {
                int i;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                int i7;
                int i8;
                int i9;
                int i10;
                Rectangle rectangle = watermarkOptions2.positionInLandscapeMode;
                if (rectangle != null) {
                    i = rectangle.x;
                    i2 = rectangle.y;
                    i3 = rectangle.width;
                    i4 = rectangle.height;
                    i5 = i2;
                    i6 = i3;
                    i3 = i;
                } else {
                    i3 = 0;
                    i5 = 0;
                    i6 = 0;
                    i4 = 0;
                }
                rectangle = watermarkOptions2.positionInPortraitMode;
                if (rectangle != null) {
                    int i11 = rectangle.x;
                    i = rectangle.y;
                    i2 = rectangle.width;
                    rtcEngineImpl = this;
                    i7 = rectangle.height;
                    i8 = i11;
                    i9 = i;
                    i10 = i2;
                } else {
                    i8 = 0;
                    i9 = 0;
                    i10 = 0;
                    i7 = 0;
                    rtcEngineImpl = this;
                }
                return nativeAddVideoWatermark(rtcEngineImpl.mNativeHandle, str, watermarkOptions2.visibleInPreview, i3, i5, i6, i4, i8, i9, i10, i7);
            }
        }
        rtcEngineImpl = this;
        return -2;
    }

    public int clearVideoWatermarks() {
        return nativeClearVideoWatermarks(this.mNativeHandle);
    }

    public int enableDualStreamMode(boolean z) {
        return setParameters(String.format("{\"rtc.dual_stream_mode\":%b,\"che.video.enableLowBitRateStream\":%d}", new Object[]{Boolean.valueOf(z), Integer.valueOf(z)}));
    }

    @Deprecated
    public void monitorHeadsetEvent(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("enter monitorHeadsetEvent:");
        stringBuilder.append(z);
        Logging.i(TAG, stringBuilder.toString());
    }

    @TargetApi(11)
    @Deprecated
    public void monitorBluetoothHeadsetEvent(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("enter monitorBluetoothHeadsetEvent:");
        stringBuilder.append(z);
        Logging.i(TAG, stringBuilder.toString());
    }

    public boolean enableHighPerfWifiMode(boolean z) {
        Context context = (Context) this.mContext.get();
        if (context == null) {
            return false;
        }
        if (z) {
            if (context.checkPermission("android.permission.WAKE_LOCK", Process.myPid(), Process.myUid())) {
                this.mWifiLock = null;
                return false;
            } else if (!this.mWifiLock) {
                this.mWifiLock = ((WifiManager) context.getSystemService(AopConstants.WIFI)).createWifiLock(3, "agora.voip.lock");
            }
        } else {
            this.mWifiLock = null;
        }
        return true;
    }

    public RtcStats getRtcStats() {
        if (this.mRtcStats == null) {
            this.mRtcStats = new RtcStats();
        }
        return this.mRtcStats;
    }

    public synchronized void updateRtcStats(PMediaResRtcStats pMediaResRtcStats) {
        RtcStats rtcStats = getRtcStats();
        if (rtcStats != null) {
            rtcStats.totalDuration = pMediaResRtcStats.totalDuration;
            rtcStats.txBytes = pMediaResRtcStats.totalTxBytes;
            rtcStats.rxBytes = pMediaResRtcStats.totalRxBytes;
            rtcStats.txAudioBytes = pMediaResRtcStats.txAudioBytes;
            rtcStats.txVideoBytes = pMediaResRtcStats.txVideoBytes;
            rtcStats.rxAudioBytes = pMediaResRtcStats.rxAudioBytes;
            rtcStats.rxVideoBytes = pMediaResRtcStats.rxVideoBytes;
            rtcStats.txKBitRate = pMediaResRtcStats.txKBitRate;
            rtcStats.rxKBitRate = pMediaResRtcStats.rxKBitRate;
            rtcStats.txAudioKBitRate = pMediaResRtcStats.txAudioKBitRate;
            rtcStats.rxAudioKBitRate = pMediaResRtcStats.rxAudioKBitRate;
            rtcStats.txVideoKBitRate = pMediaResRtcStats.txVideoKBitRate;
            rtcStats.rxVideoKBitRate = pMediaResRtcStats.rxVideoKBitRate;
            rtcStats.lastmileDelay = pMediaResRtcStats.lastmileDelay;
            rtcStats.txPacketLossRate = pMediaResRtcStats.txPacketLossRate;
            rtcStats.rxPacketLossRate = pMediaResRtcStats.rxPacketLossRate;
            rtcStats.users = pMediaResRtcStats.users;
            double d = (double) pMediaResRtcStats.cpuTotalUsage;
            Double.isNaN(d);
            rtcStats.cpuTotalUsage = d / 100.0d;
            d = (double) pMediaResRtcStats.cpuAppUsage;
            Double.isNaN(d);
            rtcStats.cpuAppUsage = d / 100.0d;
            rtcStats.gatewayRtt = pMediaResRtcStats.gatewayRtt;
            rtcStats.memoryAppUsageRatio = (double) pMediaResRtcStats.memoryAppUsageRatio;
            rtcStats.memoryTotalUsageRatio = (double) pMediaResRtcStats.memoryTotalUsageRatio;
            rtcStats.memoryAppUsageInKbytes = pMediaResRtcStats.memoryAppUsageInKbytes;
        }
    }

    private void doMonitorSystemEvent(Context context) {
        if (context != null) {
            if (context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0 && Connectivity.getNetworkType(context) == 2) {
                if (context.checkPermission("android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == null) {
                    context = this.mWifiLock;
                    if (context != null) {
                        context.acquire();
                        Logging.i(TAG, "hp connection mode detected");
                    }
                }
            }
        }
    }

    private int doCheckPermission(Context context) {
        int i = 1;
        if (this.mChannelProfile == 1) {
            i = this.mClientRole;
        }
        if (checkVoipPermissions(context, i) == null) {
            return null;
        }
        Logging.e(TAG, "can't join channel because no permission");
        return -9;
    }

    private void doJoinChannelCheck(Context context) {
        if (joinChannelFirstTimeOrAllChannelLeft()) {
            doMonitorSystemEvent(context);
            doCheckPermission(context);
        }
    }

    private void doLeaveChannelCheck() {
        if (joinChannelFirstTimeOrAllChannelLeft()) {
            doStopMonitorSystemEvent();
        }
    }

    public int joinChannel(String str, String str2, String str3, int i) {
        Context context = (Context) this.mContext.get();
        if (context == null) {
            return -7;
        }
        doJoinChannelCheck(context);
        str = nativeJoinChannel(this.mNativeHandle, null, str, str2, str3, i);
        synchronized (this) {
            if (this.mDefaultRtcChannel == null) {
                this.mDefaultRtcChannel = new RtcChannelImpl();
            }
            if (str == null) {
                this.mDefaultRtcChannel.initialize(this, nativeGetDefaultRtcChannel(this.mNativeHandle));
            }
        }
        return str;
    }

    public int switchChannel(String str, String str2) {
        return nativeSwitchChannel(this.mNativeHandle, str, str2);
    }

    private void doStopMonitorSystemEvent() {
        WifiLock wifiLock = this.mWifiLock;
        if (wifiLock != null && wifiLock.isHeld()) {
            this.mWifiLock.release();
            Logging.i(TAG, "hp connection mode ended");
        }
    }

    public int leaveChannel() {
        synchronized (this) {
            if (this.mDefaultRtcChannel != null) {
                this.mDefaultRtcChannel = null;
            }
        }
        doLeaveChannelCheck();
        return nativeLeaveChannel(this.mNativeHandle);
    }

    public int startEchoTest() {
        Context context = (Context) this.mContext.get();
        if (context == null) {
            return -7;
        }
        doMonitorSystemEvent(context);
        return nativeStartEchoTest(this.mNativeHandle, null);
    }

    public int startEchoTest(int i) {
        Context context = (Context) this.mContext.get();
        if (context == null) {
            return -7;
        }
        doMonitorSystemEvent(context);
        return nativeStartEchoTestWithInterval(this.mNativeHandle, null, i);
    }

    public int stopEchoTest() {
        return nativeStopEchoTest(this.mNativeHandle);
    }

    public int enableLastmileTest() {
        return setParameter("rtc.lastmile_test", true);
    }

    public int disableLastmileTest() {
        return setParameter("rtc.lastmile_test", false);
    }

    public int startLastmileProbeTest(LastmileProbeConfig lastmileProbeConfig) {
        Context context = (Context) this.mContext.get();
        if (context == null) {
            return -7;
        }
        doMonitorSystemEvent(context);
        return nativeStartLastmileProbeTest(this.mNativeHandle, null, lastmileProbeConfig.probeUplink, lastmileProbeConfig.probeDownlink, lastmileProbeConfig.expectedUplinkBitrate, lastmileProbeConfig.expectedDownlinkBitrate);
    }

    public int stopLastmileProbeTest() {
        return nativeStopLastmileProbeTest(this.mNativeHandle);
    }

    public int enableVideo() {
        this.mLocalVideoEnabled = true;
        return nativeEnableVideo(this.mNativeHandle);
    }

    public int disableVideo() {
        this.mLocalVideoEnabled = false;
        return nativeDisableVideo(this.mNativeHandle);
    }

    public int enableLocalVideo(boolean z) {
        this.mLocalVideoEnabled = z;
        return setParameters(String.format("{\"rtc.video.capture\":%b,\"che.video.local.capture\":%b,\"che.video.local.render\":%b,\"che.video.local.send\":%b}", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z), Boolean.valueOf(z), Boolean.valueOf(z)}));
    }

    public int startPreview() {
        if (this.mVideoSourceType == 3) {
            return -4;
        }
        return nativeStartPreview(this.mNativeHandle);
    }

    public int stopPreview() {
        return setParameter("rtc.video.preview", false);
    }

    public int enableAudio() {
        r0 = new Object[2];
        Boolean valueOf = Boolean.valueOf(true);
        r0[0] = valueOf;
        r0[1] = valueOf;
        return setParameters(formatString("{\"rtc.audio.enabled\":%b, \"che.audio.enable.recording.device\":%b}", r0));
    }

    public int enableLocalAudio(boolean z) {
        return nativeEnableLocalAudio(this.mNativeHandle, z);
    }

    public int disableAudio() {
        r0 = new Object[2];
        Boolean valueOf = Boolean.valueOf(false);
        r0[0] = valueOf;
        r0[1] = valueOf;
        return setParameters(formatString("{\"rtc.audio.enabled\":%b, \"che.audio.enable.recording.device\":%b}", r0));
    }

    public int pauseAudio() {
        return setParameter("rtc.audio.paused", true);
    }

    public int resumeAudio() {
        return setParameter("rtc.audio.paused", false);
    }

    public int muteLocalAudioStream(boolean z) {
        return setParameters(formatString("{\"rtc.audio.mute_me\":%b, \"che.audio.mute_me\":%b}", Boolean.valueOf(z), Boolean.valueOf(z)));
    }

    public int muteLocalVideoStream(boolean z) {
        return nativeMuteLocalVideoStream(this.mNativeHandle, z);
    }

    public int muteAllRemoteAudioStreams(boolean z) {
        return setParameter("rtc.audio.mute_peers", z);
    }

    public int setDefaultMuteAllRemoteAudioStreams(boolean z) {
        return setParameter("rtc.audio.set_default_mute_peers", z);
    }

    public int muteAllRemoteVideoStreams(boolean z) {
        return nativeMuteAllRemoteVideoStreams(this.mNativeHandle, z);
    }

    public int setDefaultMuteAllRemoteVideoStreams(boolean z) {
        return setParameter("rtc.video.set_default_mute_peers", z);
    }

    public int setBeautyEffectOptions(boolean z, BeautyOptions beautyOptions) {
        if (VERSION.SDK_INT < 21) {
            return true;
        }
        if (beautyOptions == null) {
            if (z) {
                return true;
            }
            beautyOptions = new BeautyOptions();
        }
        return nativeSetBeautyEffectOptions(this.mNativeHandle, z, beautyOptions.lighteningContrastLevel, beautyOptions.lighteningLevel, beautyOptions.smoothnessLevel, beautyOptions.rednessLevel);
    }

    public int muteRemoteAudioStream(int i, boolean z) {
        return setParameters(formatString("{\"rtc.audio.mute_peer\":{\"uid\":%d,\"mute\":%b}}", Long.valueOf(((long) i) & BodyPartID.bodyIdMax), Boolean.valueOf(z)));
    }

    public int adjustUserPlaybackSignalVolume(int i, int i2) {
        return setParameters(formatString("{\"che.audio.playout.uid.volume\":{\"uid\":%d,\"volume\":%d}}", Long.valueOf(((long) i) & BodyPartID.bodyIdMax), Integer.valueOf(i2)));
    }

    public int muteRemoteVideoStream(int i, boolean z) {
        return setParameters(formatString("{\"rtc.video.mute_peer\":{\"uid\":%d,\"mute\":%b}}", Long.valueOf(((long) i) & BodyPartID.bodyIdMax), Boolean.valueOf(z)));
    }

    public int renewToken(String str) {
        return str == null ? -2 : setParameter("rtc.renew_token", str);
    }

    public int registerLocalUserAccount(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                return nativeRegisterLocalUserAccount(this.mNativeHandle, str, str2);
            }
        }
        return -2;
    }

    public int joinChannelWithUserAccount(String str, String str2, String str3) {
        str = nativeJoinChannelWithUserAccount(this.mNativeHandle, str, str2, str3);
        synchronized (this) {
            if (this.mDefaultRtcChannel == null) {
                this.mDefaultRtcChannel = new RtcChannelImpl();
            }
            if (str == null) {
                this.mDefaultRtcChannel.initialize(this, nativeGetDefaultRtcChannel(this.mNativeHandle));
            }
        }
        return str;
    }

    public int getUserInfoByUserAccount(String str, UserInfo userInfo) {
        return nativeGetUserInfoByUserAccount(this.mNativeHandle, str, userInfo);
    }

    public int getUserInfoByUid(int i, UserInfo userInfo) {
        return nativeGetUserInfoByUid(this.mNativeHandle, i, userInfo);
    }

    public int setDefaultAudioRoutetoSpeakerphone(boolean z) {
        Logging.i(String.format("API call to setDefaultAudioRoutetoSpeakerphone :%b", new Object[]{Boolean.valueOf(z)}));
        return nativeSetDefaultAudioRoutetoSpeakerphone(this.mNativeHandle, z);
    }

    public int setEnableSpeakerphone(boolean z) {
        Logging.i(String.format("API call to setEnableSpeakerphone to %b", new Object[]{Boolean.valueOf(z)}));
        return nativeSetEnableSpeakerphone(this.mNativeHandle, z);
    }

    public boolean isSpeakerphoneEnabled() {
        return nativeIsSpeakerphoneEnabled(this.mNativeHandle);
    }

    public int adjustRecordingSignalVolume(int i) {
        if (i < 0) {
            i = 0;
        } else if (i > 400) {
            i = 400;
        }
        return setParameter("che.audio.record.signal.volume", i);
    }

    public int adjustPlaybackSignalVolume(int i) {
        if (i < 0) {
            i = 0;
        } else if (i > 400) {
            i = 400;
        }
        return setParameter("che.audio.playout.signal.volume", i);
    }

    public int setRecordingAudioFrameParameters(int i, int i2, int i3, int i4) {
        Object[] objArr = new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)};
        return setParameterObject("che.audio.set_capture_raw_audio_format", formatString("{\"sampleRate\":%d,\"channelCnt\":%d,\"mode\":%d,\"samplesPerCall\":%d}", objArr));
    }

    public int setPlaybackAudioFrameParameters(int i, int i2, int i3, int i4) {
        Object[] objArr = new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)};
        return setParameterObject("che.audio.set_render_raw_audio_format", formatString("{\"sampleRate\":%d,\"channelCnt\":%d,\"mode\":%d,\"samplesPerCall\":%d}", objArr));
    }

    public int setMixedAudioFrameParameters(int i, int i2) {
        Object[] objArr = new Object[]{Integer.valueOf(i), Integer.valueOf(i2)};
        return setParameterObject("che.audio.set_mixed_raw_audio_format", formatString("{\"sampleRate\":%d,\"samplesPerCall\":%d}", objArr));
    }

    public int setHighQualityAudioParameters(boolean z, boolean z2, boolean z3) {
        Object[] objArr = new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)};
        return setParameterObject("che.audio.codec.hq", formatString("{\"fullband\":%b,\"stereo\":%b,\"fullBitrate\":%b}", objArr));
    }

    public int enableInEarMonitoring(boolean z) {
        return setParameter("che.audio.headset.monitoring", z);
    }

    public int enableWebSdkInteroperability(boolean z) {
        return setParameters(String.format("{\"rtc.video.web_h264_interop_enable\":%b,\"che.video.web_h264_interop_enable\":%b}", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z)}));
    }

    public int setVideoQualityParameters(boolean z) {
        return setParameters(String.format("{\"rtc.video.prefer_frame_rate\":%b,\"che.video.prefer_frame_rate\":%b}", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z)}));
    }

    public int enableAudioVolumeIndication(int i, int i2, boolean z) {
        if (i < 0) {
            i = 0;
        }
        String str = "{\"interval\":%d,\"smooth\":%d,\"vad\":%d}";
        String str2 = "che.audio.volume_indication";
        if (z) {
            return setParameterObject(str2, formatString(str, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(1)}));
        }
        return setParameterObject(str2, formatString(str, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(0)}));
    }

    @Deprecated
    public int enableAudioQualityIndication(boolean z) {
        return setParameter("rtc.audio_quality_indication", z);
    }

    public int enableTransportQualityIndication(boolean z) {
        return setParameter("rtc.transport_quality_indication", z);
    }

    public int playRecap() {
        return setParameter("che.audio.recap.start_play", true);
    }

    public int enableRecap(int i) {
        if (i < 0) {
            i = 0;
        }
        return setParameter("che.audio.recap.interval", i);
    }

    public int setVideoProfile(int i, boolean z) {
        if (i < 0) {
            return -2;
        }
        return setParameters(formatString("{\"rtc.video.profile\":[%d,%b]}", Integer.valueOf(i), Boolean.valueOf(z)));
    }

    public int setVideoProfile(int i, int i2, int i3, int i4) {
        return nativeSetVideoProfileEx(this.mNativeHandle, i, i2, i3, i4);
    }

    public int setVideoEncoderConfiguration(VideoEncoderConfiguration videoEncoderConfiguration) {
        long j = this.mNativeHandle;
        VideoDimensions videoDimensions = videoEncoderConfiguration.dimensions;
        return nativeSetVideoEncoderConfiguration(j, videoDimensions.width, videoDimensions.height, videoEncoderConfiguration.frameRate, videoEncoderConfiguration.minFrameRate, videoEncoderConfiguration.bitrate, videoEncoderConfiguration.minBitrate, videoEncoderConfiguration.orientationMode.getValue(), videoEncoderConfiguration.degradationPrefer.getValue(), videoEncoderConfiguration.mirrorMode);
    }

    public int setAudioProfile(int i, int i2) {
        return nativeSetAudioProfile(this.mNativeHandle, i, i2);
    }

    public int monitorAudioRouteChange(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("API call monitorAudioRouteChange:");
        stringBuilder.append(z);
        Logging.i(stringBuilder.toString());
        return false;
    }

    public int switchCamera() {
        return this.mVideoSourceType != 1 ? -1 : nativeSwitchCamera(this.mNativeHandle);
    }

    private int switchCamera(CAMERA_DIRECTION camera_direction) {
        if (this.mVideoSourceType != 1) {
            return -1;
        }
        return nativeSwitchCameraByDirection(this.mNativeHandle, camera_direction.getValue());
    }

    public boolean isCameraZoomSupported() {
        return Boolean.valueOf(nativeGetParameter(this.mNativeHandle, "che.video.camera.zoom_supported", null)).booleanValue();
    }

    public boolean isCameraTorchSupported() {
        return Boolean.valueOf(nativeGetParameter(this.mNativeHandle, "che.video.camera.torch_supported", null)).booleanValue();
    }

    public boolean isCameraFocusSupported() {
        return Boolean.valueOf(nativeGetParameter(this.mNativeHandle, "che.video.camera.focus_supported", null)).booleanValue();
    }

    public boolean isCameraExposurePositionSupported() {
        return Boolean.valueOf(nativeGetParameter(this.mNativeHandle, "che.video.camera.exposure_supported", null)).booleanValue();
    }

    public boolean isCameraAutoFocusFaceModeSupported() {
        return Boolean.valueOf(nativeGetParameter(this.mNativeHandle, "che.video.camera.face_focus_supported", null)).booleanValue();
    }

    public int setCameraZoomFactor(float f) {
        return setParameter("che.video.camera.zoom", (double) f);
    }

    public float getCameraMaxZoomFactor() {
        String nativeGetParameter = nativeGetParameter(this.mNativeHandle, "che.video.camera.get_max_zoom", null);
        if (nativeGetParameter == null) {
            return 1.0f;
        }
        return Double.valueOf(nativeGetParameter).floatValue();
    }

    public int setCameraFocusPositionInPreview(float f, float f2) {
        Object[] objArr = new Object[]{Float.valueOf(f), Float.valueOf(f2), Boolean.valueOf(true)};
        return setParameterObject("che.video.camera.focus", formatString("{\"x\":%f,\"y\":%f,\"preview\":%b}", objArr));
    }

    public int setCameraExposurePosition(float f, float f2) {
        Object[] objArr = new Object[]{Float.valueOf(f), Float.valueOf(f2), Boolean.valueOf(true)};
        return setParameterObject("che.video.camera.exposure", formatString("{\"x\":%f,\"y\":%f,\"preview\":%b}", objArr));
    }

    public int setCameraTorchOn(boolean z) {
        return setParameter("che.video.camera.flash", z);
    }

    public int setCameraAutoFocusFaceModeEnabled(boolean z) {
        return setParameter("che.video.camera.face_detection", z);
    }

    public int enableFaceDetection(boolean z) {
        return setParameter("che.video.faceDistance", z);
    }

    public int enableRemoteVideo(boolean z, int i) {
        Object[] objArr = new Object[]{Boolean.valueOf(z), Long.valueOf(((long) i) & BodyPartID.bodyIdMax)};
        return setParameterObject("che.video.peer.receive", formatString("{\"enable\":%b, \"uid\":%d}", objArr));
    }

    public int stopRemoteVideo(int i) {
        return setParameter("che.video.peer.stop_video", ((long) i) & BodyPartID.bodyIdMax);
    }

    private static String formatString(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public int stopAllRemoteVideo() {
        return setParameter("che.video.peer.stop_all_renders", true);
    }

    public int startAudioRecording(String str, int i) {
        return startAudioRecording(str, 32000, i);
    }

    public int startAudioRecording(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return -2;
        }
        Object[] objArr = new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)};
        return setParameterObject("che.audio.start_recording", formatString("{\"filePath\":\"%s\", \"sampleRate\":%d, \"quality\":%d}", objArr));
    }

    public int stopAudioRecording() {
        return setParameter("che.audio.stop_recording", true);
    }

    public int startAudioMixing(String str, boolean z, boolean z2, int i) {
        Object[] objArr = new Object[]{str, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i)};
        return setParameterObject("che.audio.start_file_as_playout", formatString("{\"filePath\":\"%s\", \"loopback\":%b, \"replace\":%b, \"cycle\":%d}", objArr));
    }

    public int stopAudioMixing() {
        return setParameter("che.audio.stop_file_as_playout", true);
    }

    public int pauseAudioMixing() {
        return setParameter("che.audio.pause_file_as_playout", true);
    }

    public int resumeAudioMixing() {
        return setParameter("che.audio.pause_file_as_playout", false);
    }

    public int adjustAudioMixingVolume(int i) {
        int adjustAudioMixingPlayoutVolume = adjustAudioMixingPlayoutVolume(i);
        if (adjustAudioMixingPlayoutVolume == 0) {
            adjustAudioMixingPublishVolume(i);
        }
        return adjustAudioMixingPlayoutVolume;
    }

    public int adjustAudioMixingPlayoutVolume(int i) {
        return setParameter("che.audio.set_file_as_playout_volume", i);
    }

    public int adjustAudioMixingPublishVolume(int i) {
        return setParameter("che.audio.set_file_as_playout_publish_volume", i);
    }

    public int getAudioMixingPlayoutVolume() {
        return nativeGetIntParameter(this.mNativeHandle, "che.audio.get_file_as_playout_volume", null);
    }

    public int getAudioMixingPublishVolume() {
        return nativeGetIntParameter(this.mNativeHandle, "che.audio.get_file_as_playout_publish_volume", null);
    }

    public int getAudioMixingDuration() {
        return nativeGetIntParameter(this.mNativeHandle, "che.audio.get_mixing_file_length_ms", null);
    }

    public int getAudioMixingCurrentPosition() {
        return nativeGetIntParameter(this.mNativeHandle, "che.audio.get_mixing_file_played_ms", null);
    }

    public int setAudioMixingPosition(int i) {
        return setParameter("che.audio.mixing.file.position", i);
    }

    public int setAudioMixingPitch(int i) {
        if (i <= 12) {
            if (i >= -12) {
                return setParameter("che.audio.set_playout_file_pitch_semitones", i);
            }
        }
        return -2;
    }

    public int useExternalAudioDevice() {
        return setParameters("{\"che.audio.audioSampleRate\":32000, \"che.audio.external_device\":true}");
    }

    public int registerAudioFrameObserver(IAudioFrameObserver iAudioFrameObserver) {
        return nativeRegisterAudioFrameObserver(this.mNativeHandle, iAudioFrameObserver);
    }

    public int setExternalAudioSink(boolean z, int i, int i2) {
        if (z) {
            return setParameters(formatString("{\"che.audio.external_render\":%b,\"che.audio.external_render.pull\":%b,\"che.audio.set_render_raw_audio_format\":{\"sampleRate\":%d,\"channelCnt\":%d,\"mode\":%d}}", Boolean.valueOf(z), Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(0)));
        }
        return setParameters(formatString("{\"che.audio.external_render\":%b,\"che.audio.external_render\":%b,\"che.audio.external_render.pull\":%b}", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z), Boolean.valueOf(z)}));
    }

    public int pullPlaybackAudioFrame(byte[] bArr, int i) {
        return nativePullAudioFrame(this.mNativeHandle, bArr, i);
    }

    public int setExternalAudioSource(boolean z, int i, int i2) {
        this.mExAudioSampleRate = i;
        this.mExAudioChannels = i2;
        if (z) {
            return setParameters(formatString("{\"che.audio.external_capture\":%b,\"che.audio.external_capture.push\":%b,\"che.audio.set_capture_raw_audio_format\":{\"sampleRate\":%d,\"channelCnt\":%d,\"mode\":%d}}", Boolean.valueOf(z), Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(2)));
        }
        return setParameters(formatString("{\"che.audio.external_capture\":%b,\"che.audio.external_capture\":%b,\"che.audio.external_capture.push\":%b}", new Object[]{Boolean.valueOf(z), Boolean.valueOf(z), Boolean.valueOf(z)}));
    }

    public int pushExternalAudioFrame(byte[] bArr, long j) {
        return nativePushExternalAudioFrameRawData(this.mNativeHandle, bArr, j, this.mExAudioSampleRate, this.mExAudioChannels);
    }

    public int setLogFile(String str) {
        return setParameter("rtc.log_file", str);
    }

    public int setLogFilter(int i) {
        return setParameter("rtc.log_filter", i & Constants.LOG_FILTER_DEBUG);
    }

    public int setLogFileSize(int i) {
        return setParameter("rtc.log_size", i);
    }

    public int setProfile(String str, boolean z) {
        return nativeSetProfile(this.mNativeHandle, str, z);
    }

    public String getProfile() {
        return nativeGetProfile(this.mNativeHandle);
    }

    public int setAppType(int i) {
        return nativeSetAppType(this.mNativeHandle, i);
    }

    public int setParameters(String str) {
        return nativeSetParameters(this.mNativeHandle, str);
    }

    public String getParameters(String str) {
        return nativeGetParameters(this.mNativeHandle, str);
    }

    public String getParameter(String str, String str2) {
        return nativeGetParameter(this.mNativeHandle, str, str2);
    }

    public String makeQualityReportUrl(String str, int i, int i2, int i3) {
        return nativeMakeQualityReportUrl(this.mNativeHandle, str, i, i2, i3);
    }

    public String getCallId() {
        return nativeGetCallId(this.mNativeHandle);
    }

    public int rate(String str, int i, String str2) {
        return nativeRate(this.mNativeHandle, str, i, str2);
    }

    public int complain(String str, String str2) {
        return nativeComplain(this.mNativeHandle, str, str2);
    }

    public int setChannelProfile(int i) {
        if (i == 0) {
            setClientRole(1);
        }
        return nativeSetChannelProfile(this.mNativeHandle, i);
    }

    public int setClientRole(int i) {
        return nativeSetClientRole(this.mNativeHandle, i);
    }

    public int setClientRole(int i, ClientRoleOptions clientRoleOptions) {
        return nativeSetClientRoleOptions(this.mNativeHandle, i, clientRoleOptions);
    }

    public int setCameraCapturerConfiguration(CameraCapturerConfiguration cameraCapturerConfiguration) {
        int parameter = setParameter("che.video.camera_capture_mode", cameraCapturerConfiguration.preference.getValue());
        return parameter == 0 ? switchCamera(cameraCapturerConfiguration.cameraDirection) : parameter;
    }

    public int setRemoteVideoStreamType(int i, int i2) {
        r0 = new Object[4];
        long j = ((long) i) & BodyPartID.bodyIdMax;
        r0[0] = Long.valueOf(j);
        r0[1] = Integer.valueOf(i2);
        r0[2] = Long.valueOf(j);
        r0[3] = Integer.valueOf(i2);
        return setParameters(formatString("{\"rtc.video.set_remote_video_stream\":{\"uid\":%d,\"stream\":%d},\"che.video.setstream\":{\"uid\":%d,\"stream\":%d}}", r0));
    }

    public int setRemoteUserPriority(int i, int i2) {
        return nativeSetRemoteUserPriority(this.mNativeHandle, i, i2);
    }

    public int setRemoteDefaultVideoStreamType(int i) {
        return setParameter("rtc.video.set_remote_default_video_stream_type", i);
    }

    public int setLocalPublishFallbackOption(int i) {
        return setParameter("rtc.local_publish_fallback_option", i);
    }

    public int setRemoteSubscribeFallbackOption(int i) {
        return setParameter("rtc.remote_subscribe_fallback_option", i);
    }

    public int setEncryptionMode(String str) {
        return setParameter("rtc.encryption.mode", str);
    }

    public int setEncryptionSecret(String str) {
        return nativeSetEncryptionSecret(this.mNativeHandle, str);
    }

    public int enableEncryption(boolean z, EncryptionConfig encryptionConfig) {
        return nativeEnableEncryption(this.mNativeHandle, z, encryptionConfig.encryptionMode.getValue(), encryptionConfig.encryptionKey);
    }

    protected void onEvent(int i, byte[] bArr) {
        try {
            Iterator it = this.mRtcHandlers.keySet().iterator();
            while (it.hasNext()) {
                IRtcEngineEventHandler iRtcEngineEventHandler = (IRtcEngineEventHandler) it.next();
                if (iRtcEngineEventHandler == null) {
                    it.remove();
                } else {
                    handleEvent(i, bArr, iRtcEngineEventHandler);
                }
            }
        } catch (int i2) {
            bArr = new StringBuilder();
            bArr.append("onEvent: ");
            bArr.append(i2.toString());
            Log.e(TAG, bArr.toString());
        }
    }

    protected void onChannelEvent(String str, int i, byte[] bArr) {
        if (str != null) {
            if (str.length() > 0) {
                RtcChannel rtcChannel = null;
                synchronized (this) {
                    Iterator it = this.mRtcChannels.iterator();
                    while (it.hasNext()) {
                        RtcChannel rtcChannel2 = (RtcChannelImpl) it.next();
                        if (rtcChannel2.channelId() != null && rtcChannel2.channelId().equals(str)) {
                            rtcChannel = rtcChannel2;
                            break;
                        }
                    }
                }
                if (rtcChannel != null) {
                    if (rtcChannel.isInitialized() != null) {
                        if (rtcChannel.getEventHandler() != null) {
                            handleChannelEvent(i, bArr, rtcChannel.getEventHandler(), rtcChannel);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void handleEvent(int r10, byte[] r11, io.agora.rtc.IRtcEngineEventHandler r12) {
        /*
        r9 = this;
        if (r12 != 0) goto L_0x0003;
    L_0x0002:
        return;
    L_0x0003:
        r0 = 1101; // 0x44d float:1.543E-42 double:5.44E-321;
        if (r10 == r0) goto L_0x047a;
    L_0x0007:
        r0 = 1102; // 0x44e float:1.544E-42 double:5.445E-321;
        if (r10 == r0) goto L_0x0466;
    L_0x000b:
        r0 = 14019; // 0x36c3 float:1.9645E-41 double:6.9263E-320;
        if (r10 == r0) goto L_0x0462;
    L_0x000f:
        r0 = 14020; // 0x36c4 float:1.9646E-41 double:6.927E-320;
        if (r10 == r0) goto L_0x045e;
    L_0x0013:
        r0 = "che.audio.restart";
        r1 = "che.audio.opensl";
        r2 = " restart ADM";
        r3 = "ADM Error code ";
        r4 = "2";
        r5 = "[\"che.audio.adm.active\"]";
        r6 = "RtcEngine";
        r7 = 0;
        switch(r10) {
            case 100: goto L_0x045a;
            case 101: goto L_0x0411;
            case 102: goto L_0x03d1;
            default: goto L_0x0025;
        };
    L_0x0025:
        switch(r10) {
            case 1002: goto L_0x03cc;
            case 1104: goto L_0x037c;
            case 1106: goto L_0x0377;
            case 10001: goto L_0x036d;
            case 13001: goto L_0x034b;
            case 13010: goto L_0x0337;
            case 14000: goto L_0x0330;
            case 14001: goto L_0x032b;
            case 14002: goto L_0x0326;
            case 14003: goto L_0x0321;
            case 14004: goto L_0x031c;
            case 14005: goto L_0x0317;
            case 14006: goto L_0x0312;
            case 14007: goto L_0x030d;
            case 14008: goto L_0x0308;
            case 14009: goto L_0x0303;
            case 14010: goto L_0x02fe;
            case 14011: goto L_0x04a1;
            case 14012: goto L_0x02f9;
            case 14013: goto L_0x02f4;
            case 14014: goto L_0x02ef;
            case 14015: goto L_0x02ea;
            case 14016: goto L_0x02db;
            case 14028: goto L_0x02ca;
            case 14029: goto L_0x02c5;
            case 14030: goto L_0x02c0;
            case 14031: goto L_0x02b1;
            case 14032: goto L_0x02a2;
            case 14033: goto L_0x0291;
            case 14034: goto L_0x0280;
            case 14035: goto L_0x0266;
            case 14036: goto L_0x0261;
            case 14037: goto L_0x025c;
            case 14038: goto L_0x0257;
            case 14040: goto L_0x0252;
            case 14041: goto L_0x024d;
            case 14042: goto L_0x023c;
            case 14043: goto L_0x0237;
            case 14044: goto L_0x0232;
            case 14045: goto L_0x022d;
            case 14046: goto L_0x0228;
            case 14047: goto L_0x0223;
            case 14048: goto L_0x021e;
            case 14049: goto L_0x0219;
            default: goto L_0x0028;
        };
    L_0x0028:
        switch(r10) {
            case 1005: goto L_0x0214;
            case 1006: goto L_0x020f;
            case 1007: goto L_0x020a;
            default: goto L_0x002b;
        };
    L_0x002b:
        switch(r10) {
            case 1108: goto L_0x0205;
            case 1109: goto L_0x01f4;
            case 1110: goto L_0x01e3;
            case 1111: goto L_0x01d4;
            case 1112: goto L_0x01cf;
            default: goto L_0x002e;
        };
    L_0x002e:
        switch(r10) {
            case 1116: goto L_0x01bc;
            case 1117: goto L_0x01ad;
            case 1118: goto L_0x019c;
            case 1119: goto L_0x0189;
            case 1120: goto L_0x0178;
            default: goto L_0x0031;
        };
    L_0x0031:
        switch(r10) {
            case 13006: goto L_0x0153;
            case 13007: goto L_0x0140;
            case 13008: goto L_0x012f;
            default: goto L_0x0034;
        };
    L_0x0034:
        switch(r10) {
            case 13013: goto L_0x011e;
            case 13014: goto L_0x010d;
            case 13015: goto L_0x00fc;
            case 13016: goto L_0x00eb;
            case 13017: goto L_0x00dc;
            case 13018: goto L_0x00cd;
            case 13019: goto L_0x00bc;
            case 13020: goto L_0x0082;
            default: goto L_0x0037;
        };
    L_0x0037:
        switch(r10) {
            case 14022: goto L_0x0073;
            case 14023: goto L_0x0062;
            case 14024: goto L_0x003c;
            default: goto L_0x003a;
        };
    L_0x003a:
        goto L_0x04a1;
    L_0x003c:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PUserTransportStat;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.isAudio;
        if (r11 == 0) goto L_0x0055;
    L_0x0048:
        r11 = r10.peer_uid;
        r0 = r10.delay;
        r1 = r10.lost;
        r10 = r10.rxKBitRate;
        r12.onRemoteAudioTransportStats(r11, r0, r1, r10);
        goto L_0x04a1;
    L_0x0055:
        r11 = r10.peer_uid;
        r0 = r10.delay;
        r1 = r10.lost;
        r10 = r10.rxKBitRate;
        r12.onRemoteVideoTransportStats(r11, r0, r1, r10);
        goto L_0x04a1;
    L_0x0062:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.state;
        r12.onRemoteSubscribeFallbackToAudioOnly(r11, r10);
        goto L_0x04a1;
    L_0x0073:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PLocalFallbackStatus;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.state;
        r12.onLocalPublishFallbackToAudioOnly(r10);
        goto L_0x04a1;
    L_0x0082:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResLastmileProbeResult;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = new io.agora.rtc.IRtcEngineEventHandler$LastmileProbeResult;
        r11.<init>();
        r0 = r10.state;
        r11.state = r0;
        r0 = r10.rtt;
        r11.rtt = r0;
        r0 = r11.uplinkReport;
        r1 = r10.uplinkReport;
        r2 = r1.packetLossRate;
        r0.packetLossRate = r2;
        r2 = r1.jitter;
        r0.jitter = r2;
        r1 = r1.availableBandwidth;
        r0.availableBandwidth = r1;
        r0 = r11.downlinkReport;
        r10 = r10.downlinkReport;
        r1 = r10.packetLossRate;
        r0.packetLossRate = r1;
        r1 = r10.jitter;
        r0.jitter = r1;
        r10 = r10.availableBandwidth;
        r0.availableBandwidth = r10;
        r12.onLastmileProbeResult(r11);
        goto L_0x04a1;
    L_0x00bc:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.state;
        r12.onUserEnableLocalVideo(r11, r10);
        goto L_0x04a1;
    L_0x00cd:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResAudioEffectFinished;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.soundId;
        r12.onAudioEffectFinished(r10);
        goto L_0x04a1;
    L_0x00dc:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResLastmileQuality;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.quality;
        r12.onLastmileQuality(r10);
        goto L_0x04a1;
    L_0x00eb:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.state;
        r12.onUserEnableVideo(r11, r10);
        goto L_0x04a1;
    L_0x00fc:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.state;
        r12.onUserMuteVideo(r11, r10);
        goto L_0x04a1;
    L_0x010d:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.state;
        r12.onUserMuteAudio(r11, r10);
        goto L_0x04a1;
    L_0x011e:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserJoinedEvent;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.elapsed;
        r12.onUserJoined(r11, r10);
        goto L_0x04a1;
    L_0x012f:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserOfflineEvent;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.reason;
        r12.onUserOffline(r11, r10);
        goto L_0x04a1;
    L_0x0140:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResNetworkQuality;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r0 = r10.txQuality;
        r10 = r10.rxQuality;
        r12.onNetworkQuality(r11, r0, r10);
        goto L_0x04a1;
    L_0x0153:
        r10 = r9.mContext;
        r10 = r10.get();
        r10 = (android.content.Context) r10;
        if (r10 == 0) goto L_0x0164;
    L_0x015d:
        r10 = r9.getAudioManager(r10);
        r10.setMode(r7);
    L_0x0164:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResRtcStats;
        r10.<init>();
        r10.unmarshall(r11);
        r9.updateRtcStats(r10);
        r10 = r9.getRtcStats();
        r12.onLeaveChannel(r10);
        goto L_0x04a1;
    L_0x0178:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PStreamEvent;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.url;
        r10 = r10.error;
        r12.onRtmpStreamingEvent(r11, r10);
        goto L_0x04a1;
    L_0x0189:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PRtmpStreamingState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.url;
        r0 = r10.state;
        r10 = r10.error;
        r12.onRtmpStreamingStateChanged(r11, r0, r10);
        goto L_0x04a1;
    L_0x019c:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResLocalVideoStateChanged;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.localVideoState;
        r10 = r10.error;
        r12.onLocalVideoStateChanged(r11, r10);
        goto L_0x04a1;
    L_0x01ad:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PPrivilegeWillExpire;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.token;
        r12.onTokenPrivilegeWillExpire(r10);
        goto L_0x03cc;
    L_0x01bc:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PStreamInjectedStatus;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.url;
        r0 = r10.uid;
        r10 = r10.status;
        r12.onStreamInjectedStatus(r11, r0, r10);
        goto L_0x04a1;
    L_0x01cf:
        r12.onTranscodingUpdated();
        goto L_0x04a1;
    L_0x01d4:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PStreamUnPublished;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.url;
        r12.onStreamUnpublished(r10);
        goto L_0x04a1;
    L_0x01e3:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PStreamPublished;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.url;
        r10 = r10.error;
        r12.onStreamPublished(r11, r10);
        goto L_0x04a1;
    L_0x01f4:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PClientRoleChanged;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.oldRole;
        r10 = r10.newRole;
        r12.onClientRoleChanged(r11, r10);
        goto L_0x04a1;
    L_0x0205:
        r12.onRequestToken();
        goto L_0x04a1;
    L_0x020a:
        r12.onVideoStopped();
        goto L_0x04a1;
    L_0x020f:
        r12.onMediaEngineStartCallSuccess();
        goto L_0x04a1;
    L_0x0214:
        r12.onCameraReady();
        goto L_0x04a1;
    L_0x0219:
        r9.onUserSuperResolutionEnabled(r11, r12);
        goto L_0x04a1;
    L_0x021e:
        r9.onVideoSubscribeStateChanged(r11, r12);
        goto L_0x04a1;
    L_0x0223:
        r9.onAudioSubscribeStateChanged(r11, r12);
        goto L_0x04a1;
    L_0x0228:
        r9.onVideoPublishStateChanged(r11, r12);
        goto L_0x04a1;
    L_0x022d:
        r9.onAudioPublishStateChanged(r11, r12);
        goto L_0x04a1;
    L_0x0232:
        r9.onFirstLocalAudioFramePublished(r11, r12);
        goto L_0x04a1;
    L_0x0237:
        r9.onFacePositionChanged(r11, r12);
        goto L_0x04a1;
    L_0x023c:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResLocalAudioStateChanged;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.state;
        r10 = r10.error;
        r12.onLocalAudioStateChanged(r11, r10);
        goto L_0x04a1;
    L_0x024d:
        r9.onLocalAudioStat(r11, r12);
        goto L_0x04a1;
    L_0x0252:
        r9.onRemoteAudioStateChanged(r11, r12);
        goto L_0x04a1;
    L_0x0257:
        r9.onChannelMediaRelayEvent(r11, r12);
        goto L_0x04a1;
    L_0x025c:
        r9.onChannelMediaRelayStateChanged(r11, r12);
        goto L_0x04a1;
    L_0x0261:
        r9.onRemoteVideoStateChangedExt(r11, r12);
        goto L_0x04a1;
    L_0x0266:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PUserAccountInfo;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = new io.agora.rtc.models.UserInfo;
        r11.<init>();
        r0 = r10.uid;
        r11.uid = r0;
        r10 = r10.userAccount;
        r11.userAccount = r10;
        r12.onUserInfoUpdated(r0, r11);
        goto L_0x04a1;
    L_0x0280:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PUserAccountInfo;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.userAccount;
        r12.onLocalUserRegistered(r11, r10);
        goto L_0x04a1;
    L_0x0291:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResFirstRemoteAudioDecoded;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.elapsed;
        r12.onFirstRemoteAudioDecoded(r11, r10);
        goto L_0x04a1;
    L_0x02a2:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PAudioRoutingChanged;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.routing;
        r12.onAudioRouteChanged(r10);
        goto L_0x04a1;
    L_0x02b1:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PNetworkTypeChanged;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.type;
        r12.onNetworkTypeChanged(r10);
        goto L_0x04a1;
    L_0x02c0:
        r9.onRemoteAudioStat(r11, r12);
        goto L_0x04a1;
    L_0x02c5:
        r9.onCameraExposureAreaChanged(r11, r12);
        goto L_0x04a1;
    L_0x02ca:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PConnectionState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.state;
        r10 = r10.reason;
        r12.onConnectionStateChanged(r11, r10);
        goto L_0x04a1;
    L_0x02db:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PActiveSpeaker;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.uid;
        r12.onActiveSpeaker(r10);
        goto L_0x04a1;
    L_0x02ea:
        r9.onFirstRemoteAudioFrame(r11, r12);
        goto L_0x04a1;
    L_0x02ef:
        r9.onFirstLocalAudioFrame(r11, r12);
        goto L_0x04a1;
    L_0x02f4:
        r9.onVideoSizeChanged(r11, r12);
        goto L_0x04a1;
    L_0x02f9:
        r9.onStreamMessageError(r11, r12);
        goto L_0x04a1;
    L_0x02fe:
        r12.onConnectionInterrupted();
        goto L_0x04a1;
    L_0x0303:
        r9.onStreamMessage(r11, r12);
        goto L_0x04a1;
    L_0x0308:
        r12.onConnectionLost();
        goto L_0x04a1;
    L_0x030d:
        r9.onFirstRemoteVideoDecoded(r11, r12);
        goto L_0x04a1;
    L_0x0312:
        r9.onFirstLocalVideoFramePublished(r11, r12);
        goto L_0x04a1;
    L_0x0317:
        r9.onFirstLocalVideoFrame(r11, r12);
        goto L_0x04a1;
    L_0x031c:
        r9.onRemoteVideoStat(r11, r12);
        goto L_0x04a1;
    L_0x0321:
        r9.onLocalVideoStat(r11, r12);
        goto L_0x04a1;
    L_0x0326:
        r9.onFirstRemoteVideoFrame(r11, r12);
        goto L_0x04a1;
    L_0x032b:
        r9.onSpeakersReport(r11, r12);
        goto L_0x04a1;
    L_0x0330:
        r12 = (io.agora.rtc.IRtcEngineEventHandlerEx) r12;
        r12.onRecap(r11);
        goto L_0x04a1;
    L_0x0337:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResRtcStats;
        r10.<init>();
        r10.unmarshall(r11);
        r9.updateRtcStats(r10);
        r10 = r9.getRtcStats();
        r12.onRtcStats(r10);
        goto L_0x04a1;
    L_0x034b:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResJoinMedia;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.firstSuccess;
        if (r11 == 0) goto L_0x0362;
    L_0x0357:
        r11 = r10.channel;
        r0 = r10.uid;
        r10 = r10.elapsed;
        r12.onJoinChannelSuccess(r11, r0, r10);
        goto L_0x04a1;
    L_0x0362:
        r11 = r10.channel;
        r0 = r10.uid;
        r10 = r10.elapsed;
        r12.onRejoinChannelSuccess(r11, r0, r10);
        goto L_0x04a1;
    L_0x036d:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$MediaResSetupTime;
        r10.<init>();
        r10.unmarshall(r11);
        goto L_0x04a1;
    L_0x0377:
        r9.onApiCallExecuted(r11, r12);
        goto L_0x04a1;
    L_0x037c:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaEngineEvent;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.code;
        r0 = 10;
        if (r11 == r0) goto L_0x03c7;
    L_0x038a:
        r0 = 14;
        if (r11 == r0) goto L_0x03c1;
    L_0x038e:
        r0 = 15;
        if (r11 == r0) goto L_0x03bc;
    L_0x0392:
        switch(r11) {
            case 20: goto L_0x04a1;
            case 21: goto L_0x04a1;
            case 22: goto L_0x04a1;
            case 23: goto L_0x04a1;
            default: goto L_0x0395;
        };
    L_0x0395:
        r0 = 701; // 0x2bd float:9.82E-43 double:3.463E-321;
        if (r11 < r0) goto L_0x04a1;
    L_0x0399:
        r1 = 713; // 0x2c9 float:9.99E-43 double:3.523E-321;
        if (r11 > r1) goto L_0x04a1;
    L_0x039d:
        if (r11 < r0) goto L_0x03aa;
    L_0x039f:
        r0 = 703; // 0x2bf float:9.85E-43 double:3.473E-321;
        if (r11 > r0) goto L_0x03aa;
    L_0x03a3:
        r10 = 714; // 0x2ca float:1.0E-42 double:3.53E-321;
        r12.onAudioMixingStateChanged(r10, r11);
        goto L_0x04a1;
    L_0x03aa:
        r10 = r10.code;
        r11 = 712; // 0x2c8 float:9.98E-43 double:3.52E-321;
        if (r10 == r11) goto L_0x03b5;
    L_0x03b0:
        r12.onAudioMixingStateChanged(r10, r7);
        goto L_0x04a1;
    L_0x03b5:
        r10 = "AudioMixing restart";
        io.agora.rtc.internal.Logging.d(r6, r10);
        goto L_0x04a1;
    L_0x03bc:
        r12.onMicrophoneEnabled(r7);
        goto L_0x04a1;
    L_0x03c1:
        r10 = 1;
        r12.onMicrophoneEnabled(r10);
        goto L_0x04a1;
    L_0x03c7:
        r12.onAudioMixingFinished();
        goto L_0x04a1;
    L_0x03cc:
        r12.onMediaEngineLoadSuccess();
        goto L_0x04a1;
    L_0x03d1:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PError;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.err;
        r8 = 1019; // 0x3fb float:1.428E-42 double:5.035E-321;
        if (r11 == r8) goto L_0x03e3;
    L_0x03df:
        r8 = 1052; // 0x41c float:1.474E-42 double:5.2E-321;
        if (r11 != r8) goto L_0x040a;
    L_0x03e3:
        r11 = r9.getParameters(r5);
        r11 = r11.equals(r4);
        if (r11 == 0) goto L_0x040a;
    L_0x03ed:
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r11.append(r3);
        r3 = r10.err;
        r11.append(r3);
        r11.append(r2);
        r11 = r11.toString();
        io.agora.rtc.internal.Logging.e(r6, r11);
        r9.setParameter(r1, r7);
        r9.setParameters(r0);
    L_0x040a:
        r10 = r10.err;
        r12.onWarning(r10);
        goto L_0x04a1;
    L_0x0411:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PError;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.err;
        r8 = 1151; // 0x47f float:1.613E-42 double:5.687E-321;
        if (r11 < r8) goto L_0x0423;
    L_0x041f:
        r8 = 1164; // 0x48c float:1.631E-42 double:5.75E-321;
        if (r11 <= r8) goto L_0x0437;
    L_0x0423:
        r11 = r10.err;
        r8 = 1001; // 0x3e9 float:1.403E-42 double:4.946E-321;
        if (r11 < r8) goto L_0x0454;
    L_0x0429:
        r8 = 1033; // 0x409 float:1.448E-42 double:5.104E-321;
        if (r11 >= r8) goto L_0x0454;
    L_0x042d:
        r11 = r9.getParameters(r5);
        r11 = r11.equals(r4);
        if (r11 == 0) goto L_0x0454;
    L_0x0437:
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r11.append(r3);
        r3 = r10.err;
        r11.append(r3);
        r11.append(r2);
        r11 = r11.toString();
        io.agora.rtc.internal.Logging.e(r6, r11);
        r9.setParameter(r1, r7);
        r9.setParameters(r0);
    L_0x0454:
        r10 = r10.err;
        r12.onError(r10);
        goto L_0x04a1;
    L_0x045a:
        r9.sendLogEvent(r11);
        goto L_0x04a1;
    L_0x045e:
        r9.onCameraFocusAreaChanged(r11, r12);
        goto L_0x04a1;
    L_0x0462:
        r12.onConnectionBanned();
        goto L_0x04a1;
    L_0x0466:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResAudioQuality;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.peer_uid;
        r0 = r10.quality;
        r1 = r10.delay;
        r10 = r10.lost;
        r12.onAudioQuality(r11, r0, r1, r10);
        goto L_0x04a1;
    L_0x047a:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResTransportQuality;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.isAudio;
        if (r11 == 0) goto L_0x0494;
    L_0x0486:
        r12 = (io.agora.rtc.IRtcEngineEventHandlerEx) r12;
        r11 = r10.peer_uid;
        r0 = r10.bitrate;
        r1 = r10.delay;
        r10 = r10.lost;
        r12.onAudioTransportQuality(r11, r0, r1, r10);
        goto L_0x04a1;
    L_0x0494:
        r12 = (io.agora.rtc.IRtcEngineEventHandlerEx) r12;
        r11 = r10.peer_uid;
        r0 = r10.bitrate;
        r1 = r10.delay;
        r10 = r10.lost;
        r12.onVideoTransportQuality(r11, r0, r1, r10);
    L_0x04a1:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcEngineImpl.handleEvent(int, byte[], io.agora.rtc.IRtcEngineEventHandler):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void handleChannelEvent(int r10, byte[] r11, io.agora.rtc.IRtcChannelEventHandler r12, io.agora.rtc.internal.RtcChannelImpl r13) {
        /*
        r9 = this;
        if (r12 == 0) goto L_0x0208;
    L_0x0002:
        if (r13 != 0) goto L_0x0006;
    L_0x0004:
        goto L_0x0208;
    L_0x0006:
        r0 = "che.audio.restart";
        r1 = "che.audio.opensl";
        r2 = " restart ADM";
        r3 = "ADM Error code ";
        r4 = "RtcEngine";
        r5 = "2";
        r6 = "[\"che.audio.adm.active\"]";
        r7 = 0;
        switch(r10) {
            case 101: goto L_0x01c0;
            case 102: goto L_0x0181;
            case 1108: goto L_0x017c;
            case 1109: goto L_0x016b;
            case 1110: goto L_0x0208;
            case 1111: goto L_0x0208;
            case 1112: goto L_0x0166;
            case 1116: goto L_0x0153;
            case 1117: goto L_0x0144;
            case 1119: goto L_0x0131;
            case 13001: goto L_0x0113;
            case 13006: goto L_0x00ee;
            case 13007: goto L_0x00db;
            case 13008: goto L_0x00ca;
            case 13010: goto L_0x00b6;
            case 13013: goto L_0x00a5;
            case 13014: goto L_0x0208;
            case 14002: goto L_0x0208;
            case 14004: goto L_0x00a0;
            case 14008: goto L_0x009b;
            case 14009: goto L_0x0096;
            case 14012: goto L_0x0091;
            case 14013: goto L_0x008c;
            case 14015: goto L_0x0208;
            case 14016: goto L_0x007d;
            case 14022: goto L_0x006e;
            case 14023: goto L_0x005d;
            case 14028: goto L_0x004c;
            case 14030: goto L_0x0047;
            case 14033: goto L_0x0208;
            case 14036: goto L_0x0042;
            case 14037: goto L_0x003d;
            case 14038: goto L_0x0038;
            case 14040: goto L_0x0033;
            case 14045: goto L_0x002e;
            case 14046: goto L_0x0029;
            case 14047: goto L_0x0024;
            case 14048: goto L_0x001f;
            case 14049: goto L_0x001a;
            default: goto L_0x0018;
        };
    L_0x0018:
        goto L_0x0208;
    L_0x001a:
        r9.onRtcChannelUserSuperResolutionEnabledExt(r11, r12, r13);
        goto L_0x0208;
    L_0x001f:
        r9.onRtcChannelVideoSubscribeStateChanged(r11, r12, r13);
        goto L_0x0208;
    L_0x0024:
        r9.onRtcChannelAudioSubscribeStateChanged(r11, r12, r13);
        goto L_0x0208;
    L_0x0029:
        r9.onRtcChannelVideoPublishStateChanged(r11, r12, r13);
        goto L_0x0208;
    L_0x002e:
        r9.onRtcChannelAudioPublishStateChanged(r11, r12, r13);
        goto L_0x0208;
    L_0x0033:
        r9.onRtcChannelRemoteAudioStateChanged(r11, r12, r13);
        goto L_0x0208;
    L_0x0038:
        r9.onRtcChannelChannelMediaRelayEvent(r11, r12, r13);
        goto L_0x0208;
    L_0x003d:
        r9.onRtcChannelChannelMediaRelayStateChanged(r11, r12, r13);
        goto L_0x0208;
    L_0x0042:
        r9.onRtcChannelRemoteVideoStateChangedExt(r11, r12, r13);
        goto L_0x0208;
    L_0x0047:
        r9.onRtcChannelRemoteAudioStat(r11, r12, r13);
        goto L_0x0208;
    L_0x004c:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PConnectionState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.state;
        r10 = r10.reason;
        r12.onConnectionStateChanged(r13, r11, r10);
        goto L_0x0208;
    L_0x005d:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.state;
        r12.onRemoteSubscribeFallbackToAudioOnly(r13, r11, r10);
        goto L_0x0208;
    L_0x006e:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PLocalFallbackStatus;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.state;
        r12.onLocalPublishFallbackToAudioOnly(r13, r10);
        goto L_0x0208;
    L_0x007d:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PActiveSpeaker;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.uid;
        r12.onActiveSpeaker(r13, r10);
        goto L_0x0208;
    L_0x008c:
        r9.onRtcChannelVideoSizeChanged(r11, r12, r13);
        goto L_0x0208;
    L_0x0091:
        r9.onRtcChannelStreamMessageError(r11, r12, r13);
        goto L_0x0208;
    L_0x0096:
        r9.onRtcChannelStreamMessage(r11, r12, r13);
        goto L_0x0208;
    L_0x009b:
        r12.onConnectionLost(r13);
        goto L_0x0208;
    L_0x00a0:
        r9.onRtcChannelRemoteVideoStat(r11, r12, r13);
        goto L_0x0208;
    L_0x00a5:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserJoinedEvent;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.elapsed;
        r12.onUserJoined(r13, r11, r10);
        goto L_0x0208;
    L_0x00b6:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResRtcStats;
        r10.<init>();
        r10.unmarshall(r11);
        r9.updateRtcStats(r10);
        r10 = r9.getRtcStats();
        r12.onRtcStats(r13, r10);
        goto L_0x0208;
    L_0x00ca:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResUserOfflineEvent;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r10 = r10.reason;
        r12.onUserOffline(r13, r11, r10);
        goto L_0x0208;
    L_0x00db:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResNetworkQuality;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.uid;
        r0 = r10.txQuality;
        r10 = r10.rxQuality;
        r12.onNetworkQuality(r13, r11, r0, r10);
        goto L_0x0208;
    L_0x00ee:
        r10 = r9.mContext;
        r10 = r10.get();
        r10 = (android.content.Context) r10;
        if (r10 == 0) goto L_0x00ff;
    L_0x00f8:
        r10 = r9.getAudioManager(r10);
        r10.setMode(r7);
    L_0x00ff:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResRtcStats;
        r10.<init>();
        r10.unmarshall(r11);
        r9.updateRtcStats(r10);
        r10 = r9.getRtcStats();
        r12.onLeaveChannel(r13, r10);
        goto L_0x0208;
    L_0x0113:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PMediaResJoinMedia;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.firstSuccess;
        if (r11 == 0) goto L_0x0128;
    L_0x011f:
        r11 = r10.uid;
        r10 = r10.elapsed;
        r12.onJoinChannelSuccess(r13, r11, r10);
        goto L_0x0208;
    L_0x0128:
        r11 = r10.uid;
        r10 = r10.elapsed;
        r12.onRejoinChannelSuccess(r13, r11, r10);
        goto L_0x0208;
    L_0x0131:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PRtmpStreamingState;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.url;
        r0 = r10.state;
        r10 = r10.error;
        r12.onRtmpStreamingStateChanged(r13, r11, r0, r10);
        goto L_0x0208;
    L_0x0144:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PPrivilegeWillExpire;
        r10.<init>();
        r10.unmarshall(r11);
        r10 = r10.token;
        r12.onTokenPrivilegeWillExpire(r13, r10);
        goto L_0x0208;
    L_0x0153:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PStreamInjectedStatus;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.url;
        r0 = r10.uid;
        r10 = r10.status;
        r12.onStreamInjectedStatus(r13, r11, r0, r10);
        goto L_0x0208;
    L_0x0166:
        r12.onTranscodingUpdated(r13);
        goto L_0x0208;
    L_0x016b:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PClientRoleChanged;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.oldRole;
        r10 = r10.newRole;
        r12.onClientRoleChanged(r13, r11, r10);
        goto L_0x0208;
    L_0x017c:
        r12.onRequestToken(r13);
        goto L_0x0208;
    L_0x0181:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PError;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.err;
        r8 = 1019; // 0x3fb float:1.428E-42 double:5.035E-321;
        if (r11 == r8) goto L_0x0193;
    L_0x018f:
        r8 = 1052; // 0x41c float:1.474E-42 double:5.2E-321;
        if (r11 != r8) goto L_0x01ba;
    L_0x0193:
        r11 = r9.getParameters(r6);
        r11 = r11.equals(r5);
        if (r11 == 0) goto L_0x01ba;
    L_0x019d:
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r11.append(r3);
        r3 = r10.err;
        r11.append(r3);
        r11.append(r2);
        r11 = r11.toString();
        io.agora.rtc.internal.Logging.e(r4, r11);
        r9.setParameter(r1, r7);
        r9.setParameters(r0);
    L_0x01ba:
        r10 = r10.err;
        r12.onChannelWarning(r13, r10);
        goto L_0x0208;
    L_0x01c0:
        r10 = new io.agora.rtc.internal.RtcEngineMessage$PError;
        r10.<init>();
        r10.unmarshall(r11);
        r11 = r10.err;
        r8 = 1151; // 0x47f float:1.613E-42 double:5.687E-321;
        if (r11 < r8) goto L_0x01d2;
    L_0x01ce:
        r8 = 1164; // 0x48c float:1.631E-42 double:5.75E-321;
        if (r11 <= r8) goto L_0x01e6;
    L_0x01d2:
        r11 = r10.err;
        r8 = 1001; // 0x3e9 float:1.403E-42 double:4.946E-321;
        if (r11 < r8) goto L_0x0203;
    L_0x01d8:
        r8 = 1033; // 0x409 float:1.448E-42 double:5.104E-321;
        if (r11 >= r8) goto L_0x0203;
    L_0x01dc:
        r11 = r9.getParameters(r6);
        r11 = r11.equals(r5);
        if (r11 == 0) goto L_0x0203;
    L_0x01e6:
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r11.append(r3);
        r3 = r10.err;
        r11.append(r3);
        r11.append(r2);
        r11 = r11.toString();
        io.agora.rtc.internal.Logging.e(r4, r11);
        r9.setParameter(r1, r7);
        r9.setParameters(r0);
    L_0x0203:
        r10 = r10.err;
        r12.onChannelError(r13, r10);
    L_0x0208:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcEngineImpl.handleChannelEvent(int, byte[], io.agora.rtc.IRtcChannelEventHandler, io.agora.rtc.internal.RtcChannelImpl):void");
    }

    private void onApiCallExecuted(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PApiCallExecuted pApiCallExecuted = new PApiCallExecuted();
        pApiCallExecuted.unmarshall(bArr);
        iRtcEngineEventHandler.onApiCallExecuted(pApiCallExecuted.error, pApiCallExecuted.api, pApiCallExecuted.result);
    }

    private void onFirstRemoteVideoDecoded(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PFirstRemoteVideoDecoded pFirstRemoteVideoDecoded = new PFirstRemoteVideoDecoded();
        pFirstRemoteVideoDecoded.unmarshall(bArr);
        iRtcEngineEventHandler.onFirstRemoteVideoDecoded(pFirstRemoteVideoDecoded.uid, pFirstRemoteVideoDecoded.width, pFirstRemoteVideoDecoded.height, pFirstRemoteVideoDecoded.elapsed);
    }

    private void onCameraFocusAreaChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PCameraFocusAreaChanged pCameraFocusAreaChanged = new PCameraFocusAreaChanged();
        pCameraFocusAreaChanged.unmarshall(bArr);
        int i = pCameraFocusAreaChanged.x;
        int i2 = pCameraFocusAreaChanged.y;
        iRtcEngineEventHandler.onCameraFocusAreaChanged(new Rect(i, i2, pCameraFocusAreaChanged.width + i, pCameraFocusAreaChanged.height + i2));
    }

    private void onCameraExposureAreaChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PCameraExposureAreaChanged pCameraExposureAreaChanged = new PCameraExposureAreaChanged();
        pCameraExposureAreaChanged.unmarshall(bArr);
        int i = pCameraExposureAreaChanged.x;
        int i2 = pCameraExposureAreaChanged.y;
        iRtcEngineEventHandler.onCameraExposureAreaChanged(new Rect(i, i2, pCameraExposureAreaChanged.width + i, pCameraExposureAreaChanged.height + i2));
    }

    private void onFacePositionChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        if (bArr != null) {
            PFaceDetectValue pFaceDetectValue = new PFaceDetectValue();
            pFaceDetectValue.unmarshall(bArr);
            this.faceRectArr = null;
            bArr = pFaceDetectValue.rectArr;
            int i = 0;
            if (bArr != null && bArr.length > 0) {
                this.faceRectArr = new AgoraFacePositionInfo[bArr.length];
                while (true) {
                    bArr = pFaceDetectValue.rectArr;
                    if (i >= bArr.length) {
                        break;
                    }
                    bArr = bArr[i];
                    AgoraFacePositionInfo agoraFacePositionInfo = new AgoraFacePositionInfo();
                    agoraFacePositionInfo.x = bArr.x;
                    agoraFacePositionInfo.y = bArr.y;
                    agoraFacePositionInfo.width = bArr.width;
                    agoraFacePositionInfo.height = bArr.height;
                    agoraFacePositionInfo.distance = pFaceDetectValue.disArr[i];
                    this.faceRectArr[i] = agoraFacePositionInfo;
                    i++;
                }
            } else {
                this.faceRectArr = new AgoraFacePositionInfo[0];
            }
            iRtcEngineEventHandler.onFacePositionChanged(pFaceDetectValue.imageWidth, pFaceDetectValue.imageHeight, this.faceRectArr);
        }
    }

    private void onVideoSizeChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PVideoSizeChanged pVideoSizeChanged = new PVideoSizeChanged();
        pVideoSizeChanged.unmarshall(bArr);
        iRtcEngineEventHandler.onVideoSizeChanged(pVideoSizeChanged.uid, pVideoSizeChanged.width, pVideoSizeChanged.height, pVideoSizeChanged.rotation);
    }

    private void onRtcChannelVideoSizeChanged(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PVideoSizeChanged pVideoSizeChanged = new PVideoSizeChanged();
        pVideoSizeChanged.unmarshall(bArr);
        iRtcChannelEventHandler.onVideoSizeChanged(rtcChannelImpl, pVideoSizeChanged.uid, pVideoSizeChanged.width, pVideoSizeChanged.height, pVideoSizeChanged.rotation);
    }

    private void onRemoteAudioStateChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PRemoteAudioState pRemoteAudioState = new PRemoteAudioState();
        pRemoteAudioState.unmarshall(bArr);
        iRtcEngineEventHandler.onRemoteAudioStateChanged(pRemoteAudioState.uid, pRemoteAudioState.state, pRemoteAudioState.reason, pRemoteAudioState.elapsed);
    }

    private void onRtcChannelRemoteAudioStateChanged(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PRemoteAudioState pRemoteAudioState = new PRemoteAudioState();
        pRemoteAudioState.unmarshall(bArr);
        iRtcChannelEventHandler.onRemoteAudioStateChanged(rtcChannelImpl, pRemoteAudioState.uid, pRemoteAudioState.state, pRemoteAudioState.reason, pRemoteAudioState.elapsed);
    }

    private void onRtcChannelAudioPublishStateChanged(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PPublishAudioState pPublishAudioState = new PPublishAudioState();
        pPublishAudioState.unmarshall(bArr);
        iRtcChannelEventHandler.onAudioPublishStateChanged(rtcChannelImpl, pPublishAudioState.oldstate, pPublishAudioState.newstate, pPublishAudioState.elapsed);
    }

    private void onRtcChannelVideoPublishStateChanged(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PPublishVideoState pPublishVideoState = new PPublishVideoState();
        pPublishVideoState.unmarshall(bArr);
        iRtcChannelEventHandler.onVideoPublishStateChanged(rtcChannelImpl, pPublishVideoState.oldstate, pPublishVideoState.newstate, pPublishVideoState.elapsed);
    }

    private void onRtcChannelAudioSubscribeStateChanged(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PSubscribeAudioState pSubscribeAudioState = new PSubscribeAudioState();
        pSubscribeAudioState.unmarshall(bArr);
        iRtcChannelEventHandler.onAudioSubscribeStateChanged(rtcChannelImpl, pSubscribeAudioState.uid, pSubscribeAudioState.oldstate, pSubscribeAudioState.newstate, pSubscribeAudioState.elapsed);
    }

    private void onRtcChannelVideoSubscribeStateChanged(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PSubscribeVideoState pSubscribeVideoState = new PSubscribeVideoState();
        pSubscribeVideoState.unmarshall(bArr);
        iRtcChannelEventHandler.onVideoSubscribeStateChanged(rtcChannelImpl, pSubscribeVideoState.uid, pSubscribeVideoState.oldstate, pSubscribeVideoState.newstate, pSubscribeVideoState.elapsed);
    }

    private void onAudioPublishStateChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PPublishAudioState pPublishAudioState = new PPublishAudioState();
        pPublishAudioState.unmarshall(bArr);
        iRtcEngineEventHandler.onAudioPublishStateChanged(pPublishAudioState.channel, pPublishAudioState.oldstate, pPublishAudioState.newstate, pPublishAudioState.elapsed);
    }

    private void onVideoPublishStateChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PPublishVideoState pPublishVideoState = new PPublishVideoState();
        pPublishVideoState.unmarshall(bArr);
        iRtcEngineEventHandler.onVideoPublishStateChanged(pPublishVideoState.channel, pPublishVideoState.oldstate, pPublishVideoState.newstate, pPublishVideoState.elapsed);
    }

    private void onAudioSubscribeStateChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PSubscribeAudioState pSubscribeAudioState = new PSubscribeAudioState();
        pSubscribeAudioState.unmarshall(bArr);
        iRtcEngineEventHandler.onAudioSubscribeStateChanged(pSubscribeAudioState.channel, pSubscribeAudioState.uid, pSubscribeAudioState.oldstate, pSubscribeAudioState.newstate, pSubscribeAudioState.elapsed);
    }

    private void onVideoSubscribeStateChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PSubscribeVideoState pSubscribeVideoState = new PSubscribeVideoState();
        pSubscribeVideoState.unmarshall(bArr);
        iRtcEngineEventHandler.onVideoSubscribeStateChanged(pSubscribeVideoState.channel, pSubscribeVideoState.uid, pSubscribeVideoState.oldstate, pSubscribeVideoState.newstate, pSubscribeVideoState.elapsed);
    }

    private void onUserSuperResolutionEnabled(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PUserSuperResolutionEnabled pUserSuperResolutionEnabled = new PUserSuperResolutionEnabled();
        pUserSuperResolutionEnabled.unmarshall(bArr);
        iRtcEngineEventHandler.onUserSuperResolutionEnabled(pUserSuperResolutionEnabled.uid, pUserSuperResolutionEnabled.enabled, pUserSuperResolutionEnabled.reason);
    }

    private void onRtcChannelUserSuperResolutionEnabledExt(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PUserSuperResolutionEnabled pUserSuperResolutionEnabled = new PUserSuperResolutionEnabled();
        pUserSuperResolutionEnabled.unmarshall(bArr);
        iRtcChannelEventHandler.onUserSuperResolutionEnabled(rtcChannelImpl, pUserSuperResolutionEnabled.uid, pUserSuperResolutionEnabled.enabled, pUserSuperResolutionEnabled.reason);
    }

    private void onRemoteVideoStateChangedExt(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PRemoteVideoStateExt pRemoteVideoStateExt = new PRemoteVideoStateExt();
        pRemoteVideoStateExt.unmarshall(bArr);
        iRtcEngineEventHandler.onRemoteVideoStateChanged(pRemoteVideoStateExt.uid, pRemoteVideoStateExt.state, pRemoteVideoStateExt.reason, pRemoteVideoStateExt.elapsed);
    }

    private void onRtcChannelRemoteVideoStateChangedExt(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PRemoteVideoStateExt pRemoteVideoStateExt = new PRemoteVideoStateExt();
        pRemoteVideoStateExt.unmarshall(bArr);
        iRtcChannelEventHandler.onRemoteVideoStateChanged(rtcChannelImpl, pRemoteVideoStateExt.uid, pRemoteVideoStateExt.state, pRemoteVideoStateExt.reason, pRemoteVideoStateExt.elapsed);
    }

    private void onStreamMessage(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PStreamMessage pStreamMessage = new PStreamMessage();
        pStreamMessage.unmarshall(bArr);
        iRtcEngineEventHandler.onStreamMessage(pStreamMessage.uid, pStreamMessage.streamId, pStreamMessage.payload);
    }

    private void onRtcChannelStreamMessage(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PStreamMessage pStreamMessage = new PStreamMessage();
        pStreamMessage.unmarshall(bArr);
        iRtcChannelEventHandler.onStreamMessage(rtcChannelImpl, pStreamMessage.uid, pStreamMessage.streamId, pStreamMessage.payload);
    }

    private void onStreamMessageError(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PStreamMessageError pStreamMessageError = new PStreamMessageError();
        pStreamMessageError.unmarshall(bArr);
        iRtcEngineEventHandler.onStreamMessageError(pStreamMessageError.uid, pStreamMessageError.streamId, pStreamMessageError.error, pStreamMessageError.missed, pStreamMessageError.cached);
    }

    private void onRtcChannelStreamMessageError(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PStreamMessageError pStreamMessageError = new PStreamMessageError();
        pStreamMessageError.unmarshall(bArr);
        iRtcChannelEventHandler.onStreamMessageError(rtcChannelImpl, pStreamMessageError.uid, pStreamMessageError.streamId, pStreamMessageError.error, pStreamMessageError.missed, pStreamMessageError.cached);
    }

    private void onFirstLocalVideoFrame(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PFirstLocalVideoFrame pFirstLocalVideoFrame = new PFirstLocalVideoFrame();
        pFirstLocalVideoFrame.unmarshall(bArr);
        iRtcEngineEventHandler.onFirstLocalVideoFrame(pFirstLocalVideoFrame.width, pFirstLocalVideoFrame.height, pFirstLocalVideoFrame.elapsed);
    }

    private void onFirstLocalVideoFramePublished(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PFirstLocalVideoFramePublished pFirstLocalVideoFramePublished = new PFirstLocalVideoFramePublished();
        pFirstLocalVideoFramePublished.unmarshall(bArr);
        iRtcEngineEventHandler.onFirstLocalVideoFramePublished(pFirstLocalVideoFramePublished.elapsed);
    }

    private void onRemoteVideoStat(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PRemoteVideoStat pRemoteVideoStat = new PRemoteVideoStat();
        pRemoteVideoStat.unmarshall(bArr);
        bArr = pRemoteVideoStat.stats;
        if (bArr.uid != 0) {
            iRtcEngineEventHandler.onRemoteVideoStats(bArr);
        }
    }

    private void onRtcChannelRemoteVideoStat(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PRemoteVideoStat pRemoteVideoStat = new PRemoteVideoStat();
        pRemoteVideoStat.unmarshall(bArr);
        bArr = pRemoteVideoStat.stats;
        if (bArr.uid != 0) {
            iRtcChannelEventHandler.onRemoteVideoStats(rtcChannelImpl, bArr);
        }
    }

    private void onRemoteAudioStat(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PRemoteAudioStat pRemoteAudioStat = new PRemoteAudioStat();
        pRemoteAudioStat.unmarshall(bArr);
        bArr = pRemoteAudioStat.stats;
        if (bArr.uid != 0) {
            iRtcEngineEventHandler.onRemoteAudioStats(bArr);
        }
    }

    private void onRtcChannelRemoteAudioStat(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PRemoteAudioStat pRemoteAudioStat = new PRemoteAudioStat();
        pRemoteAudioStat.unmarshall(bArr);
        bArr = pRemoteAudioStat.stats;
        if (bArr.uid != 0) {
            iRtcChannelEventHandler.onRemoteAudioStats(rtcChannelImpl, bArr);
        }
    }

    private void onLocalAudioStat(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PLocalAudioStat pLocalAudioStat = new PLocalAudioStat();
        pLocalAudioStat.unmarshall(bArr);
        iRtcEngineEventHandler.onLocalAudioStats(pLocalAudioStat.stats);
    }

    private void onLocalVideoStat(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PLocalVideoStat pLocalVideoStat = new PLocalVideoStat();
        pLocalVideoStat.unmarshall(bArr);
        iRtcEngineEventHandler.onLocalVideoStats(pLocalVideoStat.stats);
    }

    private void onFirstRemoteVideoFrame(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PFirstRemoteVideoFrame pFirstRemoteVideoFrame = new PFirstRemoteVideoFrame();
        pFirstRemoteVideoFrame.unmarshall(bArr);
        iRtcEngineEventHandler.onFirstRemoteVideoFrame(pFirstRemoteVideoFrame.uid, pFirstRemoteVideoFrame.width, pFirstRemoteVideoFrame.height, pFirstRemoteVideoFrame.elapsed);
    }

    private void onFirstLocalAudioFrame(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PFirstLocalAudioFrame pFirstLocalAudioFrame = new PFirstLocalAudioFrame();
        pFirstLocalAudioFrame.unmarshall(bArr);
        iRtcEngineEventHandler.onFirstLocalAudioFrame(pFirstLocalAudioFrame.elapsed);
    }

    private void onFirstLocalAudioFramePublished(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PFirstLocalAudioFramePublished pFirstLocalAudioFramePublished = new PFirstLocalAudioFramePublished();
        pFirstLocalAudioFramePublished.unmarshall(bArr);
        iRtcEngineEventHandler.onFirstLocalAudioFramePublished(pFirstLocalAudioFramePublished.elapsed);
    }

    private void onFirstRemoteAudioFrame(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PFirstRemoteAudioFrame pFirstRemoteAudioFrame = new PFirstRemoteAudioFrame();
        pFirstRemoteAudioFrame.unmarshall(bArr);
        iRtcEngineEventHandler.onFirstRemoteAudioFrame(pFirstRemoteAudioFrame.uid, pFirstRemoteAudioFrame.elapsed);
    }

    private void onChannelMediaRelayStateChanged(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PCrossChannelState pCrossChannelState = new PCrossChannelState();
        pCrossChannelState.unmarshall(bArr);
        iRtcEngineEventHandler.onChannelMediaRelayStateChanged(pCrossChannelState.state, pCrossChannelState.code);
    }

    private void onRtcChannelChannelMediaRelayStateChanged(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PCrossChannelState pCrossChannelState = new PCrossChannelState();
        pCrossChannelState.unmarshall(bArr);
        iRtcChannelEventHandler.onChannelMediaRelayStateChanged(rtcChannelImpl, pCrossChannelState.state, pCrossChannelState.code);
    }

    private void onChannelMediaRelayEvent(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        PCrossChannelEvent pCrossChannelEvent = new PCrossChannelEvent();
        pCrossChannelEvent.unmarshall(bArr);
        iRtcEngineEventHandler.onChannelMediaRelayEvent(pCrossChannelEvent.code);
    }

    private void onRtcChannelChannelMediaRelayEvent(byte[] bArr, IRtcChannelEventHandler iRtcChannelEventHandler, RtcChannelImpl rtcChannelImpl) {
        PCrossChannelEvent pCrossChannelEvent = new PCrossChannelEvent();
        pCrossChannelEvent.unmarshall(bArr);
        iRtcChannelEventHandler.onChannelMediaRelayEvent(rtcChannelImpl, pCrossChannelEvent.code);
    }

    private void onSpeakersReport(byte[] bArr, IRtcEngineEventHandler iRtcEngineEventHandler) {
        if (bArr != null) {
            PMediaResSpeakersReport pMediaResSpeakersReport = new PMediaResSpeakersReport();
            pMediaResSpeakersReport.unmarshall(bArr);
            bArr = pMediaResSpeakersReport.speakers;
            int i = 0;
            if (bArr == null || bArr.length < 0) {
                iRtcEngineEventHandler.onAudioVolumeIndication(new AudioVolumeInfo[0], 0);
            } else {
                bArr = new AudioVolumeInfo[bArr.length];
                while (i < pMediaResSpeakersReport.speakers.length) {
                    bArr[i] = new AudioVolumeInfo();
                    AudioVolumeInfo audioVolumeInfo = bArr[i];
                    Speaker[] speakerArr = pMediaResSpeakersReport.speakers;
                    audioVolumeInfo.uid = speakerArr[i].uid;
                    bArr[i].volume = speakerArr[i].volume;
                    bArr[i].vad = speakerArr[i].vad;
                    bArr[i].channelId = speakerArr[i].channelId;
                    i++;
                }
                iRtcEngineEventHandler.onAudioVolumeIndication(bArr, pMediaResSpeakersReport.mixVolume);
            }
        }
    }

    private void sendLogEvent(byte[] r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = new java.lang.String;	 Catch:{ UnsupportedEncodingException -> 0x000b }
        r1 = "ISO-8859-1";	 Catch:{ UnsupportedEncodingException -> 0x000b }
        r0.<init>(r3, r1);	 Catch:{ UnsupportedEncodingException -> 0x000b }
        r3 = 0;	 Catch:{ UnsupportedEncodingException -> 0x000b }
        r2.onLogEvent(r3, r0);	 Catch:{ UnsupportedEncodingException -> 0x000b }
    L_0x000b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcEngineImpl.sendLogEvent(byte[]):void");
    }

    protected AudioManager getAudioManager(Context context) {
        return context == null ? null : (AudioManager) context.getSystemService("audio");
    }

    protected ActivityManager getActivityManager(Context context) {
        return context == null ? null : (ActivityManager) context.getSystemService("activity");
    }

    private io.agora.rtc.internal.RtcEngineMessage.PVideoNetOptions getOptionsByVideoProfile(int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = r2.mNativeHandle;	 Catch:{ Exception -> 0x0011 }
        r3 = nativeGetOptionsByVideoProfile(r0, r3);	 Catch:{ Exception -> 0x0011 }
        if (r3 == 0) goto L_0x0011;	 Catch:{ Exception -> 0x0011 }
    L_0x0008:
        r0 = new io.agora.rtc.internal.RtcEngineMessage$PVideoNetOptions;	 Catch:{ Exception -> 0x0011 }
        r0.<init>();	 Catch:{ Exception -> 0x0011 }
        r0.unmarshall(r3);	 Catch:{ Exception -> 0x0011 }
        return r0;
    L_0x0011:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcEngineImpl.getOptionsByVideoProfile(int):io.agora.rtc.internal.RtcEngineMessage$PVideoNetOptions");
    }

    public int createDataStream(boolean z, boolean z2) {
        return nativeCreateDataStream(this.mNativeHandle, z, z2);
    }

    public int sendStreamMessage(int i, byte[] bArr) {
        return nativeSendStreamMessage(this.mNativeHandle, i, bArr);
    }

    public int updateSharedContext(EGLContext eGLContext) {
        return nativeSetEGL10Context(this.mNativeHandle, eGLContext);
    }

    public int updateSharedContext(android.opengl.EGLContext eGLContext) {
        return nativeSetEGL14Context(this.mNativeHandle, eGLContext);
    }

    public int setTextureId(int i, EGLContext eGLContext, int i2, int i3, long j) {
        return nativeSetEGL10TextureId(this.mNativeHandle, i, eGLContext, 10, i2, i3, j, sMatrix);
    }

    public int setTextureId(int i, android.opengl.EGLContext eGLContext, int i2, int i3, long j) {
        return nativeSetEGL14TextureId(this.mNativeHandle, i, eGLContext, 11, i2, i3, j, sMatrix);
    }

    public int setTextureIdWithMatrix(int i, EGLContext eGLContext, int i2, int i3, int i4, long j, float[] fArr) {
        RtcEngineImpl rtcEngineImpl = this;
        float[] fArr2 = fArr;
        if (fArr2 == null) {
            return nativeSetEGL10TextureId(rtcEngineImpl.mNativeHandle, i, eGLContext, i2, i3, i4, j, sMatrix);
        } else if (fArr2.length < 16) {
            return -2;
        } else {
            return nativeSetEGL10TextureId(rtcEngineImpl.mNativeHandle, i, eGLContext, i2, i3, i4, j, fArr);
        }
    }

    public int setTextureIdWithMatrix(int i, android.opengl.EGLContext eGLContext, int i2, int i3, int i4, long j, float[] fArr) {
        RtcEngineImpl rtcEngineImpl = this;
        float[] fArr2 = fArr;
        if (fArr2 == null) {
            return nativeSetEGL14TextureId(rtcEngineImpl.mNativeHandle, i, eGLContext, i2, i3, i4, j, sMatrix);
        } else if (fArr2.length < 16) {
            return -2;
        } else {
            return nativeSetEGL14TextureId(rtcEngineImpl.mNativeHandle, i, eGLContext, i2, i3, i4, j, fArr);
        }
    }

    public boolean isTextureEncodeSupported() {
        return DeviceUtils.getRecommendedEncoderType() == 0;
    }

    public void setExternalVideoSource(boolean z, boolean z2, boolean z3) {
        if (z) {
            this.mVideoSourceType = 3;
        } else {
            this.mVideoSourceType = 1;
        }
        if (z2) {
            String str = "che.video.enable_external_texture_input";
            if (z) {
                setParameter(str, true);
            } else {
                setParameter(str, false);
                Logging.w("setExternalVideoSource: on Android, texture mode cannot be disabled once enabled.");
            }
        }
        setExtVideoSource(this.mNativeHandle, z, z3);
    }

    public boolean pushExternalVideoFrame(AgoraVideoFrame agoraVideoFrame) {
        RtcEngineImpl rtcEngineImpl = this;
        AgoraVideoFrame agoraVideoFrame2 = agoraVideoFrame;
        boolean z = false;
        if (agoraVideoFrame2 != null) {
            int i = agoraVideoFrame2.format;
            if (i != 12) {
                if (rtcEngineImpl.mVideoSourceType != 3) {
                    Logging.e("pushExternalVideoFrame failed!! Call setExternalVideoSource to enable enable external video source!!");
                    return false;
                }
                if (i != 10) {
                    if (i != 11) {
                        if ((i > 0 && i <= 8) || agoraVideoFrame2.format == 16) {
                            if (deliverFrame(rtcEngineImpl.mNativeHandle, agoraVideoFrame2.buf, agoraVideoFrame2.stride, agoraVideoFrame2.height, agoraVideoFrame2.cropLeft, agoraVideoFrame2.cropTop, agoraVideoFrame2.cropRight, agoraVideoFrame2.cropBottom, agoraVideoFrame2.rotation, agoraVideoFrame2.timeStamp, agoraVideoFrame2.format) == 0) {
                                z = true;
                            }
                            return z;
                        }
                        return z;
                    }
                }
                if (agoraVideoFrame2.textureID == 0) {
                    Logging.e("pushExternalVideoFrame failed!! invalid texture ID.");
                    return false;
                }
                android.opengl.EGLContext eGLContext = agoraVideoFrame2.eglContext14;
                if (eGLContext == null) {
                    EGLContext eGLContext2 = agoraVideoFrame2.eglContext11;
                    if (eGLContext2 != null && updateSharedContext(eGLContext2) == 0) {
                        if (setTextureIdWithMatrix(agoraVideoFrame2.textureID, agoraVideoFrame2.eglContext11, agoraVideoFrame2.format, agoraVideoFrame2.stride, agoraVideoFrame2.height, agoraVideoFrame2.timeStamp, agoraVideoFrame2.transform) == 0) {
                            z = true;
                        }
                    }
                } else if (updateSharedContext(eGLContext) == 0) {
                    if (setTextureIdWithMatrix(agoraVideoFrame2.textureID, agoraVideoFrame2.eglContext14, agoraVideoFrame2.format, agoraVideoFrame2.stride, agoraVideoFrame2.height, agoraVideoFrame2.timeStamp, agoraVideoFrame2.transform) == 0) {
                        z = true;
                    }
                    return z;
                }
                return z;
            }
        }
        Logging.e("pushExternalVideoFrame failed!! invalid video frame.");
        return false;
    }

    public int addPublishStreamUrl(String str, boolean z) {
        return nativeAddPublishStreamUrl(this.mNativeHandle, str, z);
    }

    public int removePublishStreamUrl(String str) {
        return nativeRemovePublishStreamUrl(this.mNativeHandle, str);
    }

    public int setLiveTranscoding(LiveTranscoding liveTranscoding) {
        if (liveTranscoding == null) {
            return -2;
        }
        return nativeSetLiveTranscoding(this.mNativeHandle, new PLiveTranscoding().marshall(liveTranscoding));
    }

    public int addInjectStreamUrl(String str, LiveInjectStreamConfig liveInjectStreamConfig) {
        if (str != null) {
            if (liveInjectStreamConfig != null) {
                return nativeAddInjectStreamUrl(this.mNativeHandle, str, new PInjectStreamConfig().marshall(liveInjectStreamConfig));
            }
        }
        return -2;
    }

    public int removeInjectStreamUrl(String str) {
        return str == null ? -2 : nativeRemoveInjectStreamUrl(this.mNativeHandle, str);
    }

    public int startChannelMediaRelay(ChannelMediaRelayConfiguration channelMediaRelayConfiguration) {
        if (!(channelMediaRelayConfiguration == null || channelMediaRelayConfiguration.getDestChannelMediaInfos().size() == 0)) {
            if (channelMediaRelayConfiguration.getSrcChannelMediaInfo() != null) {
                for (Entry entry : channelMediaRelayConfiguration.getDestChannelMediaInfos().entrySet()) {
                    if (((ChannelMediaInfo) entry.getValue()).channelName != null) {
                        if (((ChannelMediaInfo) entry.getValue()).channelName.length() == 0) {
                        }
                    }
                    return -2;
                }
                return nativeStartChannelMediaRelay(this.mNativeHandle, new PChannelMediaRelayConfiguration().marshall(channelMediaRelayConfiguration));
            }
        }
        return -2;
    }

    public int stopChannelMediaRelay() {
        return nativeStopChannelMediaRelay(this.mNativeHandle);
    }

    public int updateChannelMediaRelay(ChannelMediaRelayConfiguration channelMediaRelayConfiguration) {
        if (!(channelMediaRelayConfiguration == null || channelMediaRelayConfiguration.getDestChannelMediaInfos().size() == 0)) {
            if (channelMediaRelayConfiguration.getSrcChannelMediaInfo() != null) {
                for (Entry entry : channelMediaRelayConfiguration.getDestChannelMediaInfos().entrySet()) {
                    if (((ChannelMediaInfo) entry.getValue()).channelName != null) {
                        if (((ChannelMediaInfo) entry.getValue()).channelName.length() == 0) {
                        }
                    }
                    return -2;
                }
                return nativeUpdateChannelMediaRelay(this.mNativeHandle, new PChannelMediaRelayConfiguration().marshall(channelMediaRelayConfiguration));
            }
        }
        return -2;
    }

    public int startDumpVideoReceiveTrack(int i, String str) {
        return nativeStartDumpVideoReceiveTrack(this.mNativeHandle, i, str);
    }

    public int stopDumpVideoReceiveTrack() {
        return nativeStopDumpVideoReceiveTrack(this.mNativeHandle);
    }

    public long getNativeHandle() {
        return nativeGetHandle(this.mNativeHandle);
    }

    private static String inetAddressToIpAddress(InetAddress inetAddress) {
        if (!inetAddress.isLoopbackAddress()) {
            if (inetAddress instanceof Inet4Address) {
                return ((Inet4Address) inetAddress).getHostAddress();
            }
            inetAddress = inetAddress instanceof Inet6Address;
        }
        return null;
    }

    protected static java.lang.String getLocalHost() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = java.net.NetworkInterface.getNetworkInterfaces();	 Catch:{ Exception -> 0x004a }
        r0 = java.util.Collections.list(r0);	 Catch:{ Exception -> 0x004a }
        r0 = r0.iterator();	 Catch:{ Exception -> 0x004a }
    L_0x000c:
        r1 = r0.hasNext();	 Catch:{ Exception -> 0x004a }
        if (r1 == 0) goto L_0x004a;	 Catch:{ Exception -> 0x004a }
    L_0x0012:
        r1 = r0.next();	 Catch:{ Exception -> 0x004a }
        r1 = (java.net.NetworkInterface) r1;	 Catch:{ Exception -> 0x004a }
        r2 = r1.getName();	 Catch:{ Exception -> 0x004a }
        r3 = "usb";	 Catch:{ Exception -> 0x004a }
        r2 = r2.startsWith(r3);	 Catch:{ Exception -> 0x004a }
        if (r2 == 0) goto L_0x0025;	 Catch:{ Exception -> 0x004a }
    L_0x0024:
        goto L_0x000c;	 Catch:{ Exception -> 0x004a }
    L_0x0025:
        r1 = r1.getInetAddresses();	 Catch:{ Exception -> 0x004a }
        r1 = java.util.Collections.list(r1);	 Catch:{ Exception -> 0x004a }
        r1 = r1.iterator();	 Catch:{ Exception -> 0x004a }
    L_0x0031:
        r2 = r1.hasNext();	 Catch:{ Exception -> 0x004a }
        if (r2 == 0) goto L_0x000c;	 Catch:{ Exception -> 0x004a }
    L_0x0037:
        r2 = r1.next();	 Catch:{ Exception -> 0x004a }
        r2 = (java.net.InetAddress) r2;	 Catch:{ Exception -> 0x004a }
        r2 = inetAddressToIpAddress(r2);	 Catch:{ Exception -> 0x004a }
        if (r2 == 0) goto L_0x0031;	 Catch:{ Exception -> 0x004a }
    L_0x0043:
        r3 = r2.isEmpty();	 Catch:{ Exception -> 0x004a }
        if (r3 != 0) goto L_0x0031;
    L_0x0049:
        return r2;
    L_0x004a:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcEngineImpl.getLocalHost():java.lang.String");
    }

    public int setVideoSource(IVideoSource iVideoSource) {
        if (iVideoSource == null) {
            this.mVideoSourceType = 0;
        } else if (iVideoSource instanceof AgoraDefaultSource) {
            this.mVideoSourceType = 1;
        } else {
            this.mVideoSourceType = 2;
        }
        return nativeAddVideoCapturer(this.mNativeHandle, iVideoSource, this.mVideoSourceType);
    }

    public int setLocalVideoRenderer(IVideoSink iVideoSink) {
        int i = iVideoSink == null ? 0 : iVideoSink instanceof AgoraDefaultRender ? 1 : 2;
        return nativeAddLocalVideoRender(this.mNativeHandle, iVideoSink, i);
    }

    public int setRemoteVideoRenderer(int i, IVideoSink iVideoSink) {
        int i2 = iVideoSink == null ? 0 : iVideoSink instanceof AgoraDefaultRender ? 1 : 2;
        return nativeAddRemoteVideoRender(this.mNativeHandle, i, iVideoSink, i2);
    }

    public int removeRemoteVideoTrack(int i) {
        return nativeRemoveVideoReceiveTrack(this.mNativeHandle, i);
    }

    public int enableSoundPositionIndication(boolean z) {
        return setParameter("che.audio.enable_sound_position", z);
    }

    public int setRemoteVoicePosition(int i, double d, double d2) {
        Object[] objArr = new Object[]{Long.valueOf(((long) i) & BodyPartID.bodyIdMax), Double.valueOf(d), Double.valueOf(d2)};
        return setParameterObject("che.audio.game_place_sound_position", formatString("{\"uid\":%d,\"pan\":%f,\"gain\":%f}", objArr));
    }

    public int setLocalVoicePitch(double d) {
        return setParameter("che.audio.morph.pitch_shift", (int) (d * 100.0d));
    }

    public int setLocalVoiceEqualization(int i, int i2) {
        Object[] objArr = new Object[]{Integer.valueOf(i), Integer.valueOf(i2)};
        return setParameterObject("che.audio.morph.equalization", formatString("{\"index\":%d,\"gain\":%d}", objArr));
    }

    public int setLocalVoiceReverb(int i, int i2) {
        Object[] objArr = new Object[]{Integer.valueOf(i), Integer.valueOf(i2)};
        return setParameterObject("che.audio.morph.reverb", formatString("{\"key\":%d,\"value\":%d}", objArr));
    }

    @Deprecated
    public int setLocalVoiceChanger(int i) {
        String str = "che.audio.morph.voice_changer";
        if (i == 0) {
            return setParameter(str, i);
        }
        if (i > 0 && i < 1048576) {
            return setParameter(str, i);
        }
        if (i > 1048576 && i < 2097152) {
            return setParameter(str, (i - 1048576) + 6);
        }
        if (i <= 2097152 || i >= SelectImg.MAX_IMG_FILE_SIZE) {
            return -2;
        }
        return setParameter("che.audio.morph.beauty_voice", i - 2097152);
    }

    @Deprecated
    public int setLocalVoiceReverbPreset(int i) {
        String str = "che.audio.morph.reverb_preset";
        if (i == 0) {
            return setParameter(str, i);
        }
        if (i > 0 && i < 1048576) {
            return setParameter(str, i + 8);
        }
        if (i > 1048576 && i < 2097152) {
            return setParameter(str, i - 1048576);
        }
        if (i > 2097152 && i < Constants.GENERAL_BEAUTY_VOICE_FEMALE_FRESH) {
            return setParameter("che.audio.morph.virtual_stereo", i - 2097152);
        } else if (i <= SelectImg.MAX_IMG_FILE_SIZE || i >= 3145730) {
            return (i <= 4194304 || i >= 4194306) ? -2 : setParameter("che.audio.morph.threedim_voice", 10);
        } else {
            return setParameterObject("che.audio.morph.electronic_voice", formatString("{\"key\":%d,\"value\":%d}", new Object[]{Integer.valueOf(1), Integer.valueOf(4)}));
        }
    }

    public int setVoiceBeautifierPreset(int i) {
        String str = "che.audio.morph.voice_changer";
        if (i == 0) {
            return setParameter(str, 0);
        }
        String str2 = "che.audio.morph.beauty_voice";
        if (i == Constants.CHAT_BEAUTIFIER_MAGNETIC) {
            return setParameter(str2, 1);
        }
        if (i == Constants.CHAT_BEAUTIFIER_FRESH) {
            return setParameter(str2, 2);
        }
        if (i == Constants.CHAT_BEAUTIFIER_VITALITY) {
            return setParameter(str2, 3);
        }
        str2 = "che.audio.morph.beauty_sing";
        if (i == 16908544) {
            return setParameter(str2, 1);
        }
        if (i == 16908800) {
            return setParameter(str2, 2);
        }
        if (i == Constants.TIMBRE_TRANSFORMATION_VIGOROUS) {
            return setParameter(str, 7);
        }
        if (i == Constants.TIMBRE_TRANSFORMATION_DEEP) {
            return setParameter(str, 8);
        }
        if (i == Constants.TIMBRE_TRANSFORMATION_MELLOW) {
            return setParameter(str, 9);
        }
        if (i == Constants.TIMBRE_TRANSFORMATION_FALSETTO) {
            return setParameter(str, 10);
        }
        if (i == Constants.TIMBRE_TRANSFORMATION_FULL) {
            return setParameter(str, 11);
        }
        if (i == Constants.TIMBRE_TRANSFORMATION_CLEAR) {
            return setParameter(str, 12);
        }
        if (i == Constants.TIMBRE_TRANSFORMATION_RESOUNDING) {
            return setParameter(str, 13);
        }
        return i == Constants.TIMBRE_TRANSFORMATION_RINGING ? setParameter(str, 14) : -2;
    }

    public int setAudioEffectPreset(int i) {
        String str = "che.audio.morph.voice_changer";
        if (i == 0) {
            return setParameter(str, 0);
        }
        String str2 = "che.audio.morph.reverb_preset";
        if (i == Constants.ROOM_ACOUSTICS_KTV) {
            return setParameter(str2, 1);
        }
        if (i == Constants.ROOM_ACOUSTICS_VOCAL_CONCERT) {
            return setParameter(str2, 2);
        }
        if (i == Constants.ROOM_ACOUSTICS_STUDIO) {
            return setParameter(str2, 5);
        }
        if (i == Constants.ROOM_ACOUSTICS_PHONOGRAPH) {
            return setParameter(str2, 8);
        }
        if (i == Constants.ROOM_ACOUSTICS_VIRTUAL_STEREO) {
            return setParameter("che.audio.morph.virtual_stereo", 1);
        }
        if (i == Constants.ROOM_ACOUSTICS_SPACIAL) {
            return setParameter(str, 15);
        }
        if (i == Constants.ROOM_ACOUSTICS_ETHEREAL) {
            return setParameter(str, 5);
        }
        if (i == Constants.ROOM_ACOUSTICS_3D_VOICE) {
            return setParameter("che.audio.morph.threedim_voice", 10);
        }
        if (i == Constants.VOICE_CHANGER_EFFECT_UNCLE) {
            return setParameter(str2, 3);
        }
        if (i == Constants.VOICE_CHANGER_EFFECT_OLDMAN) {
            return setParameter(str, 1);
        }
        if (i == Constants.VOICE_CHANGER_EFFECT_BOY) {
            return setParameter(str, 2);
        }
        if (i == Constants.VOICE_CHANGER_EFFECT_SISTER) {
            return setParameter(str2, 4);
        }
        if (i == Constants.VOICE_CHANGER_EFFECT_GIRL) {
            return setParameter(str, 3);
        }
        if (i == Constants.VOICE_CHANGER_EFFECT_PIGKING) {
            return setParameter(str, 4);
        }
        if (i == Constants.VOICE_CHANGER_EFFECT_HULK) {
            return setParameter(str, 6);
        }
        if (i == Constants.STYLE_TRANSFORMATION_RNB) {
            return setParameter(str2, 7);
        }
        if (i == Constants.STYLE_TRANSFORMATION_POPULAR) {
            return setParameter(str2, 6);
        }
        if (i != Constants.PITCH_CORRECTION) {
            return -2;
        }
        return setParameterObject("che.audio.morph.electronic_voice", formatString("{\"key\":%d,\"value\":%d}", new Object[]{Integer.valueOf(1), Integer.valueOf(4)}));
    }

    public int setAudioEffectParameters(int i, int i2, int i3) {
        if (i != Constants.PITCH_CORRECTION) {
            return i == Constants.ROOM_ACOUSTICS_3D_VOICE ? setParameter("che.audio.morph.threedim_voice", i2) : -2;
        } else {
            return setParameterObject("che.audio.morph.electronic_voice", formatString("{\"key\":%d,\"value\":%d}", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}));
        }
    }

    public int setInEarMonitoringVolume(int i) {
        return setParameter("che.audio.headset.monitoring.parameter", i);
    }

    public double getEffectsVolume() {
        double nativeGetIntParameter = (double) nativeGetIntParameter(this.mNativeHandle, "che.audio.game_get_effects_volume", null);
        return nativeGetIntParameter < 0.0d ? 0.0d : nativeGetIntParameter;
    }

    public int setEffectsVolume(double d) {
        return setParameter("che.audio.game_set_effects_volume", d);
    }

    public int setVolumeOfEffect(int i, double d) {
        Object[] objArr = new Object[]{Integer.valueOf(i), Double.valueOf(d)};
        return setParameterObject("che.audio.game_adjust_effect_volume", formatString("{\"soundId\":%d,\"gain\":%f}", objArr));
    }

    @Deprecated
    public int playEffect(int i, String str, int i2, double d, double d2, double d3) {
        return playEffect(i, str, i2, d, d2, d3, false);
    }

    public int playEffect(int i, String str, int i2, double d, double d2, double d3, boolean z) {
        Object[] objArr = new Object[]{Integer.valueOf(i), str, Integer.valueOf(i2), Double.valueOf(d), Double.valueOf(d2), Double.valueOf(d3), Integer.valueOf(z)};
        return setParameterObject("che.audio.game_play_effect", formatString("{\"soundId\":%d,\"filePath\":\"%s\",\"loopCount\":%d, \"pitch\":%f,\"pan\":%f,\"gain\":%f, \"send2far\":%d}", objArr));
    }

    public int stopEffect(int i) {
        return setParameter("che.audio.game_stop_effect", i);
    }

    public int stopAllEffects() {
        return setParameter("che.audio.game_stop_all_effects", true);
    }

    public int preloadEffect(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return -2;
        }
        Object[] objArr = new Object[]{Integer.valueOf(i), str};
        return setParameterObject("che.audio.game_preload_effect", formatString("{\"soundId\":%d,\"filePath\":\"%s\"}", objArr));
    }

    public int unloadEffect(int i) {
        return setParameter("che.audio.game_unload_effect", i);
    }

    public int pauseEffect(int i) {
        return setParameter("che.audio.game_pause_effect", i);
    }

    public int pauseAllEffects() {
        return setParameter("che.audio.game_pause_all_effects", true);
    }

    public int resumeEffect(int i) {
        return setParameter("che.audio.game_resume_effect", i);
    }

    public int resumeAllEffects() {
        return setParameter("che.audio.game_resume_all_effects", true);
    }

    public int setApiCallMode(int i) {
        return nativeSetApiCallMode(this.mNativeHandle, i);
    }

    public int getConnectionState() {
        return nativeGetConncetionState(this.mNativeHandle);
    }

    public int enableRemoteSuperResolution(int i, boolean z) {
        return nativeEnableRemoteSuperResolution(this.mNativeHandle, i, z);
    }

    public void finalize() {
        long j = this.mNativeHandle;
        if (j != 0) {
            nativeDestroy(j);
        }
    }

    public int registerMediaMetadataObserver(IMetadataObserver iMetadataObserver, int i) {
        return nativeRegisterMediaMetadataObserver(this.mNativeHandle, iMetadataObserver, i);
    }

    public RtcChannel createRtcChannel(String str) {
        if (str != null) {
            if (str.length() > 0) {
                synchronized (this) {
                    if (this.mDefaultRtcChannel != null && this.mDefaultRtcChannel.channelId().equals(str) && this.mDefaultRtcChannel.isInitialized()) {
                        str = this.mDefaultRtcChannel;
                        return str;
                    }
                    Iterator it = this.mRtcChannels.iterator();
                    while (it.hasNext()) {
                        RtcChannelImpl rtcChannelImpl = (RtcChannelImpl) it.next();
                        if (rtcChannelImpl.channelId() != null && rtcChannelImpl.channelId().equals(str) && rtcChannelImpl.isInitialized()) {
                            return rtcChannelImpl;
                        }
                    }
                    long nativeCreateRtcChannel = nativeCreateRtcChannel(this.mNativeHandle, str);
                    if (nativeCreateRtcChannel != 0) {
                        str = new RtcChannelImpl();
                        str.initialize(this, nativeCreateRtcChannel);
                        this.mRtcChannels.add(str);
                        return str;
                    }
                    return null;
                }
            }
        }
        return null;
    }

    public int destroyRtcChannel(String str) {
        if (str != null) {
            if (str.length() > 0) {
                synchronized (this) {
                    if (this.mDefaultRtcChannel == null || !this.mDefaultRtcChannel.channelId().equals(str)) {
                        Iterator it = this.mRtcChannels.iterator();
                        while (it.hasNext()) {
                            RtcChannelImpl rtcChannelImpl = (RtcChannelImpl) it.next();
                            if (rtcChannelImpl.channelId() != null && rtcChannelImpl.channelId().equals(str)) {
                                str = nativeRtcChannelRelease(rtcChannelImpl.getNativeHandle());
                                this.mRtcChannels.remove(rtcChannelImpl);
                                return str;
                            }
                        }
                        return null;
                    }
                    return -5;
                }
            }
        }
        return -102;
    }

    public void onRtcChannelJoinChannel() {
        doJoinChannelCheck(getContext());
    }

    public void onRtcChannelLeaveChannel() {
        doLeaveChannelCheck();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean joinChannelFirstTimeOrAllChannelLeft() {
        /*
        r4 = this;
        monitor-enter(r4);
        r0 = r4.mDefaultRtcChannel;	 Catch:{ all -> 0x0024 }
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
    L_0x0006:
        monitor-exit(r4);	 Catch:{ all -> 0x0024 }
        return r1;
    L_0x0008:
        r0 = 1;
        r2 = r4.mRtcChannels;	 Catch:{ all -> 0x0024 }
        r2 = r2.iterator();	 Catch:{ all -> 0x0024 }
    L_0x000f:
        r3 = r2.hasNext();	 Catch:{ all -> 0x0024 }
        if (r3 == 0) goto L_0x0022;
    L_0x0015:
        r3 = r2.next();	 Catch:{ all -> 0x0024 }
        r3 = (io.agora.rtc.internal.RtcChannelImpl) r3;	 Catch:{ all -> 0x0024 }
        r3 = r3.hasJoined();	 Catch:{ all -> 0x0024 }
        if (r3 == 0) goto L_0x000f;
    L_0x0021:
        r0 = 0;
    L_0x0022:
        monitor-exit(r4);	 Catch:{ all -> 0x0024 }
        return r0;
    L_0x0024:
        r0 = move-exception;
        monitor-exit(r4);	 Catch:{ all -> 0x0024 }
        goto L_0x0028;
    L_0x0027:
        throw r0;
    L_0x0028:
        goto L_0x0027;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.RtcEngineImpl.joinChannelFirstTimeOrAllChannelLeft():boolean");
    }

    private int setParameter(String str, boolean z) {
        return setParameters(formatString("{\"%s\":%b}", str, Boolean.valueOf(z)));
    }

    private int setParameter(String str, int i) {
        return setParameters(formatString("{\"%s\":%d}", str, Integer.valueOf(i)));
    }

    private int setParameter(String str, long j) {
        return setParameters(formatString("{\"%s\":%d}", str, Long.valueOf(j)));
    }

    private int setParameter(String str, double d) {
        return setParameters(formatString("{\"%s\":%f}", str, Double.valueOf(d)));
    }

    private int setParameter(String str, String str2) {
        return setParameters(formatString("{\"%s\":\"%s\"}", str, str2));
    }

    private int setParameterObject(String str, String str2) {
        return setParameters(formatString("{\"%s\":%s}", str, str2));
    }

    private synchronized boolean checkStatus() {
        if (this.mNativeHandle == 0) {
            throw new IllegalStateException("RtcEngine does not initialize or it may be destroyed");
        }
        return true;
    }
}
