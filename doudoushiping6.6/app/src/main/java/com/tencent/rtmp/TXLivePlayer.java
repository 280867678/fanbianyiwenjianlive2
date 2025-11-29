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
import com.tencent.liteav.AbstractC12933s;
import com.tencent.liteav.AbstractC12953t;
import com.tencent.liteav.C12756i;
import com.tencent.liteav.C12826m;
import com.tencent.liteav.C12984u;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.rtmp.p392ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;

/* loaded from: classes5.dex */
public class TXLivePlayer implements AbstractC12414a {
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
    private AbstractC12933s mPlayer;
    private long mProgressStartTime;
    private int mRenderMode;
    private int mRenderRotation;
    private Surface mSurface;
    private int mSurfaceHeight;
    private int mSurfaceWidth;
    private TXCloudVideoView mTXCloudVideoView;
    private C12826m mTimeShiftUtil;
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

    /* loaded from: classes5.dex */
    public interface ITXAudioRawDataListener {
        void onAudioInfoChanged(int i, int i2, int i3);

        void onPcmDataAvailable(byte[] bArr, long j);
    }

    /* loaded from: classes5.dex */
    public interface ITXSnapshotListener {
        void onSnapshot(Bitmap bitmap);
    }

    /* loaded from: classes5.dex */
    public interface ITXVideoRawDataListener {
        void onVideoRawDataAvailable(byte[] bArr, int i, int i2, int i3);
    }

    public TXLivePlayer(Context context) {
        TXCLog.init();
        this.mContext = context.getApplicationContext();
    }

