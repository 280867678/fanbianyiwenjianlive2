package com.aliyun.player.nativeclass;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorCode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.source.StsInfo;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.videoview.AliDisplayView;
import com.aliyun.player.videoview.displayView.IDisplayView;
import com.aliyun.utils.DeviceInfoUtils;
import com.aliyun.utils.NativeLoader;
import com.cicada.player.utils.FrameInfo;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.NativeUsed;
import com.cicada.player.utils.media.DrmCallback;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes3.dex */
public class NativePlayerBase {
    public static final String TAG = "NativePlayerBase";
    public static final int UPDATE_CURRENT_POSITION = 1000;
    public static final int VIDEO_TYPE_FAIRPLAY = 16;
    public static final int VIDEO_TYPE_HDR10 = 2;
    public static final int VIDEO_TYPE_NONE = 0;
    public static final int VIDEO_TYPE_SDR = 1;
    public static final int VIDEO_TYPE_WIDEVINE_L1 = 4;
    public static final int VIDEO_TYPE_WIDEVINE_L3 = 8;
    public static String libPath;
    public static Context mContext = null;
    public static IPlayer.ConvertURLCallback sConvertURLCallback = null;
    public MainHandler mCurrentThreadHandler;
    public long mNativeContext;
    public boolean mSurfaceFromUser = false;
    public boolean mEnableTunnelMode = false;
    public IPlayer.OnRenderFrameCallback mRenderFrameCallback = null;
    public IPlayer.OnVideoSizeChangedListener mOnVideoSizeChangedListener = null;
    public IPlayer.OnVideoRenderedListener mOnVideoRenderedListener = null;
    public IPlayer.OnInfoListener mOnInfoListener = null;
    public IPlayer.OnTrackReadyListener mOnTrackReadyListener = null;
    public IPlayer.OnChooseTrackIndexListener mOnChooseTrackIndexListener = null;
    public IPlayer.OnPreparedListener mOnPreparedListener = null;
    public IPlayer.OnCompletionListener mOnCompletionListener = null;
    public IPlayer.OnErrorListener mOnErrorListener = null;
    public IPlayer.OnRenderingStartListener mOnRenderingStartListener = null;
    public IPlayer.OnTrackChangedListener mOnTrackChangedListener = null;
    public IPlayer.OnSeiDataListener mOnSeiDataListener = null;
    public IPlayer.OnLoadingStatusListener mOnLoadingStatusListener = null;
    public IPlayer.OnSeekCompleteListener mOnSeekCompleteListener = null;
    public IPlayer.OnSubtitleDisplayListener mOnSubtitleDisplayListener = null;
    public IPlayer.OnStateChangedListener mOnStateChangedListener = null;
    public IPlayer.OnSnapShotListener mOnSnapShotListener = null;
    public AliPlayer.OnVerifyTimeExpireCallback mOnVerifyTimeExpireCallback = null;
    public IPlayer.OnReportEventListener mOnEventReportListner = null;
    public DrmCallback mDrmCallback = null;
    public boolean mDirectRender = false;
    public int mVideoType = 0;
    public AliDisplayView mAliDisplayView = null;
    public DisplayViewHelper mDisplayViewHelper = null;

    /* loaded from: classes3.dex */
    public static class MainHandler extends Handler {
        public WeakReference<NativePlayerBase> playerWeakReference;

        public MainHandler(NativePlayerBase nativePlayerBase, Looper looper) {
            super(looper);
            this.playerWeakReference = new WeakReference<>(nativePlayerBase);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NativePlayerBase nativePlayerBase = this.playerWeakReference.get();
            if (nativePlayerBase != null) {
                nativePlayerBase.handleMessage(message);
            }
            super.handleMessage(message);
        }
    }

    static {
        NativeLoader.loadPlayer();
    }

    public NativePlayerBase(Context context) {
        mContext = context;
        if (libPath == null) {
            String userNativeLibPath = getUserNativeLibPath(context);
            libPath = userNativeLibPath;
            nSetLibPath(userNativeLibPath);
            loadPlugins();
        }
        DeviceInfoUtils.setSDKContext(context);
        this.mCurrentThreadHandler = new MainHandler(this, Looper.getMainLooper());
        construct(context);
    }

    private void construct(Context context) {
        nConstruct();
    }

    public static Context getContext() {
        return mContext;
    }

    public static String getSdkVersion() {
        return nGetSdkVersion();
    }

