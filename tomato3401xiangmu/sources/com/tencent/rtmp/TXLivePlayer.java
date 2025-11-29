package com.tencent.rtmp;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.i;
import com.tencent.liteav.m;
import com.tencent.liteav.s;
import com.tencent.liteav.t;
import com.tencent.liteav.u;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;

/* loaded from: classes3.dex */
public class TXLivePlayer implements a {
    public static final int PLAY_TYPE_LIVE_FLV = 1;
    public static final int PLAY_TYPE_LIVE_RTMP = 0;
    public static final int PLAY_TYPE_LIVE_RTMP_ACC = 5;
    public static final int PLAY_TYPE_LOCAL_VIDEO = 6;
    public static final int PLAY_TYPE_VOD_FLV = 2;
    public static final int PLAY_TYPE_VOD_HLS = 3;
    public static final int PLAY_TYPE_VOD_MP4 = 4;
    public static final String TAG = "TXLivePlayer";
    private ITXAudioRawDataListener mAudioRawDataListener;
    private TXLivePlayConfig mConfig;
    private Context mContext;
    private boolean mIsShiftPlaying;
    private String mLivePlayUrl;
    private s mPlayer;
    private long mProgressStartTime;
    private int mRenderMode;
    private int mRenderRotation;
    private Surface mSurface;
    private int mSurfaceHeight;
    private int mSurfaceWidth;
    private TXCloudVideoView mTXCloudVideoView;
    private m mTimeShiftUtil;
    private boolean mEnableHWDec = false;
    private boolean mIsNeedClearLastImg = true;
    private String mPlayUrl = "";
    private boolean mMute = false;
    private ITXVideoRawDataListener mVideoRawDataListener = null;
    private boolean mAutoPlay = true;
    private float mRate = 1.0f;
    private boolean mSnapshotRunning = false;
    private int mAudioRoute = 0;
    private int mCurrentPlayType = -1;
    private ITXLivePlayListener mListener = null;

    /* loaded from: classes3.dex */
    public interface ITXAudioRawDataListener {
        void onAudioInfoChanged(int i, int i2, int i3);

        void onPcmDataAvailable(byte[] bArr, long j);
    }

    /* loaded from: classes3.dex */
    public interface ITXSnapshotListener {
        void onSnapshot(Bitmap bitmap);
    }

    /* loaded from: classes3.dex */
    public interface ITXVideoRawDataListener {
        void onVideoRawDataAvailable(byte[] bArr, int i, int i2, int i3);
    }

    public TXLivePlayer(Context context) {
        TXCLog.init();
        this.mContext = context.getApplicationContext();
    }

    public void setConfig(TXLivePlayConfig tXLivePlayConfig) {
        TXCLog.d(TAG, "liteav_api setConfig " + this);
        this.mConfig = tXLivePlayConfig;
        if (this.mConfig == null) {
            this.mConfig = new TXLivePlayConfig();
        }
        s sVar = this.mPlayer;
        if (sVar != null) {
            i p = sVar.p();
            if (p == null) {
                p = new i();
            }
            TXLivePlayConfig tXLivePlayConfig2 = this.mConfig;
            p.f1199a = tXLivePlayConfig2.mCacheTime;
            p.g = tXLivePlayConfig2.mAutoAdjustCacheTime;
            p.c = tXLivePlayConfig2.mMinAutoAdjustCacheTime;
            p.f1200b = tXLivePlayConfig2.mMaxAutoAdjustCacheTime;
            p.d = tXLivePlayConfig2.mVideoBlockThreshold;
            p.e = tXLivePlayConfig2.mConnectRetryCount;
            p.f = tXLivePlayConfig2.mConnectRetryInterval;
            p.h = tXLivePlayConfig2.mEnableAec;
            p.j = tXLivePlayConfig2.mEnableNearestIP;
            p.l = tXLivePlayConfig2.mRtmpChannelType;
            p.i = this.mEnableHWDec;
            p.m = tXLivePlayConfig2.mCacheFolderPath;
            p.n = tXLivePlayConfig2.mMaxCacheItems;
            p.k = tXLivePlayConfig2.mEnableMessage;
            p.p = tXLivePlayConfig2.mHeaders;
            this.mPlayer.a(p);
        }
    }

