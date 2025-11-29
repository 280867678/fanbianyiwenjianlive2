package com.aliyun.player.nativeclass;

import android.content.Context;
import android.view.Surface;
import com.aliyun.player.ApasaraExternalPlayer;
import com.aliyun.player.IPlayer;
import com.aliyun.utils.NativeLoader;
import com.cicada.player.utils.NativeUsed;

@NativeUsed
/* loaded from: classes3.dex */
public class NativeExternalPlayer {
    public static Context sContext = null;
    public ApasaraExternalPlayer mExternPlayer = null;
    public long mNativeInstance = 0;

    static {
        NativeLoader.loadPlayer();
    }

    private int getCurrentStreamIndex(int i) {
        if (this.mExternPlayer == null) {
            return -1;
        }
        ApasaraExternalPlayer.StreamType streamType = ApasaraExternalPlayer.StreamType.ST_TYPE_UNKNOWN;
        if (i == 0) {
            streamType = ApasaraExternalPlayer.StreamType.ST_TYPE_VIDEO;
        } else if (i == 1) {
            streamType = ApasaraExternalPlayer.StreamType.ST_TYPE_AUDIO;
        } else if (i == 2) {
            streamType = ApasaraExternalPlayer.StreamType.ST_TYPE_SUB;
        }
        return this.mExternPlayer.getCurrentStreamIndex(streamType);
    }

