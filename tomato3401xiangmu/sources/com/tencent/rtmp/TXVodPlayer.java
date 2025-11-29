package com.tencent.rtmp;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.avroom.TXCAVRoomConstants;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.i;
import com.tencent.liteav.network.f;
import com.tencent.liteav.network.g;
import com.tencent.liteav.o;
import com.tencent.liteav.txcvodplayer.TextureRenderView;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.ui.TXCloudVideoView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class TXVodPlayer implements a, g {
    public static final int PLAYER_TYPE_EXO = 1;
    public static final int PLAYER_TYPE_FFPLAY = 0;
    public static final String TAG = "TXVodPlayer";
    private int mBitrateIndex;
    private TXVodPlayConfig mConfig;
    private Context mContext;
    private boolean mIsGetPlayInfo;
    private boolean mLoop;
    private boolean mMirror;
    private f mNetApi;
    private o mPlayer;
    private int mRenderMode;
    private int mRenderRotation;
    protected float mStartTime;
    private Surface mSurface;
    private TXCloudVideoView mTXCloudVideoView;
    private TextureRenderView mTextureView;
    private String mToken;
    private boolean mEnableHWDec = false;
    private boolean mIsNeedClearLastImg = true;
    private String mPlayUrl = "";
    private boolean mMute = false;
    private boolean mAutoPlay = true;
    private float mRate = 1.0f;
    private boolean mSnapshotRunning = false;
    private ITXLivePlayListener mListener = null;
    private ITXVodPlayListener mNewListener = null;

    public TXVodPlayer(Context context) {
        TXCLog.init();
        this.mContext = context.getApplicationContext();
    }

    public void setConfig(TXVodPlayConfig tXVodPlayConfig) {
        this.mConfig = tXVodPlayConfig;
        if (this.mConfig == null) {
            this.mConfig = new TXVodPlayConfig();
        }
        o oVar = this.mPlayer;
        if (oVar != null) {
            i p = oVar.p();
            if (p == null) {
                p = new i();
            }
            TXVodPlayConfig tXVodPlayConfig2 = this.mConfig;
            p.e = tXVodPlayConfig2.mConnectRetryCount;
            p.f = tXVodPlayConfig2.mConnectRetryInterval;
            p.q = tXVodPlayConfig2.mTimeout;
            p.i = this.mEnableHWDec;
            p.m = tXVodPlayConfig2.mCacheFolderPath;
            p.n = tXVodPlayConfig2.mMaxCacheItems;
            p.o = tXVodPlayConfig2.mPlayerType;
            p.p = tXVodPlayConfig2.mHeaders;
            p.r = tXVodPlayConfig2.enableAccurateSeek;
            p.s = tXVodPlayConfig2.autoRotate;
            p.t = tXVodPlayConfig2.smoothSwitchBitrate;
            p.u = tXVodPlayConfig2.cacheMp4ExtName;
            p.v = tXVodPlayConfig2.progressInterval;
            this.mPlayer.a(p);
        }
    }

    public void setPlayerView(TXCloudVideoView tXCloudVideoView) {
        this.mTXCloudVideoView = tXCloudVideoView;
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.a(tXCloudVideoView);
        }
    }

    public void setPlayerView(TextureRenderView textureRenderView) {
        this.mTextureView = textureRenderView;
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.a(textureRenderView);
        }
    }

    public void setSurface(Surface surface) {
        this.mSurface = surface;
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.a(this.mSurface);
        }
    }

    public int startPlay(String str) {
        String path;
        if (str == null || TextUtils.isEmpty(str)) {
            return -1;
        }
        TXCDRApi.initCrashReport(this.mContext);
        int i = this.mBitrateIndex;
        stopPlay(this.mIsNeedClearLastImg);
        this.mBitrateIndex = i;
        if (!(this.mToken == null || (path = Uri.parse(str).getPath()) == null)) {
            String[] split = path.split("/");
            if (split.length > 0) {
                int lastIndexOf = str.lastIndexOf(split[split.length - 1]);
                str = str.substring(0, lastIndexOf) + "voddrm.token." + this.mToken + "." + str.substring(lastIndexOf);
            }
        }
        this.mPlayUrl = checkPlayUrl(str);
        TXCLog.d(TAG, "===========================================================================================================================================================");
        TXCLog.d(TAG, "===========================================================================================================================================================");
        TXCLog.d(TAG, "=====  StartPlay url = " + this.mPlayUrl + " SDKVersion = " + TXCCommonUtil.getSDKID() + " , " + TXCCommonUtil.getSDKVersionStr() + "    ======");
        TXCLog.d(TAG, "===========================================================================================================================================================");
        TXCLog.d(TAG, "===========================================================================================================================================================");
        this.mPlayer = new o(this.mContext);
        updateConfig();
        TXCloudVideoView tXCloudVideoView = this.mTXCloudVideoView;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.clearLog();
            this.mTXCloudVideoView.setVisibility(0);
            this.mPlayer.a(this.mTXCloudVideoView);
        } else {
            Surface surface = this.mSurface;
            if (surface != null) {
                this.mPlayer.a(surface);
            } else {
                TextureRenderView textureRenderView = this.mTextureView;
                if (textureRenderView != null) {
                    this.mPlayer.a(textureRenderView);
                }
            }
        }
        this.mPlayer.e(this.mBitrateIndex);
        this.mPlayer.a(this);
        this.mPlayer.c(this.mAutoPlay);
        this.mPlayer.c(this.mStartTime);
        this.mPlayer.a(this.mPlayUrl, 0);
        this.mPlayer.b(this.mMute);
        this.mPlayer.b(this.mRate);
        this.mPlayer.b(this.mRenderRotation);
        this.mPlayer.a(this.mRenderMode);
        this.mPlayer.d(this.mLoop);
        setMirror(this.mMirror);
        return 0;
    }

    public int startPlay(TXPlayerAuthBuilder tXPlayerAuthBuilder) {
        this.mNetApi = new f();
        this.mNetApi.a(tXPlayerAuthBuilder.isHttps);
        this.mNetApi.a(this);
        return this.mNetApi.a(tXPlayerAuthBuilder.appId, tXPlayerAuthBuilder.fileId, tXPlayerAuthBuilder.timeout, tXPlayerAuthBuilder.us, tXPlayerAuthBuilder.exper, tXPlayerAuthBuilder.sign);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0066, code lost:
        com.tencent.liteav.basic.log.TXCLog.w(com.tencent.rtmp.TXVodPlayer.TAG, "传入URL已转码");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006f, code lost:
        return r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String checkPlayUrl(String str) {
        if (str.startsWith("http")) {
            try {
                byte[] bytes = str.getBytes("UTF-8");
                StringBuilder sb = new StringBuilder(bytes.length);
                for (int i = 0; i < bytes.length; i++) {
                    int i2 = bytes[i] < 0 ? bytes[i] + 256 : bytes[i];
                    if (!(i2 <= 32 || i2 >= 127 || i2 == 34 || i2 == 37 || i2 == 60 || i2 == 62 || i2 == 91 || i2 == 125 || i2 == 92 || i2 == 93 || i2 == 94 || i2 == 96 || i2 == 123 || i2 == 124)) {
                        sb.append((char) i2);
                    }
                    sb.append(String.format("%%%02X", Integer.valueOf(i2)));
                }
                str = sb.toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return str.trim();
    }

    public int stopPlay(boolean z) {
        TXCloudVideoView tXCloudVideoView;
        if (z && (tXCloudVideoView = this.mTXCloudVideoView) != null) {
            tXCloudVideoView.setVisibility(8);
        }
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.a(z);
        }
        this.mPlayUrl = "";
        f fVar = this.mNetApi;
        if (fVar != null) {
            fVar.a((g) null);
            this.mNetApi = null;
        }
        this.mBitrateIndex = 0;
        this.mIsGetPlayInfo = false;
        return 0;
    }

    public boolean isPlaying() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.c();
        }
        return false;
    }

    public void pause() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.a();
        }
    }

    public void resume() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.b();
        }
    }

    public void seek(int i) {
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.a_(i);
        }
    }

    public void seek(float f) {
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.a(f);
        }
    }

    public float getCurrentPlaybackTime() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.h();
        }
        return 0.0f;
    }

    public float getBufferDuration() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.i();
        }
        return 0.0f;
    }

    public float getDuration() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.j();
        }
        return 0.0f;
    }

    public float getPlayableDuration() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.k();
        }
        return 0.0f;
    }

    public int getWidth() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.l();
        }
        return 0;
    }

    public int getHeight() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.m();
        }
        return 0;
    }

    @Deprecated
    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        this.mListener = iTXLivePlayListener;
    }

    public void setVodListener(ITXVodPlayListener iTXVodPlayListener) {
        this.mNewListener = iTXVodPlayListener;
    }

    public void setRenderMode(int i) {
        this.mRenderMode = i;
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.a(i);
        }
    }

    public void setRenderRotation(int i) {
        this.mRenderRotation = i;
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.b(i);
        }
    }

    public boolean enableHardwareDecode(boolean z) {
        if (z) {
            if (Build.VERSION.SDK_INT < 18) {
                TXCLog.e("HardwareDecode", "enableHardwareDecode failed, android system build.version = " + Build.VERSION.SDK_INT + ", the minimum build.version should be 18(android 4.3 or later)");
                return false;
            } else if (isAVCDecBlacklistDevices()) {
                TXCLog.e("HardwareDecode", "enableHardwareDecode failed, MANUFACTURER = " + Build.MANUFACTURER + ", MODEL" + Build.MODEL);
                return false;
            }
        }
        this.mEnableHWDec = z;
        updateConfig();
        return true;
    }

    public void setMute(boolean z) {
        this.mMute = z;
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.b(z);
        }
    }

    public void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.c(z);
        }
    }

    public void setRate(float f) {
        this.mRate = f;
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.b(f);
        }
    }

    public int getBitrateIndex() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.n();
        }
        return 0;
    }

    public void setBitrateIndex(int i) {
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.e(i);
        }
        this.mBitrateIndex = i;
    }

    public ArrayList<TXBitrateItem> getSupportedBitrates() {
        o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.o();
        }
        return new ArrayList<>();
    }

    public void snapshot(TXLivePlayer.ITXSnapshotListener iTXSnapshotListener) {
        Bitmap bitmap;
        if (!this.mSnapshotRunning && iTXSnapshotListener != null) {
            this.mSnapshotRunning = true;
            o oVar = this.mPlayer;
            TextureView d = oVar != null ? oVar.d() : null;
            if (d != null) {
                Bitmap bitmap2 = d.getBitmap();
                if (bitmap2 != null) {
                    Matrix transform = d.getTransform(null);
                    if (this.mMirror) {
                        transform.postScale(-1.0f, 1.0f);
                    }
                    bitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap2.getHeight(), transform, true);
                    bitmap2.recycle();
                } else {
                    bitmap = bitmap2;
                }
                postBitmapToMainThread(iTXSnapshotListener, bitmap);
                return;
            }
            this.mSnapshotRunning = false;
        }
    }

    public void setMirror(boolean z) {
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.e(z);
        }
        this.mMirror = z;
    }

    public void setStartTime(float f) {
        this.mStartTime = f;
    }

    @Override // com.tencent.liteav.basic.d.a
    public void onNotifyEvent(int i, Bundle bundle) {
        if (i == 15001) {
            TXCloudVideoView tXCloudVideoView = this.mTXCloudVideoView;
            if (tXCloudVideoView != null) {
                tXCloudVideoView.setLogText(bundle, null, 0);
            }
            ITXLivePlayListener iTXLivePlayListener = this.mListener;
            if (iTXLivePlayListener != null) {
                iTXLivePlayListener.onNetStatus(bundle);
            }
            ITXVodPlayListener iTXVodPlayListener = this.mNewListener;
            if (iTXVodPlayListener != null) {
                iTXVodPlayListener.onNetStatus(this, bundle);
                return;
            }
            return;
        }
        TXCloudVideoView tXCloudVideoView2 = this.mTXCloudVideoView;
        if (tXCloudVideoView2 != null) {
            tXCloudVideoView2.setLogText(null, bundle, i);
        }
        ITXLivePlayListener iTXLivePlayListener2 = this.mListener;
        if (iTXLivePlayListener2 != null) {
            iTXLivePlayListener2.onPlayEvent(i, bundle);
        }
        ITXVodPlayListener iTXVodPlayListener2 = this.mNewListener;
        if (iTXVodPlayListener2 != null) {
            iTXVodPlayListener2.onPlayEvent(this, i, bundle);
        }
    }

    private boolean isAVCDecBlacklistDevices() {
        return Build.MANUFACTURER.equalsIgnoreCase("HUAWEI") && Build.MODEL.equalsIgnoreCase("Che2-TL00");
    }

    private void postBitmapToMainThread(final TXLivePlayer.ITXSnapshotListener iTXSnapshotListener, final Bitmap bitmap) {
        if (iTXSnapshotListener != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.rtmp.TXVodPlayer.1
                @Override // java.lang.Runnable
                public void run() {
                    TXLivePlayer.ITXSnapshotListener iTXSnapshotListener2 = iTXSnapshotListener;
                    if (iTXSnapshotListener2 != null) {
                        iTXSnapshotListener2.onSnapshot(bitmap);
                    }
                    TXVodPlayer.this.mSnapshotRunning = false;
                }
            });
        }
    }

    void updateConfig() {
        setConfig(this.mConfig);
    }

    @Override // com.tencent.liteav.network.g
    public void onNetSuccess(f fVar) {
        if (fVar == this.mNetApi) {
            com.tencent.liteav.network.i a2 = fVar.a();
            if (!this.mIsGetPlayInfo) {
                startPlay(a2.a());
            }
            this.mIsGetPlayInfo = false;
            Bundle bundle = new Bundle();
            bundle.putInt(TXCAVRoomConstants.EVT_ID, TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC);
            bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
            bundle.putString("EVT_MSG", "文件信息请求成功");
            bundle.putString(TXLiveConstants.EVT_PLAY_URL, a2.a());
            bundle.putString(TXLiveConstants.EVT_PLAY_COVER_URL, a2.b());
            bundle.putString(TXLiveConstants.EVT_PLAY_NAME, a2.f());
            bundle.putString(TXLiveConstants.EVT_PLAY_DESCRIPTION, a2.g());
            if (a2.d() != null) {
                bundle.putInt(TXLiveConstants.EVT_PLAY_DURATION, a2.d().c());
            }
            onNotifyEvent(TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC, bundle);
        }
    }

    @Override // com.tencent.liteav.network.g
    public void onNetFailed(f fVar, String str, int i) {
        if (fVar == this.mNetApi) {
            this.mIsGetPlayInfo = false;
            Bundle bundle = new Bundle();
            bundle.putInt(TXCAVRoomConstants.EVT_ID, TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC);
            bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
            bundle.putString("EVT_MSG", str);
            bundle.putInt("EVT_PARAM1", i);
            onNotifyEvent(TXLiveConstants.PLAY_ERR_GET_PLAYINFO_FAIL, bundle);
        }
    }

    public void setToken(String str) {
        this.mToken = str;
    }

    public void setLoop(boolean z) {
        this.mLoop = z;
        o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.d(this.mLoop);
        }
    }

    public boolean isLoop() {
        return this.mLoop;
    }
}
