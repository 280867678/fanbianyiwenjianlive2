package com.tencent.rtmp;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Surface;
import com.alipay.sdk.app.OpenAuthTask;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.tencent.liteav.AbstractC12896r;
import com.tencent.liteav.C12550c;
import com.tencent.liteav.C12579d;
import com.tencent.liteav.C12751h;
import com.tencent.liteav.audio.C12333b;
import com.tencent.liteav.audio.TXCAudioUGCRecorder;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.module.TXCStatus;
import com.tencent.liteav.basic.p361c.C12410e;
import com.tencent.liteav.basic.p361c.C12412f;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.AbstractC12449n;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.muxer.C12833c;
import com.tencent.liteav.network.C12886l;
import com.tencent.liteav.network.TXCStreamUploader;
import com.tencent.liteav.qos.AbstractC12895a;
import com.tencent.liteav.qos.TXCQoS;
import com.tencent.rtmp.p392ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import kotlin.jvm.internal.C19592n;

/* loaded from: classes5.dex */
public class TXLivePusher implements AbstractC12414a, C12550c.AbstractC12563a, AbstractC12895a, AbstractC12896r {
    public static final int RGB_BGRA = 4;
    public static final int RGB_RGBA = 5;
    private static final byte SEI_MSG_TYPE = -14;
    private static final String TAG = "TXLivePusher";
    public static final int YUV_420P = 3;
    public static final int YUV_420SP = 1;
    public static final int YUV_420YpCbCr = 2;
    private AudioCustomProcessListener mAudioProcessListener;
    private C12550c mCaptureAndEnc;
    private Context mContext;
    private Handler mMainHandler;
    private C12751h mNewConfig;
    private VideoCustomProcessListener mPreprocessListener;
    private TXRecordCommon.ITXVideoRecordListener mRecordListener;
    private TXCloudVideoView mTXCloudVideoView;
    private TXLivePushConfig mConfig = null;
    private ITXLivePushListener mListener = null;
    private int mVideoQuality = -1;
    private TXCStreamUploader mStreamUploader = null;
    private TXCQoS mQos = null;
    private C12579d mDataReport = null;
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
    private C12833c mMP4Muxer = null;
    private boolean mStartMuxer = false;
    private String mVideoFilePath = "";
    private long mRecordStartTime = 0;
    private boolean mIsRecording = false;
    private boolean mNotifyStatus = false;

    /* loaded from: classes5.dex */
    public interface AudioCustomProcessListener {
        void onRecordPcmData(byte[] bArr, long j, int i, int i2, int i3);

        void onRecordRawPcmData(byte[] bArr, long j, int i, int i2, int i3, boolean z);
    }

    /* loaded from: classes5.dex */
    public interface ITXSnapshotListener {
        void onSnapshot(Bitmap bitmap);
    }

    /* loaded from: classes5.dex */
    public interface OnBGMNotify {
        void onBGMComplete(int i);

        void onBGMProgress(long j, long j2);

        void onBGMStart();
    }

    /* loaded from: classes5.dex */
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

    @Override // com.tencent.liteav.qos.AbstractC12895a
    public int onGetVideoQueueMaxCount() {
        return 5;
    }

    /* loaded from: classes5.dex */
    private class MsgInfo {
        byte[] msg;

        /* renamed from: ts */
        long f45669ts;

        private MsgInfo() {
        }
    }

    public TXLivePusher(Context context) {
        this.mNewConfig = null;
        this.mCaptureAndEnc = null;
        this.mContext = null;
        this.mMainHandler = null;
        TXCLog.init();
        this.mNewConfig = new C12751h();
        this.mContext = context.getApplicationContext();
        this.mMainHandler = new Handler(Looper.getMainLooper());
        this.mCaptureAndEnc = new C12550c(this.mContext);
        this.mCaptureAndEnc.m29584a((AbstractC12414a) this);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
    }