    public void setConfig(TXLivePlayConfig tXLivePlayConfig) {
        TXCLog.m29917d(TAG, "liteav_api setConfig " + this);
        this.mConfig = tXLivePlayConfig;
        if (this.mConfig == null) {
            this.mConfig = new TXLivePlayConfig();
        }
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            C12756i p = sVar.m27817p();
            if (p == null) {
                p = new C12756i();
            }
            p.f44327a = this.mConfig.mCacheTime;
            p.f44333g = this.mConfig.mAutoAdjustCacheTime;
            p.f44329c = this.mConfig.mMinAutoAdjustCacheTime;
            p.f44328b = this.mConfig.mMaxAutoAdjustCacheTime;
            p.f44330d = this.mConfig.mVideoBlockThreshold;
            p.f44331e = this.mConfig.mConnectRetryCount;
            p.f44332f = this.mConfig.mConnectRetryInterval;
            p.f44334h = this.mConfig.mEnableAec;
            p.f44336j = this.mConfig.mEnableNearestIP;
            p.f44338l = this.mConfig.mRtmpChannelType;
            p.f44335i = this.mEnableHWDec;
            p.f44339m = this.mConfig.mCacheFolderPath;
            p.f44340n = this.mConfig.mMaxCacheItems;
            p.f44337k = this.mConfig.mEnableMessage;
            p.f44342p = this.mConfig.mHeaders;
            this.mPlayer.mo27838a(p);
        }
    }

    public void setPlayerView(TXCloudVideoView tXCloudVideoView) {
        TXCLog.m29917d(TAG, "liteav_api setPlayerView old view : " + this.mTXCloudVideoView + ", new view : " + tXCloudVideoView + ", " + this);
        this.mTXCloudVideoView = tXCloudVideoView;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27835a(tXCloudVideoView);
        }
    }

    public void setSurface(Surface surface) {
        TXCLog.m29917d(TAG, "liteav_api setSurface old : " + this.mSurface + ", new : " + surface + ", " + this);
        this.mSurface = surface;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27840a(this.mSurface);
        }
    }

    public void setSurfaceSize(int i, int i2) {
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27842a(i, i2);
        }
    }

    public int startPlay(String str, int i) {
        TXCLog.m29917d(TAG, "liteav_api startPlay " + this);
        if (TextUtils.isEmpty(str)) {
            TXCLog.m29916e(TAG, "start play error when url is empty " + this);
            return -1;
        }
        if (!TextUtils.isEmpty(this.mPlayUrl) && isPlaying()) {
            if (this.mPlayUrl.equalsIgnoreCase(str)) {
                TXCLog.m29916e(TAG, "start play error when new url is the same with old url  " + this);
                return -1;
            }
            TXCLog.m29913w(TAG, " stop old play when new url is not the same with old url  " + this);
            AbstractC12933s sVar = this.mPlayer;
            if (sVar != null) {
                sVar.mo27831a(false);
            }
            this.mPlayUrl = "";
        }
        TXCDRApi.initCrashReport(this.mContext);
        TXCLog.m29917d(TAG, "===========================================================================================================================================================");
        TXCLog.m29917d(TAG, "===========================================================================================================================================================");
        TXCLog.m29917d(TAG, "=====  StartPlay url = " + str + " playType = " + i + " SDKVersion = " + TXCCommonUtil.getSDKID() + " , " + TXCCommonUtil.getSDKVersionStr() + "    ======");
        TXCLog.m29917d(TAG, "===========================================================================================================================================================");
        TXCLog.m29917d(TAG, "===========================================================================================================================================================");
        int i2 = this.mCurrentPlayType;
        if (i2 == -1 || i2 != i) {
            this.mPlayer = C12984u.m27624a(this.mContext, i);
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
        this.mPlayer.mo27835a(this.mTXCloudVideoView);
        this.mPlayer.m27839a(this);
        this.mPlayer.mo27822c(this.mAutoPlay);
        Surface surface = this.mSurface;
        if (surface != null) {
            this.mPlayer.mo27840a(surface);
            this.mPlayer.mo27842a(this.mSurfaceWidth, this.mSurfaceHeight);
        }
        this.mPlayer.mo27832a(this.mPlayUrl, i);
        this.mPlayer.mo27825b(this.mMute);
        this.mPlayer.mo27827b(this.mRate);
        this.mPlayer.mo27826b(this.mRenderRotation);
        this.mPlayer.mo27843a(this.mRenderMode);
        setAudioRoute(this.mAudioRoute);
        this.mPlayer.mo27836a(this.mAudioRawDataListener);
        setVideoRawDataListener(this.mVideoRawDataListener);
        if (this.mPlayer.mo27819f()) {
            this.mLivePlayUrl = this.mPlayUrl;
            C12826m mVar = this.mTimeShiftUtil;
            this.mProgressStartTime = mVar != null ? mVar.m28263a() : 0L;
            if (this.mProgressStartTime > 0) {
                this.mPlayer.mo27818g();
            }
        }
        return 0;
    }

    public int switchStream(String str) {
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            return sVar.mo27833a(str);
        }
        return -1;
    }

    public int stopPlay(boolean z) {
        TXCloudVideoView tXCloudVideoView;
        TXCLog.m29917d(TAG, "liteav_api stopPlay " + z + ", " + this);
        if (z && (tXCloudVideoView = this.mTXCloudVideoView) != null) {
            tXCloudVideoView.setVisibility(8);
        }
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27831a(z);
        }
        this.mPlayUrl = "";
        this.mProgressStartTime = 0L;
        this.mTimeShiftUtil = null;
        this.mIsShiftPlaying = false;
        return 0;
    }

    public boolean isPlaying() {
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            return sVar.mo27824c();
        }
        return false;
    }

    public void pause() {
        TXCLog.m29917d(TAG, "liteav_api pause " + this);
        if (this.mPlayer != null) {
            TXCLog.m29913w(TAG, "pause play");
            this.mPlayer.mo27844a();
        }
    }

    public void resume() {
        TXCLog.m29917d(TAG, "liteav_api resume " + this);
        if (this.mPlayer != null) {
            TXCLog.m29913w(TAG, "resume play");
            this.mPlayer.mo27828b();
            setAudioRoute(this.mAudioRoute);
        }
    }

    public void seek(int i) {
        TXCLog.m29917d(TAG, "liteav_api ");
        AbstractC12933s sVar = this.mPlayer;
        if (sVar == null) {
            return;
        }
        if (sVar.mo27819f() || this.mIsShiftPlaying) {
            C12826m mVar = this.mTimeShiftUtil;
            String a = mVar != null ? mVar.m28262a(i) : "";
            if (!TextUtils.isEmpty(a)) {
                this.mIsShiftPlaying = startPlay(a, 3) == 0;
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
        this.mPlayer.mo27829a_(i);
    }

    public int prepareLiveSeek(String str, int i) {
        TXCLog.m29917d(TAG, "liteav_api prepareLiveSeek " + this);
        if (this.mTimeShiftUtil == null) {
            this.mTimeShiftUtil = new C12826m(this.mContext);
        }
        C12826m mVar = this.mTimeShiftUtil;
        if (mVar != null) {
            return mVar.m28257a(this.mPlayUrl, str, i, new C12826m.AbstractC12829a() { // from class: com.tencent.rtmp.TXLivePlayer.1
                @Override // com.tencent.liteav.C12826m.AbstractC12829a
                public void onLiveTime(long j) {
                    TXLivePlayer.this.mProgressStartTime = j;
                    if (TXLivePlayer.this.mPlayer != null) {
                        TXLivePlayer.this.mPlayer.mo27818g();
                    }
                }
            });
        }
        return -1;
    }

    public int resumeLive() {
        TXCLog.m29917d(TAG, "liteav_api resumeLive " + this);
        if (!this.mIsShiftPlaying) {
            return -1;
        }
        this.mIsShiftPlaying = false;
        return startPlay(this.mLivePlayUrl, 1);
    }

    public void setPlayListener(ITXLivePlayListener iTXLivePlayListener) {
        TXCLog.m29917d(TAG, "liteav_api setPlayListener " + this);
        this.mListener = iTXLivePlayListener;
    }

    public void setVideoRecordListener(TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener) {
        TXCLog.m29917d(TAG, "liteav_api setVideoRecordListener");
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27834a(iTXVideoRecordListener);
        }
    }

    public int startRecord(int i) {
        TXCLog.m29917d(TAG, "liteav_api startRecord " + this);
        if (Build.VERSION.SDK_INT < 18) {
            TXCLog.m29916e(TAG, "API levl is too low (record need 18, current is" + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (!isPlaying()) {
            TXCLog.m29916e(TAG, "startRecord: there is no playing stream");
            return -1;
        } else {
            AbstractC12933s sVar = this.mPlayer;
            if (sVar != null) {
                return sVar.mo27823c(i);
            }
            return -1;
        }
    }

    public int stopRecord() {
        TXCLog.m29917d(TAG, "liteav_api stopRecord " + this);
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            return sVar.mo27820e();
        }
        return -1;
    }

    public void setRenderMode(int i) {
        TXCLog.m29917d(TAG, "liteav_api setRenderMode " + i);
        this.mRenderMode = i;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27843a(i);
        }
    }

    public void setRenderRotation(int i) {
        TXCLog.m29917d(TAG, "liteav_api setRenderRotation " + i);
        this.mRenderRotation = i;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27826b(i);
        }
    }

    public boolean enableHardwareDecode(boolean z) {
        TXCLog.m29917d(TAG, "liteav_api enableHardwareDecode " + z);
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
        AbstractC12933s sVar = this.mPlayer;
        if (sVar == null) {
            return true;
        }
        C12756i p = sVar.m27817p();
        if (p == null) {
            p = new C12756i();
        }
        p.f44335i = this.mEnableHWDec;
        this.mPlayer.mo27838a(p);
        return true;
    }

    public void setMute(boolean z) {
        TXCLog.m29917d(TAG, "liteav_api setMute " + z);
        this.mMute = z;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27825b(z);
        }
    }

    public void setAutoPlay(boolean z) {
        TXCLog.m29917d(TAG, "liteav_api setAutoPlay " + z);
        this.mAutoPlay = z;
    }

    public void setRate(float f) {
        TXCLog.m29917d(TAG, "liteav_api setRate " + f);
        this.mRate = f;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27827b(f);
        }
    }

    public void setAudioRoute(int i) {
        TXCLog.m29917d(TAG, "liteav_api setAudioRoute " + i);
        this.mAudioRoute = i;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27841a(this.mContext, this.mAudioRoute);
        }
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
        TXCLog.m29917d(TAG, "liteav_api addVideoRawData " + bArr);
        String str = this.mPlayUrl;
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (this.mEnableHWDec) {
            TXLog.m27375e(TAG, "can not addVideoRawData because of hw decode has set!");
            return false;
        }
        AbstractC12933s sVar = this.mPlayer;
        if (sVar == null) {
            TXCLog.m29916e(TAG, "player hasn't created or not instanceof live player");
            return false;
        }
        sVar.mo27830a(bArr);
        return true;
    }

    public void setVideoRawDataListener(final ITXVideoRawDataListener iTXVideoRawDataListener) {
        TXCLog.m29917d(TAG, "liteav_api setVideoRawDataListener " + iTXVideoRawDataListener);
        this.mVideoRawDataListener = iTXVideoRawDataListener;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            if (iTXVideoRawDataListener != null) {
                sVar.mo27837a(new AbstractC12953t() { // from class: com.tencent.rtmp.TXLivePlayer.2
                    @Override // com.tencent.liteav.AbstractC12953t
                    public void onVideoRawDataAvailable(byte[] bArr, int i, int i2, int i3) {
                        iTXVideoRawDataListener.onVideoRawDataAvailable(bArr, i, i2, i3);
                    }
                });
            } else {
                sVar.mo27837a((AbstractC12953t) null);
            }
        }
    }

    public void snapshot(ITXSnapshotListener iTXSnapshotListener) {
        Bitmap bitmap;
        Bitmap bitmap2;
        TXCLog.m29917d(TAG, "liteav_api snapshot " + iTXSnapshotListener);
        if (!this.mSnapshotRunning && iTXSnapshotListener != null) {
            this.mSnapshotRunning = true;
            AbstractC12933s sVar = this.mPlayer;
            TextureView d = sVar != null ? sVar.mo27821d() : null;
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
        TXCLog.m29917d(TAG, "liteav_api setAudioRawDataListener " + iTXAudioRawDataListener);
        this.mAudioRawDataListener = iTXAudioRawDataListener;
        AbstractC12933s sVar = this.mPlayer;
        if (sVar != null) {
            sVar.mo27836a(iTXAudioRawDataListener);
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
