package com.aliyun.player;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.aliyun.player.IPlayer;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.bean.InfoCode;
import com.aliyun.player.nativeclass.CacheConfig;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.NativePlayerBase;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.videoview.AliDisplayView;
import com.cicada.player.utils.media.DrmCallback;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class AVPBase implements IPlayer {
    public static final String TAG = "AVPBase";
    public Context mContext;
    public NativePlayerBase mCorePlayer;
    public String mTraceID;
    public MediaInfo mOutMediaInfo = null;
    public IPlayer.OnPreparedListener mOutOnPreparedListener = null;
    public IPlayer.OnPreparedListener mInnerOnPreparedListener = new InnerPrepareListener(this);
    public IPlayer.OnInfoListener mOutOnInfoListener = null;
    public IPlayer.OnInfoListener mInnerOnInfoListener = new InnerInfoListener(this);
    public IPlayer.OnChooseTrackIndexListener mOutOnChooseTrackIndexListener = null;
    public IPlayer.OnChooseTrackIndexListener mInnerOnChooseTrackIndexListener = new InnerOnChooseTrackIndexListener(this);
    public IPlayer.OnErrorListener mOutOnErrorListener = null;
    public IPlayer.OnErrorListener mInnerOnErrorListener = new InnerErrorListener(this);
    public IPlayer.OnCompletionListener mOutOnCompletionListener = null;
    public IPlayer.OnCompletionListener mInnerOnCompletionListener = new InnerCompletionListener(this);
    public IPlayer.OnRenderingStartListener mOutOnRenderingStartListener = null;
    public IPlayer.OnRenderingStartListener mInnerOnFirstFrameShowListener = new InnerRenderListener(this);
    public IPlayer.OnVideoSizeChangedListener mOutOnVideoSizeChangedListener = null;
    public IPlayer.OnVideoSizeChangedListener mInnerOnVideoSizeChangedListener = new InnerVideoSizeChangedListener(this);
    public IPlayer.OnTrackReadyListener mOutOnTrackReadyListener = null;
    public IPlayer.OnTrackReadyListener mInnerOnTrackReadyListener = new InnerTrackReadyListener(this);
    public IPlayer.OnLoadingStatusListener mOutOnLoadingStatusListener = null;
    public IPlayer.OnLoadingStatusListener mInnerOnLoadingStatusListener = new InnerLoadingStatusListener(this);
    public IPlayer.OnSeekCompleteListener mOutOnSeekEndListener = null;
    public IPlayer.OnSeekCompleteListener mInnerOnSeekEndListener = new InnerSeekEndListener(this);
    public IPlayer.OnSubtitleDisplayListener mOutOnSubtitleDisplayListener = null;
    public IPlayer.OnSubtitleDisplayListener mInnerOnSubtitleDisplayListener = new InnerSubtitleDisplayListener(this);
    public IPlayer.OnSeiDataListener mOutOnSeiDataListener = null;
    public IPlayer.OnSeiDataListener mInnerOnSeiDataListener = new InnerSeiDataListener(this);
    public IPlayer.OnTrackChangedListener mOutOnTrackChangedListener = null;
    public IPlayer.OnTrackChangedListener mInnerOnTrackChangedListener = new InnerTrackChangedListener(this);
    public IPlayer.OnSnapShotListener mOutOnSnapShotListener = null;
    public IPlayer.OnSnapShotListener mInnerOnSnapShotListener = new InnerSnapShotListener(this);
    public IPlayer.OnStateChangedListener mOutOnStatusChangedListener = null;
    public IPlayer.OnStateChangedListener mInnerOnStatusChangedListener = new InnerStatusChangedListener(this);
    public IPlayer.OnVideoRenderedListener mOutOnVideoRenderedListener = null;
    public IPlayer.OnVideoRenderedListener mInnerOnVideoRenderedListener = new InnerVideoRenderedListener(this);
    public IPlayer.OnReportEventListener mOutEventListener = null;
    public InnerOnReportEventListener mInnerOnReportEventListener = new InnerOnReportEventListener(this);

    /* loaded from: classes3.dex */
    public static class InnerCompletionListener implements IPlayer.OnCompletionListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerCompletionListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnCompletionListener
        public void onCompletion() {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onCompletion();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerErrorListener implements IPlayer.OnErrorListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerErrorListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnErrorListener
        public void onError(ErrorInfo errorInfo) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onError(errorInfo);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerInfoListener implements IPlayer.OnInfoListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerInfoListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnInfoListener
        public void onInfo(InfoBean infoBean) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onInfo(infoBean);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerLoadingStatusListener implements IPlayer.OnLoadingStatusListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerLoadingStatusListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
        public void onLoadingBegin() {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onLoadingBegin();
            }
        }

        @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
        public void onLoadingEnd() {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onLoadingEnd();
            }
        }

        @Override // com.aliyun.player.IPlayer.OnLoadingStatusListener
        public void onLoadingProgress(int i, float f) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onLoadingProgress(i, f);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerOnChooseTrackIndexListener implements IPlayer.OnChooseTrackIndexListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerOnChooseTrackIndexListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnChooseTrackIndexListener
        public int onChooseTrackIndex(TrackInfo[] trackInfoArr) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                return aVPBase.onChooseTrackIndex(trackInfoArr);
            }
            return -1;
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerOnReportEventListener implements IPlayer.OnReportEventListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerOnReportEventListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnReportEventListener
        public void onEventParam(Map<String, String> map) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onEventParam(map);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerPrepareListener implements IPlayer.OnPreparedListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerPrepareListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnPreparedListener
        public void onPrepared() {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onPrepared();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerRenderListener implements IPlayer.OnRenderingStartListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerRenderListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnRenderingStartListener
        public void onRenderingStart() {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onVideoRenderingStart();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerSeekEndListener implements IPlayer.OnSeekCompleteListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerSeekEndListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnSeekCompleteListener
        public void onSeekComplete() {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onSeekComplete();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerSeiDataListener implements IPlayer.OnSeiDataListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerSeiDataListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnSeiDataListener
        public void onSeiData(int i, byte[] bArr) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onSeiData(i, bArr);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerSnapShotListener implements IPlayer.OnSnapShotListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerSnapShotListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnSnapShotListener
        public void onSnapShot(Bitmap bitmap, int i, int i2) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onSnapShot(bitmap, i, i2);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerStatusChangedListener implements IPlayer.OnStateChangedListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerStatusChangedListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnStateChangedListener
        public void onStateChanged(int i) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onStateChanged(i);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerSubtitleDisplayListener implements IPlayer.OnSubtitleDisplayListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerSubtitleDisplayListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
        public void onSubtitleExtAdded(int i, String str) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onSubtitleExtAdded(i, str);
            }
        }

        @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
        public void onSubtitleHeader(int i, String str) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onSubtitleHeader(i, str);
            }
        }

        @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
        public void onSubtitleHide(int i, long j) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onSubtitleHide(i, j);
            }
        }

        @Override // com.aliyun.player.IPlayer.OnSubtitleDisplayListener
        public void onSubtitleShow(int i, long j, String str) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onSubtitleShow(i, j, str);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerTrackChangedListener implements IPlayer.OnTrackChangedListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerTrackChangedListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnTrackChangedListener
        public void onChangedFail(TrackInfo trackInfo, ErrorInfo errorInfo) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onChangedFail(trackInfo, errorInfo);
            }
        }

        @Override // com.aliyun.player.IPlayer.OnTrackChangedListener
        public void onChangedSuccess(TrackInfo trackInfo) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onChangedSuccess(trackInfo);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerTrackReadyListener implements IPlayer.OnTrackReadyListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerTrackReadyListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnTrackReadyListener
        public void onTrackReady(MediaInfo mediaInfo) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onTrackReady(mediaInfo);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerVideoRenderedListener implements IPlayer.OnVideoRenderedListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerVideoRenderedListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnVideoRenderedListener
        public void onVideoRendered(long j, long j2) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onVideoRendered(j, j2);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class InnerVideoSizeChangedListener implements IPlayer.OnVideoSizeChangedListener {
        public WeakReference<AVPBase> avpBaseWR;

        public InnerVideoSizeChangedListener(AVPBase aVPBase) {
            this.avpBaseWR = new WeakReference<>(aVPBase);
        }

        @Override // com.aliyun.player.IPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(int i, int i2) {
            AVPBase aVPBase = this.avpBaseWR.get();
            if (aVPBase != null) {
                aVPBase.onVideoSizeChanged(i, i2);
            }
        }
    }

    public AVPBase(Context context, String str) {
        this.mContext = null;
        this.mTraceID = null;
        this.mCorePlayer = null;
        this.mContext = context;
        this.mTraceID = str;
        NativePlayerBase createAlivcMediaPlayer = createAlivcMediaPlayer(context);
        this.mCorePlayer = createAlivcMediaPlayer;
        createAlivcMediaPlayer.setTraceId(this.mTraceID);
        bindListeners();
    }

    private void bindListeners() {
        this.mCorePlayer.setOnErrorListener(this.mInnerOnErrorListener);
        this.mCorePlayer.setOnPreparedListener(this.mInnerOnPreparedListener);
        this.mCorePlayer.setOnInfoListener(this.mInnerOnInfoListener);
        this.mCorePlayer.setOnCompletionListener(this.mInnerOnCompletionListener);
        this.mCorePlayer.setOnRenderingStartListener(this.mInnerOnFirstFrameShowListener);
        this.mCorePlayer.setOnLoadingStatusListener(this.mInnerOnLoadingStatusListener);
        this.mCorePlayer.setOnSeekCompleteListener(this.mInnerOnSeekEndListener);
        this.mCorePlayer.setOnStateChangedListener(this.mInnerOnStatusChangedListener);
        this.mCorePlayer.setOnSubtitleDisplayListener(this.mInnerOnSubtitleDisplayListener);
        this.mCorePlayer.setOnVideoSizeChangedListener(this.mInnerOnVideoSizeChangedListener);
        this.mCorePlayer.setOnChooseTrackIndexListener(this.mInnerOnChooseTrackIndexListener);
        this.mCorePlayer.setOnTrackInfoGetListener(this.mInnerOnTrackReadyListener);
        this.mCorePlayer.setOnTrackSelectRetListener(this.mInnerOnTrackChangedListener);
        this.mCorePlayer.setOnSeiDataListener(this.mInnerOnSeiDataListener);
        this.mCorePlayer.setOnSnapShotListener(this.mInnerOnSnapShotListener);
        this.mCorePlayer.setOnReportEventListener(this.mInnerOnReportEventListener);
    }

    private void clearListeners() {
        this.mOutOnCompletionListener = null;
        this.mOutOnErrorListener = null;
        this.mOutOnLoadingStatusListener = null;
        this.mOutOnInfoListener = null;
        this.mOutOnPreparedListener = null;
        this.mOutOnRenderingStartListener = null;
        this.mOutOnSeekEndListener = null;
        this.mOutOnStatusChangedListener = null;
        this.mOutOnSubtitleDisplayListener = null;
        this.mOutOnTrackChangedListener = null;
        this.mOutOnTrackReadyListener = null;
        this.mOutOnVideoSizeChangedListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onChangedFail(TrackInfo trackInfo, ErrorInfo errorInfo) {
        IPlayer.OnTrackChangedListener onTrackChangedListener = this.mOutOnTrackChangedListener;
        if (onTrackChangedListener != null) {
            onTrackChangedListener.onChangedFail(trackInfo, errorInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onChangedSuccess(TrackInfo trackInfo) {
        IPlayer.OnTrackChangedListener onTrackChangedListener = this.mOutOnTrackChangedListener;
        if (onTrackChangedListener != null) {
            onTrackChangedListener.onChangedSuccess(trackInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int onChooseTrackIndex(TrackInfo[] trackInfoArr) {
        IPlayer.OnChooseTrackIndexListener onChooseTrackIndexListener = this.mOutOnChooseTrackIndexListener;
        if (onChooseTrackIndexListener != null) {
            return onChooseTrackIndexListener.onChooseTrackIndex(trackInfoArr);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCompletion() {
        IPlayer.OnCompletionListener onCompletionListener = this.mOutOnCompletionListener;
        if (onCompletionListener != null) {
            onCompletionListener.onCompletion();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(ErrorInfo errorInfo) {
        IPlayer.OnErrorListener onErrorListener = this.mOutOnErrorListener;
        if (onErrorListener != null) {
            onErrorListener.onError(errorInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEventParam(Map<String, String> map) {
        IPlayer.OnReportEventListener onReportEventListener = this.mOutEventListener;
        if (onReportEventListener != null) {
            onReportEventListener.onEventParam(map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInfo(InfoBean infoBean) {
        IPlayer.OnInfoListener onInfoListener = this.mOutOnInfoListener;
        if (onInfoListener != null) {
            onInfoListener.onInfo(infoBean);
        }
        if (InfoCode.DemuxerTraceID == infoBean.getCode()) {
            this.mCorePlayer.setTraceId(infoBean.getExtraMsg());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoadingBegin() {
        IPlayer.OnLoadingStatusListener onLoadingStatusListener = this.mOutOnLoadingStatusListener;
        if (onLoadingStatusListener != null) {
            onLoadingStatusListener.onLoadingBegin();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoadingEnd() {
        IPlayer.OnLoadingStatusListener onLoadingStatusListener = this.mOutOnLoadingStatusListener;
        if (onLoadingStatusListener != null) {
            onLoadingStatusListener.onLoadingEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoadingProgress(int i, float f) {
        IPlayer.OnLoadingStatusListener onLoadingStatusListener = this.mOutOnLoadingStatusListener;
        if (onLoadingStatusListener != null) {
            onLoadingStatusListener.onLoadingProgress(i, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPrepared() {
        IPlayer.OnPreparedListener onPreparedListener = this.mOutOnPreparedListener;
        if (onPreparedListener != null) {
            onPreparedListener.onPrepared();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSeekComplete() {
        IPlayer.OnSeekCompleteListener onSeekCompleteListener = this.mOutOnSeekEndListener;
        if (onSeekCompleteListener != null) {
            onSeekCompleteListener.onSeekComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSeiData(int i, byte[] bArr) {
        IPlayer.OnSeiDataListener onSeiDataListener = this.mOutOnSeiDataListener;
        if (onSeiDataListener != null) {
            onSeiDataListener.onSeiData(i, bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSnapShot(Bitmap bitmap, int i, int i2) {
        IPlayer.OnSnapShotListener onSnapShotListener = this.mOutOnSnapShotListener;
        if (onSnapShotListener != null) {
            onSnapShotListener.onSnapShot(bitmap, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStateChanged(int i) {
        IPlayer.OnStateChangedListener onStateChangedListener = this.mOutOnStatusChangedListener;
        if (onStateChangedListener != null) {
            onStateChangedListener.onStateChanged(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSubtitleExtAdded(int i, String str) {
        IPlayer.OnSubtitleDisplayListener onSubtitleDisplayListener = this.mOutOnSubtitleDisplayListener;
        if (onSubtitleDisplayListener != null) {
            onSubtitleDisplayListener.onSubtitleExtAdded(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSubtitleHeader(int i, String str) {
        IPlayer.OnSubtitleDisplayListener onSubtitleDisplayListener = this.mOutOnSubtitleDisplayListener;
        if (onSubtitleDisplayListener != null) {
            onSubtitleDisplayListener.onSubtitleHeader(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSubtitleHide(int i, long j) {
        IPlayer.OnSubtitleDisplayListener onSubtitleDisplayListener = this.mOutOnSubtitleDisplayListener;
        if (onSubtitleDisplayListener != null) {
            onSubtitleDisplayListener.onSubtitleHide(i, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSubtitleShow(int i, long j, String str) {
        IPlayer.OnSubtitleDisplayListener onSubtitleDisplayListener = this.mOutOnSubtitleDisplayListener;
        if (onSubtitleDisplayListener != null) {
            onSubtitleDisplayListener.onSubtitleShow(i, j, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTrackReady(MediaInfo mediaInfo) {
        this.mOutMediaInfo = mediaInfo;
        IPlayer.OnTrackReadyListener onTrackReadyListener = this.mOutOnTrackReadyListener;
        if (onTrackReadyListener != null) {
            onTrackReadyListener.onTrackReady(mediaInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVideoRendered(long j, long j2) {
        IPlayer.OnVideoRenderedListener onVideoRenderedListener = this.mOutOnVideoRenderedListener;
        if (onVideoRenderedListener != null) {
            onVideoRenderedListener.onVideoRendered(j, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVideoRenderingStart() {
        IPlayer.OnRenderingStartListener onRenderingStartListener = this.mOutOnRenderingStartListener;
        if (onRenderingStartListener != null) {
            onRenderingStartListener.onRenderingStart();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onVideoSizeChanged(int i, int i2) {
        IPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener = this.mOutOnVideoSizeChangedListener;
        if (onVideoSizeChangedListener != null) {
            onVideoSizeChangedListener.onVideoSizeChanged(i, i2);
        }
    }

    private void pauseInner() {
        this.mCorePlayer.pause();
    }

    private void startInner() {
        this.mCorePlayer.start();
    }

    @Override // com.aliyun.player.IPlayer
    public void addExtSubtitle(String str) {
        this.mCorePlayer.addExtSubtitle(str);
    }

    @Override // com.aliyun.player.IPlayer
    public void clearScreen() {
        this.mCorePlayer.clearScreen();
    }

    public abstract NativePlayerBase createAlivcMediaPlayer(Context context);

    @Override // com.aliyun.player.IPlayer
    @Deprecated
    public TrackInfo currentTrack(int i) {
        return this.mCorePlayer.getCurrentTrackInfo(i);
    }

    @Override // com.aliyun.player.IPlayer
    public void enableHardwareDecoder(boolean z) {
        this.mCorePlayer.enableHardwareDecoder(z);
    }

    @Override // com.aliyun.player.IPlayer
    public String getCacheFilePath(String str) {
        return this.mCorePlayer.getCacheFilePath(str);
    }

    @Override // com.aliyun.player.IPlayer
    public PlayerConfig getConfig() {
        return this.mCorePlayer.getConfig();
    }

    public NativePlayerBase getCorePlayer() {
        return this.mCorePlayer;
    }

    @Override // com.aliyun.player.IPlayer
    public long getDuration() {
        return this.mCorePlayer.getDuration();
    }

    @Override // com.aliyun.player.IPlayer
    public MediaInfo getMediaInfo() {
        return this.mOutMediaInfo;
    }

    @Override // com.aliyun.player.IPlayer
    public IPlayer.MirrorMode getMirrorMode() {
        return this.mCorePlayer.getMirrorMode();
    }

    @Override // com.aliyun.player.IPlayer
    public Object getOption(IPlayer.Option option) {
        return this.mCorePlayer.getOption(option);
    }

    @Override // com.aliyun.player.IPlayer
    public String getPlayerName() {
        return this.mCorePlayer.getPlayerName();
    }

    @Override // com.aliyun.player.IPlayer
    public String getPropertyString(IPlayer.PropertyKey propertyKey) {
        return this.mCorePlayer.getPropertyString(propertyKey.getValue());
    }

    @Override // com.aliyun.player.IPlayer
    public IPlayer.RotateMode getRotateMode() {
        return this.mCorePlayer.getRotateMode();
    }

    @Override // com.aliyun.player.IPlayer
    public IPlayer.ScaleMode getScaleMode() {
        return this.mCorePlayer.getScaleMode();
    }

    @Override // com.aliyun.player.IPlayer
    public float getSpeed() {
        return this.mCorePlayer.getSpeed();
    }

    @Override // com.aliyun.player.IPlayer
    public int getVideoHeight() {
        return this.mCorePlayer.getVideoHeight();
    }

    @Override // com.aliyun.player.IPlayer
    public int getVideoRotation() {
        return (int) this.mCorePlayer.getVideoRotation();
    }

    @Override // com.aliyun.player.IPlayer
    public int getVideoWidth() {
        return this.mCorePlayer.getVideoWidth();
    }

    @Override // com.aliyun.player.IPlayer
    public float getVolume() {
        return this.mCorePlayer.getVolume();
    }

    @Override // com.aliyun.player.IPlayer
    public boolean isAutoPlay() {
        return this.mCorePlayer.isAutoPlay();
    }

    @Override // com.aliyun.player.IPlayer
    public boolean isLoop() {
        return this.mCorePlayer.isLoop();
    }

    @Override // com.aliyun.player.IPlayer
    public boolean isMute() {
        return this.mCorePlayer.isMuted();
    }

    @Override // com.aliyun.player.IPlayer
    public void pause() {
        pauseInner();
    }

    @Override // com.aliyun.player.IPlayer
    public void prepare() {
        this.mCorePlayer.prepare();
    }

    @Override // com.aliyun.player.IPlayer
    @Deprecated
    public void redraw() {
    }

    @Override // com.aliyun.player.IPlayer
    public void release() {
        this.mCorePlayer.release();
        clearListeners();
    }

    @Override // com.aliyun.player.IPlayer
    public void reload() {
        this.mCorePlayer.reload();
    }

    @Override // com.aliyun.player.IPlayer
    public void reset() {
    }

    @Override // com.aliyun.player.IPlayer
    public void seekTo(long j) {
        seekTo(j, IPlayer.SeekMode.Inaccurate);
    }

    @Override // com.aliyun.player.IPlayer
    public void selectExtSubtitle(int i, boolean z) {
        this.mCorePlayer.selectExtSubtitle(i, z);
    }

    @Override // com.aliyun.player.IPlayer
    public void selectTrack(int i) {
        this.mCorePlayer.selectTrack(i);
    }

    @Override // com.aliyun.player.IPlayer
    public void sendCustomEvent(String str) {
        this.mCorePlayer.sendCustomEvent(str);
    }

    @Override // com.aliyun.player.IPlayer
    public void setAutoPlay(boolean z) {
        this.mCorePlayer.setAutoPlay(z);
    }

    @Override // com.aliyun.player.IPlayer
    public void setCacheConfig(CacheConfig cacheConfig) {
        if (cacheConfig == null) {
            cacheConfig = new CacheConfig();
            cacheConfig.mEnable = false;
        }
        this.mCorePlayer.setCacheConfig(cacheConfig);
    }

    @Override // com.aliyun.player.IPlayer
    public void setConfig(PlayerConfig playerConfig) {
        this.mCorePlayer.setConfig(playerConfig);
    }

    @Override // com.aliyun.player.IPlayer
    public void setDefaultBandWidth(int i) {
        this.mCorePlayer.setDefaultBandWidth(i);
    }

    @Override // com.aliyun.player.IPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            setSurface(null);
        } else {
            setSurface(surfaceHolder.getSurface());
        }
    }

    @Override // com.aliyun.player.IPlayer
    public void setDisplayView(AliDisplayView aliDisplayView) {
        this.mCorePlayer.setDisplayView(aliDisplayView);
    }

    @Override // com.aliyun.player.IPlayer
    public void setDrmCallback(DrmCallback drmCallback) {
        this.mCorePlayer.setDrmCallback(drmCallback);
    }

    @Override // com.aliyun.player.IPlayer
    public void setFastStart(boolean z) {
        this.mCorePlayer.setFastStart(z);
    }

    @Override // com.aliyun.player.IPlayer
    public void setIPResolveType(IPlayer.IPResolveType iPResolveType) {
        this.mCorePlayer.setIPResolveType(iPResolveType);
    }

    @Override // com.aliyun.player.IPlayer
    public void setLoop(boolean z) {
        this.mCorePlayer.setLoop(z);
    }

    @Override // com.aliyun.player.IPlayer
    public void setMaxAccurateSeekDelta(int i) {
        this.mCorePlayer.setMaxAccurateSeekDelta(i);
    }

    @Override // com.aliyun.player.IPlayer
    public void setMirrorMode(IPlayer.MirrorMode mirrorMode) {
        this.mCorePlayer.setMirrorMode(mirrorMode);
    }

    @Override // com.aliyun.player.IPlayer
    public void setMute(boolean z) {
        this.mCorePlayer.setMute(z);
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnChooseTrackIndexListener(IPlayer.OnChooseTrackIndexListener onChooseTrackIndexListener) {
        this.mOutOnChooseTrackIndexListener = onChooseTrackIndexListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnCompletionListener(IPlayer.OnCompletionListener onCompletionListener) {
        this.mOutOnCompletionListener = onCompletionListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnErrorListener(IPlayer.OnErrorListener onErrorListener) {
        this.mOutOnErrorListener = onErrorListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnInfoListener(IPlayer.OnInfoListener onInfoListener) {
        this.mOutOnInfoListener = onInfoListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnLoadingStatusListener(IPlayer.OnLoadingStatusListener onLoadingStatusListener) {
        this.mOutOnLoadingStatusListener = onLoadingStatusListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnPreparedListener(IPlayer.OnPreparedListener onPreparedListener) {
        this.mOutOnPreparedListener = onPreparedListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnRenderFrameCallback(IPlayer.OnRenderFrameCallback onRenderFrameCallback) {
        this.mCorePlayer.setOnRenderFrameCallback(onRenderFrameCallback);
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnRenderingStartListener(IPlayer.OnRenderingStartListener onRenderingStartListener) {
        this.mOutOnRenderingStartListener = onRenderingStartListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnReportEventListener(IPlayer.OnReportEventListener onReportEventListener) {
        this.mOutEventListener = onReportEventListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnSeekCompleteListener(IPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        this.mOutOnSeekEndListener = onSeekCompleteListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnSeiDataListener(IPlayer.OnSeiDataListener onSeiDataListener) {
        this.mOutOnSeiDataListener = onSeiDataListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnSnapShotListener(IPlayer.OnSnapShotListener onSnapShotListener) {
        this.mOutOnSnapShotListener = onSnapShotListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnStateChangedListener(IPlayer.OnStateChangedListener onStateChangedListener) {
        this.mOutOnStatusChangedListener = onStateChangedListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnSubtitleDisplayListener(IPlayer.OnSubtitleDisplayListener onSubtitleDisplayListener) {
        this.mOutOnSubtitleDisplayListener = onSubtitleDisplayListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnTrackChangedListener(IPlayer.OnTrackChangedListener onTrackChangedListener) {
        this.mOutOnTrackChangedListener = onTrackChangedListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnTrackReadyListener(IPlayer.OnTrackReadyListener onTrackReadyListener) {
        this.mOutOnTrackReadyListener = onTrackReadyListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnVideoRenderedListener(IPlayer.OnVideoRenderedListener onVideoRenderedListener) {
        this.mOutOnVideoRenderedListener = onVideoRenderedListener;
        if (onVideoRenderedListener != null) {
            this.mCorePlayer.setOnVideoRenderedListener(this.mInnerOnVideoRenderedListener);
        } else {
            this.mCorePlayer.setOnVideoRenderedListener(null);
        }
    }

    @Override // com.aliyun.player.IPlayer
    public void setOnVideoSizeChangedListener(IPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        this.mOutOnVideoSizeChangedListener = onVideoSizeChangedListener;
    }

    @Override // com.aliyun.player.IPlayer
    public void setPreferPlayerName(String str) {
        this.mCorePlayer.setPreferPlayerName(str);
    }

    @Override // com.aliyun.player.IPlayer
    public void setRenderFrameCallbackConfig(IPlayer.RenderFrameCallbackConfig renderFrameCallbackConfig) {
        this.mCorePlayer.setRenderFrameCallbackConfig(renderFrameCallbackConfig);
    }

    @Override // com.aliyun.player.IPlayer
    public void setRotateMode(IPlayer.RotateMode rotateMode) {
        this.mCorePlayer.setRotateMode(rotateMode);
    }

    @Override // com.aliyun.player.IPlayer
    public void setScaleMode(IPlayer.ScaleMode scaleMode) {
        this.mCorePlayer.setScaleMode(scaleMode);
    }

    @Override // com.aliyun.player.IPlayer
    public void setSpeed(float f) {
        this.mCorePlayer.setSpeed(f);
    }

    @Override // com.aliyun.player.IPlayer
    public void setStreamDelayTime(int i, int i2) {
        this.mCorePlayer.setStreamDelayTime(i, i2);
    }

    @Override // com.aliyun.player.IPlayer
    public void setSurface(Surface surface) {
        this.mCorePlayer.setSurface(surface);
    }

    @Override // com.aliyun.player.IPlayer
    public void setTraceId(String str) {
        this.mTraceID = str;
        this.mCorePlayer.setTraceId(str);
    }

    @Override // com.aliyun.player.IPlayer
    public void setVideoBackgroundColor(int i) {
        this.mCorePlayer.setVideoBackgroundColor(i);
    }

    @Override // com.aliyun.player.IPlayer
    public void setVideoTag(int[] iArr) {
        this.mCorePlayer.setVideoTag(iArr);
    }

    @Override // com.aliyun.player.IPlayer
    public void setVolume(float f) {
        this.mCorePlayer.setVolume(f);
    }

    @Override // com.aliyun.player.IPlayer
    public void snapshot() {
        this.mCorePlayer.snapShot();
    }

    @Override // com.aliyun.player.IPlayer
    public void start() {
        startInner();
    }

    @Override // com.aliyun.player.IPlayer
    public void stop() {
        stopInner();
        this.mCorePlayer.onStatusChanged(5, 3);
    }

    public void stopInner() {
        this.mCorePlayer.stop();
    }

    @Override // com.aliyun.player.IPlayer
    public void surfaceChanged() {
        this.mCorePlayer.surfaceChanged();
    }

    @Override // com.aliyun.player.IPlayer
    public TrackInfo currentTrack(TrackInfo.Type type) {
        return this.mCorePlayer.getCurrentTrackInfo(type.ordinal());
    }

    @Override // com.aliyun.player.IPlayer
    public String getCacheFilePath(String str, String str2, String str3, int i) {
        return this.mCorePlayer.getCacheFilePath(str, str2, str3, i);
    }

    @Override // com.aliyun.player.IPlayer
    public void seekTo(long j, IPlayer.SeekMode seekMode) {
        this.mCorePlayer.seekTo(j, seekMode.getValue());
    }

    @Override // com.aliyun.player.IPlayer
    public void selectTrack(int i, boolean z) {
        this.mCorePlayer.selectTrack(i, z);
    }
}