    private String getOption(String str) {
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer == null) {
            return null;
        }
        return apasaraExternalPlayer.getOption(str);
    }

    private long getPropertyInt(ApasaraExternalPlayer.PropertyKey propertyKey) {
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer == null) {
            return 0L;
        }
        return apasaraExternalPlayer.getPropertyInt(propertyKey);
    }

    private long getPropertyLong(ApasaraExternalPlayer.PropertyKey propertyKey) {
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer == null) {
            return 0L;
        }
        return apasaraExternalPlayer.getPropertyLong(propertyKey);
    }

    private String getPropertyString(ApasaraExternalPlayer.PropertyKey propertyKey) {
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer == null) {
            return null;
        }
        return apasaraExternalPlayer.getPropertyString(propertyKey);
    }

    private int invokeComponent(String str) {
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer == null) {
            return -1;
        }
        return apasaraExternalPlayer.invokeComponent(str);
    }

    @NativeUsed
    public static boolean isSupport(Options options) {
        return ApasaraExternalPlayer.isSupportExternal(options) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnAutoPlayStart(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnBufferPositionUpdate(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnCaptureScreen(long j, int i, int i2, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnCompletion(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnErrorCallback(long j, long j2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnEventCallback(long j, long j2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnFirstFrameShow(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnLoadingEnd(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnLoadingProgress(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnLoadingStart(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnLoopingStart(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnPositionUpdate(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnPrepared(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnSeekEnd(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnSeeking(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnStatusChanged(long j, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnStreamInfoGet(long j, MediaInfo mediaInfo);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnStreamSwitchSuc(long j, int i, TrackInfo trackInfo);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnSubtitleExtAdd(long j, long j2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnSubtitleHide(long j, long j2, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnSubtitleShow(long j, long j2, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnVideoRendered(long j, long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeOnVideoSizeChanged(long j, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public native byte[] nativeRequestKey(long j, String str, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public native byte[] nativeRequestProvision(long j, String str, byte[] bArr);

    private int selectExtSubtitle(int i, boolean z) {
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer == null) {
            return -1;
        }
        return apasaraExternalPlayer.selectExtSubtitle(i, z);
    }

    public static void setContext(Context context) {
        if (sContext == null && context != null) {
            sContext = context.getApplicationContext();
        }
    }

    private void setDecoderType(int i) {
        if (this.mExternPlayer != null) {
            ApasaraExternalPlayer.DecoderType decoderType = ApasaraExternalPlayer.DecoderType.DT_SOFTWARE;
            if (i == 0) {
                decoderType = ApasaraExternalPlayer.DecoderType.DT_HARDWARE;
            } else if (i == 1) {
                decoderType = ApasaraExternalPlayer.DecoderType.DT_HARDWARE;
            }
            this.mExternPlayer.setDecoderType(decoderType);
        }
    }

    private void setMirrorMode(int i) {
        if (this.mExternPlayer != null) {
            IPlayer.MirrorMode mirrorMode = IPlayer.MirrorMode.MIRROR_MODE_NONE;
            if (i != 0) {
                if (i == 1) {
                    mirrorMode = IPlayer.MirrorMode.MIRROR_MODE_HORIZONTAL;
                } else if (i == 2) {
                    mirrorMode = IPlayer.MirrorMode.MIRROR_MODE_VERTICAL;
                }
            }
            this.mExternPlayer.setMirrorMode(mirrorMode);
        }
    }

    private int setOption(String str, String str2) {
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer == null) {
            return -1;
        }
        return apasaraExternalPlayer.setOption(str, str2);
    }

    private void setRotateMode(int i) {
        if (this.mExternPlayer != null) {
            IPlayer.RotateMode rotateMode = IPlayer.RotateMode.ROTATE_0;
            if (i == 90) {
                rotateMode = IPlayer.RotateMode.ROTATE_90;
            } else if (i == 180) {
                rotateMode = IPlayer.RotateMode.ROTATE_180;
            } else if (i == 270) {
                rotateMode = IPlayer.RotateMode.ROTATE_270;
            }
            this.mExternPlayer.setRotateMode(rotateMode);
        }
    }

    private void setScaleMode(int i) {
        if (this.mExternPlayer != null) {
            IPlayer.ScaleMode scaleMode = IPlayer.ScaleMode.SCALE_ASPECT_FIT;
            if (i != 0) {
                if (i == 1) {
                    scaleMode = IPlayer.ScaleMode.SCALE_ASPECT_FILL;
                } else if (i == 2) {
                    scaleMode = IPlayer.ScaleMode.SCALE_TO_FILL;
                }
            }
            this.mExternPlayer.setScaleMode(scaleMode);
        }
    }

    @NativeUsed
    public ApasaraExternalPlayer.StreamType SwitchStream(int i) {
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer == null) {
            return ApasaraExternalPlayer.StreamType.ST_TYPE_UNKNOWN;
        }
        return apasaraExternalPlayer.switchStream(i);
    }

    public boolean callRbPvD(String str, boolean z) {
        if (this.mExternPlayer == null) {
            return z;
        }
        if ("IsMute".equals(str)) {
            return this.mExternPlayer.isMute();
        }
        if ("isLooping".equals(str)) {
            return this.mExternPlayer.isLooping();
        }
        return "IsAutoPlay".equals(str) ? this.mExternPlayer.isAutoPlay() : z;
    }

    public float callRfPvD(String str, float f) {
        if (this.mExternPlayer == null) {
            return f;
        }
        if ("GetVideoRenderFps".equals(str)) {
            return this.mExternPlayer.getVideoRenderFps();
        }
        if ("GetVolume".equals(str)) {
            return this.mExternPlayer.getVolume();
        }
        if ("getSpeed".equals(str)) {
            return this.mExternPlayer.getSpeed();
        }
        return "GetVideoDecodeFps".equals(str) ? this.mExternPlayer.getVideoDecodeFps() : f;
    }

    public int callRiPiD(String str, int i, int i2) {
        if (this.mExternPlayer == null) {
            return i2;
        }
        if ("GetCurrentStreamIndex".equals(str)) {
            return getCurrentStreamIndex(i);
        }
        return "SwitchStream".equals(str) ? SwitchStream(i).getValue() : i2;
    }

    public int callRiPvD(String str, int i) {
        if (this.mExternPlayer == null) {
            return i;
        }
        if ("Stop".equals(str)) {
            this.mExternPlayer.stop();
            return 0;
        } else if ("GetScaleMode".equals(str)) {
            return this.mExternPlayer.getScaleMode().getValue();
        } else {
            if ("GetRotateMode".equals(str)) {
                return this.mExternPlayer.getRotateMode().getValue();
            }
            if ("GetMirrorMode".equals(str)) {
                return this.mExternPlayer.getMirrorMode().getValue();
            }
            if ("GetDecoderType".equals(str)) {
                return this.mExternPlayer.getDecoderType().getValue();
            }
            if ("getVideoWidth".equals(str)) {
                return this.mExternPlayer.getVideoWidth();
            }
            if ("getVideoHeight".equals(str)) {
                return this.mExternPlayer.getVideoHeight();
            }
            return "GetVideoRotation".equals(str) ? this.mExternPlayer.getVideoRotation() : i;
        }
    }

    public long callRlPvD(String str, long j) {
        if (this.mExternPlayer == null) {
            return j;
        }
        if ("GetDuration".equals(str)) {
            return this.mExternPlayer.getDuration();
        }
        if ("GetPlayingPosition".equals(str)) {
            return this.mExternPlayer.getPlayingPosition();
        }
        if ("GetBufferPosition".equals(str)) {
            return this.mExternPlayer.getBufferPosition();
        }
        return "GetMasterClockPts".equals(str) ? this.mExternPlayer.getMasterClockPts() : j;
    }

    public Object callRoPi(String str, int i) {
        if (this.mExternPlayer == null) {
            return null;
        }
        if ("GetCurrentStreamInfo".equals(str)) {
            return getCurrentStreamInfo(i);
        }
        if ("getName".equals(str)) {
            return getName();
        }
        return null;
    }

    public void callRvPf(String str, float f) {
        if (this.mExternPlayer != null) {
            if ("SetVolume".equals(str)) {
                this.mExternPlayer.setVolume(f);
            }
            if ("setSpeed".equals(str)) {
                this.mExternPlayer.setSpeed(f);
            }
        }
    }

    public void callRvPi(String str, int i) {
        if (this.mExternPlayer != null) {
            if ("SetVolume".equals(str)) {
                this.mExternPlayer.setVolume(i);
            } else if ("SetScaleMode".equals(str)) {
                setScaleMode(i);
            } else if ("SetRotateMode".equals(str)) {
                setRotateMode(i);
            } else if ("SetMirrorMode".equals(str)) {
                setMirrorMode(i);
            } else if ("SetTimeout".equals(str)) {
                this.mExternPlayer.setTimeout(i);
            } else if ("SetDropBufferThreshold".equals(str)) {
                this.mExternPlayer.setDropBufferThreshold(i);
            } else if ("SetDecoderType".equals(str)) {
                setDecoderType(i);
            }
        }
    }

    public void callRvPlb(String str, long j, boolean z) {
        if (this.mExternPlayer != null) {
            if ("SeekTo".equals(str)) {
                this.mExternPlayer.seekTo(j, z);
            } else if ("SetVideoBackgroundColor".equals(str)) {
                this.mExternPlayer.setVideoBackgroundColor(j);
            } else if ("Mute".equals(str)) {
                this.mExternPlayer.mute(z);
            } else if ("EnterBackGround".equals(str)) {
                this.mExternPlayer.enterBackGround(z);
            } else if ("SetLooping".equals(str)) {
                this.mExternPlayer.setLooping(z);
            } else if ("SetAutoPlay".equals(str)) {
                this.mExternPlayer.setAutoPlay(z);
            } else if ("selectExtSubtitle".equals(str)) {
                this.mExternPlayer.selectExtSubtitle((int) j, z);
            }
        }
    }

    public void callRvPo(String str, Object obj) {
        if (this.mExternPlayer != null && "SetView".equals(str)) {
            this.mExternPlayer.setSurface((Surface) obj);
        }
    }

    public void callRvPs(String str, String str2) {
        if (this.mExternPlayer != null) {
            if ("SetDataSource".equals(str)) {
                this.mExternPlayer.setDataSource(str2);
            } else if ("addExtSubtitle".equals(str)) {
                this.mExternPlayer.addExtSubtitle(str2);
            } else if ("AddCustomHttpHeader".equals(str)) {
                this.mExternPlayer.addCustomHttpHeader(str2);
            } else if ("SetUserAgent".equals(str)) {
                this.mExternPlayer.setUserAgent(str2);
            } else if ("SetRefer".equals(str)) {
                this.mExternPlayer.setRefer(str2);
            }
        }
    }

    public void callRvPv(String str) {
        if (this.mExternPlayer != null) {
            if ("Release".equals(str)) {
                this.mExternPlayer.release();
                this.mNativeInstance = 0L;
                this.mExternPlayer = null;
            } else if ("Prepare".equals(str)) {
                this.mExternPlayer.prepare();
            } else if ("Start".equals(str)) {
                this.mExternPlayer.start();
            } else if ("Pause".equals(str)) {
                this.mExternPlayer.pause();
            } else if ("CaptureScreen".equals(str)) {
                this.mExternPlayer.captureScreen();
            } else if ("reLoad".equals(str)) {
                this.mExternPlayer.reLoad();
            } else if ("RemoveAllCustomHttpHeader".equals(str)) {
                this.mExternPlayer.removeAllCustomHttpHeader();
            }
        }
    }

    @NativeUsed
    public void create(long j, Options options) {
        ApasaraExternalPlayer isSupportExternal = ApasaraExternalPlayer.isSupportExternal(options);
        if (isSupportExternal != null) {
            this.mExternPlayer = isSupportExternal.create(sContext, options);
        }
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer != null) {
            this.mNativeInstance = j;
            apasaraExternalPlayer.setOnPreparedListener(new ApasaraExternalPlayer.OnPreparedListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.1
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnPreparedListener
                public void onPrepared() {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnPrepared(nativeExternalPlayer.mNativeInstance);
                }
            });
            this.mExternPlayer.setOnLoopingStartListener(new ApasaraExternalPlayer.OnLoopingStartListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.2
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnLoopingStartListener
                public void onLoopingStart() {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnLoopingStart(nativeExternalPlayer.mNativeInstance);
                }
            });
            this.mExternPlayer.setOnCompletionListener(new ApasaraExternalPlayer.OnCompletionListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.3
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnCompletionListener
                public void onCompletion() {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnCompletion(nativeExternalPlayer.mNativeInstance);
                }
            });
            this.mExternPlayer.setOnFirstFrameRenderListener(new ApasaraExternalPlayer.OnFirstFrameRenderListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.4
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnFirstFrameRenderListener
                public void onFirstFrameRender() {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnFirstFrameShow(nativeExternalPlayer.mNativeInstance);
                }
            });
            this.mExternPlayer.setOnLoadStatusListener(new ApasaraExternalPlayer.OnLoadStatusListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.5
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnLoadStatusListener
                public void onLoadingEnd() {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnLoadingEnd(nativeExternalPlayer.mNativeInstance);
                }

                @Override // com.aliyun.player.ApasaraExternalPlayer.OnLoadStatusListener
                public void onLoadingProgress(int i) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnLoadingProgress(nativeExternalPlayer.mNativeInstance, i);
                }

                @Override // com.aliyun.player.ApasaraExternalPlayer.OnLoadStatusListener
                public void onLoadingStart() {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnLoadingStart(nativeExternalPlayer.mNativeInstance);
                }
            });
            this.mExternPlayer.setOnAutoPlayStartListener(new ApasaraExternalPlayer.OnAutoPlayStartListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.6
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnAutoPlayStartListener
                public void onAutoPlayStart() {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnAutoPlayStart(nativeExternalPlayer.mNativeInstance);
                }
            });
            this.mExternPlayer.setOnSeekStatusListener(new ApasaraExternalPlayer.OnSeekStatusListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.7
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnSeekStatusListener
                public void onSeekEnd(boolean z) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnSeekEnd(nativeExternalPlayer.mNativeInstance, z);
                }

                @Override // com.aliyun.player.ApasaraExternalPlayer.OnSeekStatusListener
                public void onSeekStart(boolean z) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnSeeking(nativeExternalPlayer.mNativeInstance, z);
                }
            });
            this.mExternPlayer.setOnPositionUpdateListener(new ApasaraExternalPlayer.OnPositionUpdateListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.8
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnPositionUpdateListener
                public void onPositionUpdate(long j2) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnPositionUpdate(nativeExternalPlayer.mNativeInstance, j2);
                }
            });
            this.mExternPlayer.setOnBufferPositionUpdateListener(new ApasaraExternalPlayer.OnBufferPositionUpdateListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.9
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnBufferPositionUpdateListener
                public void onBufferPositionUpdate(long j2) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnBufferPositionUpdate(nativeExternalPlayer.mNativeInstance, j2);
                }
            });
            this.mExternPlayer.setOnVideoSizeChangedListener(new ApasaraExternalPlayer.OnVideoSizeChangedListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.10
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnVideoSizeChangedListener
                public void onVideoSizeChanged(int i, int i2) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnVideoSizeChanged(nativeExternalPlayer.mNativeInstance, i, i2);
                }
            });
            this.mExternPlayer.setOnStatusChangedListener(new ApasaraExternalPlayer.OnStatusChangedListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.11
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnStatusChangedListener
                public void onStatusChanged(int i, int i2) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnStatusChanged(nativeExternalPlayer.mNativeInstance, i, i2);
                }
            });
            this.mExternPlayer.setOnVideoRenderedListener(new ApasaraExternalPlayer.OnVideoRenderedListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.12
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnVideoRenderedListener
                public void onVideoRendered(long j2, long j3) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnVideoRendered(nativeExternalPlayer.mNativeInstance, j2, j3);
                }
            });
            this.mExternPlayer.setOnErrorListener(new ApasaraExternalPlayer.OnErrorListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.13
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnErrorListener
                public void onError(int i, String str) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnErrorCallback(nativeExternalPlayer.mNativeInstance, i, str);
                }
            });
            this.mExternPlayer.setOnEventListener(new ApasaraExternalPlayer.OnEventListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.14
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnEventListener
                public void onEvent(int i, String str) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnEventCallback(nativeExternalPlayer.mNativeInstance, i, str);
                }
            });
            this.mExternPlayer.setOnStreamInfoGetListener(new ApasaraExternalPlayer.OnStreamInfoGetListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.15
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnStreamInfoGetListener
                public void OnStreamInfoGet(MediaInfo mediaInfo) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnStreamInfoGet(nativeExternalPlayer.mNativeInstance, mediaInfo);
                }
            });
            this.mExternPlayer.setOnStreamSwitchSucListener(new ApasaraExternalPlayer.OnStreamSwitchSucListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.16
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnStreamSwitchSucListener
                public void onStreamSwitchSuc(ApasaraExternalPlayer.StreamType streamType, TrackInfo trackInfo) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnStreamSwitchSuc(nativeExternalPlayer.mNativeInstance, streamType.ordinal(), trackInfo);
                }
            });
            this.mExternPlayer.setOnCaptureScreenListener(new ApasaraExternalPlayer.OnCaptureScreenListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.17
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnCaptureScreenListener
                public void onCaptureScreen(int i, int i2, byte[] bArr) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnCaptureScreen(nativeExternalPlayer.mNativeInstance, i, i2, bArr);
                }
            });
            this.mExternPlayer.setOnSubtitleListener(new ApasaraExternalPlayer.OnSubtitleListener() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.18
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnSubtitleListener
                public void onSubtitleExtAdded(int i, String str) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnSubtitleExtAdd(nativeExternalPlayer.mNativeInstance, i, str);
                }

                @Override // com.aliyun.player.ApasaraExternalPlayer.OnSubtitleListener
                public void onSubtitleHide(int i, long j2) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnSubtitleHide(nativeExternalPlayer.mNativeInstance, i, null);
                }

                @Override // com.aliyun.player.ApasaraExternalPlayer.OnSubtitleListener
                public void onSubtitleShow(int i, long j2, String str) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    nativeExternalPlayer.nativeOnSubtitleShow(nativeExternalPlayer.mNativeInstance, i, str.getBytes());
                }
            });
            this.mExternPlayer.setDrmCallback(new ApasaraExternalPlayer.OnDRMCallback() { // from class: com.aliyun.player.nativeclass.NativeExternalPlayer.19
                @Override // com.aliyun.player.ApasaraExternalPlayer.OnDRMCallback
                public byte[] onRequestKey(String str, byte[] bArr) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    return nativeExternalPlayer.nativeRequestKey(nativeExternalPlayer.mNativeInstance, str, bArr);
                }

                @Override // com.aliyun.player.ApasaraExternalPlayer.OnDRMCallback
                public byte[] onRequestProvision(String str, byte[] bArr) {
                    NativeExternalPlayer nativeExternalPlayer = NativeExternalPlayer.this;
                    return nativeExternalPlayer.nativeRequestProvision(nativeExternalPlayer.mNativeInstance, str, bArr);
                }
            });
        }
    }

    public Object getCurrentStreamInfo(int i) {
        if (this.mExternPlayer == null) {
            return null;
        }
        ApasaraExternalPlayer.StreamType streamType = ApasaraExternalPlayer.StreamType.ST_TYPE_UNKNOWN;
        if (i == 0) {
            streamType = ApasaraExternalPlayer.StreamType.ST_TYPE_VIDEO;
        } else if (i == 1) {
            streamType = ApasaraExternalPlayer.StreamType.ST_TYPE_AUDIO;
        } else if (i == 2) {
            streamType = ApasaraExternalPlayer.StreamType.ST_TYPE_SUB;
        }
        return this.mExternPlayer.getCurrentStreamInfo(streamType);
    }

    public String getName() {
        ApasaraExternalPlayer apasaraExternalPlayer = this.mExternPlayer;
        if (apasaraExternalPlayer == null) {
            return null;
        }
        return apasaraExternalPlayer.getName();
    }
}