    public static String getUserNativeLibPath(Context context) {
        String packageName = context.getPackageName();
        String str = "/data/data/" + packageName + "/lib/";
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            str = packageInfo.applicationInfo.dataDir + "/lib/";
        } catch (PackageManager.NameNotFoundException unused) {
        }
        File file = new File(str);
        if (file.exists() && file.listFiles() != null) {
            return str;
        }
        try {
            PackageInfo packageInfo2 = context.getPackageManager().getPackageInfo(packageName, 0);
            return packageInfo2.applicationInfo.nativeLibraryDir + "/";
        } catch (PackageManager.NameNotFoundException unused2) {
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessage(Message message) {
        if (message.what == 1000 && this.mOnInfoListener != null) {
            InfoBean infoBean = new InfoBean();
            infoBean.setCode(InfoCode.CurrentPosition);
            infoBean.setExtraValue(message.arg1);
            this.mOnInfoListener.onInfo(infoBean);
        }
    }

    private void loadPlugins() {
        File[] listFiles;
        if (!TextUtils.isEmpty(libPath)) {
            File file = new File(libPath);
            if (!(!file.exists() || (listFiles = file.listFiles()) == null || listFiles.length == 0)) {
                for (File file2 : listFiles) {
                    String name = file2.getName();
                    if (name.contains("cicada_plugin_") || name.equals("libartpSource.so")) {
                        try {
                            System.loadLibrary(name.substring(name.indexOf("lib") + 3, name.lastIndexOf(".so")));
                        } catch (Exception e) {
                            Logger.m1025e(TAG, e.getMessage());
                        }
                    }
                }
            }
        }
    }

    public static String nConvertURLCallback(String str, String str2) {
        IPlayer.ConvertURLCallback convertURLCallback = sConvertURLCallback;
        if (convertURLCallback != null) {
            return convertURLCallback.convertURL(str, str2);
        }
        return null;
    }

    public static native String nGetSdkVersion();

    public static native void nSetBlackType(int i);

    @NativeUsed
    private boolean nUpdateViewCallback(int i) {
        String str = TAG;
        Logger.m1024i(str, "nUpdateViewCallback videoType = " + i);
        this.mDirectRender = false;
        this.mVideoType = i;
        if (this.mSurfaceFromUser) {
            return false;
        }
        this.mDirectRender = this.mEnableTunnelMode;
        final AliDisplayView.DisplayViewType displayViewType = AliDisplayView.DisplayViewType.Either;
        if ((i & 2) == 2 || (i & 4) == 4 || (i & 8) == 8) {
            displayViewType = AliDisplayView.DisplayViewType.SurfaceView;
            this.mDirectRender = true;
        }
        String str2 = TAG;
        Logger.m1024i(str2, "mDirectRender  = " + this.mDirectRender);
        if (this.mAliDisplayView == null) {
            Logger.m1025e(TAG, "nCreateViewCallback but view is null");
            return false;
        }
        boolean needUpdateView = this.mDisplayViewHelper.needUpdateView(displayViewType);
        this.mAliDisplayView.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.29
            @Override // java.lang.Runnable
            public void run() {
                NativePlayerBase.this.mDisplayViewHelper.createDisplayView(displayViewType, NativePlayerBase.this.mDirectRender);
                NativePlayerBase.this.mDisplayViewHelper.setVideoSize(NativePlayerBase.this.getVideoWidth(), NativePlayerBase.this.getVideoHeight(), (int) NativePlayerBase.this.getVideoRotation());
            }
        });
        return needUpdateView;
    }

    @NativeUsed
    private void native_onEventReport(Object obj) {
        Map<String, String> map = (Map) obj;
        IPlayer.OnReportEventListener onReportEventListener = this.mOnEventReportListner;
        if (onReportEventListener != null) {
            onReportEventListener.onEventParam(map);
        }
    }

    @NativeUsed
    private boolean native_onRenderFrameCallback(Object obj) {
        IPlayer.OnRenderFrameCallback onRenderFrameCallback = this.mRenderFrameCallback;
        if (onRenderFrameCallback != null) {
            return onRenderFrameCallback.onRenderFrame((FrameInfo) obj);
        }
        return false;
    }

    public static void setBlackType(int i) {
        nSetBlackType(i);
    }

    public static void setConvertURLCb(IPlayer.ConvertURLCallback convertURLCallback) {
        sConvertURLCallback = convertURLCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSurfaceInner(Surface surface, boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            Logger.m1022w(TAG, "set surface not at main thread");
        }
        this.mSurfaceFromUser = z;
        nSetSurface(surface);
    }

    public void addExtSubtitle(String str) {
        nAddExtSubtitle(str);
    }

    public synchronized void clearScreen() {
        nClearScreen();
    }

    public void clearScreenIfNeed() {
        PlayerConfig config = getConfig();
        if (config != null && config.mClearFrameWhenStop) {
            this.mDisplayViewHelper.clearScreen();
        }
    }

    public synchronized void enableHardwareDecoder(boolean z) {
        nEnableHardwareDecoder(z);
    }

    public synchronized long getBufferedPosition() {
        return nGetBufferedPosition();
    }

    public String getCacheFilePath(String str) {
        return nGetCacheFilePath(str);
    }

    public synchronized PlayerConfig getConfig() {
        Object nGetConfig = nGetConfig();
        if (nGetConfig == null) {
            return null;
        }
        return (PlayerConfig) nGetConfig;
    }

    public synchronized long getCurrentPosition() {
        return nGetCurrentPosition();
    }

    public synchronized TrackInfo getCurrentTrackInfo(int i) {
        return (TrackInfo) nGetCurrentStreamInfo(i);
    }

    public synchronized long getDuration() {
        return nGetDuration();
    }

    public synchronized IPlayer.MirrorMode getMirrorMode() {
        int nGetMirrorMode = nGetMirrorMode();
        if (nGetMirrorMode == IPlayer.MirrorMode.MIRROR_MODE_NONE.getValue()) {
            return IPlayer.MirrorMode.MIRROR_MODE_NONE;
        } else if (nGetMirrorMode == IPlayer.MirrorMode.MIRROR_MODE_HORIZONTAL.getValue()) {
            return IPlayer.MirrorMode.MIRROR_MODE_HORIZONTAL;
        } else if (nGetMirrorMode == IPlayer.MirrorMode.MIRROR_MODE_VERTICAL.getValue()) {
            return IPlayer.MirrorMode.MIRROR_MODE_VERTICAL;
        } else {
            return IPlayer.MirrorMode.MIRROR_MODE_NONE;
        }
    }

    public long getNativeContext() {
        return this.mNativeContext;
    }

    public synchronized Object getOption(IPlayer.Option option) {
        String nGetOption = nGetOption(option.getValue());
        if (nGetOption == null) {
            return null;
        }
        if (option != IPlayer.Option.RenderFPS) {
            return nGetOption;
        }
        try {
            return Float.valueOf(nGetOption);
        } catch (Exception unused) {
            return Float.valueOf("0");
        }
    }

    public String getPlayerName() {
        return nGetPlayerName();
    }

    public synchronized String getPropertyString(int i) {
        return nGetPropertyString(i);
    }

    public synchronized IPlayer.RotateMode getRotateMode() {
        int nGetRotateMode = nGetRotateMode();
        if (nGetRotateMode == IPlayer.RotateMode.ROTATE_0.getValue()) {
            return IPlayer.RotateMode.ROTATE_0;
        } else if (nGetRotateMode == IPlayer.RotateMode.ROTATE_90.getValue()) {
            return IPlayer.RotateMode.ROTATE_90;
        } else if (nGetRotateMode == IPlayer.RotateMode.ROTATE_180.getValue()) {
            return IPlayer.RotateMode.ROTATE_180;
        } else if (nGetRotateMode == IPlayer.RotateMode.ROTATE_270.getValue()) {
            return IPlayer.RotateMode.ROTATE_270;
        } else {
            return IPlayer.RotateMode.ROTATE_0;
        }
    }

    public synchronized IPlayer.ScaleMode getScaleMode() {
        int nGetScaleMode = nGetScaleMode();
        if (nGetScaleMode == IPlayer.ScaleMode.SCALE_TO_FILL.getValue()) {
            return IPlayer.ScaleMode.SCALE_TO_FILL;
        } else if (nGetScaleMode == IPlayer.ScaleMode.SCALE_ASPECT_FIT.getValue()) {
            return IPlayer.ScaleMode.SCALE_ASPECT_FIT;
        } else if (nGetScaleMode == IPlayer.ScaleMode.SCALE_ASPECT_FILL.getValue()) {
            return IPlayer.ScaleMode.SCALE_ASPECT_FILL;
        } else {
            return IPlayer.ScaleMode.SCALE_TO_FILL;
        }
    }

    public synchronized float getSpeed() {
        return nGetSpeed();
    }

    public synchronized int getVideoHeight() {
        return nGetVideoHeight();
    }

    public synchronized float getVideoRotation() {
        return nGetVideoRotation();
    }

    public synchronized int getVideoWidth() {
        return nGetVideoWidth();
    }

    public synchronized float getVolume() {
        return nGetVolume();
    }

    public int invokeComponent(String str) {
        return nInvokeComponent(str);
    }

    public synchronized boolean isAutoPlay() {
        return nIsAutoPlay();
    }

    public synchronized boolean isLoop() {
        return nIsLoop();
    }

    public synchronized boolean isMuted() {
        return nIsMuted();
    }

    public native void nAddExtSubtitle(String str);

    public native void nClearScreen();

    public native void nConstruct();

    public native void nEnableFrameCb(boolean z);

    public native void nEnableHardwareDecoder(boolean z);

    public native void nEnableVideoRenderedCallback(boolean z);

    public native long nGetBufferedPosition();

    public native String nGetCacheFilePath(String str);

    public native String nGetCacheFilePath(String str, String str2, String str3, int i);

    public native Object nGetConfig();

    public native long nGetCurrentPosition();

    public native Object nGetCurrentStreamInfo(int i);

    public native long nGetDuration();

    public native int nGetMirrorMode();

    public native String nGetOption(String str);

    public native String nGetPlayerName();

    public native String nGetPropertyString(int i);

    public native int nGetRotateMode();

    public native int nGetScaleMode();

    public native float nGetSpeed();

    public native int nGetVideoHeight();

    public native int nGetVideoRotation();

    public native int nGetVideoWidth();

    public native float nGetVolume();

    public native int nInvokeComponent(String str);

    public native boolean nIsAutoPlay();

    public native boolean nIsLoop();

    public native boolean nIsMuted();

    public native void nPause();

    public native void nPrepare();

    public native void nRelease();

    public native void nReload();

    public native void nSeekTo(long j, int i);

    public native void nSelectExtSubtitle(int i, boolean z);

    public native void nSelectTrack(int i);

    public native void nSelectTrackA(int i, boolean z);

    public native void nSendCustomEvent(String str);

    public native void nSetAutoPlay(boolean z);

    public native void nSetCacheConfig(Object obj);

    public native void nSetConfig(Object obj);

    public native void nSetConnectivityManager(Object obj);

    public native void nSetDefaultBandWidth(int i);

    public native void nSetFastStart(boolean z);

    public native void nSetFrameCbConfig(boolean z, boolean z2);

    public native void nSetIPResolveType(int i);

    public native void nSetLibPath(String str);

    public native void nSetLoop(boolean z);

    public native void nSetMaxAccurateSeekDelta(int i);

    public native void nSetMirrorMode(int i);

    public native void nSetMute(boolean z);

    public native void nSetOption(String str, String str2);

    public native void nSetPreferPlayerName(String str);

    public native void nSetRotateMode(int i);

    public native void nSetScaleMode(int i);

    public native void nSetSpeed(float f);

    public native void nSetStreamDelayTime(int i, int i2);

    public native void nSetSurface(Surface surface);

    public native void nSetTraceID(String str);

    public native void nSetVideoBackgroundColor(int i);

    public native void nSetVideoTag(int[] iArr);

    public native void nSetVolume(float f);

    public native void nSnapShot();

    public native void nStart();

    public native void nStop();

    public native void nSurfaceChanged();

    public void onAutoPlayStart() {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.6
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnInfoListener != null) {
                    InfoBean infoBean = new InfoBean();
                    infoBean.setCode(InfoCode.AutoPlayStart);
                    NativePlayerBase.this.mOnInfoListener.onInfo(infoBean);
                }
            }
        });
    }

    public void onBufferedPositionUpdate(final long j) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.17
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnInfoListener != null) {
                    InfoBean infoBean = new InfoBean();
                    infoBean.setCode(InfoCode.BufferedPosition);
                    infoBean.setExtraValue(j);
                    NativePlayerBase.this.mOnInfoListener.onInfo(infoBean);
                }
            }
        });
    }

    public void onCaptureScreen(final int i, final int i2, byte[] bArr) {
        if (i > 0 && i2 > 0 && bArr != null && bArr.length != 0) {
            final Bitmap bitmap = null;
            try {
                bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                bitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
            } catch (Exception unused) {
            }
            if (bitmap != null) {
                this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.28
                    @Override // java.lang.Runnable
                    public void run() {
                        if (NativePlayerBase.this.mOnSnapShotListener != null) {
                            NativePlayerBase.this.mOnSnapShotListener.onSnapShot(bitmap, i, i2);
                        }
                    }
                });
            }
        }
    }

    public int onChooseTrackIndex(TrackInfo[] trackInfoArr) {
        IPlayer.OnChooseTrackIndexListener onChooseTrackIndexListener = this.mOnChooseTrackIndexListener;
        if (onChooseTrackIndexListener != null) {
            return onChooseTrackIndexListener.onChooseTrackIndex(trackInfoArr);
        }
        return -1;
    }

    public void onCircleStart() {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.5
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnInfoListener != null) {
                    InfoBean infoBean = new InfoBean();
                    infoBean.setCode(InfoCode.LoopingStart);
                    NativePlayerBase.this.mOnInfoListener.onInfo(infoBean);
                }
            }
        });
    }

    public void onCompletion() {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.4
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnCompletionListener != null) {
                    NativePlayerBase.this.mOnCompletionListener.onCompletion();
                }
            }
        });
    }

    public void onCurrentDownloadSpeed(final long j) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.20
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnInfoListener != null) {
                    InfoBean infoBean = new InfoBean();
                    infoBean.setCode(InfoCode.CurrentDownloadSpeed);
                    infoBean.setExtraValue(j);
                    NativePlayerBase.this.mOnInfoListener.onInfo(infoBean);
                }
            }
        });
    }

    public void onCurrentPositionUpdate(long j) {
        this.mCurrentThreadHandler.sendMessage(this.mCurrentThreadHandler.obtainMessage(1000, (int) j, 0));
    }

    public void onError(int i, final String str, Object obj) {
        final ErrorCode errorCode = ErrorCode.ERROR_UNKNOWN;
        ErrorCode[] values = ErrorCode.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            ErrorCode errorCode2 = values[i2];
            if (errorCode2.getValue() == i) {
                errorCode = errorCode2;
                break;
            }
            i2++;
        }
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.7
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnErrorListener != null) {
                    ErrorInfo errorInfo = new ErrorInfo();
                    errorInfo.setCode(errorCode);
                    errorInfo.setMsg(str);
                    NativePlayerBase.this.mOnErrorListener.onError(errorInfo);
                }
            }
        });
    }

    public void onEvent(int i, final String str, Object obj) {
        final InfoCode infoCode = InfoCode.Unknown;
        InfoCode[] values = InfoCode.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            InfoCode infoCode2 = values[i2];
            if (infoCode2.getValue() == i) {
                infoCode = infoCode2;
                break;
            }
            i2++;
        }
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.8
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnInfoListener != null) {
                    InfoBean infoBean = new InfoBean();
                    infoBean.setCode(infoCode);
                    infoBean.setExtraMsg(str);
                    NativePlayerBase.this.mOnInfoListener.onInfo(infoBean);
                }
            }
        });
    }

    public void onFirstFrameShow() {
        if (this.mAliDisplayView != null) {
            this.mDisplayViewHelper.firstFrameRender(getVideoWidth() > 0);
        }
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.9
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnRenderingStartListener != null) {
                    NativePlayerBase.this.mOnRenderingStartListener.onRenderingStart();
                }
            }
        });
    }

    public void onHideSubtitle(final int i, final long j) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.26
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnSubtitleDisplayListener != null) {
                    NativePlayerBase.this.mOnSubtitleDisplayListener.onSubtitleHide(i, j);
                }
            }
        });
    }

    public void onLoadingEnd() {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.22
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnLoadingStatusListener != null) {
                    NativePlayerBase.this.mOnLoadingStatusListener.onLoadingEnd();
                }
            }
        });
    }

    public void onLoadingProgress(final float f) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.19
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnLoadingStatusListener != null) {
                    NativePlayerBase.this.mOnLoadingStatusListener.onLoadingProgress((int) f, 0.0f);
                }
            }
        });
    }

    public void onLoadingStart() {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.18
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnLoadingStatusListener != null) {
                    NativePlayerBase.this.mOnLoadingStatusListener.onLoadingBegin();
                }
            }
        });
    }

    public void onPrepared() {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.3
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnPreparedListener != null) {
                    NativePlayerBase.this.mOnPreparedListener.onPrepared();
                }
            }
        });
    }

    public void onSeekEnd() {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.23
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnSeekCompleteListener != null) {
                    NativePlayerBase.this.mOnSeekCompleteListener.onSeekComplete();
                }
            }
        });
    }

    public void onSeiDataCallback(final int i, final byte[] bArr) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.14
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnSeiDataListener != null) {
                    NativePlayerBase.this.mOnSeiDataListener.onSeiData(i, bArr);
                }
            }
        });
    }

    public void onShowSubtitle(final int i, final long j, final String str, Object obj) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.24
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnSubtitleDisplayListener != null) {
                    NativePlayerBase.this.mOnSubtitleDisplayListener.onSubtitleShow(i, j, str);
                }
            }
        });
    }

    public void onStatusChanged(final int i, int i2) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.16
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnStateChangedListener != null) {
                    NativePlayerBase.this.mOnStateChangedListener.onStateChanged(i);
                }
            }
        });
    }

    public void onStreamInfoGet(final MediaInfo mediaInfo) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.12
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnTrackReadyListener != null) {
                    NativePlayerBase.this.mOnTrackReadyListener.onTrackReady(mediaInfo);
                }
            }
        });
    }

    public void onSubtitleExtAdded(final int i, final String str) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.25
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnSubtitleDisplayListener != null) {
                    NativePlayerBase.this.mOnSubtitleDisplayListener.onSubtitleExtAdded(i, str);
                }
            }
        });
    }

    public void onSubtitleHeader(final int i, final String str) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.27
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnSubtitleDisplayListener != null) {
                    NativePlayerBase.this.mOnSubtitleDisplayListener.onSubtitleHeader(i, str);
                }
            }
        });
    }

    public void onSwitchStreamFail(final TrackInfo trackInfo, final int i, final String str) {
        final ErrorCode errorCode;
        ErrorCode errorCode2 = ErrorCode.ERROR_UNKNOWN;
        ErrorCode[] values = ErrorCode.values();
        int length = values.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                errorCode = errorCode2;
                break;
            }
            ErrorCode errorCode3 = values[i2];
            if (errorCode3.getValue() == i) {
                errorCode = errorCode3;
                break;
            }
            i2++;
        }
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.15
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnTrackChangedListener != null) {
                    ErrorInfo errorInfo = new ErrorInfo();
                    errorInfo.setCode(errorCode);
                    errorInfo.setMsg(i + ":" + str);
                    NativePlayerBase.this.mOnTrackChangedListener.onChangedFail(trackInfo, errorInfo);
                }
            }
        });
    }

    public void onSwitchStreamSuccess(final TrackInfo trackInfo) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.13
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnTrackChangedListener != null) {
                    NativePlayerBase.this.mOnTrackChangedListener.onChangedSuccess(trackInfo);
                }
            }
        });
    }

    public void onUtcTimeUpdate(final long j) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.21
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnInfoListener != null) {
                    InfoBean infoBean = new InfoBean();
                    infoBean.setCode(InfoCode.UtcTime);
                    infoBean.setExtraValue(j);
                    NativePlayerBase.this.mOnInfoListener.onInfo(infoBean);
                }
            }
        });
    }

    public int onVerifyAuthCallback(Object obj) {
        VidAuth vidAuth = (VidAuth) obj;
        AliPlayer.OnVerifyTimeExpireCallback onVerifyTimeExpireCallback = this.mOnVerifyTimeExpireCallback;
        if (onVerifyTimeExpireCallback != null) {
            return onVerifyTimeExpireCallback.onVerifyAuth(vidAuth).ordinal();
        }
        return AliPlayer.Status.Invalid.ordinal();
    }

    public int onVerifyStsCallback(Object obj) {
        StsInfo stsInfo = (StsInfo) obj;
        AliPlayer.OnVerifyTimeExpireCallback onVerifyTimeExpireCallback = this.mOnVerifyTimeExpireCallback;
        if (onVerifyTimeExpireCallback != null) {
            return onVerifyTimeExpireCallback.onVerifySts(stsInfo).ordinal();
        }
        return AliPlayer.Status.Invalid.ordinal();
    }

    public void onVideoRendered(final long j, final long j2) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.11
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnVideoRenderedListener != null) {
                    NativePlayerBase.this.mOnVideoRenderedListener.onVideoRendered(j, j2);
                }
            }
        });
    }

    public void onVideoSizeChanged(final int i, final int i2) {
        this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.10
            @Override // java.lang.Runnable
            public void run() {
                if (NativePlayerBase.this.mOnVideoSizeChangedListener != null) {
                    NativePlayerBase.this.mOnVideoSizeChangedListener.onVideoSizeChanged(i, i2);
                }
            }
        });
    }

    public synchronized void pause() {
        nPause();
    }

    public synchronized void prepare() {
        nPrepare();
    }

    public synchronized void release() {
        nRelease();
        mContext = null;
    }

    public synchronized void reload() {
        nReload();
    }

    @NativeUsed
    public byte[] requestKey(String str, byte[] bArr) {
        DrmCallback drmCallback = this.mDrmCallback;
        if (drmCallback == null) {
            return null;
        }
        return drmCallback.requestKey(str, bArr);
    }

    @NativeUsed
    public byte[] requestProvision(String str, byte[] bArr) {
        DrmCallback drmCallback = this.mDrmCallback;
        if (drmCallback == null) {
            return null;
        }
        return drmCallback.requestProvision(str, bArr);
    }

    public synchronized void seekTo(long j) {
        this.mCurrentThreadHandler.removeMessages(1000);
        nSeekTo(j, 16);
    }

    public void selectExtSubtitle(int i, boolean z) {
        nSelectExtSubtitle(i, z);
    }

    public synchronized void selectTrack(int i) {
        nSelectTrack(i);
    }

    public void sendCustomEvent(String str) {
        nSendCustomEvent(str);
    }

    public synchronized void setAutoPlay(boolean z) {
        nSetAutoPlay(z);
    }

    public synchronized void setCacheConfig(CacheConfig cacheConfig) {
        nSetCacheConfig(cacheConfig);
    }

    public synchronized void setConfig(PlayerConfig playerConfig) {
        this.mEnableTunnelMode = playerConfig.mEnableVideoTunnelRender;
        nSetConfig(playerConfig);
    }

    public synchronized void setDefaultBandWidth(int i) {
        nSetDefaultBandWidth(i);
    }

    public void setDisplayView(AliDisplayView aliDisplayView) {
        this.mAliDisplayView = aliDisplayView;
        if (aliDisplayView == null) {
            this.mDisplayViewHelper = null;
            return;
        }
        DisplayViewHelper displayViewHelper = aliDisplayView.getDisplayViewHelper();
        this.mDisplayViewHelper = displayViewHelper;
        displayViewHelper.setOnViewStatusListener(new IDisplayView.OnDisplayViewStatusListener() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.30
            @Override // com.aliyun.player.videoview.displayView.IDisplayView.OnDisplayViewStatusListener
            public void onSurfaceCreated(Surface surface) {
                NativePlayerBase.this.setSurfaceInner(surface, false);
            }

            @Override // com.aliyun.player.videoview.displayView.IDisplayView.OnDisplayViewStatusListener
            public void onSurfaceDestroy() {
                NativePlayerBase.this.setSurfaceInner(null, false);
            }

            @Override // com.aliyun.player.videoview.displayView.IDisplayView.OnDisplayViewStatusListener
            public void onSurfaceSizeChanged() {
                NativePlayerBase.this.surfaceChanged();
            }

            @Override // com.aliyun.player.videoview.displayView.IDisplayView.OnDisplayViewStatusListener
            public void onViewCreated(AliDisplayView.DisplayViewType displayViewType) {
            }
        });
        if (nGetVideoWidth() > 0 || nGetVideoHeight() > 0) {
            nUpdateViewCallback(this.mVideoType);
        }
    }

    public void setDrmCallback(DrmCallback drmCallback) {
        this.mDrmCallback = drmCallback;
    }

    public synchronized void setFastStart(boolean z) {
        nSetFastStart(z);
    }

    public synchronized void setIPResolveType(IPlayer.IPResolveType iPResolveType) {
        nSetIPResolveType(iPResolveType.ordinal());
    }

    public synchronized void setLoop(boolean z) {
        nSetLoop(z);
    }

    public void setMaxAccurateSeekDelta(int i) {
        nSetMaxAccurateSeekDelta(i);
    }

    public synchronized void setMirrorMode(IPlayer.MirrorMode mirrorMode) {
        if (this.mAliDisplayView != null && this.mDirectRender) {
            this.mDisplayViewHelper.setMirrorMode(mirrorMode);
        }
        nSetMirrorMode(mirrorMode.getValue());
    }

    public synchronized void setMute(boolean z) {
        nSetMute(z);
    }

    public void setNativeContext(long j) {
        this.mNativeContext = j;
    }

    public void setOnChooseTrackIndexListener(IPlayer.OnChooseTrackIndexListener onChooseTrackIndexListener) {
        this.mOnChooseTrackIndexListener = onChooseTrackIndexListener;
    }

    public void setOnCompletionListener(IPlayer.OnCompletionListener onCompletionListener) {
        this.mOnCompletionListener = onCompletionListener;
    }

    public void setOnErrorListener(IPlayer.OnErrorListener onErrorListener) {
        this.mOnErrorListener = onErrorListener;
    }

    public void setOnInfoListener(IPlayer.OnInfoListener onInfoListener) {
        this.mOnInfoListener = onInfoListener;
    }

    public void setOnLoadingStatusListener(IPlayer.OnLoadingStatusListener onLoadingStatusListener) {
        this.mOnLoadingStatusListener = onLoadingStatusListener;
    }

    public void setOnPreparedListener(IPlayer.OnPreparedListener onPreparedListener) {
        this.mOnPreparedListener = onPreparedListener;
    }

    public void setOnRenderFrameCallback(IPlayer.OnRenderFrameCallback onRenderFrameCallback) {
        this.mRenderFrameCallback = onRenderFrameCallback;
        nEnableFrameCb(onRenderFrameCallback != null);
    }

    public void setOnRenderingStartListener(IPlayer.OnRenderingStartListener onRenderingStartListener) {
        this.mOnRenderingStartListener = onRenderingStartListener;
    }

    public void setOnReportEventListener(IPlayer.OnReportEventListener onReportEventListener) {
        this.mOnEventReportListner = onReportEventListener;
    }

    public void setOnSeekCompleteListener(IPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        this.mOnSeekCompleteListener = onSeekCompleteListener;
    }

    public void setOnSeiDataListener(IPlayer.OnSeiDataListener onSeiDataListener) {
        this.mOnSeiDataListener = onSeiDataListener;
    }

    public void setOnSnapShotListener(IPlayer.OnSnapShotListener onSnapShotListener) {
        this.mOnSnapShotListener = onSnapShotListener;
    }

    public void setOnStateChangedListener(IPlayer.OnStateChangedListener onStateChangedListener) {
        this.mOnStateChangedListener = onStateChangedListener;
    }

    public void setOnSubtitleDisplayListener(IPlayer.OnSubtitleDisplayListener onSubtitleDisplayListener) {
        this.mOnSubtitleDisplayListener = onSubtitleDisplayListener;
    }

    public void setOnTrackInfoGetListener(IPlayer.OnTrackReadyListener onTrackReadyListener) {
        this.mOnTrackReadyListener = onTrackReadyListener;
    }

    public void setOnTrackSelectRetListener(IPlayer.OnTrackChangedListener onTrackChangedListener) {
        this.mOnTrackChangedListener = onTrackChangedListener;
    }

    public void setOnVerifyTimeExpireCallback(AliPlayer.OnVerifyTimeExpireCallback onVerifyTimeExpireCallback) {
        this.mOnVerifyTimeExpireCallback = onVerifyTimeExpireCallback;
    }

    public void setOnVideoRenderedListener(IPlayer.OnVideoRenderedListener onVideoRenderedListener) {
        this.mOnVideoRenderedListener = onVideoRenderedListener;
        nEnableVideoRenderedCallback(onVideoRenderedListener != null);
    }

    public void setOnVideoSizeChangedListener(IPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        this.mOnVideoSizeChangedListener = onVideoSizeChangedListener;
    }

    public synchronized void setOption(String str, String str2) {
        nSetOption(str, str2);
    }

    public void setPreferPlayerName(String str) {
        nSetPreferPlayerName(str);
    }

    public void setRenderFrameCallbackConfig(IPlayer.RenderFrameCallbackConfig renderFrameCallbackConfig) {
        nSetFrameCbConfig(!renderFrameCallbackConfig.mVideoDataAddr, !renderFrameCallbackConfig.mAudioDataAddr);
    }

    public synchronized void setRotateMode(IPlayer.RotateMode rotateMode) {
        if (this.mAliDisplayView != null && this.mDirectRender) {
            this.mDisplayViewHelper.setRotateMode(rotateMode);
        }
        nSetRotateMode(rotateMode.getValue());
    }

    public synchronized void setScaleMode(final IPlayer.ScaleMode scaleMode) {
        if (this.mAliDisplayView != null && this.mDirectRender) {
            this.mAliDisplayView.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.1
                @Override // java.lang.Runnable
                public void run() {
                    NativePlayerBase.this.mDisplayViewHelper.setScaleMode(scaleMode);
                }
            });
        }
        nSetScaleMode(scaleMode.ordinal());
    }

    public synchronized void setSpeed(float f) {
        nSetSpeed(f);
    }

    public void setStreamDelayTime(int i, int i2) {
        nSetStreamDelayTime(i, i2);
    }

    public synchronized void setSurface(Surface surface) {
        if (this.mAliDisplayView == null) {
            this.mAliDisplayView = null;
            this.mDisplayViewHelper = null;
            setSurfaceInner(surface, true);
        }
    }

    public synchronized void setTraceId(String str) {
        nSetTraceID(str);
    }

    public synchronized void setVideoBackgroundColor(int i) {
        if (this.mAliDisplayView != null && this.mDirectRender) {
            this.mDisplayViewHelper.setBackgroundColor(i);
        }
        nSetVideoBackgroundColor(i);
    }

    public void setVideoTag(int[] iArr) {
        nSetVideoTag(iArr);
    }

    public synchronized void setVolume(float f) {
        nSetVolume(f);
    }

    public synchronized void snapShot() {
        if (this.mAliDisplayView == null || !this.mDirectRender) {
            nSnapShot();
        } else {
            this.mAliDisplayView.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.2
                @Override // java.lang.Runnable
                public void run() {
                    final int i;
                    final Bitmap snapshot = NativePlayerBase.this.mDisplayViewHelper.snapshot();
                    final int i2 = 0;
                    if (snapshot != null) {
                        i2 = snapshot.getWidth();
                        i = snapshot.getHeight();
                    } else {
                        i = 0;
                    }
                    NativePlayerBase.this.mCurrentThreadHandler.post(new Runnable() { // from class: com.aliyun.player.nativeclass.NativePlayerBase.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (NativePlayerBase.this.mOnSnapShotListener != null) {
                                NativePlayerBase.this.mOnSnapShotListener.onSnapShot(snapshot, i2, i);
                            }
                        }
                    });
                }
            });
        }
    }

    public synchronized void start() {
        nStart();
    }

    public synchronized void stop() {
        if (this.mAliDisplayView != null && this.mDirectRender) {
            clearScreenIfNeed();
        }
        nStop();
    }

    public void surfaceChanged() {
        nSurfaceChanged();
    }

    public String getCacheFilePath(String str, String str2, String str3, int i) {
        return nGetCacheFilePath(str, str2, str3, i);
    }

    public synchronized void selectTrack(int i, boolean z) {
        nSelectTrackA(i, z);
    }

    public synchronized void seekTo(long j, int i) {
        this.mCurrentThreadHandler.removeMessages(1000);
        nSeekTo(j, i);
    }
}