    public void setPlayerView(TXCloudVideoView tXCloudVideoView) {
        TXCLog.d(TAG, "liteav_api setPlayerView old view : " + this.mTXCloudVideoView + ", new view : " + tXCloudVideoView + ", " + this);
        this.mTXCloudVideoView = tXCloudVideoView;
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.a(tXCloudVideoView);
        }
    }

    public void setSurface(Surface surface) {
        TXCLog.d(TAG, "liteav_api setSurface old : " + this.mSurface + ", new : " + surface + ", " + this);
        this.mSurface = surface;
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.a(this.mSurface);
        }
    }

    public void setSurfaceSize(int i, int i2) {
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.a(i, i2);
        }
    }

    public int startPlay(String str, int i) {
        TXCLog.d(TAG, "liteav_api startPlay " + this);
        if (TextUtils.isEmpty(str)) {
            TXCLog.e(TAG, "start play error when url is empty " + this);
            return -1;
        }
        if (!TextUtils.isEmpty(this.mPlayUrl) && isPlaying()) {
            if (this.mPlayUrl.equalsIgnoreCase(str)) {
                TXCLog.e(TAG, "start play error when new url is the same with old url  " + this);
                return -1;
            }
            TXCLog.w(TAG, " stop old play when new url is not the same with old url  " + this);
            s sVar = this.mPlayer;
            if (sVar != null) {
                sVar.a(false);
            }
            this.mPlayUrl = "";
        }
        TXCDRApi.initCrashReport(this.mContext);
        TXCLog.d(TAG, "===========================================================================================================================================================");
        TXCLog.d(TAG, "===========================================================================================================================================================");
        TXCLog.d(TAG, "=====  StartPlay url = " + str + " playType = " + i + " SDKVersion = " + TXCCommonUtil.getSDKID() + " , " + TXCCommonUtil.getSDKVersionStr() + "    ======");
        TXCLog.d(TAG, "===========================================================================================================================================================");
        TXCLog.d(TAG, "===========================================================================================================================================================");
        int i2 = this.mCurrentPlayType;
        if (i2 == -1 || i2 != i) {
            this.mPlayer = u.a(this.mContext, i);
        }
        this.mCurrentPlayType = i;
        if (this.mPlayer == null) {
            return -2;
        }
        this.mPlayUrl = checkPlayUrl(str, i);
        setConfig(this.mConfig);
        TXCloudVideoView tXCloudVideoView = this.mTXCloudVideoView;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.clearLog();
            this.mTXCloudVideoView.setVisibility(0);
        }
        this.mPlayer.a(this.mTXCloudVideoView);
        this.mPlayer.a(this);
        this.mPlayer.c(this.mAutoPlay);
        Surface surface = this.mSurface;
        if (surface != null) {
            this.mPlayer.a(surface);
            this.mPlayer.a(this.mSurfaceWidth, this.mSurfaceHeight);
        }
        this.mPlayer.a(this.mPlayUrl, i);
        this.mPlayer.b(this.mMute);
        this.mPlayer.b(this.mRate);
        this.mPlayer.b(this.mRenderRotation);
        this.mPlayer.a(this.mRenderMode);
        setAudioRoute(this.mAudioRoute);
        this.mPlayer.a(this.mAudioRawDataListener);
        setVideoRawDataListener(this.mVideoRawDataListener);
        if (this.mPlayer.f()) {
            this.mLivePlayUrl = this.mPlayUrl;
            m mVar = this.mTimeShiftUtil;
            this.mProgressStartTime = mVar != null ? mVar.a() : 0L;
            if (this.mProgressStartTime > 0) {
                this.mPlayer.g();
            }
        }
        return 0;
    }

    public int switchStream(String str) {
        s sVar = this.mPlayer;
        if (sVar != null) {
            return sVar.a(str);
        }
        return -1;
    }

    public int stopPlay(boolean z) {
        TXCloudVideoView tXCloudVideoView;
        TXCLog.d(TAG, "liteav_api stopPlay " + z + ", " + this);
        if (z && (tXCloudVideoView = this.mTXCloudVideoView) != null) {
            tXCloudVideoView.setVisibility(8);
        }
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.a(z);
        }
        this.mPlayUrl = "";
        this.mProgressStartTime = 0L;
        this.mTimeShiftUtil = null;
        this.mIsShiftPlaying = false;
        return 0;
    }

    public boolean isPlaying() {
        s sVar = this.mPlayer;
        if (sVar != null) {
            return sVar.c();
        }
        return false;
    }

    public void pause() {
        TXCLog.d(TAG, "liteav_api pause " + this);
        if (this.mPlayer != null) {
            TXCLog.w(TAG, "pause play");
            this.mPlayer.a();
        }
    }

    public void resume() {
        TXCLog.d(TAG, "liteav_api resume " + this);
        if (this.mPlayer != null) {
            TXCLog.w(TAG, "resume play");
            this.mPlayer.b();
            setAudioRoute(this.mAudioRoute);
        }
    }

    public void seek(int i) {
        TXCLog.d(TAG, "liteav_api ");
        s sVar = this.mPlayer;
        if (sVar == null) {
            return;
        }
        if (sVar.f() || this.mIsShiftPlaying) {
            m mVar = this.mTimeShiftUtil;
            String a2 = mVar != null ? mVar.a(i) : "";
            if (!TextUtils.isEmpty(a2)) {
                this.mIsShiftPlaying = startPlay(a2, 3) == 0;
                if (this.mIsShiftPlaying) {
                    this.mProgressStartTime = i * 1000;
                    return;
                }
                return;
            }
            ITXLivePlayListener iTXLivePlayListener = this.mListener;
            if (iTXLivePlayListener != null) {
                iTXLivePlayListener.onPlayEvent(TXLiveConstants.PLAY_ERR_NET_DISCONNECT, new Bundle());
                return;
            }
            return;
        }
        this.mPlayer.a_(i);
    }

    public int prepareLiveSeek(String str, int i) {
        TXCLog.d(TAG, "liteav_api prepareLiveSeek " + this);
        if (this.mTimeShiftUtil == null) {
            this.mTimeShiftUtil = new m(this.mContext);
        }
        m mVar = this.mTimeShiftUtil;
        if (mVar != null) {
            return mVar.a(this.mPlayUrl, str, i, new m.a() { // from class: com.tencent.rtmp.TXLivePlayer.1
                @Override // com.tencent.liteav.m.a
                public void onLiveTime(long j) {
                    TXLivePlayer.this.mProgressStartTime = j;
                    if (TXLivePlayer.this.mPlayer != null) {
                        TXLivePlayer.this.mPlayer.g();
                    }
                }
            });
        }
        return -1;
    }

    public int resumeLive() {
        TXCLog.d(TAG, "liteav_api resumeLive " + this);
        if (!this.mIsShiftPlaying) {
            return -1;
        }
        this.mIsShiftPlaying = false;
        return startPlay(this.mLivePlayUrl, 1);
    }

    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        TXCLog.d(TAG, "liteav_api setPlayListener " + this);
        this.mListener = iTXLivePlayListener;
    }

    public void setVideoRecordListener(TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener) {
        TXCLog.d(TAG, "liteav_api setVideoRecordListener");
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.a(iTXVideoRecordListener);
        }
    }

    public int startRecord(int i) {
        TXCLog.d(TAG, "liteav_api startRecord " + this);
        if (Build.VERSION.SDK_INT < 18) {
            TXCLog.e(TAG, "API levl is too low (record need 18, current is" + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (!isPlaying()) {
            TXCLog.e(TAG, "startRecord: there is no playing stream");
            return -1;
        } else {
            s sVar = this.mPlayer;
            if (sVar != null) {
                return sVar.c(i);
            }
            return -1;
        }
    }

    public int stopRecord() {
        TXCLog.d(TAG, "liteav_api stopRecord " + this);
        s sVar = this.mPlayer;
        if (sVar != null) {
            return sVar.e();
        }
        return -1;
    }

    public void setRenderMode(int i) {
        TXCLog.d(TAG, "liteav_api setRenderMode " + i);
        this.mRenderMode = i;
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.a(i);
        }
    }

    public void setRenderRotation(int i) {
        TXCLog.d(TAG, "liteav_api setRenderRotation " + i);
        this.mRenderRotation = i;
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.b(i);
        }
    }

    public boolean enableHardwareDecode(boolean z) {
        TXCLog.d(TAG, "liteav_api enableHardwareDecode " + z);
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
        s sVar = this.mPlayer;
        if (sVar == null) {
            return true;
        }
        i p = sVar.p();
        if (p == null) {
            p = new i();
        }
        p.i = this.mEnableHWDec;
        this.mPlayer.a(p);
        return true;
    }

    public void setMute(boolean z) {
        TXCLog.d(TAG, "liteav_api setMute " + z);
        this.mMute = z;
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.b(z);
        }
    }

    public void setAutoPlay(boolean z) {
        TXCLog.d(TAG, "liteav_api setAutoPlay " + z);
        this.mAutoPlay = z;
    }

    public void setRate(float f) {
        TXCLog.d(TAG, "liteav_api setRate " + f);
        this.mRate = f;
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.b(f);
        }
    }

    public void setAudioRoute(int i) {
        TXCLog.d(TAG, "liteav_api setAudioRoute " + i);
        this.mAudioRoute = i;
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.a(this.mContext, this.mAudioRoute);
        }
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
        } else if (i == 2005) {
            long j = bundle.getInt(TXLiveConstants.EVT_PLAY_PROGRESS_MS) + this.mProgressStartTime;
            if (j > 0) {
                bundle.putInt(TXLiveConstants.EVT_PLAY_PROGRESS, (int) (j / 1000));
                bundle.putInt(TXLiveConstants.EVT_PLAY_PROGRESS_MS, (int) j);
                ITXLivePlayListener iTXLivePlayListener2 = this.mListener;
                if (iTXLivePlayListener2 != null) {
                    iTXLivePlayListener2.onPlayEvent(i, bundle);
                }
            }
        } else {
            TXCloudVideoView tXCloudVideoView2 = this.mTXCloudVideoView;
            if (tXCloudVideoView2 != null) {
                tXCloudVideoView2.setLogText(null, bundle, i);
            }
            ITXLivePlayListener iTXLivePlayListener3 = this.mListener;
            if (iTXLivePlayListener3 != null) {
                iTXLivePlayListener3.onPlayEvent(i, bundle);
            }
        }
    }

    public boolean addVideoRawData(byte[] bArr) {
        TXCLog.d(TAG, "liteav_api addVideoRawData " + bArr);
        String str = this.mPlayUrl;
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (this.mEnableHWDec) {
            TXLog.e(TAG, "can not addVideoRawData because of hw decode has set!");
            return false;
        }
        s sVar = this.mPlayer;
        if (sVar == null) {
            TXCLog.e(TAG, "player hasn't created or not instanceof live player");
            return false;
        }
        sVar.a(bArr);
        return true;
    }

    public void setVideoRawDataListener(final ITXVideoRawDataListener iTXVideoRawDataListener) {
        TXCLog.d(TAG, "liteav_api setVideoRawDataListener " + iTXVideoRawDataListener);
        this.mVideoRawDataListener = iTXVideoRawDataListener;
        s sVar = this.mPlayer;
        if (sVar != null) {
            if (iTXVideoRawDataListener != null) {
                sVar.a(new t() { // from class: com.tencent.rtmp.TXLivePlayer.2
                    @Override // com.tencent.liteav.t
                    public void onVideoRawDataAvailable(byte[] bArr, int i, int i2, int i3) {
                        iTXVideoRawDataListener.onVideoRawDataAvailable(bArr, i, i2, i3);
                    }
                });
            } else {
                sVar.a((t) null);
            }
        }
    }

    public void snapshot(ITXSnapshotListener iTXSnapshotListener) {
        Bitmap bitmap;
        Bitmap bitmap2;
        TXCLog.d(TAG, "liteav_api snapshot " + iTXSnapshotListener);
        if (!this.mSnapshotRunning && iTXSnapshotListener != null) {
            this.mSnapshotRunning = true;
            s sVar = this.mPlayer;
            TextureView d = sVar != null ? sVar.d() : null;
            if (d != null) {
                try {
                    bitmap = d.getBitmap();
                } catch (OutOfMemoryError unused) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), d.getTransform(null), true);
                    bitmap.recycle();
                } else {
                    bitmap2 = bitmap;
                }
                postBitmapToMainThread(iTXSnapshotListener, bitmap2);
                return;
            }
            this.mSnapshotRunning = false;
        }
    }

    public void setAudioRawDataListener(ITXAudioRawDataListener iTXAudioRawDataListener) {
        TXCLog.d(TAG, "liteav_api setAudioRawDataListener " + iTXAudioRawDataListener);
        this.mAudioRawDataListener = iTXAudioRawDataListener;
        s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.a(iTXAudioRawDataListener);
        }
    }

    private boolean isAVCDecBlacklistDevices() {
        return Build.MANUFACTURER.equalsIgnoreCase("HUAWEI") && Build.MODEL.equalsIgnoreCase("Che2-TL00");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String checkPlayUrl(String str, int i) {
        if (i != 6) {
            try {
                byte[] bytes = str.getBytes("UTF-8");
                StringBuilder sb = new StringBuilder(bytes.length);
                for (int i2 = 0; i2 < bytes.length; i2++) {
                    int i3 = bytes[i2] < 0 ? bytes[i2] + 256 : bytes[i2];
                    if (!(i3 <= 32 || i3 >= 127 || i3 == 34 || i3 == 37 || i3 == 60 || i3 == 62 || i3 == 91 || i3 == 125 || i3 == 92 || i3 == 93 || i3 == 94 || i3 == 96 || i3 == 123 || i3 == 124)) {
                        sb.append((char) i3);
                    }
                    sb.append(String.format("%%%02X", Integer.valueOf(i3)));
                }
                str = sb.toString();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return str.trim();
    }

    private void postBitmapToMainThread(final ITXSnapshotListener iTXSnapshotListener, final Bitmap bitmap) {
        if (iTXSnapshotListener != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.rtmp.TXLivePlayer.3
                @Override // java.lang.Runnable
                public void run() {
                    ITXSnapshotListener iTXSnapshotListener2 = iTXSnapshotListener;
                    if (iTXSnapshotListener2 != null) {
                        iTXSnapshotListener2.onSnapshot(bitmap);
                    }
                    TXLivePlayer.this.mSnapshotRunning = false;
                }
            });
        }
    }
}