    public void setConfig(TXLivePushConfig tXLivePushConfig) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setConfig " + tXLivePushConfig + ", " + this);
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
        TXCLog.m29917d(str, "liteav_api setPushListener " + iTXLivePushListener);
        this.mListener = iTXLivePushListener;
    }

    public int startPusher(String str) {
        String str2 = TAG;
        TXCLog.m29917d(str2, "liteav_api startPusher " + this);
        if (TextUtils.isEmpty(str)) {
            String str3 = TAG;
            TXCLog.m29916e(str3, "start push error when url is empty " + this);
            return -1;
        }
        if (!TextUtils.isEmpty(this.mPushUrl) && isPushing()) {
            if (this.mPushUrl.equalsIgnoreCase(str)) {
                String str4 = TAG;
                TXCLog.m29913w(str4, "ignore start push when new url is the same with old url  " + this);
                return -1;
            }
            String str5 = TAG;
            TXCLog.m29913w(str5, " stop old push when new url is not the same with old url  " + this);
            stopPusher();
        }
        TXCLog.m29917d(TAG, "================================================================================================================================================");
        TXCLog.m29917d(TAG, "================================================================================================================================================");
        String str6 = TAG;
        TXCLog.m29917d(str6, "============= startPush pushUrl = " + str + " SDKVersion = " + TXCCommonUtil.getSDKID() + " , " + TXCCommonUtil.getSDKVersionStr() + "=============");
        TXCLog.m29917d(TAG, "================================================================================================================================================");
        TXCLog.m29917d(TAG, "================================================================================================================================================");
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
        TXCLog.m29917d(str, "liteav_api stopPusher " + this);
        stopRecord();
        stopStatusNotify();
        stopDataReportModule();
        stopQosModule();
        stopEncoder();
        this.mNewConfig.f44275I = false;
        stopNetworkModule();
    }

    public void pausePusher() {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api pausePusher " + this);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29530g();
        }
    }

    public void resumePusher() {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api resumePusher " + this);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29527h();
        }
    }

    public boolean isPushing() {
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            return cVar.m29524i();
        }
        return false;
    }

    public void startCameraPreview(TXCloudVideoView tXCloudVideoView) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api startCameraPreview " + tXCloudVideoView + ", " + this);
        setConfig(this.mConfig);
        if (this.mNewConfig.f44272F) {
            TXCLog.m29916e(TAG, "enable pure audio push , so can not start preview!");
            return;
        }
        TXCloudVideoView tXCloudVideoView2 = this.mTXCloudVideoView;
        if (!(tXCloudVideoView2 == tXCloudVideoView || tXCloudVideoView2 == null)) {
            tXCloudVideoView2.removeVideoView();
        }
        this.mTXCloudVideoView = tXCloudVideoView;
        if (this.mCaptureAndEnc == null) {
            this.mCaptureAndEnc = new C12550c(this.mContext);
        }
        this.mCaptureAndEnc.m29584a((AbstractC12414a) this);
        this.mCaptureAndEnc.m29579a((C12550c.AbstractC12563a) this);
        this.mCaptureAndEnc.m29570a(tXCloudVideoView);
        this.mCaptureAndEnc.m29560b(this.mConfig.mBeautyLevel, this.mConfig.mWhiteningLevel, this.mConfig.mRuddyLevel);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
    }

    public void stopCameraPreview(boolean z) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api stopCameraPreview " + z + ", " + this);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29568a(z);
        }
    }

    public void setSurface(Surface surface) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setSurface " + surface);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29585a(surface);
        }
    }

    public void setSurfaceSize(int i, int i2) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setSurfaceSize " + i + C16737c.f52602r + i2);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29593a(i, i2);
        }
    }

    public void switchCamera() {
        TXCLog.m29917d(TAG, "liteav_api switchCamera ");
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29522j();
        }
    }

    public boolean turnOnFlashLight(boolean z) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api turnOnFlashLight " + z);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar == null) {
            return false;
        }
        return cVar.m29555b(z);
    }

    public void setMute(boolean z) {
        TXCStreamUploader tXCStreamUploader;
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setMute " + z);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29539d(z);
        }
        if (this.mConfig.mEnablePureAudioPush && (tXCStreamUploader = this.mStreamUploader) != null) {
            tXCStreamUploader.setAudioMute(z);
        }
    }

    public void onLogRecord(String str) {
        TXCLog.m29917d("User", str);
    }

    public int sendCustomVideoData(byte[] bArr, int i, int i2, int i3) {
        int i4;
        if (this.mCaptureAndEnc == null) {
            return -1000;
        }
        if (i == 3) {
            i4 = 1;
        } else if (i != 5) {
            return -1000;
        } else {
            i4 = 2;
        }
        return this.mCaptureAndEnc.m29566a(bArr, i4, i2, i3);
    }

    public int sendCustomVideoTexture(int i, int i2, int i3) {
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            return cVar.m29550c(i, i2, i3);
        }
        return -1000;
    }

    public void sendCustomPCMData(byte[] bArr) {
        this.mCaptureAndEnc.m29567a(bArr);
    }

    public int getMaxZoom() {
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar == null) {
            return 0;
        }
        return cVar.m29516n();
    }

    public boolean setZoom(int i) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setZoom " + i);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar == null) {
            return false;
        }
        return cVar.m29523i(i);
    }

    public void setFocusPosition(float f, float f2) {
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29595a(f, f2);
        }
    }

    public boolean setMirror(boolean z) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setMirror " + z);
        TXLivePushConfig tXLivePushConfig = this.mConfig;
        if (tXLivePushConfig != null) {
            tXLivePushConfig.setVideoEncoderXMirror(z);
        }
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar == null) {
            return false;
        }
        cVar.m29534e(z);
        return true;
    }

    public void setExposureCompensation(float f) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setExposureCompensation " + f);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29553c(f);
        }
    }

    public void setBGMNofify(OnBGMNotify onBGMNotify) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setBGMNofify " + onBGMNotify);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29571a(onBGMNotify);
        }
    }

    public boolean playBGM(String str) {
        String str2 = TAG;
        TXCLog.m29917d(str2, "liteav_api playBGM " + str);
        return this.mCaptureAndEnc.m29548c(str);
    }

    public boolean stopBGM() {
        TXCLog.m29917d(TAG, "liteav_api stopBGM ");
        return this.mCaptureAndEnc.m29515o();
    }

    public boolean pauseBGM() {
        TXCLog.m29917d(TAG, "liteav_api pauseBGM ");
        return this.mCaptureAndEnc.m29514p();
    }

    public boolean resumeBGM() {
        TXCLog.m29917d(TAG, "liteav_api resumeBGM ");
        return this.mCaptureAndEnc.m29513q();
    }

    public boolean setMicVolume(float f) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setMicVolume " + f);
        return this.mCaptureAndEnc.m29545d(f);
    }

    public boolean setBGMVolume(float f) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setBGMVolume " + f);
        return this.mCaptureAndEnc.m29537e(f);
    }

    public void setBgmPitch(float f) {
        this.mBgmPitch = f;
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29563b(f);
        }
    }

    public int getMusicDuration(String str) {
        return this.mCaptureAndEnc.m29540d(str);
    }

    public void startScreenCapture() {
        TXCLog.m29917d(TAG, "liteav_api startScreenCapture ");
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29520k();
        }
    }

    public void stopScreenCapture() {
        TXCLog.m29917d(TAG, "liteav_api stopScreenCapture ");
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29518l();
        }
    }

    public void setRenderRotation(int i) {
        TXCLog.m29917d(TAG, "liteav_api setRenderRotation ");
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29594a(i);
        }
    }

    public void setVideoProcessListener(VideoCustomProcessListener videoCustomProcessListener) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setVideoProcessListener " + videoCustomProcessListener);
        this.mPreprocessListener = videoCustomProcessListener;
        if (this.mPreprocessListener == null) {
            C12550c cVar = this.mCaptureAndEnc;
            if (cVar != null) {
                cVar.m29573a((AbstractC12896r) null);
                return;
            }
            return;
        }
        C12550c cVar2 = this.mCaptureAndEnc;
        if (cVar2 != null) {
            cVar2.m29573a((AbstractC12896r) this);
        }
    }

    public void setAudioProcessListener(AudioCustomProcessListener audioCustomProcessListener) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setAudioProcessListener " + audioCustomProcessListener);
        this.mAudioProcessListener = audioCustomProcessListener;
    }

    public void snapshot(final ITXSnapshotListener iTXSnapshotListener) {
        C12550c cVar;
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api snapshot " + iTXSnapshotListener);
        if (!this.mSnapshotRunning && iTXSnapshotListener != null && (cVar = this.mCaptureAndEnc) != null) {
            if (cVar != null) {
                this.mSnapshotRunning = true;
                cVar.m29583a(new AbstractC12449n() { // from class: com.tencent.rtmp.TXLivePusher.1
                    @Override // com.tencent.liteav.basic.p363e.AbstractC12449n
                    public void onTakePhotoComplete(Bitmap bitmap) {
                        TXLivePusher.this.postBitmapToMainThread(iTXSnapshotListener, bitmap);
                        TXLivePusher.this.mSnapshotRunning = false;
                        TXLivePusher.this.mMainHandler.removeCallbacks(TXLivePusher.this.mSnapShotTimeOutRunnable);
                    }
                });
                this.mMainHandler.postDelayed(this.mSnapShotTimeOutRunnable, C6676a.f21793f);
                return;
            }
            this.mSnapshotRunning = false;
        }
    }

    public int startRecord(String str) {
        String str2 = TAG;
        TXCLog.m29917d(str2, "liteav_api startRecord " + str);
        if (Build.VERSION.SDK_INT < 18) {
            String str3 = TAG;
            TXCLog.m29916e(str3, "API levl is too low (record need 18, current is" + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (this.mIsRecording) {
            TXCLog.m29913w(TAG, "ignore start record when recording");
            return -1;
        } else {
            C12550c cVar = this.mCaptureAndEnc;
            if (cVar == null || !cVar.m29524i()) {
                TXCLog.m29913w(TAG, "ignore start record when not pushing");
                return -2;
            }
            TXCLog.m29913w(TAG, "start record ");
            this.mIsRecording = true;
            this.mVideoFilePath = str;
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            this.mMP4Muxer = new C12833c(this.mContext, 2);
            this.mStartMuxer = false;
            this.mMP4Muxer.mo28233a(this.mVideoFilePath);
            addAudioTrack();
            TXCDRApi.txReportDAU(this.mContext.getApplicationContext(), C12415a.f42419aH);
            C12550c cVar2 = this.mCaptureAndEnc;
            if (cVar2 != null) {
                cVar2.m29512s();
            }
            return 0;
        }
    }

    public void stopRecord() {
        C12833c cVar;
        TXCLog.m29917d(TAG, "liteav_api stopRecord ");
        if (this.mIsRecording && (cVar = this.mMP4Muxer) != null) {
            int b = cVar.mo28229b();
            TXCLog.m29913w(TAG, "start record ");
            this.mIsRecording = false;
            if (b == 0) {
                final String str = this.mVideoFilePath;
                AsyncTask.execute(new Runnable() { // from class: com.tencent.rtmp.TXLivePusher.3
                    @Override // java.lang.Runnable
                    public void run() {
                        File parentFile = new File(str).getParentFile();
                        String format = new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date(System.currentTimeMillis()));
                        String str2 = parentFile + File.separator + String.format("TXUGCCover_%s.jpg", format);
                        C12462b.m29889a(str, str2);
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
        TXCLog.m29917d(str, "liteav_api setVideoRecordListener " + iTXVideoRecordListener);
        this.mRecordListener = iTXVideoRecordListener;
    }

    public boolean setBeautyFilter(int i, int i2, int i3, int i4) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setBeautyFilter " + i + ", " + i2 + ", " + i3 + ", " + i4);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29562b(i);
            this.mCaptureAndEnc.m29560b(i2, i3, i4);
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
        TXCLog.m29917d(str, "liteav_api setFilter " + bitmap);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29587a(bitmap);
        }
    }

    public void setMotionTmpl(String str) {
        String str2 = TAG;
        TXCLog.m29917d(str2, "liteav_api motionPath " + str);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29569a(str);
        }
    }

    public void setMotionMute(boolean z) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setMotionMute " + z);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29547c(z);
        }
    }

    @TargetApi(18)
    public boolean setGreenScreenFile(String str) {
        String str2 = TAG;
        TXCLog.m29917d(str2, "liteav_api setGreenScreenFile " + str);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            return cVar.m29556b(str);
        }
        return false;
    }

    public void setEyeScaleLevel(int i) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setEyeScaleLevel " + i);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        TXLivePushConfig tXLivePushConfig = this.mConfig;
        if (tXLivePushConfig != null) {
            tXLivePushConfig.setEyeScaleLevel(i);
        }
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29552c(i);
        }
    }

    public void setFaceSlimLevel(int i) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setFaceSlimLevel " + i);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        TXLivePushConfig tXLivePushConfig = this.mConfig;
        if (tXLivePushConfig != null) {
            tXLivePushConfig.setFaceSlimLevel(i);
        }
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29544d(i);
        }
    }

    public void setFaceVLevel(int i) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setFaceVLevel " + i);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29536e(i);
        }
    }

    public void setSpecialRatio(float f) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setSpecialRatio " + f);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29596a(f);
        }
    }

    public void setFaceShortLevel(int i) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setFaceShortLevel " + i);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29532f(i);
        }
    }

    public void setChinLevel(int i) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setChinLevel " + i);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29529g(i);
        }
    }

    public void setNoseSlimLevel(int i) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setNoseSlimLevel " + i);
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29526h(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setVideoQuality(int r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.rtmp.TXLivePusher.setVideoQuality(int, boolean, boolean):void");
    }

    public void setReverb(int i) {
        String str = TAG;
        TXCLog.m29917d(str, "liteav_api setReverb " + i);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29521j(i);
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
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29561b(this.mVoiceKind, this.mVoiceEnvironment);
        }
    }

    @Override // com.tencent.liteav.basic.p362d.AbstractC12414a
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

    @Override // com.tencent.liteav.AbstractC12896r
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

    @Override // com.tencent.liteav.AbstractC12896r
    public void onTextureDestoryed() {
        VideoCustomProcessListener videoCustomProcessListener = this.mPreprocessListener;
        if (videoCustomProcessListener != null) {
            videoCustomProcessListener.onTextureDestoryed();
        }
    }

    @Override // com.tencent.liteav.qos.AbstractC12895a
    public int onGetEncoderRealBitrate() {
        return TXCStatus.m29906d(this.mID, 4002);
    }

    @Override // com.tencent.liteav.qos.AbstractC12895a
    public int onGetQueueInputSize() {
        int i;
        int d = TXCStatus.m29906d(this.mID, 7002);
        if (this.mNewConfig.f44275I) {
            i = TXCStatus.m29906d(this.mID, 7001);
        } else {
            i = TXCStatus.m29906d(this.mID, 4002);
        }
        return d + i;
    }

    @Override // com.tencent.liteav.qos.AbstractC12895a
    public int onGetQueueOutputSize() {
        if (this.mStreamUploader == null) {
            return 0;
        }
        return TXCStatus.m29906d(this.mID, 7004) + TXCStatus.m29906d(this.mID, 7003);
    }

    @Override // com.tencent.liteav.qos.AbstractC12895a
    public int onGetVideoQueueCurrentCount() {
        return TXCStatus.m29906d(this.mID, 7005);
    }

    @Override // com.tencent.liteav.qos.AbstractC12895a
    public int onGetVideoDropCount() {
        return TXCStatus.m29906d(this.mID, 7007);
    }

    @Override // com.tencent.liteav.qos.AbstractC12895a
    public void onEncoderParamsChanged(int i, int i2, int i3) {
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29592a(i, i2, i3);
        }
        if (!(i2 == 0 || i3 == 0)) {
            C12751h hVar = this.mNewConfig;
            hVar.f44281a = i2;
            hVar.f44282b = i3;
        }
        if (i != 0) {
            this.mNewConfig.f44283c = i;
            String str = this.mPushUrl;
            int i4 = C12415a.f42398N;
            TXCDRApi.reportEvent40003(str, i4, "Qos Result", "mode:" + this.mNewConfig.f44286f + " bitrate:" + i + " videosize:" + this.mNewConfig.f44281a + " * " + this.mNewConfig.f44282b);
        }
    }

    @Override // com.tencent.liteav.qos.AbstractC12895a
    public void onEnableDropStatusChanged(boolean z) {
        TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
        if (tXCStreamUploader != null) {
            tXCStreamUploader.setDropEanble(z);
        }
    }

    @Override // com.tencent.liteav.C12550c.AbstractC12563a
    public void onEncAudio(byte[] bArr, long j, int i, int i2) {
        C12833c cVar;
        TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
        if (!(tXCStreamUploader == null || bArr == null)) {
            tXCStreamUploader.pushAAC(bArr, j);
        }
        if (this.mIsRecording && (cVar = this.mMP4Muxer) != null && this.mStartMuxer && bArr != null) {
            cVar.mo28230a(bArr, 0, bArr.length, j * 1000, 0);
        }
    }

    @Override // com.tencent.liteav.C12550c.AbstractC12563a
    public void onEncVideo(C12455b bVar) {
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
                        if (next.f45669ts > bVar.pts) {
                            break;
                        }
                        if (next.msg.length <= 10240) {
                            i2 = next.msg.length;
                        }
                        i += i2 + 5;
                    }
                    if (i != 0) {
                        byte[] bArr = new byte[i + bVar.nalData.length];
                        byte[] bArr2 = new byte[5];
                        Iterator<MsgInfo> it3 = this.mMsgArray.iterator();
                        int i3 = 0;
                        int i4 = 0;
                        while (it3.hasNext()) {
                            MsgInfo next2 = it3.next();
                            if (next2.f45669ts > bVar.pts) {
                                break;
                            }
                            i3++;
                            int length = next2.msg.length <= 10240 ? next2.msg.length : 10240;
                            int i5 = length + 1;
                            bArr2[0] = (byte) ((i5 >> 24) & 255);
                            bArr2[1] = (byte) ((i5 >> 16) & 255);
                            bArr2[2] = (byte) ((i5 >> 8) & 255);
                            bArr2[3] = (byte) (i5 & 255);
                            bArr2[4] = 6;
                            System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
                            int length2 = i4 + bArr2.length;
                            System.arraycopy(next2.msg, 0, bArr, length2, length);
                            i4 = length2 + length;
                        }
                        long j = bVar.pts;
                        for (int i6 = 0; i6 < i3; i6++) {
                            this.mMsgArray.remove(0);
                        }
                        System.arraycopy(bVar.nalData, 0, bArr, i4, bVar.nalData.length);
                        bVar.nalData = bArr;
                    }
                }
            }
            this.mStreamUploader.pushNAL(bVar);
        }
        if (this.mIsRecording && this.mMP4Muxer != null && bVar != null && bVar.nalData != null) {
            byte[] transferAvccToAnnexb = transferAvccToAnnexb(bVar.nalData);
            if (this.mStartMuxer) {
                recordVideoData(bVar, transferAvccToAnnexb);
            } else if (bVar.nalType == 0) {
                MediaFormat a = C12462b.m29884a(transferAvccToAnnexb, this.mCaptureAndEnc.m29564b(), this.mCaptureAndEnc.m29554c());
                if (a != null) {
                    this.mMP4Muxer.mo28234a(a);
                    this.mMP4Muxer.mo28237a();
                    this.mStartMuxer = true;
                    this.mRecordStartTime = 0L;
                }
                recordVideoData(bVar, transferAvccToAnnexb);
            }
        }
    }

    @Override // com.tencent.liteav.C12550c.AbstractC12563a
    public void onRecordRawPcm(byte[] bArr, long j, int i, int i2, int i3, boolean z) {
        AudioCustomProcessListener audioCustomProcessListener = this.mAudioProcessListener;
        if (audioCustomProcessListener != null) {
            audioCustomProcessListener.onRecordRawPcmData(bArr, j, i, i2, i3, z);
        }
    }

    @Override // com.tencent.liteav.C12550c.AbstractC12563a
    public void onRecordPcm(byte[] bArr, long j, int i, int i2, int i3) {
        AudioCustomProcessListener audioCustomProcessListener = this.mAudioProcessListener;
        if (audioCustomProcessListener != null) {
            audioCustomProcessListener.onRecordPcmData(bArr, j, i, i2, i3);
        }
    }

    @Override // com.tencent.liteav.C12550c.AbstractC12563a
    public void onEncVideoFormat(MediaFormat mediaFormat) {
        C12833c cVar;
        if (this.mIsRecording && (cVar = this.mMP4Muxer) != null) {
            cVar.mo28234a(mediaFormat);
            if (!this.mStartMuxer) {
                this.mMP4Muxer.mo28237a();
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
                TXCLog.m29913w(TXLivePusher.TAG, "record complete fail");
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
                TXCLog.m29913w(TXLivePusher.TAG, "record complete success");
            }
        });
    }

    @TargetApi(16)
    private void addAudioTrack() {
        MediaFormat a = C12462b.m29894a(TXCAudioUGCRecorder.getInstance().getSampleRate(), TXCAudioUGCRecorder.getInstance().getChannels(), 2);
        C12833c cVar = this.mMP4Muxer;
        if (cVar != null) {
            cVar.mo28228b(a);
        }
    }

    private void recordVideoData(C12455b bVar, byte[] bArr) {
        int i;
        if (this.mRecordStartTime == 0) {
            this.mRecordStartTime = bVar.pts;
        }
        final long j = bVar.pts - this.mRecordStartTime;
        if (bVar.info == null) {
            i = bVar.nalType == 0 ? 1 : 0;
        } else {
            i = bVar.info.flags;
        }
        this.mMP4Muxer.mo28226b(bArr, 0, bArr.length, bVar.pts * 1000, i);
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
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.setID(format);
        }
        C12579d dVar = this.mDataReport;
        if (dVar != null) {
            dVar.m29375d(format);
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
            }, C6676a.f21793f);
        }
    }

    private void stopStatusNotify() {
        this.mNotifyStatus = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void statusNotify() {
        int[] a = C12462b.m29896a();
        String str = (a[0] / 10) + "/" + (a[1] / 10) + "%";
        int d = TXCStatus.m29906d(this.mID, 7004);
        int d2 = TXCStatus.m29906d(this.mID, 7003);
        int d3 = TXCStatus.m29906d(this.mID, 7002);
        int d4 = TXCStatus.m29906d(this.mID, 7001);
        int d5 = TXCStatus.m29906d(this.mID, 7007);
        int d6 = TXCStatus.m29906d(this.mID, 7005);
        int d7 = TXCStatus.m29906d(this.mID, 7006);
        String c = TXCStatus.m29907c(this.mID, 7012);
        double e = TXCStatus.m29905e(this.mID, OpenAuthTask.f5401c);
        int d8 = TXCStatus.m29906d(this.mID, 4003);
        Bundle bundle = new Bundle();
        bundle.putInt("NET_SPEED", d2 + d);
        bundle.putInt("VIDEO_FPS", (int) e);
        if (e < 1.0d) {
            e = 15.0d;
        }
        double d9 = ((d8 * 10) / ((int) e)) / 10.0f;
        Double.isNaN(d9);
        bundle.putInt(TXLiveConstants.NET_STATUS_VIDEO_GOP, (int) (d9 + 0.5d));
        bundle.putInt("DROP_SIZE", d5);
        bundle.putInt("VIDEO_BITRATE", d4);
        bundle.putInt("AUDIO_BITRATE", d3);
        bundle.putInt("CODEC_CACHE", d7);
        bundle.putInt("CACHE_SIZE", d6);
        bundle.putCharSequence("SERVER_IP", c);
        bundle.putCharSequence("CPU_USAGE", str);
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            bundle.putString(TXLiveConstants.NET_STATUS_AUDIO_INFO, cVar.m29546d());
            bundle.putInt("VIDEO_WIDTH", this.mCaptureAndEnc.m29564b());
            bundle.putInt("VIDEO_HEIGHT", this.mCaptureAndEnc.m29554c());
        }
        TXCloudVideoView tXCloudVideoView = this.mTXCloudVideoView;
        if (tXCloudVideoView != null) {
            tXCloudVideoView.setLogText(bundle, null, 0);
        }
        ITXLivePushListener iTXLivePushListener = this.mListener;
        if (iTXLivePushListener != null) {
            iTXLivePushListener.onNetStatus(bundle);
        }
        C12579d dVar = this.mDataReport;
        if (dVar != null) {
            dVar.m29374e();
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
            }, C6676a.f21793f);
        }
    }

    private void startNetworkModule() {
        C12550c cVar;
        C12886l lVar = new C12886l();
        lVar.f44901d = C12333b.m30458a().m30443d();
        lVar.f44902e = C12333b.m30458a().m30441e();
        lVar.f44898a = 0;
        lVar.f44900c = 20;
        lVar.f44899b = 0;
        lVar.f44903f = 3;
        int i = 1;
        lVar.f44907j = true;
        lVar.f44909l = true;
        lVar.f44908k = false;
        lVar.f44905h = 40;
        lVar.f44906i = 5000;
        lVar.f44910m = this.mNewConfig.f44275I;
        lVar.f44911n = this.mNewConfig.f44276J;
        lVar.f44912o = getQuicMode(this.mVideoQuality);
        this.mStreamUploader = new TXCStreamUploader(this.mContext, lVar);
        this.mStreamUploader.setID(this.mID);
        if ((this.mNewConfig.f44277K & 1) != 0) {
            TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
            if (tXCStreamUploader != null) {
                tXCStreamUploader.setAudioInfo(this.mNewConfig.f44297q, this.mNewConfig.f44298r);
            }
        } else {
            TXCStreamUploader tXCStreamUploader2 = this.mStreamUploader;
            if (tXCStreamUploader2 != null) {
                tXCStreamUploader2.setAudioInfo(this.mNewConfig.f44297q, 1);
            }
        }
        this.mStreamUploader.setNotifyListener(this);
        if (this.mConfig.mEnablePureAudioPush && (cVar = this.mCaptureAndEnc) != null) {
            this.mStreamUploader.setAudioMute(cVar.m29517m());
        }
        this.mPushUrl = this.mStreamUploader.start(this.mPushUrl, this.mNewConfig.f44273G, this.mNewConfig.f44274H);
        if (this.mNewConfig.f44272F) {
            this.mStreamUploader.setMode(1);
        }
        if (this.mNewConfig.f44275I) {
            int i2 = this.mNewConfig.f44295o;
            int i3 = this.mNewConfig.f44296p;
            if (i2 < 5) {
                i2 = 5;
            }
            if (i3 <= 1) {
                i = i3;
            }
            this.mStreamUploader.setRetryInterval(i);
            this.mStreamUploader.setRetryTimes(i2);
            this.mStreamUploader.setVideoDropParams(false, this.mNewConfig.f44288h, 1000);
        } else {
            this.mStreamUploader.setRetryInterval(this.mNewConfig.f44296p);
            this.mStreamUploader.setRetryTimes(this.mNewConfig.f44295o);
            this.mStreamUploader.setVideoDropParams(true, 40, 3000);
        }
        this.mStreamUploader.setSendStrategy(this.mNewConfig.f44275I, this.mNewConfig.f44276J);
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
        this.mQos.setAutoAdjustBitrate(this.mNewConfig.f44287g);
        this.mQos.setAutoAdjustStrategy(this.mNewConfig.f44286f);
        this.mQos.setDefaultVideoResolution(this.mNewConfig.f44291k);
        this.mQos.setVideoEncBitrate(this.mNewConfig.f44285e, this.mNewConfig.f44284d, this.mNewConfig.f44283c);
        if (this.mNewConfig.f44287g) {
            this.mQos.start(C6676a.f21793f);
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
        this.mDataReport = new C12579d(this.mContext);
        this.mDataReport.m29375d(this.mID);
        this.mDataReport.m29386a(this.mNewConfig.f44283c);
        this.mDataReport.m29381b(this.mNewConfig.f44297q);
        this.mDataReport.m29385a(this.mNewConfig.f44281a, this.mNewConfig.f44282b);
        this.mDataReport.m29384a(this.mPushUrl);
        this.mDataReport.m29387a();
    }

    private void stopDataReportModule() {
        C12579d dVar = this.mDataReport;
        if (dVar != null) {
            dVar.m29382b();
            this.mDataReport = null;
        }
    }

    private void startEncoder() {
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.setID(this.mID);
            this.mCaptureAndEnc.m29579a((C12550c.AbstractC12563a) this);
            this.mCaptureAndEnc.m29561b(this.mVoiceKind, this.mVoiceEnvironment);
            this.mCaptureAndEnc.m29563b(this.mBgmPitch);
            this.mCaptureAndEnc.m29538e();
        }
    }

    private void stopEncoder() {
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29579a((C12550c.AbstractC12563a) null);
            this.mCaptureAndEnc.m29533f();
            this.mCaptureAndEnc.m29579a((C12550c.AbstractC12563a) null);
        }
    }

    private void transferConfig(TXLivePushConfig tXLivePushConfig) {
        C12751h hVar = this.mNewConfig;
        hVar.f44283c = tXLivePushConfig.mVideoBitrate;
        hVar.f44285e = tXLivePushConfig.mMinVideoBitrate;
        hVar.f44284d = tXLivePushConfig.mMaxVideoBitrate;
        hVar.f44286f = tXLivePushConfig.mAutoAdjustStrategy;
        hVar.f44287g = tXLivePushConfig.mAutoAdjustBitrate;
        hVar.f44288h = tXLivePushConfig.mVideoFPS;
        hVar.f44289i = tXLivePushConfig.mVideoEncodeGop;
        hVar.f44290j = tXLivePushConfig.mHardwareAccel;
        hVar.f44291k = tXLivePushConfig.mVideoResolution;
        hVar.f44294n = tXLivePushConfig.mEnableVideoHardEncoderMainProfile;
        hVar.f44297q = tXLivePushConfig.mAudioSample;
        hVar.f44298r = tXLivePushConfig.mAudioChannels;
        hVar.f44299s = tXLivePushConfig.mEnableAec;
        hVar.f44303w = tXLivePushConfig.mPauseFlag;
        hVar.f44302v = tXLivePushConfig.mPauseFps;
        hVar.f44300t = tXLivePushConfig.mPauseImg;
        hVar.f44301u = tXLivePushConfig.mPauseTime;
        hVar.f44272F = tXLivePushConfig.mEnablePureAudioPush;
        hVar.f44270D = tXLivePushConfig.mTouchFocus;
        hVar.f44271E = tXLivePushConfig.mEnableZoom;
        hVar.f44304x = tXLivePushConfig.mWatermark;
        hVar.f44305y = tXLivePushConfig.mWatermarkX;
        hVar.f44306z = tXLivePushConfig.mWatermarkY;
        hVar.f44267A = tXLivePushConfig.mWatermarkXF;
        hVar.f44268B = tXLivePushConfig.mWatermarkYF;
        hVar.f44269C = tXLivePushConfig.mWatermarkWidth;
        hVar.f44292l = tXLivePushConfig.mHomeOrientation;
        hVar.f44273G = tXLivePushConfig.mEnableNearestIP;
        hVar.f44274H = tXLivePushConfig.mRtmpChannelType;
        hVar.f44295o = tXLivePushConfig.mConnectRetryCount;
        hVar.f44296p = tXLivePushConfig.mConnectRetryInterval;
        hVar.f44293m = tXLivePushConfig.mFrontCamera;
        hVar.f44277K = tXLivePushConfig.mCustomModeType;
        hVar.f44278L = tXLivePushConfig.mVideoEncoderXMirror;
        hVar.f44279M = tXLivePushConfig.mEnableHighResolutionCapture;
        hVar.f44280N = tXLivePushConfig.mEnableScreenCaptureAutoRotate;
        hVar.m28467a();
    }

    private void applyConfig() {
        C12550c cVar = this.mCaptureAndEnc;
        if (cVar != null) {
            cVar.m29574a(this.mNewConfig);
            int i = 1;
            if (this.mCaptureAndEnc.m29524i()) {
                if (this.mStreamUploader != null) {
                    if (this.mNewConfig.f44275I) {
                        int i2 = this.mNewConfig.f44295o;
                        int i3 = this.mNewConfig.f44296p;
                        if (i2 < 5) {
                            i2 = 5;
                        }
                        if (i3 <= 1) {
                            i = i3;
                        }
                        this.mStreamUploader.setRetryInterval(i);
                        this.mStreamUploader.setRetryTimes(i2);
                        this.mStreamUploader.setVideoDropParams(false, this.mNewConfig.f44288h, 1000);
                    } else {
                        this.mStreamUploader.setRetryInterval(this.mNewConfig.f44296p);
                        this.mStreamUploader.setRetryTimes(this.mNewConfig.f44295o);
                        this.mStreamUploader.setVideoDropParams(true, 40, 3000);
                    }
                    this.mStreamUploader.setSendStrategy(this.mNewConfig.f44275I, this.mNewConfig.f44276J);
                }
                TXCQoS tXCQoS = this.mQos;
                if (tXCQoS != null) {
                    tXCQoS.stop();
                    this.mQos.setAutoAdjustBitrate(this.mNewConfig.f44287g);
                    this.mQos.setAutoAdjustStrategy(this.mNewConfig.f44286f);
                    this.mQos.setDefaultVideoResolution(this.mNewConfig.f44291k);
                    this.mQos.setVideoEncBitrate(this.mNewConfig.f44285e, this.mNewConfig.f44284d, this.mNewConfig.f44283c);
                    if (this.mNewConfig.f44287g) {
                        this.mQos.start(C6676a.f21793f);
                    }
                }
            } else if ((this.mNewConfig.f44277K & 1) != 0) {
                TXCStreamUploader tXCStreamUploader = this.mStreamUploader;
                if (tXCStreamUploader != null) {
                    tXCStreamUploader.setAudioInfo(this.mNewConfig.f44297q, this.mNewConfig.f44298r);
                }
            } else {
                TXCStreamUploader tXCStreamUploader2 = this.mStreamUploader;
                if (tXCStreamUploader2 != null) {
                    tXCStreamUploader2.setAudioInfo(this.mNewConfig.f44297q, 1);
                }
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
                                                        case TXLiveConstants.PUSH_WARNING_SERVER_DISCONNECT /* 3004 */:
                                                            i2 = TXLiveConstants.PUSH_WARNING_SERVER_DISCONNECT;
                                                            break;
                                                        case 3005:
                                                            i2 = 3005;
                                                            break;
                                                        default:
                                                            String str = TAG;
                                                            TXCLog.m29913w(str, "unhandled event : " + i);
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
                msgInfo.f45669ts = TXCTimeUtil.getTimeTick();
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
                msgInfo.f45669ts = TXCTimeUtil.getTimeTick();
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
        bArr2[length + bArr.length] = C19592n.f60139a;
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
                j = C12451b.m29990a().m29981a("QUICMode", "Live");
                break;
            case 2:
                j = C12451b.m29990a().m29981a("QUICMode", "Live");
                break;
            case 3:
                j = C12451b.m29990a().m29981a("QUICMode", "Live");
                break;
            case 4:
                j = C12451b.m29990a().m29981a("QUICMode", "LinkMain");
                break;
            case 5:
                j = C12451b.m29990a().m29981a("QUICMode", "LinkSub");
                break;
            case 6:
                j = C12451b.m29990a().m29981a("QUICMode", "RTC");
                break;
            default:
                return 0;
        }
        return (int) j;
    }
}
