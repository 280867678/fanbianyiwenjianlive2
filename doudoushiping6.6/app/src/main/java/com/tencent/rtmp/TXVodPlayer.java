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
import com.tencent.liteav.C12756i;
import com.tencent.liteav.C12890o;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.network.AbstractC12873g;
import com.tencent.liteav.network.C12870f;
import com.tencent.liteav.network.C12875i;
import com.tencent.liteav.txcvodplayer.TextureRenderView;
import com.tencent.rtmp.TXLivePlayer;
import com.tencent.rtmp.p392ui.TXCloudVideoView;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public class TXVodPlayer implements AbstractC12414a, AbstractC12873g {
    public static final int PLAYER_TYPE_EXO = 1;
    public static final int PLAYER_TYPE_FFPLAY = 0;
    public static final String TAG = "TXVodPlayer";
    private int mBitrateIndex;
    private TXVodPlayConfig mConfig;
    private Context mContext;
    private boolean mIsGetPlayInfo;
    private boolean mLoop;
    private boolean mMirror;
    private C12870f mNetApi;
    private C12890o mPlayer;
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
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            C12756i p = oVar.m27817p();
            if (p == null) {
                p = new C12756i();
            }
            p.f44331e = this.mConfig.mConnectRetryCount;
            p.f44332f = this.mConfig.mConnectRetryInterval;
            p.f44343q = this.mConfig.mTimeout;
            p.f44335i = this.mEnableHWDec;
            p.f44339m = this.mConfig.mCacheFolderPath;
            p.f44340n = this.mConfig.mMaxCacheItems;
            p.f44341o = this.mConfig.mPlayerType;
            p.f44342p = this.mConfig.mHeaders;
            p.f44344r = this.mConfig.enableAccurateSeek;
            p.f44345s = this.mConfig.autoRotate;
            p.f44346t = this.mConfig.smoothSwitchBitrate;
            p.f44347u = this.mConfig.cacheMp4ExtName;
            p.f44348v = this.mConfig.progressInterval;
            this.mPlayer.mo27838a(p);
        }
    }

    public void setPlayerView(TXCloudVideoView tXCloudVideoView) {
        this.mTXCloudVideoView = tXCloudVideoView;
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27835a(tXCloudVideoView);
        }
    }

    public void setPlayerView(TextureRenderView textureRenderView) {
        this.mTextureView = textureRenderView;
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.m28069a(textureRenderView);
        }
    }

    public void setSurface(Surface surface) {
        this.mSurface = surface;
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27840a(this.mSurface);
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
        TXCLog.m29917d(TAG, "===========================================================================================================================================================");
        TXCLog.m29917d(TAG, "===========================================================================================================================================================");
        TXCLog.m29917d(TAG, "=====  StartPlay url = " + this.mPlayUrl + " SDKVersion = " + TXCCommonUtil.getSDKID() + " , " + TXCCommonUtil.getSDKVersionStr() + "    ======");
        TXCLog.m29917d(TAG, "===========================================================================================================================================================");
        TXCLog.m29917d(TAG, "===========================================================================================================================================================");
        this.mPlayer = new C12890o(this.mContext);
        updateConfig();
        TXCloudVideoView tXCloudVideoView = this.mTXCloudVideoView;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.clearLog();
            this.mTXCloudVideoView.setVisibility(0);
            this.mPlayer.mo27835a(this.mTXCloudVideoView);
        } else {
            Surface surface = this.mSurface;
            if (surface != null) {
                this.mPlayer.mo27840a(surface);
            } else {
                TextureRenderView textureRenderView = this.mTextureView;
                if (textureRenderView != null) {
                    this.mPlayer.m28069a(textureRenderView);
                }
            }
        }
        this.mPlayer.m28063e(this.mBitrateIndex);
        this.mPlayer.m27839a(this);
        this.mPlayer.mo27822c(this.mAutoPlay);
        this.mPlayer.m28067c(this.mStartTime);
        this.mPlayer.mo27832a(this.mPlayUrl, 0);
        this.mPlayer.mo27825b(this.mMute);
        this.mPlayer.mo27827b(this.mRate);
        this.mPlayer.mo27826b(this.mRenderRotation);
        this.mPlayer.mo27843a(this.mRenderMode);
        this.mPlayer.m28064d(this.mLoop);
        setMirror(this.mMirror);
        return 0;
    }

    public int startPlay(TXPlayerAuthBuilder tXPlayerAuthBuilder) {
        this.mNetApi = new C12870f();
        this.mNetApi.m28131a(tXPlayerAuthBuilder.isHttps);
        this.mNetApi.m28135a(this);
        return this.mNetApi.m28139a(tXPlayerAuthBuilder.appId, tXPlayerAuthBuilder.fileId, tXPlayerAuthBuilder.timeout, tXPlayerAuthBuilder.f45670us, tXPlayerAuthBuilder.exper, tXPlayerAuthBuilder.sign);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0064, code lost:
        com.tencent.liteav.basic.log.TXCLog.m29913w(com.tencent.rtmp.TXVodPlayer.TAG, "传入URL已转码");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006b, code lost:
        return r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String checkPlayUrl(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "http"
            boolean r0 = r8.startsWith(r0)
            if (r0 == 0) goto L8a
            java.lang.String r0 = "UTF-8"
            byte[] r0 = r8.getBytes(r0)     // Catch: java.lang.Exception -> L86
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L86
            int r2 = r0.length     // Catch: java.lang.Exception -> L86
            r1.<init>(r2)     // Catch: java.lang.Exception -> L86
            r2 = 0
            r3 = 0
        L16:
            int r4 = r0.length     // Catch: java.lang.Exception -> L86
            if (r3 >= r4) goto L81
            r4 = r0[r3]     // Catch: java.lang.Exception -> L86
            if (r4 >= 0) goto L22
            r4 = r0[r3]     // Catch: java.lang.Exception -> L86
            int r4 = r4 + 256
            goto L24
        L22:
            r4 = r0[r3]     // Catch: java.lang.Exception -> L86
        L24:
            r5 = 32
            r6 = 37
            if (r4 <= r5) goto L62
            r5 = 127(0x7f, float:1.78E-43)
            if (r4 >= r5) goto L62
            r5 = 34
            if (r4 == r5) goto L62
            if (r4 == r6) goto L62
            r5 = 60
            if (r4 == r5) goto L62
            r5 = 62
            if (r4 == r5) goto L62
            r5 = 91
            if (r4 == r5) goto L62
            r5 = 125(0x7d, float:1.75E-43)
            if (r4 == r5) goto L62
            r5 = 92
            if (r4 == r5) goto L62
            r5 = 93
            if (r4 == r5) goto L62
            r5 = 94
            if (r4 == r5) goto L62
            r5 = 96
            if (r4 == r5) goto L62
            r5 = 123(0x7b, float:1.72E-43)
            if (r4 == r5) goto L62
            r5 = 124(0x7c, float:1.74E-43)
            if (r4 != r5) goto L5d
            goto L62
        L5d:
            char r4 = (char) r4     // Catch: java.lang.Exception -> L86
            r1.append(r4)     // Catch: java.lang.Exception -> L86
            goto L7e
        L62:
            if (r4 != r6) goto L6c
            java.lang.String r0 = "TXVodPlayer"
            java.lang.String r1 = "传入URL已转码"
            com.tencent.liteav.basic.log.TXCLog.m29913w(r0, r1)     // Catch: java.lang.Exception -> L86
            return r8
        L6c:
            java.lang.String r5 = "%%%02X"
            r6 = 1
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L86
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> L86
            r6[r2] = r4     // Catch: java.lang.Exception -> L86
            java.lang.String r4 = java.lang.String.format(r5, r6)     // Catch: java.lang.Exception -> L86
            r1.append(r4)     // Catch: java.lang.Exception -> L86
        L7e:
            int r3 = r3 + 1
            goto L16
        L81:
            java.lang.String r8 = r1.toString()     // Catch: java.lang.Exception -> L86
            goto L8a
        L86:
            r0 = move-exception
            r0.printStackTrace()
        L8a:
            java.lang.String r8 = r8.trim()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.rtmp.TXVodPlayer.checkPlayUrl(java.lang.String):java.lang.String");
    }

    public int stopPlay(boolean z) {
        TXCloudVideoView tXCloudVideoView;
        if (z && (tXCloudVideoView = this.mTXCloudVideoView) != null) {
            tXCloudVideoView.setVisibility(8);
        }
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27831a(z);
        }
        this.mPlayUrl = "";
        C12870f fVar = this.mNetApi;
        if (fVar != null) {
            fVar.m28135a((AbstractC12873g) null);
            this.mNetApi = null;
        }
        this.mBitrateIndex = 0;
        this.mIsGetPlayInfo = false;
        return 0;
    }

    public boolean isPlaying() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.mo27824c();
        }
        return false;
    }

    public void pause() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27844a();
        }
    }

    public void resume() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27828b();
        }
    }

    public void seek(int i) {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27829a_(i);
        }
    }

    public void seek(float f) {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.m28072a(f);
        }
    }

    public float getCurrentPlaybackTime() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.m28061h();
        }
        return 0.0f;
    }

    public float getBufferDuration() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.m28060i();
        }
        return 0.0f;
    }

    public float getDuration() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.m28059j();
        }
        return 0.0f;
    }

    public float getPlayableDuration() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.m28058k();
        }
        return 0.0f;
    }

    public int getWidth() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.m28057l();
        }
        return 0;
    }

    public int getHeight() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.m28056m();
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
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27843a(i);
        }
    }

    public void setRenderRotation(int i) {
        this.mRenderRotation = i;
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27826b(i);
        }
    }

    public boolean enableHardwareDecode(boolean z) {
        if (z) {
            if (Build.VERSION.SDK_INT < 18) {
                TXCLog.m29916e("HardwareDecode", "enableHardwareDecode failed, android system build.version = " + Build.VERSION.SDK_INT + ", the minimum build.version should be 18(android 4.3 or later)");
                return false;
            } else if (isAVCDecBlacklistDevices()) {
                TXCLog.m29916e("HardwareDecode", "enableHardwareDecode failed, MANUFACTURER = " + Build.MANUFACTURER + ", MODEL" + Build.MODEL);
                return false;
            }
        }
        this.mEnableHWDec = z;
        updateConfig();
        return true;
    }

    public void setMute(boolean z) {
        this.mMute = z;
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27825b(z);
        }
    }

    public void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27822c(z);
        }
    }

    public void setRate(float f) {
        this.mRate = f;
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.mo27827b(f);
        }
    }

    public int getBitrateIndex() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.m28055n();
        }
        return 0;
    }

    public void setBitrateIndex(int i) {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.m28063e(i);
        }
        this.mBitrateIndex = i;
    }

    public ArrayList<TXBitrateItem> getSupportedBitrates() {
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            return oVar.m28054o();
        }
        return new ArrayList<>();
    }

    public void snapshot(TXLivePlayer.ITXSnapshotListener iTXSnapshotListener) {
        Bitmap bitmap;
        if (!this.mSnapshotRunning && iTXSnapshotListener != null) {
            this.mSnapshotRunning = true;
            C12890o oVar = this.mPlayer;
            TextureView d = oVar != null ? oVar.mo27821d() : null;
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
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.m28062e(z);
        }
        this.mMirror = z;
    }

    public void setStartTime(float f) {
        this.mStartTime = f;
    }

    @Override // com.tencent.liteav.basic.p362d.AbstractC12414a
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

    @Override // com.tencent.liteav.network.AbstractC12873g
    public void onNetSuccess(C12870f fVar) {
        if (fVar == this.mNetApi) {
            C12875i a = fVar.m28140a();
            if (!this.mIsGetPlayInfo) {
                startPlay(a.m28130a());
            }
            this.mIsGetPlayInfo = false;
            Bundle bundle = new Bundle();
            bundle.putInt(TXCAVRoomConstants.EVT_ID, TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC);
            bundle.putLong("EVT_TIME", TXCTimeUtil.getTimeTick());
            bundle.putString("EVT_MSG", "文件信息请求成功");
            bundle.putString(TXLiveConstants.EVT_PLAY_URL, a.m28130a());
            bundle.putString(TXLiveConstants.EVT_PLAY_COVER_URL, a.m28128b());
            bundle.putString(TXLiveConstants.EVT_PLAY_NAME, a.m28124f());
            bundle.putString(TXLiveConstants.EVT_PLAY_DESCRIPTION, a.m28123g());
            if (a.m28126d() != null) {
                bundle.putInt(TXLiveConstants.EVT_PLAY_DURATION, a.m28126d().m28117c());
            }
            onNotifyEvent(TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC, bundle);
        }
    }

    @Override // com.tencent.liteav.network.AbstractC12873g
    public void onNetFailed(C12870f fVar, String str, int i) {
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
        C12890o oVar = this.mPlayer;
        if (oVar != null) {
            oVar.m28064d(this.mLoop);
        }
    }

    public boolean isLoop() {
        return this.mLoop;
    }
}
