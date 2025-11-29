package com.tencent.rtmp;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.app.NotificationManagerCompat;
import android.text.TextUtils;
import android.view.Surface;
import com.tencent.liteav.audio.TXCAudioUGCRecorder;
import com.tencent.liteav.basic.c.e;
import com.tencent.liteav.basic.c.f;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.e.n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.TXCStatus;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.basic.util.b;
import com.tencent.liteav.c;
import com.tencent.liteav.d;
import com.tencent.liteav.h;
import com.tencent.liteav.network.TXCStreamUploader;
import com.tencent.liteav.network.l;
import com.tencent.liteav.qos.TXCQoS;
import com.tencent.liteav.r;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;
import java.io.File;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class TXLivePusher implements a, c.a, com.tencent.liteav.qos.a, r {
    public static final int RGB_BGRA = 4;
    public static final int RGB_RGBA = 5;
    private static final byte SEI_MSG_TYPE = -14;
    private static final String TAG = "TXLivePusher";
    public static final int YUV_420P = 3;
    public static final int YUV_420SP = 1;
    public static final int YUV_420YpCbCr = 2;
    private AudioCustomProcessListener mAudioProcessListener;
    private c mCaptureAndEnc;
    private Context mContext;
    private Handler mMainHandler;
    private h mNewConfig;
    private VideoCustomProcessListener mPreprocessListener;
    private TXRecordCommon.ITXVideoRecordListener mRecordListener;
    private TXCloudVideoView mTXCloudVideoView;
    private TXLivePushConfig mConfig = null;
    private ITXLivePushListener mListener = null;
    private int mVideoQuality = -1;
    private TXCStreamUploader mStreamUploader = null;
    private TXCQoS mQos = null;
    private d mDataReport = null;
    private String mPushUrl = "";
    private String mID = "";
    private boolean mSnapshotRunning = false;
    private int mVoiceKind = -1;
    private int mVoiceEnvironment = -1;
    private float mBgmPitch = 0.0f;
    private ArrayList<MsgInfo> mMsgArray = new ArrayList<>();
    private Runnable mSnapShotTimeOutRunnable = new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.2
        @Override // java.lang.Runnable
        public void run() {
            TXLivePusher.this.mSnapshotRunning = false;
        }
    };
    private com.tencent.liteav.muxer.c mMP4Muxer = null;
    private boolean mStartMuxer = false;
    private String mVideoFilePath = "";
    private long mRecordStartTime = 0;
    private boolean mIsRecording = false;
    private boolean mNotifyStatus = false;

    /* loaded from: classes3.dex */
    public interface AudioCustomProcessListener {
        void onRecordPcmData(byte[] bArr, long j, int i, int i2, int i3);

        void onRecordRawPcmData(byte[] bArr, long j, int i, int i2, int i3, boolean z);
    }

    /* loaded from: classes3.dex */
    public interface ITXSnapshotListener {
        void onSnapshot(Bitmap bitmap);
    }

    /* loaded from: classes3.dex */
    public interface OnBGMNotify {
        void onBGMComplete(int i);

        void onBGMProgress(long j, long j2);

        void onBGMStart();
    }

    /* loaded from: classes3.dex */
    public interface VideoCustomProcessListener {
        void onDetectFacePoints(float[] fArr);

        int onTextureCustomProcess(int i, int i2, int i3);

        void onTextureDestoryed();
    }

    private int getAdjustStrategy(boolean z, boolean z2) {
        if (z) {
            return z2 ? 1 : 0;
        }
        return -1;
    }

    @Override // com.tencent.liteav.qos.a
    public int onGetVideoQueueMaxCount() {
        return 5;
    }

    /* loaded from: classes3.dex */
    private class MsgInfo {
        byte[] msg;
        long ts;

        private MsgInfo() {
        }
    }

    public TXLivePusher(Context context) {
        this.mNewConfig = null;
        this.mCaptureAndEnc = null;
        this.mContext = null;
        this.mMainHandler = null;
        TXCLog.init();
        this.mNewConfig = new h();
        this.mContext = context.getApplicationContext();
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mCaptureAndEnc = new c(this.mContext);
        this.mCaptureAndEnc.a((a) this);
        e.a().a((f) null, this.mContext);
    }

    public void setConfig(TXLivePushConfig tXLivePushConfig) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setConfig " + tXLivePushConfig + ", " + this);
        if (tXLivePushConfig == null) {
            tXLivePushConfig = new TXLivePushConfig();
        }
        this.mConfig = tXLivePushConfig;
        transferConfig(tXLivePushConfig);
        applyConfig();
    }

    public TXLivePushConfig getConfig() {
        return this.mConfig;
    }

    public void setPushListener(ITXLivePushListener iTXLivePushListener) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setPushListener " + iTXLivePushListener);
        this.mListener = iTXLivePushListener;
    }

    public int startPusher(String str) {
        String str2 = TAG;
        TXCLog.d(str2, "liteav_api startPusher " + this);
        if (TextUtils.isEmpty(str)) {
            String str3 = TAG;
            TXCLog.e(str3, "start push error when url is empty " + this);
            return -1;
        }
        if (!TextUtils.isEmpty(this.mPushUrl) && isPushing()) {
            if (this.mPushUrl.equalsIgnoreCase(str)) {
                String str4 = TAG;
                TXCLog.w(str4, "ignore start push when new url is the same with old url  " + this);
                return -1;
            }
            String str5 = TAG;
            TXCLog.w(str5, " stop old push when new url is not the same with old url  " + this);
            stopPusher();
        }
        TXCLog.d(TAG, "================================================================================================================================================");
        TXCLog.d(TAG, "================================================================================================================================================");
        String str6 = TAG;
        TXCLog.d(str6, "============= startPush pushUrl = " + str + " SDKVersion = " + TXCCommonUtil.getSDKID() + " , " + TXCCommonUtil.getSDKVersionStr() + "=============");
        TXCLog.d(TAG, "================================================================================================================================================");
        TXCLog.d(TAG, "================================================================================================================================================");
        this.mPushUrl = str;
        updateId(this.mPushUrl);
        startNetworkModule();
        startEncoder();
        startQosModule();
        startDataReportModule();
        startStatusNotify();
        TXCloudVideoView tXCloudVideoView = this.mTXCloudVideoView;
        if (tXCloudVideoView == null) {
            return 0;
        }
        tXCloudVideoView.clearLog();
        return 0;
    }

    public void stopPusher() {
        String str = TAG;
        TXCLog.d(str, "liteav_api stopPusher " + this);
        stopRecord();
        stopStatusNotify();
        stopDataReportModule();
        stopQosModule();
        stopEncoder();
        this.mNewConfig.I = false;
        stopNetworkModule();
    }

    public void pausePusher() {
        String str = TAG;
        TXCLog.d(str, "liteav_api pausePusher " + this);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.g();
        }
    }

    public void resumePusher() {
        String str = TAG;
        TXCLog.d(str, "liteav_api resumePusher " + this);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.h();
        }
    }

    public boolean isPushing() {
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            return cVar.i();
        }
        return false;
    }

    public void startCameraPreview(TXCloudVideoView tXCloudVideoView) {
        String str = TAG;
        TXCLog.d(str, "liteav_api startCameraPreview " + tXCloudVideoView + ", " + this);
        setConfig(this.mConfig);
        if (this.mNewConfig.F) {
            TXCLog.e(TAG, "enable pure audio push , so can not start preview!");
            return;
        }
        TXCloudVideoView tXCloudVideoView2 = this.mTXCloudVideoView;
        if (!(tXCloudVideoView2 == tXCloudVideoView || tXCloudVideoView2 == null)) {
            tXCloudVideoView2.removeVideoView();
        }
        this.mTXCloudVideoView = tXCloudVideoView;
        if (this.mCaptureAndEnc == null) {
            this.mCaptureAndEnc = new c(this.mContext);
        }
        this.mCaptureAndEnc.a((a) this);
        this.mCaptureAndEnc.a((c.a) this);
        this.mCaptureAndEnc.a(tXCloudVideoView);
        c cVar = this.mCaptureAndEnc;
        TXLivePushConfig tXLivePushConfig = this.mConfig;
        cVar.b(tXLivePushConfig.mBeautyLevel, tXLivePushConfig.mWhiteningLevel, tXLivePushConfig.mRuddyLevel);
        e.a().a((f) null, this.mContext);
    }

    public void stopCameraPreview(boolean z) {
        String str = TAG;
        TXCLog.d(str, "liteav_api stopCameraPreview " + z + ", " + this);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(z);
        }
    }

    public void setSurface(Surface surface) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setSurface " + surface);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(surface);
        }
    }

    public void setSurfaceSize(int i, int i2) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setSurfaceSize " + i + "," + i2);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(i, i2);
        }
    }

    public void switchCamera() {
        TXCLog.d(TAG, "liteav_api switchCamera ");
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.j();
        }
    }

    public boolean turnOnFlashLight(boolean z) {
        String str = TAG;
        TXCLog.d(str, "liteav_api turnOnFlashLight " + z);
        c cVar = this.mCaptureAndEnc;
        if (cVar == null) {
            return false;
        }
        return cVar.b(z);
    }

    public void setMute(boolean z) {
        TXCStreamUploader tXCStreamUploader;
        String str = TAG;
        TXCLog.d(str, "liteav_api setMute " + z);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.d(z);
        }
        if (this.mConfig.mEnablePureAudioPush && (tXCStreamUploader = this.mStreamUploader) != null) {
            tXCStreamUploader.setAudioMute(z);
        }
    }

    public void onLogRecord(String str) {
        TXCLog.d("User", str);
    }

    public int sendCustomVideoData(byte[] bArr, int i, int i2, int i3) {
        int i4;
        if (this.mCaptureAndEnc == null) {
            return NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        }
        if (i == 3) {
            i4 = 1;
        } else if (i != 5) {
            return NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        } else {
            i4 = 2;
        }
        return this.mCaptureAndEnc.a(bArr, i4, i2, i3);
    }

    public int sendCustomVideoTexture(int i, int i2, int i3) {
        c cVar = this.mCaptureAndEnc;
        return cVar != null ? cVar.c(i, i2, i3) : NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
    }

    public void sendCustomPCMData(byte[] bArr) {
        this.mCaptureAndEnc.a(bArr);
    }

    public int getMaxZoom() {
        c cVar = this.mCaptureAndEnc;
        if (cVar == null) {
            return 0;
        }
        return cVar.n();
    }

    public boolean setZoom(int i) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setZoom " + i);
        c cVar = this.mCaptureAndEnc;
        if (cVar == null) {
            return false;
        }
        return cVar.i(i);
    }

    public void setFocusPosition(float f, float f2) {
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(f, f2);
        }
    }

    public boolean setMirror(boolean z) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setMirror " + z);
        TXLivePushConfig tXLivePushConfig = this.mConfig;
        if (tXLivePushConfig != null) {
            tXLivePushConfig.setVideoEncoderXMirror(z);
        }
        c cVar = this.mCaptureAndEnc;
        if (cVar == null) {
            return false;
        }
        cVar.e(z);
        return true;
    }

    public void setExposureCompensation(float f) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setExposureCompensation " + f);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.c(f);
        }
    }

    public void setBGMNofify(OnBGMNotify onBGMNotify) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setBGMNofify " + onBGMNotify);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(onBGMNotify);
        }
    }

    public boolean playBGM(String str) {
        String str2 = TAG;
        TXCLog.d(str2, "liteav_api playBGM " + str);
        return this.mCaptureAndEnc.c(str);
    }

    public boolean stopBGM() {
        TXCLog.d(TAG, "liteav_api stopBGM ");
        return this.mCaptureAndEnc.o();
    }

    public boolean pauseBGM() {
        TXCLog.d(TAG, "liteav_api pauseBGM ");
        return this.mCaptureAndEnc.p();
    }

    public boolean resumeBGM() {
        TXCLog.d(TAG, "liteav_api resumeBGM ");
        return this.mCaptureAndEnc.q();
    }

    public boolean setMicVolume(float f) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setMicVolume " + f);
        return this.mCaptureAndEnc.d(f);
    }

    public boolean setBGMVolume(float f) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setBGMVolume " + f);
        return this.mCaptureAndEnc.e(f);
    }

    public void setBgmPitch(float f) {
        this.mBgmPitch = f;
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.b(f);
        }
    }

    public int getMusicDuration(String str) {
        return this.mCaptureAndEnc.d(str);
    }

    public void startScreenCapture() {
        TXCLog.d(TAG, "liteav_api startScreenCapture ");
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.k();
        }
    }

    public void stopScreenCapture() {
        TXCLog.d(TAG, "liteav_api stopScreenCapture ");
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.l();
        }
    }

    public void setRenderRotation(int i) {
        TXCLog.d(TAG, "liteav_api setRenderRotation ");
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(i);
        }
    }

    public void setVideoProcessListener(VideoCustomProcessListener videoCustomProcessListener) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setVideoProcessListener " + videoCustomProcessListener);
        this.mPreprocessListener = videoCustomProcessListener;
        if (this.mPreprocessListener == null) {
            c cVar = this.mCaptureAndEnc;
            if (cVar != null) {
                cVar.a((r) null);
                return;
            }
            return;
        }
        c cVar2 = this.mCaptureAndEnc;
        if (cVar2 != null) {
            cVar2.a((r) this);
        }
    }

    public void setAudioProcessListener(AudioCustomProcessListener audioCustomProcessListener) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setAudioProcessListener " + audioCustomProcessListener);
        this.mAudioProcessListener = audioCustomProcessListener;
    }

    public void snapshot(final ITXSnapshotListener iTXSnapshotListener) {
        c cVar;
        String str = TAG;
        TXCLog.d(str, "liteav_api snapshot " + iTXSnapshotListener);
        if (!this.mSnapshotRunning && iTXSnapshotListener != null && (cVar = this.mCaptureAndEnc) != null) {
            if (cVar != null) {
                this.mSnapshotRunning = true;
                cVar.a(new n() { // from class: com.tencent.rtmp.TXLivePusher.1
                    @Override // com.tencent.liteav.basic.e.n
                    public void onTakePhotoComplete(Bitmap bitmap) {
                        TXLivePusher.this.postBitmapToMainThread(iTXSnapshotListener, bitmap);
                        TXLivePusher.this.mSnapshotRunning = false;
                        TXLivePusher.this.mMainHandler.removeCallbacks(TXLivePusher.this.mSnapShotTimeOutRunnable);
                    }
                });
                this.mMainHandler.postDelayed(this.mSnapShotTimeOutRunnable, 2000L);
                return;
            }
            this.mSnapshotRunning = false;
        }
    }

    public int startRecord(String str) {
        String str2 = TAG;
        TXCLog.d(str2, "liteav_api startRecord " + str);
        if (Build.VERSION.SDK_INT < 18) {
            String str3 = TAG;
            TXCLog.e(str3, "API levl is too low (record need 18, current is" + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (this.mIsRecording) {
            TXCLog.w(TAG, "ignore start record when recording");
            return -1;
        } else {
            c cVar = this.mCaptureAndEnc;
            if (cVar == null || !cVar.i()) {
                TXCLog.w(TAG, "ignore start record when not pushing");
                return -2;
            }
            TXCLog.w(TAG, "start record ");
            this.mIsRecording = true;
            this.mVideoFilePath = str;
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            this.mMP4Muxer = new com.tencent.liteav.muxer.c(this.mContext, 2);
            this.mStartMuxer = false;
            this.mMP4Muxer.a(this.mVideoFilePath);
            addAudioTrack();
            TXCDRApi.txReportDAU(this.mContext.getApplicationContext(), com.tencent.liteav.basic.datareport.a.aH);
            c cVar2 = this.mCaptureAndEnc;
            if (cVar2 != null) {
                cVar2.s();
            }
            return 0;
        }
    }

    public void stopRecord() {
        com.tencent.liteav.muxer.c cVar;
        TXCLog.d(TAG, "liteav_api stopRecord ");
        if (this.mIsRecording && (cVar = this.mMP4Muxer) != null) {
            int b2 = cVar.b();
            TXCLog.w(TAG, "start record ");
            this.mIsRecording = false;
            if (b2 == 0) {
                final String str = this.mVideoFilePath;
                AsyncTask.execute(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.3
                    @Override // java.lang.Runnable
                    public void run() {
                        File parentFile = new File(str).getParentFile();
                        String format = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date(System.currentTimeMillis()));
                        String str2 = parentFile + File.separator + String.format("TXUGCCover_%s.jpg", format);
                        b.a(str, str2);
                        TXLivePusher.this.callbackRecordSuccess(str, str2);
                    }
                });
                return;
            }
            callbackRecordFail();
        }
    }

    public void setVideoRecordListener(TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setVideoRecordListener " + iTXVideoRecordListener);
        this.mRecordListener = iTXVideoRecordListener;
    }

    public boolean setBeautyFilter(int i, int i2, int i3, int i4) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setBeautyFilter " + i + ", " + i2 + ", " + i3 + ", " + i4);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.b(i);
            this.mCaptureAndEnc.b(i2, i3, i4);
        }
        TXLivePushConfig tXLivePushConfig = this.mConfig;
        if (tXLivePushConfig == null) {
            return true;
        }
        tXLivePushConfig.mBeautyLevel = i2;
        tXLivePushConfig.mWhiteningLevel = i3;
        tXLivePushConfig.mRuddyLevel = i4;
        return true;
    }

    public void setFilter(Bitmap bitmap) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setFilter " + bitmap);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(bitmap);
        }
    }

    public void setMotionTmpl(String str) {
        String str2 = TAG;
        TXCLog.d(str2, "liteav_api motionPath " + str);
        e.a().a((f) null, this.mContext);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(str);
        }
    }

    public void setMotionMute(boolean z) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setMotionMute " + z);
        e.a().a((f) null, this.mContext);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.c(z);
        }
    }

    @TargetApi(18)
    public boolean setGreenScreenFile(String str) {
        String str2 = TAG;
        TXCLog.d(str2, "liteav_api setGreenScreenFile " + str);
        e.a().a((f) null, this.mContext);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            return cVar.b(str);
        }
        return false;
    }

    public void setEyeScaleLevel(int i) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setEyeScaleLevel " + i);
        e.a().a((f) null, this.mContext);
        TXLivePushConfig tXLivePushConfig = this.mConfig;
        if (tXLivePushConfig != null) {
            tXLivePushConfig.setEyeScaleLevel(i);
        }
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.c(i);
        }
    }

    public void setFaceSlimLevel(int i) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setFaceSlimLevel " + i);
        e.a().a((f) null, this.mContext);
        TXLivePushConfig tXLivePushConfig = this.mConfig;
        if (tXLivePushConfig != null) {
            tXLivePushConfig.setFaceSlimLevel(i);
        }
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.d(i);
        }
    }

    public void setFaceVLevel(int i) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setFaceVLevel " + i);
        e.a().a((f) null, this.mContext);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.e(i);
        }
    }

    public void setSpecialRatio(float f) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setSpecialRatio " + f);
        e.a().a((f) null, this.mContext);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(f);
        }
    }

    public void setFaceShortLevel(int i) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setFaceShortLevel " + i);
        e.a().a((f) null, this.mContext);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.f(i);
        }
    }

    public void setChinLevel(int i) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setChinLevel " + i);
        e.a().a((f) null, this.mContext);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.g(i);
        }
    }

    public void setNoseSlimLevel(int i) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setNoseSlimLevel " + i);
        e.a().a((f) null, this.mContext);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.h(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setVideoQuality(int i, boolean z, boolean z2) {
        boolean z3;
        h hVar;
        String str = TAG;
        TXCLog.d(str, "liteav_api setVideoQuality " + i + ", " + z + ", " + z2);
        int i2 = 3;
        if (Build.VERSION.SDK_INT < 18 && (i == 2 || i == 3)) {
            i = 1;
        }
        if (this.mConfig == null) {
            this.mConfig = new TXLivePushConfig();
        }
        this.mConfig.setVideoFPS(18);
        boolean z4 = false;
        switch (i) {
            case 1:
                this.mConfig.enableAEC(false);
                this.mConfig.setHardwareAcceleration(2);
                this.mConfig.setVideoResolution(0);
                this.mConfig.setAudioSampleRate(TXRecordCommon.AUDIO_SAMPLERATE_48000);
                setAdjustStrategy(z, z2);
                this.mConfig.setMinVideoBitrate(301);
                this.mConfig.setVideoBitrate(800);
                this.mConfig.setMaxVideoBitrate(800);
                z3 = false;
                this.mVideoQuality = i;
                this.mConfig.enableVideoHardEncoderMainProfile(!z4);
                TXLivePushConfig tXLivePushConfig = this.mConfig;
                if (z4) {
                    i2 = 1;
                }
                tXLivePushConfig.setVideoEncodeGop(i2);
                hVar = this.mNewConfig;
                if (hVar != null) {
                    hVar.I = z4;
                    hVar.J = z3;
                }
                setConfig(this.mConfig);
                return;
            case 2:
                this.mConfig.enableAEC(false);
                this.mConfig.setHardwareAcceleration(2);
                this.mConfig.setVideoResolution(1);
                this.mConfig.setAudioSampleRate(TXRecordCommon.AUDIO_SAMPLERATE_48000);
                setAdjustStrategy(z, z2);
                this.mConfig.setMinVideoBitrate(600);
                this.mConfig.setVideoBitrate(TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE);
                this.mConfig.setMaxVideoBitrate(1500);
                z3 = false;
                this.mVideoQuality = i;
                this.mConfig.enableVideoHardEncoderMainProfile(!z4);
                TXLivePushConfig tXLivePushConfig2 = this.mConfig;
                if (z4) {
                }
                tXLivePushConfig2.setVideoEncodeGop(i2);
                hVar = this.mNewConfig;
                if (hVar != null) {
                }
                setConfig(this.mConfig);
                return;
            case 3:
                this.mConfig.enableAEC(false);
                this.mConfig.setHardwareAcceleration(1);
                this.mConfig.setVideoResolution(2);
                this.mConfig.setAudioSampleRate(TXRecordCommon.AUDIO_SAMPLERATE_48000);
                setAdjustStrategy(z, z2);
                this.mConfig.setMinVideoBitrate(600);
                this.mConfig.setVideoBitrate(1800);
                this.mConfig.setMaxVideoBitrate(1800);
                z3 = false;
                this.mVideoQuality = i;
                this.mConfig.enableVideoHardEncoderMainProfile(!z4);
                TXLivePushConfig tXLivePushConfig22 = this.mConfig;
                if (z4) {
                }
                tXLivePushConfig22.setVideoEncodeGop(i2);
                hVar = this.mNewConfig;
                if (hVar != null) {
                }
                setConfig(this.mConfig);
                return;
            case 4:
                if (Build.VERSION.SDK_INT < 18) {
                    this.mConfig.enableAEC(true);
                    this.mConfig.setHardwareAcceleration(0);
                    this.mConfig.setVideoResolution(0);
                    this.mConfig.setAutoAdjustBitrate(true);
                    this.mConfig.setAutoAdjustStrategy(4);
                    this.mConfig.setMinVideoBitrate(301);
                    this.mConfig.setVideoBitrate(800);
                    this.mConfig.setMaxVideoBitrate(800);
                } else {
                    int i3 = this.mVideoQuality;
                    if (i3 == 1) {
                        this.mConfig.enableAEC(true);
                        this.mConfig.setHardwareAcceleration(1);
                        this.mConfig.setVideoResolution(0);
                        this.mConfig.setAutoAdjustBitrate(true);
                        this.mConfig.setAutoAdjustStrategy(4);
                        this.mConfig.setMinVideoBitrate(301);
                        this.mConfig.setVideoBitrate(800);
                        this.mConfig.setMaxVideoBitrate(800);
                    } else if (i3 == 3) {
                        this.mConfig.enableAEC(true);
                        this.mConfig.setHardwareAcceleration(1);
                        this.mConfig.setVideoResolution(2);
                        this.mConfig.setAutoAdjustBitrate(true);
                        this.mConfig.setAutoAdjustStrategy(4);
                        this.mConfig.setMinVideoBitrate(600);
                        this.mConfig.setVideoBitrate(1800);
                        this.mConfig.setMaxVideoBitrate(1800);
                    } else {
                        this.mConfig.enableAEC(true);
                        this.mConfig.setHardwareAcceleration(1);
                        this.mConfig.setVideoResolution(1);
                        this.mConfig.setAutoAdjustBitrate(true);
                        this.mConfig.setAutoAdjustStrategy(4);
                        this.mConfig.setMinVideoBitrate(600);
                        this.mConfig.setVideoBitrate(TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE);
                        this.mConfig.setMaxVideoBitrate(TXLivePushConfig.DEFAULT_MAX_VIDEO_BITRATE);
                    }
                }
                this.mConfig.setAudioSampleRate(TXRecordCommon.AUDIO_SAMPLERATE_48000);
                z3 = false;
                z4 = true;
                this.mVideoQuality = i;
                this.mConfig.enableVideoHardEncoderMainProfile(!z4);
                TXLivePushConfig tXLivePushConfig222 = this.mConfig;
                if (z4) {
                }
                tXLivePushConfig222.setVideoEncodeGop(i2);
                hVar = this.mNewConfig;
                if (hVar != null) {
                }
                setConfig(this.mConfig);
                return;
            case 5:
                this.mConfig.enableAEC(true);
                this.mConfig.setHardwareAcceleration(1);
                this.mConfig.setVideoResolution(6);
                this.mConfig.setAutoAdjustBitrate(false);
                this.mConfig.setVideoBitrate(350);
                this.mConfig.setAudioSampleRate(TXRecordCommon.AUDIO_SAMPLERATE_48000);
                z3 = false;
                z4 = true;
                this.mVideoQuality = i;
                this.mConfig.enableVideoHardEncoderMainProfile(!z4);
                TXLivePushConfig tXLivePushConfig2222 = this.mConfig;
                if (z4) {
                }
                tXLivePushConfig2222.setVideoEncodeGop(i2);
                hVar = this.mNewConfig;
                if (hVar != null) {
                }
                setConfig(this.mConfig);
                return;
            case 6:
                this.mConfig.enableAEC(true);
                this.mConfig.setHardwareAcceleration(1);
                this.mConfig.setVideoResolution(0);
                this.mConfig.setAudioSampleRate(TXRecordCommon.AUDIO_SAMPLERATE_48000);
                this.mConfig.setAutoAdjustBitrate(true);
                this.mConfig.setAutoAdjustStrategy(5);
                this.mConfig.setMinVideoBitrate(190);
                this.mConfig.setVideoBitrate(400);
                this.mConfig.setMaxVideoBitrate(810);
                z3 = true;
                z4 = true;
                this.mVideoQuality = i;
                this.mConfig.enableVideoHardEncoderMainProfile(!z4);
                TXLivePushConfig tXLivePushConfig22222 = this.mConfig;
                if (z4) {
                }
                tXLivePushConfig22222.setVideoEncodeGop(i2);
                hVar = this.mNewConfig;
                if (hVar != null) {
                }
                setConfig(this.mConfig);
                return;
            default:
                this.mConfig.setHardwareAcceleration(2);
                String str2 = TAG;
                TXCLog.e(str2, "setVideoPushQuality: invalid quality " + i);
                return;
        }
    }

    public void setReverb(int i) {
        String str = TAG;
        TXCLog.d(str, "liteav_api setReverb " + i);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.j(i);
        }
    }

    public void setVoiceChangerType(int i) {
        switch (i) {
            case 1:
                this.mVoiceKind = 6;
                this.mVoiceEnvironment = -1;
                break;
            case 2:
                this.mVoiceKind = 4;
                this.mVoiceEnvironment = -1;
                break;
            case 3:
                this.mVoiceKind = 5;
                this.mVoiceEnvironment = -1;
                break;
            case 4:
                this.mVoiceKind = -1;
                this.mVoiceEnvironment = 9;
                break;
            case 5:
                this.mVoiceKind = 536936433;
                this.mVoiceEnvironment = 50;
                break;
            case 6:
                this.mVoiceKind = -1;
                this.mVoiceEnvironment = 5;
                break;
            case 7:
                this.mVoiceKind = 13;
                this.mVoiceEnvironment = 1;
                break;
            case 8:
                this.mVoiceKind = 13;
                this.mVoiceEnvironment = -1;
                break;
            case 9:
                this.mVoiceKind = 10;
                this.mVoiceEnvironment = 4;
                break;
            case 10:
                this.mVoiceKind = 10;
                this.mVoiceEnvironment = 20;
                break;
            case 11:
                this.mVoiceKind = -1;
                this.mVoiceEnvironment = 2;
                break;
            default:
                this.mVoiceKind = -1;
                this.mVoiceEnvironment = -1;
                break;
        }
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.b(this.mVoiceKind, this.mVoiceEnvironment);
        }
    }

    @Override // com.tencent.liteav.basic.d.a
    public void onNotifyEvent(final int i, final Bundle bundle) {
        Handler handler = this.mMainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.4
                @Override // java.lang.Runnable
                public void run() {
                    if (TXLivePusher.this.mTXCloudVideoView != null) {
                        TXLivePusher.this.mTXCloudVideoView.setLogText(null, bundle, i);
                    }
                }
            });
        }
        transferPushEvent(i, bundle);
    }

    @Override // com.tencent.liteav.r
    public int onTextureCustomProcess(int i, int i2, int i3) {
        VideoCustomProcessListener videoCustomProcessListener = this.mPreprocessListener;
        if (videoCustomProcessListener != null) {
            return videoCustomProcessListener.onTextureCustomProcess(i, i2, i3);
        }
        return 0;
    }

    public void onDetectFacePoints(float[] fArr) {
        VideoCustomProcessListener videoCustomProcessListener = this.mPreprocessListener;
        if (videoCustomProcessListener != null) {
            videoCustomProcessListener.onDetectFacePoints(fArr);
        }
    }

    @Override // com.tencent.liteav.r
    public void onTextureDestoryed() {
        VideoCustomProcessListener videoCustomProcessListener = this.mPreprocessListener;
        if (videoCustomProcessListener != null) {
            videoCustomProcessListener.onTextureDestoryed();
        }
    }

    @Override // com.tencent.liteav.qos.a
    public int onGetEncoderRealBitrate() {
        return TXCStatus.d(this.mID, 4002);
    }

    @Override // com.tencent.liteav.qos.a
    public int onGetQueueInputSize() {
        int i;
        int d = TXCStatus.d(this.mID, 7002);
        if (this.mNewConfig.I) {
            i = TXCStatus.d(this.mID, 7001);
        } else {
            i = TXCStatus.d(this.mID, 4002);
        }
        return d + i;
    }

    @Override // com.tencent.liteav.qos.a
    public int onGetQueueOutputSize() {
        if (this.mStreamUploader == null) {
            return 0;
        }
        return TXCStatus.d(this.mID, 7004) + TXCStatus.d(this.mID, 7003);
    }

    @Override // com.tencent.liteav.qos.a
    public int onGetVideoQueueCurrentCount() {
        return TXCStatus.d(this.mID, 7005);
    }

    @Override // com.tencent.liteav.qos.a
    public int onGetVideoDropCount() {
        return TXCStatus.d(this.mID, 7007);
    }

    @Override // com.tencent.liteav.qos.a
    public void onEncoderParamsChanged(int i, int i2, int i3) {
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(i, i2, i3);
        }
        if (!(i2 == 0 || i3 == 0)) {
            h hVar = this.mNewConfig;
            hVar.f1192a = i2;
            hVar.f1193b = i3;
        }
        if (i != 0) {
            this.mNewConfig.c = i;
            String str = this.mPushUrl;
            int i4 = com.tencent.liteav.basic.datareport.a.N;
            TXCDRApi.reportEvent40003(str, i4, "Qos Result", "mode:" + this.mNewConfig.f + " bitrate:" + i + " videosize:" + this.mNewConfig.f1192a + " * " + this.mNewConfig.f1193b);
        }
    }

    @Override // com.tencent.liteav.qos.a
    public void onEnableDropStatusChanged(boolean z) {
        TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
        if (tXCStreamUploader != null) {
            tXCStreamUploader.setDropEanble(z);
        }
    }

    @Override // com.tencent.liteav.c.a
    public void onEncAudio(byte[] bArr, long j, int i, int i2) {
        com.tencent.liteav.muxer.c cVar;
        TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
        if (!(tXCStreamUploader == null || bArr == null)) {
            tXCStreamUploader.pushAAC(bArr, j);
        }
        if (this.mIsRecording && (cVar = this.mMP4Muxer) != null && this.mStartMuxer && bArr != null) {
            cVar.a(bArr, 0, bArr.length, j * 1000, 0);
        }
    }

    @Override // com.tencent.liteav.c.a
    public void onEncVideo(com.tencent.liteav.basic.g.b bVar) {
        byte[] bArr;
        TXCQoS tXCQoS = this.mQos;
        if (tXCQoS != null) {
            tXCQoS.setHasVideo(true);
        }
        if (!(this.mStreamUploader == null || bVar == null || bVar.nalData == null)) {
            synchronized (this) {
                if (this.mMsgArray != null && !this.mMsgArray.isEmpty()) {
                    Iterator<MsgInfo> it2 = this.mMsgArray.iterator();
                    int i = 0;
                    while (true) {
                        int i2 = 10240;
                        if (!it2.hasNext()) {
                            break;
                        }
                        MsgInfo next = it2.next();
                        if (next.ts > bVar.pts) {
                            break;
                        }
                        if (next.msg.length <= 10240) {
                            i2 = next.msg.length;
                        }
                        i += i2 + 5;
                    }
                    if (i != 0) {
                        byte[] bArr2 = new byte[i + bVar.nalData.length];
                        byte[] bArr3 = new byte[5];
                        Iterator<MsgInfo> it3 = this.mMsgArray.iterator();
                        int i3 = 0;
                        int i4 = 0;
                        while (it3.hasNext()) {
                            MsgInfo next2 = it3.next();
                            if (next2.ts > bVar.pts) {
                                break;
                            }
                            i3++;
                            int length = next2.msg.length <= 10240 ? next2.msg.length : 10240;
                            int i5 = length + 1;
                            bArr3[0] = (byte) ((i5 >> 24) & 255);
                            bArr3[1] = (byte) ((i5 >> 16) & 255);
                            bArr3[2] = (byte) ((i5 >> 8) & 255);
                            bArr3[3] = (byte) (i5 & 255);
                            bArr3[4] = 6;
                            System.arraycopy(bArr3, 0, bArr2, i4, bArr3.length);
                            int length2 = i4 + bArr3.length;
                            System.arraycopy(next2.msg, 0, bArr2, length2, length);
                            i4 = length2 + length;
                        }
                        long j = bVar.pts;
                        for (int i6 = 0; i6 < i3; i6++) {
                            this.mMsgArray.remove(0);
                        }
                        System.arraycopy(bVar.nalData, 0, bArr2, i4, bVar.nalData.length);
                        bVar.nalData = bArr2;
                    }
                }
            }
            this.mStreamUploader.pushNAL(bVar);
        }
        if (this.mIsRecording && this.mMP4Muxer != null && bVar != null && (bArr = bVar.nalData) != null) {
            byte[] transferAvccToAnnexb = transferAvccToAnnexb(bArr);
            if (this.mStartMuxer) {
                recordVideoData(bVar, transferAvccToAnnexb);
            } else if (bVar.nalType == 0) {
                MediaFormat a2 = b.a(transferAvccToAnnexb, this.mCaptureAndEnc.b(), this.mCaptureAndEnc.c());
                if (a2 != null) {
                    this.mMP4Muxer.a(a2);
                    this.mMP4Muxer.a();
                    this.mStartMuxer = true;
                    this.mRecordStartTime = 0L;
                }
                recordVideoData(bVar, transferAvccToAnnexb);
            }
        }
    }

    @Override // com.tencent.liteav.c.a
    public void onRecordRawPcm(byte[] bArr, long j, int i, int i2, int i3, boolean z) {
        AudioCustomProcessListener audioCustomProcessListener = this.mAudioProcessListener;
        if (audioCustomProcessListener != null) {
            audioCustomProcessListener.onRecordRawPcmData(bArr, j, i, i2, i3, z);
        }
    }

    @Override // com.tencent.liteav.c.a
    public void onRecordPcm(byte[] bArr, long j, int i, int i2, int i3) {
        AudioCustomProcessListener audioCustomProcessListener = this.mAudioProcessListener;
        if (audioCustomProcessListener != null) {
            audioCustomProcessListener.onRecordPcmData(bArr, j, i, i2, i3);
        }
    }

    @Override // com.tencent.liteav.c.a
    public void onEncVideoFormat(MediaFormat mediaFormat) {
        com.tencent.liteav.muxer.c cVar;
        if (this.mIsRecording && (cVar = this.mMP4Muxer) != null) {
            cVar.a(mediaFormat);
            if (!this.mStartMuxer) {
                this.mMP4Muxer.a();
                this.mStartMuxer = true;
                this.mRecordStartTime = 0L;
            }
        }
    }

    private void callbackRecordFail() {
        this.mMainHandler.post(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.5
            @Override // java.lang.Runnable
            public void run() {
                TXRecordCommon.TXRecordResult tXRecordResult = new TXRecordCommon.TXRecordResult();
                tXRecordResult.retCode = -1;
                tXRecordResult.descMsg = "record video failed";
                if (TXLivePusher.this.mRecordListener != null) {
                    TXLivePusher.this.mRecordListener.onRecordComplete(tXRecordResult);
                }
                TXCLog.w(TXLivePusher.TAG, "record complete fail");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackRecordSuccess(final String str, final String str2) {
        this.mMainHandler.post(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.6
            @Override // java.lang.Runnable
            public void run() {
                TXRecordCommon.TXRecordResult tXRecordResult = new TXRecordCommon.TXRecordResult();
                tXRecordResult.retCode = 0;
                tXRecordResult.descMsg = "record success";
                tXRecordResult.videoPath = str;
                tXRecordResult.coverPath = str2;
                if (TXLivePusher.this.mRecordListener != null) {
                    TXLivePusher.this.mRecordListener.onRecordComplete(tXRecordResult);
                }
                TXCLog.w(TXLivePusher.TAG, "record complete success");
            }
        });
    }

    @TargetApi(16)
    private void addAudioTrack() {
        MediaFormat a2 = b.a(TXCAudioUGCRecorder.getInstance().getSampleRate(), TXCAudioUGCRecorder.getInstance().getChannels(), 2);
        com.tencent.liteav.muxer.c cVar = this.mMP4Muxer;
        if (cVar != null) {
            cVar.b(a2);
        }
    }

    private void recordVideoData(com.tencent.liteav.basic.g.b bVar, byte[] bArr) {
        int i;
        if (this.mRecordStartTime == 0) {
            this.mRecordStartTime = bVar.pts;
        }
        final long j = bVar.pts - this.mRecordStartTime;
        MediaCodec.BufferInfo bufferInfo = bVar.info;
        if (bufferInfo == null) {
            i = bVar.nalType == 0 ? 1 : 0;
        } else {
            i = bufferInfo.flags;
        }
        this.mMP4Muxer.b(bArr, 0, bArr.length, bVar.pts * 1000, i);
        this.mMainHandler.post(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.7
            @Override // java.lang.Runnable
            public void run() {
                if (TXLivePusher.this.mRecordListener != null) {
                    TXLivePusher.this.mRecordListener.onRecordProgress(j);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postBitmapToMainThread(final ITXSnapshotListener iTXSnapshotListener, final Bitmap bitmap) {
        if (iTXSnapshotListener != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.8
                @Override // java.lang.Runnable
                public void run() {
                    ITXSnapshotListener iTXSnapshotListener2 = iTXSnapshotListener;
                    if (iTXSnapshotListener2 != null) {
                        iTXSnapshotListener2.onSnapshot(bitmap);
                    }
                }
            });
        }
    }

    private void setAdjustStrategy(boolean z, boolean z2) {
        int adjustStrategy = getAdjustStrategy(z, z2);
        if (adjustStrategy == -1) {
            this.mConfig.setAutoAdjustBitrate(false);
            this.mConfig.setAutoAdjustStrategy(-1);
            return;
        }
        this.mConfig.setAutoAdjustBitrate(true);
        this.mConfig.setAutoAdjustStrategy(adjustStrategy);
    }

    private void updateId(String str) {
        String format = String.format("%s-%d", str, Long.valueOf(TXCTimeUtil.getTimeTick() % 10000));
        TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
        if (tXCStreamUploader != null) {
            tXCStreamUploader.setID(format);
        }
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.setID(format);
        }
        d dVar = this.mDataReport;
        if (dVar != null) {
            dVar.d(format);
        }
        this.mID = format;
    }

    private void startStatusNotify() {
        this.mNotifyStatus = true;
        Handler handler = this.mMainHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.9
                @Override // java.lang.Runnable
                public void run() {
                    if (TXLivePusher.this.mNotifyStatus) {
                        TXLivePusher.this.statusNotify();
                    }
                }
            }, 2000L);
        }
    }

    private void stopStatusNotify() {
        this.mNotifyStatus = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void statusNotify() {
        int[] a2 = b.a();
        String str = (a2[0] / 10) + "/" + (a2[1] / 10) + "%";
        int d = TXCStatus.d(this.mID, 7004);
        int d2 = TXCStatus.d(this.mID, 7003);
        int d3 = TXCStatus.d(this.mID, 7002);
        int d4 = TXCStatus.d(this.mID, 7001);
        int d5 = TXCStatus.d(this.mID, 7007);
        int d6 = TXCStatus.d(this.mID, 7005);
        int d7 = TXCStatus.d(this.mID, 7006);
        String c = TXCStatus.c(this.mID, 7012);
        double e = TXCStatus.e(this.mID, 4001);
        int d8 = TXCStatus.d(this.mID, 4003);
        Bundle bundle = new Bundle();
        bundle.putInt("NET_SPEED", d2 + d);
        bundle.putInt("VIDEO_FPS", (int) e);
        if (e < 1.0d) {
            e = 15.0d;
        }
        bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_GOP, (int) ((((d8 * 10) / ((int) e)) / 10.0f) + 0.5d));
        bundle.putInt("DROP_SIZE", d5);
        bundle.putInt("VIDEO_BITRATE", d4);
        bundle.putInt("AUDIO_BITRATE", d3);
        bundle.putInt("CODEC_CACHE", d7);
        bundle.putInt("CACHE_SIZE", d6);
        bundle.putCharSequence("SERVER_IP", c);
        bundle.putCharSequence("CPU_USAGE", str);
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            bundle.putString(TXLiveConstants.NET_STATUS_AUDIO_INFO, cVar.d());
            bundle.putInt("VIDEO_WIDTH", this.mCaptureAndEnc.b());
            bundle.putInt("VIDEO_HEIGHT", this.mCaptureAndEnc.c());
        }
        TXCloudVideoView tXCloudVideoView = this.mTXCloudVideoView;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.setLogText(bundle, null, 0);
        }
        ITXLivePushListener iTXLivePushListener = this.mListener;
        if (iTXLivePushListener != null) {
            iTXLivePushListener.onNetStatus(bundle);
        }
        d dVar = this.mDataReport;
        if (dVar != null) {
            dVar.e();
        }
        Handler handler = this.mMainHandler;
        if (handler != null && this.mNotifyStatus) {
            handler.postDelayed(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.10
                @Override // java.lang.Runnable
                public void run() {
                    if (TXLivePusher.this.mNotifyStatus) {
                        TXLivePusher.this.statusNotify();
                    }
                }
            }, 2000L);
        }
    }

    private void startNetworkModule() {
        c cVar;
        l lVar = new l();
        lVar.d = com.tencent.liteav.audio.b.a().d();
        lVar.e = com.tencent.liteav.audio.b.a().e();
        lVar.f1366a = 0;
        lVar.c = 20;
        lVar.f1367b = 0;
        lVar.f = 3;
        lVar.j = true;
        lVar.l = true;
        lVar.k = false;
        lVar.h = 40;
        lVar.i = 5000;
        h hVar = this.mNewConfig;
        lVar.m = hVar.I;
        lVar.n = hVar.J;
        lVar.o = getQuicMode(this.mVideoQuality);
        this.mStreamUploader = new TXCStreamUploader(this.mContext, lVar);
        this.mStreamUploader.setID(this.mID);
        h hVar2 = this.mNewConfig;
        if ((hVar2.K & 1) != 0) {
            TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
            if (tXCStreamUploader != null) {
                tXCStreamUploader.setAudioInfo(hVar2.q, hVar2.r);
            }
        } else {
            TXCStreamUploader tXCStreamUploader2 = this.mStreamUploader;
            if (tXCStreamUploader2 != null) {
                tXCStreamUploader2.setAudioInfo(hVar2.q, 1);
            }
        }
        this.mStreamUploader.setNotifyListener(this);
        if (this.mConfig.mEnablePureAudioPush && (cVar = this.mCaptureAndEnc) != null) {
            this.mStreamUploader.setAudioMute(cVar.m());
        }
        TXCStreamUploader tXCStreamUploader3 = this.mStreamUploader;
        String str = this.mPushUrl;
        h hVar3 = this.mNewConfig;
        this.mPushUrl = tXCStreamUploader3.start(str, hVar3.G, hVar3.H);
        if (this.mNewConfig.F) {
            this.mStreamUploader.setMode(1);
        }
        h hVar4 = this.mNewConfig;
        if (hVar4.I) {
            int i = hVar4.o;
            int i2 = hVar4.p;
            if (i < 5) {
                i = 5;
            }
            if (i2 > 1) {
                i2 = 1;
            }
            this.mStreamUploader.setRetryInterval(i2);
            this.mStreamUploader.setRetryTimes(i);
            this.mStreamUploader.setVideoDropParams(false, this.mNewConfig.h, 1000);
        } else {
            this.mStreamUploader.setRetryInterval(hVar4.p);
            this.mStreamUploader.setRetryTimes(this.mNewConfig.o);
            this.mStreamUploader.setVideoDropParams(true, 40, 3000);
        }
        TXCStreamUploader tXCStreamUploader4 = this.mStreamUploader;
        h hVar5 = this.mNewConfig;
        tXCStreamUploader4.setSendStrategy(hVar5.I, hVar5.J);
    }

    private void stopNetworkModule() {
        TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
        if (tXCStreamUploader != null) {
            tXCStreamUploader.stop();
            this.mStreamUploader.setNotifyListener(null);
            this.mStreamUploader = null;
        }
    }

    private void startQosModule() {
        this.mQos = new TXCQoS(true);
        this.mQos.setListener(this);
        this.mQos.setNotifyListener(this);
        this.mQos.setAutoAdjustBitrate(this.mNewConfig.g);
        this.mQos.setAutoAdjustStrategy(this.mNewConfig.f);
        this.mQos.setDefaultVideoResolution(this.mNewConfig.k);
        TXCQoS tXCQoS = this.mQos;
        h hVar = this.mNewConfig;
        tXCQoS.setVideoEncBitrate(hVar.e, hVar.d, hVar.c);
        if (this.mNewConfig.g) {
            this.mQos.start(2000L);
        }
    }

    private void stopQosModule() {
        TXCQoS tXCQoS = this.mQos;
        if (tXCQoS != null) {
            tXCQoS.stop();
            this.mQos.setListener(null);
            this.mQos.setNotifyListener(null);
            this.mQos = null;
        }
    }

    private void startDataReportModule() {
        this.mDataReport = new d(this.mContext);
        this.mDataReport.d(this.mID);
        this.mDataReport.a(this.mNewConfig.c);
        this.mDataReport.b(this.mNewConfig.q);
        d dVar = this.mDataReport;
        h hVar = this.mNewConfig;
        dVar.a(hVar.f1192a, hVar.f1193b);
        this.mDataReport.a(this.mPushUrl);
        this.mDataReport.a();
    }

    private void stopDataReportModule() {
        d dVar = this.mDataReport;
        if (dVar != null) {
            dVar.b();
            this.mDataReport = null;
        }
    }

    private void startEncoder() {
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.setID(this.mID);
            this.mCaptureAndEnc.a((c.a) this);
            this.mCaptureAndEnc.b(this.mVoiceKind, this.mVoiceEnvironment);
            this.mCaptureAndEnc.b(this.mBgmPitch);
            this.mCaptureAndEnc.e();
        }
    }

    private void stopEncoder() {
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a((c.a) null);
            this.mCaptureAndEnc.f();
            this.mCaptureAndEnc.a((c.a) null);
        }
    }

    private void transferConfig(TXLivePushConfig tXLivePushConfig) {
        h hVar = this.mNewConfig;
        hVar.c = tXLivePushConfig.mVideoBitrate;
        hVar.e = tXLivePushConfig.mMinVideoBitrate;
        hVar.d = tXLivePushConfig.mMaxVideoBitrate;
        hVar.f = tXLivePushConfig.mAutoAdjustStrategy;
        hVar.g = tXLivePushConfig.mAutoAdjustBitrate;
        hVar.h = tXLivePushConfig.mVideoFPS;
        hVar.i = tXLivePushConfig.mVideoEncodeGop;
        hVar.j = tXLivePushConfig.mHardwareAccel;
        hVar.k = tXLivePushConfig.mVideoResolution;
        hVar.n = tXLivePushConfig.mEnableVideoHardEncoderMainProfile;
        hVar.q = tXLivePushConfig.mAudioSample;
        hVar.r = tXLivePushConfig.mAudioChannels;
        hVar.s = tXLivePushConfig.mEnableAec;
        hVar.w = tXLivePushConfig.mPauseFlag;
        hVar.v = tXLivePushConfig.mPauseFps;
        hVar.t = tXLivePushConfig.mPauseImg;
        hVar.u = tXLivePushConfig.mPauseTime;
        hVar.F = tXLivePushConfig.mEnablePureAudioPush;
        hVar.D = tXLivePushConfig.mTouchFocus;
        hVar.E = tXLivePushConfig.mEnableZoom;
        hVar.x = tXLivePushConfig.mWatermark;
        hVar.y = tXLivePushConfig.mWatermarkX;
        hVar.z = tXLivePushConfig.mWatermarkY;
        hVar.A = tXLivePushConfig.mWatermarkXF;
        hVar.B = tXLivePushConfig.mWatermarkYF;
        hVar.C = tXLivePushConfig.mWatermarkWidth;
        hVar.l = tXLivePushConfig.mHomeOrientation;
        hVar.G = tXLivePushConfig.mEnableNearestIP;
        hVar.H = tXLivePushConfig.mRtmpChannelType;
        hVar.o = tXLivePushConfig.mConnectRetryCount;
        hVar.p = tXLivePushConfig.mConnectRetryInterval;
        hVar.m = tXLivePushConfig.mFrontCamera;
        hVar.K = tXLivePushConfig.mCustomModeType;
        hVar.L = tXLivePushConfig.mVideoEncoderXMirror;
        hVar.M = tXLivePushConfig.mEnableHighResolutionCapture;
        hVar.N = tXLivePushConfig.mEnableScreenCaptureAutoRotate;
        hVar.a();
    }

    private void applyConfig() {
        c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.a(this.mNewConfig);
            int i = 1;
            if (this.mCaptureAndEnc.i()) {
                TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
                if (tXCStreamUploader != null) {
                    h hVar = this.mNewConfig;
                    if (hVar.I) {
                        int i2 = hVar.o;
                        int i3 = hVar.p;
                        if (i2 < 5) {
                            i2 = 5;
                        }
                        if (i3 <= 1) {
                            i = i3;
                        }
                        this.mStreamUploader.setRetryInterval(i);
                        this.mStreamUploader.setRetryTimes(i2);
                        this.mStreamUploader.setVideoDropParams(false, this.mNewConfig.h, 1000);
                    } else {
                        tXCStreamUploader.setRetryInterval(hVar.p);
                        this.mStreamUploader.setRetryTimes(this.mNewConfig.o);
                        this.mStreamUploader.setVideoDropParams(true, 40, 3000);
                    }
                    TXCStreamUploader tXCStreamUploader2 = this.mStreamUploader;
                    h hVar2 = this.mNewConfig;
                    tXCStreamUploader2.setSendStrategy(hVar2.I, hVar2.J);
                }
                TXCQoS tXCQoS = this.mQos;
                if (tXCQoS != null) {
                    tXCQoS.stop();
                    this.mQos.setAutoAdjustBitrate(this.mNewConfig.g);
                    this.mQos.setAutoAdjustStrategy(this.mNewConfig.f);
                    this.mQos.setDefaultVideoResolution(this.mNewConfig.k);
                    TXCQoS tXCQoS2 = this.mQos;
                    h hVar3 = this.mNewConfig;
                    tXCQoS2.setVideoEncBitrate(hVar3.e, hVar3.d, hVar3.c);
                    if (this.mNewConfig.g) {
                        this.mQos.start(2000L);
                        return;
                    }
                    return;
                }
                return;
            }
            h hVar4 = this.mNewConfig;
            if ((hVar4.K & 1) != 0) {
                TXCStreamUploader tXCStreamUploader3 = this.mStreamUploader;
                if (tXCStreamUploader3 != null) {
                    tXCStreamUploader3.setAudioInfo(hVar4.q, hVar4.r);
                    return;
                }
                return;
            }
            TXCStreamUploader tXCStreamUploader4 = this.mStreamUploader;
            if (tXCStreamUploader4 != null) {
                tXCStreamUploader4.setAudioInfo(hVar4.q, 1);
            }
        }
    }

    private void transferPushEvent(int i, final Bundle bundle) {
        final int i2 = 1107;
        if (i == -1313) {
            i2 = TXLiveConstants.PUSH_ERR_INVALID_ADDRESS;
        } else if (i != 1107) {
            switch (i) {
                case TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_UNSURPORT /* -1309 */:
                    i2 = TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_UNSURPORT;
                    break;
                case TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED /* -1308 */:
                    i2 = TXLiveConstants.PUSH_ERR_SCREEN_CAPTURE_START_FAILED;
                    break;
                case TXLiveConstants.PUSH_ERR_NET_DISCONNECT /* -1307 */:
                    i2 = TXLiveConstants.PUSH_ERR_NET_DISCONNECT;
                    break;
                default:
                    switch (i) {
                        case TXLiveConstants.PUSH_ERR_VIDEO_ENCODE_FAIL /* -1303 */:
                            i2 = TXLiveConstants.PUSH_ERR_VIDEO_ENCODE_FAIL;
                            break;
                        case TXLiveConstants.PUSH_ERR_OPEN_MIC_FAIL /* -1302 */:
                            i2 = TXLiveConstants.PUSH_ERR_OPEN_MIC_FAIL;
                            break;
                        case TXLiveConstants.PUSH_ERR_OPEN_CAMERA_FAIL /* -1301 */:
                            i2 = TXLiveConstants.PUSH_ERR_OPEN_CAMERA_FAIL;
                            break;
                        default:
                            switch (i) {
                                case 1001:
                                    i2 = 1001;
                                    break;
                                case 1002:
                                    i2 = 1002;
                                    break;
                                case 1003:
                                    i2 = 1003;
                                    break;
                                case 1004:
                                    i2 = 1004;
                                    break;
                                case 1005:
                                    i2 = 1005;
                                    break;
                                case 1006:
                                    i2 = 1006;
                                    break;
                                case 1007:
                                    i2 = 1007;
                                    break;
                                case 1008:
                                    i2 = 1008;
                                    break;
                                default:
                                    switch (i) {
                                        case 1018:
                                            i2 = 1018;
                                            break;
                                        case 1019:
                                            i2 = 1019;
                                            break;
                                        case 1020:
                                            i2 = 1020;
                                            break;
                                        case 1021:
                                            i2 = 1021;
                                            break;
                                        default:
                                            switch (i) {
                                                case 1101:
                                                    i2 = 1101;
                                                    break;
                                                case 1102:
                                                    i2 = 1102;
                                                    break;
                                                case TXLiveConstants.PUSH_WARNING_HW_ACCELERATION_FAIL /* 1103 */:
                                                    i2 = TXLiveConstants.PUSH_WARNING_HW_ACCELERATION_FAIL;
                                                    break;
                                                default:
                                                    switch (i) {
                                                        case 3002:
                                                            i2 = 3002;
                                                            break;
                                                        case 3003:
                                                            i2 = 3003;
                                                            break;
                                                        case 3004:
                                                            i2 = 3004;
                                                            break;
                                                        case 3005:
                                                            i2 = 3005;
                                                            break;
                                                        default:
                                                            String str = TAG;
                                                            TXCLog.w(str, "unhandled event : " + i);
                                                            return;
                                                    }
                                            }
                                    }
                            }
                    }
            }
        }
        Handler handler = this.mMainHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.11
                @Override // java.lang.Runnable
                public void run() {
                    if (TXLivePusher.this.mListener != null) {
                        TXLivePusher.this.mListener.onPushEvent(i2, bundle);
                    }
                }
            });
        }
    }

    private byte[] transferAvccToAnnexb(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        int i = 0;
        while (true) {
            int i2 = i + 4;
            if (i2 >= length) {
                return bArr2;
            }
            int i3 = ByteBuffer.wrap(bArr, i, 4).getInt();
            if (i2 + i3 <= length) {
                bArr2[i] = 0;
                bArr2[i + 1] = 0;
                bArr2[i + 2] = 0;
                bArr2[i + 3] = 1;
            }
            i = i + i3 + 4;
        }
    }

    private byte[] add_emulation_prevention_three_byte(byte[] bArr) {
        int length = ((bArr.length * 4) / 3) + 2;
        byte[] bArr2 = new byte[length];
        int i = 0;
        int i2 = 0;
        while (i < bArr.length && i2 < length) {
            if (i + 3 < bArr.length && bArr[i] == 0) {
                int i3 = i + 1;
                if (bArr[i3] == 0) {
                    int i4 = i + 2;
                    if (bArr[i4] >= 0 && bArr[i4] <= 3) {
                        int i5 = i2 + 1;
                        bArr2[i2] = bArr[i];
                        int i6 = i5 + 1;
                        i = i3 + 1;
                        bArr2[i5] = bArr[i3];
                        i2 = i6 + 1;
                        bArr2[i6] = 3;
                    }
                }
            }
            bArr2[i2] = bArr[i];
            i++;
            i2++;
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(bArr2, 0, bArr3, 0, i2);
        return bArr3;
    }

    @Deprecated
    public void sendMessage(byte[] bArr) {
        synchronized (this) {
            if (this.mMsgArray != null) {
                MsgInfo msgInfo = new MsgInfo();
                msgInfo.ts = TXCTimeUtil.getTimeTick();
                msgInfo.msg = add_emulation_prevention_three_byte(bArr);
                this.mMsgArray.add(msgInfo);
            }
        }
    }

    public boolean sendMessageEx(byte[] bArr) {
        if (bArr.length <= 0 || bArr.length > 2048) {
            return false;
        }
        synchronized (this) {
            if (this.mMsgArray != null) {
                MsgInfo msgInfo = new MsgInfo();
                msgInfo.ts = TXCTimeUtil.getTimeTick();
                msgInfo.msg = appendSEIBuffer(bArr.length, add_emulation_prevention_three_byte(bArr));
                this.mMsgArray.add(msgInfo);
            }
        }
        return true;
    }

    private byte[] appendSEIBuffer(int i, byte[] bArr) {
        byte[] intToBytes = intToBytes(i);
        byte[] bArr2 = new byte[intToBytes.length + 1 + bArr.length + 1];
        bArr2[0] = SEI_MSG_TYPE;
        System.arraycopy(intToBytes, 0, bArr2, 1, intToBytes.length);
        int length = 1 + intToBytes.length;
        System.arraycopy(bArr, 0, bArr2, length, bArr.length);
        bArr2[length + bArr.length] = Byte.MIN_VALUE;
        return bArr2;
    }

    private byte[] intToBytes(int i) {
        int i2 = (i / 255) + 1;
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (true) {
            int i4 = i2 - 1;
            if (i3 < i4) {
                bArr[i3] = -1;
                i3++;
            } else {
                bArr[i4] = (byte) ((i % 255) & 255);
                return bArr;
            }
        }
    }

    private int getQuicMode(int i) {
        long j;
        switch (i) {
            case 1:
                j = com.tencent.liteav.basic.f.b.a().a("QUICMode", "Live");
                break;
            case 2:
                j = com.tencent.liteav.basic.f.b.a().a("QUICMode", "Live");
                break;
            case 3:
                j = com.tencent.liteav.basic.f.b.a().a("QUICMode", "Live");
                break;
            case 4:
                j = com.tencent.liteav.basic.f.b.a().a("QUICMode", "LinkMain");
                break;
            case 5:
                j = com.tencent.liteav.basic.f.b.a().a("QUICMode", "LinkSub");
                break;
            case 6:
                j = com.tencent.liteav.basic.f.b.a().a("QUICMode", "RTC");
                break;
            default:
                return 0;
        }
        return (int) j;
    }
}
