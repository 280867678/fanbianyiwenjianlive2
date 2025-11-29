package com.tencent.ugc;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.AudioRecord;
import android.media.MediaFormat;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.C12778j;
import com.tencent.liteav.audio.AbstractC12335d;
import com.tencent.liteav.audio.AbstractC12336e;
import com.tencent.liteav.audio.TXCAudioUGCRecorder;
import com.tencent.liteav.audio.TXCUGCBGMPlayer;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p361c.C12410e;
import com.tencent.liteav.basic.p361c.C12412f;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.AbstractC12448m;
import com.tencent.liteav.basic.p363e.AbstractC12449n;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.beauty.AbstractC12548e;
import com.tencent.liteav.beauty.C12542d;
import com.tencent.liteav.capturer.C12576a;
import com.tencent.liteav.muxer.C12833c;
import com.tencent.liteav.renderer.TXCGLSurfaceView;
import com.tencent.liteav.videoediter.ffmpeg.C13007b;
import com.tencent.liteav.videoediter.p386a.RunnableC12993c;
import com.tencent.liteav.videoencoder.AbstractC13034d;
import com.tencent.liteav.videoencoder.C13025b;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import com.tencent.rtmp.TXLog;
import com.tencent.rtmp.p392ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;
import com.tencent.ugc.TXUGCPartsManager;
import com.tencent.ugc.TXVideoEditConstants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes5.dex */
public class TXUGCRecord implements AbstractC12335d, AbstractC12414a, AbstractC12448m, AbstractC12548e, AbstractC13034d, TXUGCPartsManager.IPartsManagerListener {
    private static final int DEFAULT_CHANNEL = 1;
    public static float ENCODE_SPEED_FAST = 1.25f;
    public static float ENCODE_SPEED_FASTEST = 2.0f;
    public static float ENCODE_SPEED_SLOW = 0.8f;
    public static float ENCODE_SPEED_SLOWEST = 0.5f;
    private static final String OUTPUT_DIR_NAME = "TXUGC";
    private static final String OUTPUT_TEMP_DIR_NAME = "TXUGCParts";
    private static final String OUTPUT_VIDEO_COVER_NAME = "TXUGCCover.jpg";
    private static final String OUTPUT_VIDEO_NAME = "TXUGCRecord.mp4";
    public static float PLAY_SPEED_FAST = 0.8f;
    public static float PLAY_SPEED_FASTEST = 0.5f;
    public static float PLAY_SPEED_SLOW = 1.25f;
    public static float PLAY_SPEED_SLOWEST = 2.0f;
    private static final int STATE_NO_PERMISSION = -1;
    private static final int STATE_RECORDING = 1;
    private static final int STATE_RECORD_INIT = 1;
    private static final int STATE_RECORD_PAUSE = 3;
    private static final int STATE_RECORD_RECORDING = 2;
    private static final int STATE_SUCCESS = 0;
    private static final String TAG = "TXUGCRecord";
    private static TXUGCRecord instance;
    private long mBGMEndTime;
    private String mBGMPath;
    private boolean mBGMPlayStop;
    private long mBGMStartTime;
    private CopyOnWriteArrayList<Long> mBgmPartBytesList;
    private Context mContext;
    private int mCropHeight;
    private int mCropWidth;
    private long mCurrentRecordDuration;
    private VideoCustomProcessListener mCustomProcessListener;
    private int mDisplayType;
    private Handler mMainHandler;
    private int mMaxDuration;
    private int mMinDuration;
    private int mRecordRetCode;
    private TXCloudVideoView mTXCloudVideoView;
    private C13007b mTXFFQuickJoiner;
    private TXUGCPartsManager mTXUGCPartsManager;
    private TXVideoEditConstants.TXRect mTxWaterMarkRect;
    private boolean mUseSWEncoder;
    private TXRecordCommon.ITXVideoRecordListener mVideoRecordListener;
    private TXCGLSurfaceView mVideoView;
    private Bitmap mWatermarkBitmap;
    private volatile int mRecordState = 1;
    private int mFps = 20;
    private int mGop = 3;
    private long mRecordStartTime = 0;
    private boolean mStartMuxer = false;
    private boolean mRecording = false;
    private boolean needCompose = false;
    private String mSaveDir = null;
    private String mVideoFileCurTempPath = null;
    private String mVideoFilePath = null;
    private String mVideoFileTempDir = null;
    private String mCoverCurTempPath = null;
    private String mCoverPath = null;
    private int mVideoWidth = 0;
    private int mVideoHeight = 0;
    private int mCameraResolution = 5;
    private boolean mStartPreview = false;
    private boolean mCapturing = false;
    private C12778j mConfig = new C12778j();
    private C12576a mCameraCapture = null;
    private C12542d mVideoPreprocessor = null;
    private C13025b mVideoEncoder = null;
    private C12833c mMP4Muxer = null;
    private RunnableC12993c mTXMultiMediaComposer = null;
    private int mRenderRotationReadyChange = -1;
    private int mCameraOrientationReadyChange = -1;
    private int mRenderMode = 0;
    private boolean isReachedMaxDuration = false;
    private AbstractC12336e mBGMNotifyProxy = null;
    private TXRecordCommon.ITXBGMNotify mBGMNotify = null;
    private boolean mBGMDeletePart = false;
    private int mRecordSpeed = 2;
    private boolean mInitCompelete = false;
    private boolean mSnapshotRunning = false;
    private int mVoiceKind = -1;
    private int mVoiceEnvironment = -1;
    private float mSpecialRadio = 0.5f;
    private boolean mSmartLicenseSupport = true;
    private RunnableC13348a mTouchFocusRunnable = new RunnableC13348a();

    /* loaded from: classes5.dex */
    public interface VideoCustomProcessListener {
        void onDetectFacePoints(float[] fArr);

        int onTextureCustomProcess(int i, int i2, int i3);

        void onTextureDestroyed();
    }

    @Override // com.tencent.liteav.beauty.AbstractC12548e
    public void didProcessFrame(byte[] bArr, int i, int i2, int i3, long j) {
    }

    @Override // com.tencent.liteav.basic.p362d.AbstractC12414a
    public void onNotifyEvent(int i, Bundle bundle) {
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordPcmData(byte[] bArr, long j, int i, int i2, int i3) {
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordRawPcmData(byte[] bArr, long j, int i, int i2, int i3, boolean z) {
    }

    public static synchronized TXUGCRecord getInstance(Context context) {
        TXUGCRecord tXUGCRecord;
        synchronized (TXUGCRecord.class) {
            if (instance == null) {
                instance = new TXUGCRecord(context);
            }
            tXUGCRecord = instance;
        }
        return tXUGCRecord;
    }

    protected TXUGCRecord(Context context) {
        this.mUseSWEncoder = false;
        TXCLog.init();
        if (context != null) {
            this.mContext = context.getApplicationContext();
            this.mMainHandler = new Handler(this.mContext.getMainLooper());
            this.mTXUGCPartsManager = new TXUGCPartsManager();
            this.mBgmPartBytesList = new CopyOnWriteArrayList<>();
            C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        }
        this.mUseSWEncoder = C12462b.m29873g();
        initFileAndFolder();
    }

    private void initFileAndFolder() {
        this.mSaveDir = getDefaultDir();
        this.mVideoFilePath = this.mSaveDir + File.separator + OUTPUT_VIDEO_NAME;
        this.mCoverPath = this.mSaveDir + File.separator + OUTPUT_VIDEO_COVER_NAME;
        this.mVideoFileTempDir = this.mSaveDir + File.separator + OUTPUT_TEMP_DIR_NAME;
        File file = new File(this.mVideoFileTempDir);
        if (!file.exists()) {
            file.mkdir();
        }
        this.mVideoFileCurTempPath = this.mVideoFileTempDir + File.separator + String.format("temp_TXUGC_%s.mp4", getTimeString());
        File file2 = new File(this.mVideoFilePath);
        if (file2.exists()) {
            file2.delete();
        }
    }

    public void setVideoRecordListener(TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener) {
        this.mVideoRecordListener = iTXVideoRecordListener;
    }

    @Override // com.tencent.ugc.TXUGCPartsManager.IPartsManagerListener
    public void onDeleteLastPart() {
        if (this.mBgmPartBytesList.size() != 0) {
            CopyOnWriteArrayList<Long> copyOnWriteArrayList = this.mBgmPartBytesList;
            copyOnWriteArrayList.remove(copyOnWriteArrayList.size() - 1);
            this.mBGMDeletePart = true;
        }
    }

    @Override // com.tencent.ugc.TXUGCPartsManager.IPartsManagerListener
    public void onDeleteAllParts() {
        this.mBgmPartBytesList.clear();
        this.mBGMDeletePart = false;
    }

    /* renamed from: com.tencent.ugc.TXUGCRecord$a */
    /* loaded from: classes5.dex */
    private class RunnableC13348a implements Runnable {

        /* renamed from: b */
        private float f46632b;

        /* renamed from: c */
        private float f46633c;

        private RunnableC13348a() {
        }

        /* renamed from: a */
        public void m26415a(float f, float f2) {
            this.f46632b = f;
            this.f46633c = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TXUGCRecord.this.mTXCloudVideoView != null) {
                if (TXUGCRecord.this.mCameraCapture != null && TXUGCRecord.this.mConfig.f44389f) {
                    TXUGCRecord.this.mCameraCapture.m29407a(this.f46632b / TXUGCRecord.this.mTXCloudVideoView.getWidth(), this.f46633c / TXUGCRecord.this.mTXCloudVideoView.getHeight());
                }
                if (TXUGCRecord.this.mConfig.f44389f) {
                    TXUGCRecord.this.mTXCloudVideoView.onTouchFocus((int) this.f46632b, (int) this.f46633c);
                }
            }
        }
    }

    public int startCameraSimplePreview(TXRecordCommon.TXUGCSimpleConfig tXUGCSimpleConfig, TXCloudVideoView tXCloudVideoView) {
        if (tXCloudVideoView == null || tXUGCSimpleConfig == null) {
            TXCLog.m29916e(TAG, "startCameraPreview: invalid param");
            return -1;
        }
        this.mConfig.f44404u = tXUGCSimpleConfig.needEdit;
        this.mConfig.f44384a = tXUGCSimpleConfig.videoQuality;
        this.mConfig.f44398o = tXUGCSimpleConfig.isFront;
        this.mConfig.f44389f = tXUGCSimpleConfig.touchFocus;
        this.mMinDuration = tXUGCSimpleConfig.minDuration;
        this.mMaxDuration = tXUGCSimpleConfig.maxDuration;
        startCameraPreviewInternal(tXCloudVideoView, this.mConfig);
        return 0;
    }

    public int startCameraCustomPreview(TXRecordCommon.TXUGCCustomConfig tXUGCCustomConfig, TXCloudVideoView tXCloudVideoView) {
        this.mConfig.f44404u = tXUGCCustomConfig.needEdit;
        if (tXCloudVideoView == null || tXUGCCustomConfig == null) {
            TXCLog.m29916e(TAG, "startCameraPreview: invalid param");
            return -1;
        }
        this.mConfig.f44384a = -1;
        if (tXUGCCustomConfig.videoBitrate < 600) {
            tXUGCCustomConfig.videoBitrate = 600;
        }
        if (tXUGCCustomConfig.needEdit) {
            this.mConfig.f44387d = 10000;
        } else {
            this.mConfig.f44387d = tXUGCCustomConfig.videoBitrate;
        }
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42479bi, this.mConfig.f44387d, "");
        if (tXUGCCustomConfig.videoFps < 15) {
            tXUGCCustomConfig.videoFps = 15;
        } else if (tXUGCCustomConfig.videoFps > 30) {
            tXUGCCustomConfig.videoFps = 30;
        }
        this.mConfig.f44386c = tXUGCCustomConfig.videoFps;
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42480bj, this.mConfig.f44386c, "");
        if (tXUGCCustomConfig.videoGop < 1) {
            tXUGCCustomConfig.videoGop = 1;
        } else if (tXUGCCustomConfig.videoGop > 10) {
            tXUGCCustomConfig.videoGop = 10;
        }
        if (tXUGCCustomConfig.needEdit) {
            this.mConfig.f44388e = 0;
        } else {
            this.mConfig.f44388e = tXUGCCustomConfig.videoGop;
        }
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42481bk, this.mConfig.f44388e, "");
        if (tXUGCCustomConfig.audioSampleRate == 8000 || tXUGCCustomConfig.audioSampleRate == 16000 || tXUGCCustomConfig.audioSampleRate == 32000 || tXUGCCustomConfig.audioSampleRate == 44100 || tXUGCCustomConfig.audioSampleRate == 48000) {
            this.mConfig.f44403t = tXUGCCustomConfig.audioSampleRate;
        } else {
            this.mConfig.f44403t = TXRecordCommon.AUDIO_SAMPLERATE_48000;
        }
        this.mConfig.f44385b = tXUGCCustomConfig.videoResolution;
        this.mConfig.f44398o = tXUGCCustomConfig.isFront;
        this.mConfig.f44389f = tXUGCCustomConfig.touchFocus;
        this.mConfig.f44400q = tXUGCCustomConfig.enableHighResolutionCapture;
        this.mMinDuration = tXUGCCustomConfig.minDuration;
        this.mMaxDuration = tXUGCCustomConfig.maxDuration;
        this.mConfig.f44404u = tXUGCCustomConfig.needEdit;
        startCameraPreviewInternal(tXCloudVideoView, this.mConfig);
        return 0;
    }

    public void setVideoResolution(int i) {
        if (this.mRecordState != 1) {
            TXCLog.m29916e(TAG, "setVideoResolution err, state not init");
        } else if (this.mTXCloudVideoView == null) {
            TXCLog.m29916e(TAG, "setVideoResolution, mTXCloudVideoView is null");
        } else if (this.mConfig.f44385b == i) {
            TXCLog.m29915i(TAG, "setVideoResolution, resolution not change");
        } else {
            C12778j jVar = this.mConfig;
            jVar.f44384a = -1;
            jVar.f44385b = i;
            stopCameraPreview();
            startCameraPreviewInternal(this.mTXCloudVideoView, this.mConfig);
        }
    }

    public void setVideoBitrate(int i) {
        if (this.mRecordState != 1) {
            TXCLog.m29916e(TAG, "setVideoBitrate err, state not init");
            return;
        }
        C12778j jVar = this.mConfig;
        jVar.f44384a = -1;
        jVar.f44387d = i;
    }

    public void stopCameraPreview() {
        try {
            TXCLog.m29915i(TAG, "ugcRecord, stopCameraPreview");
            synchronized (this) {
                this.mCapturing = false;
                if (this.mCameraCapture != null) {
                    this.mCameraCapture.m29402b();
                }
            }
            if (this.mVideoView != null) {
                this.mVideoView.m28013b(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (TXUGCRecord.this.mVideoPreprocessor != null) {
                            TXUGCRecord.this.mVideoPreprocessor.m29635a();
                        }
                    }
                });
                this.mVideoView.m28012b(false);
                this.mVideoView = null;
            }
            if (this.mCustomProcessListener != null) {
                this.mCustomProcessListener.onTextureDestroyed();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TXUGCPartsManager getPartsManager() {
        return this.mTXUGCPartsManager;
    }

    public void setMute(boolean z) {
        TXCAudioUGCRecorder.getInstance().setMute(z);
    }

    public int startRecord() {
        if (Build.VERSION.SDK_INT < 18) {
            TXCLog.m29916e(TAG, "API level is too low (record need 18, current is " + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (this.mRecording) {
            TXCLog.m29916e(TAG, "startRecord: there is existing uncompleted record task");
            return -1;
        } else {
            try {
                TXCDRApi.initCrashReport(this.mContext);
                this.mCoverCurTempPath = this.mCoverPath;
                File file = new File(this.mCoverPath);
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return startRecordInternal();
        }
    }

    public int startRecord(String str, String str2) {
        if (Build.VERSION.SDK_INT < 18) {
            TXCLog.m29916e(TAG, "API level is too low (record need 18, current is " + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (this.mRecording) {
            TXCLog.m29916e(TAG, "startRecord: there is existing uncompleted record task");
            return -1;
        } else if (TextUtils.isEmpty(str)) {
            TXCLog.m29916e(TAG, "startRecord: init videoRecord failed, videoFilePath is empty");
            return -2;
        } else {
            this.mVideoFilePath = str;
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            String defaultDir = getDefaultDir();
            this.mVideoFileTempDir = defaultDir + File.separator + OUTPUT_TEMP_DIR_NAME;
            File file2 = new File(this.mVideoFileTempDir);
            if (!file2.exists()) {
                file2.mkdir();
            }
            this.mVideoFileCurTempPath = this.mVideoFileTempDir + File.separator + String.format("temp_TXUGC_%s.mp4", getTimeString());
            this.mCoverPath = str2;
            this.mCoverCurTempPath = str2;
            return startRecordInternal();
        }
    }

    public int startRecord(String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT < 18) {
            TXCLog.m29916e(TAG, "API level is too low (record need 18, current is " + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (this.mRecording) {
            TXCLog.m29916e(TAG, "startRecord: there is existing uncompleted record task");
            return -1;
        } else if (TextUtils.isEmpty(str)) {
            TXCLog.m29916e(TAG, "startRecord: init videoRecord failed, videoFilePath is empty");
            return -2;
        } else {
            this.mVideoFilePath = str;
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            if (!TextUtils.isEmpty(str2)) {
                this.mVideoFileTempDir = str2;
            } else {
                String defaultDir = getDefaultDir();
                this.mVideoFileTempDir = defaultDir + File.separator + OUTPUT_TEMP_DIR_NAME;
            }
            File file2 = new File(this.mVideoFileTempDir);
            if (!file2.exists()) {
                file2.mkdir();
            }
            this.mVideoFileCurTempPath = this.mVideoFileTempDir + File.separator + String.format("temp_TXUGC_%s.mp4", getTimeString());
            this.mCoverPath = str3;
            this.mCoverCurTempPath = str3;
            return startRecordInternal();
        }
    }

    private int startRecordInternal() {
        if (!this.mInitCompelete) {
            TXCLog.m29915i(TAG, "startRecordInternal, mInitCompelete = " + this.mInitCompelete);
            return -4;
        } else if (!checkLicenseMatch()) {
            return -5;
        } else {
            TXCAudioUGCRecorder.getInstance().setAECType(TXEAudioDef.TXE_AEC_NONE, this.mContext);
            TXCAudioUGCRecorder.getInstance().setListener(this);
            TXCAudioUGCRecorder.getInstance().setChannels(1);
            TXCAudioUGCRecorder.getInstance().setSampleRate(this.mConfig.f44403t);
            TXCAudioUGCRecorder.getInstance().startRecord(this.mContext);
            int i = this.mRecordSpeed;
            if (i == 0) {
                TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_SLOWEST);
            } else if (i == 1) {
                TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_SLOW);
            } else if (i == 2) {
                TXCAudioUGCRecorder.getInstance().setSpeedRate(1.0f);
            } else if (i == 3) {
                TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_FAST);
            } else if (i == 4) {
                TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_FASTEST);
            }
            if (this.mVideoEncoder != null) {
                this.mVideoWidth = 0;
                this.mVideoHeight = 0;
            }
            this.mUseSWEncoder = this.mConfig.f44390g < 1280 && this.mConfig.f44391h < 1280;
            if (this.mMP4Muxer == null) {
                this.mMP4Muxer = new C12833c(this.mContext, this.mUseSWEncoder ? 0 : 2);
            }
            TXCLog.m29915i(TAG, "startRecord");
            this.mMP4Muxer.mo28236a(this.mRecordSpeed);
            this.mMP4Muxer.mo28233a(this.mVideoFileCurTempPath);
            addAudioTrack();
            TXCDRApi.txReportDAU(this.mContext.getApplicationContext(), C12415a.f42458au);
            this.mRecordState = 2;
            this.mRecording = true;
            this.mRecordStartTime = 0L;
            if (this.mBGMDeletePart) {
                TXCAudioUGCRecorder.getInstance().clearCache();
            }
            TXCAudioUGCRecorder.getInstance().resume();
            return 0;
        }
    }

    public int stopRecord() {
        TXCLog.m29915i(TAG, "stopRecord called, mRecording = " + this.mRecording + ", needCompose = " + this.needCompose);
        if (this.mRecording) {
            this.needCompose = true;
            return stopRecordForClip();
        }
        int composeRecord = composeRecord();
        if (composeRecord == 0) {
            return 0;
        }
        callbackRecordFail(composeRecord);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int composeRecord() {
        if (this.mTXFFQuickJoiner == null) {
            this.mTXFFQuickJoiner = new C13007b();
        }
        this.mTXFFQuickJoiner.m27490a(new C13007b.AbstractC13012a() { // from class: com.tencent.ugc.TXUGCRecord.7
            @Override // com.tencent.liteav.videoediter.ffmpeg.C13007b.AbstractC13012a
            /* renamed from: a */
            public void mo26398a(C13007b bVar, int i, String str) {
                if (i == 0) {
                    TXUGCRecord.this.callbackRecordSuccess();
                } else if (i == 1) {
                    TXUGCRecord.this.callbackRecordFail(-7);
                    TXLog.m27375e(TXUGCRecord.TAG, "composeRecord, quick joiner result cancel");
                } else if (i == -1) {
                    TXUGCRecord.this.callbackRecordFail(-8);
                    TXLog.m27375e(TXUGCRecord.TAG, "composeRecord, quick joiner result verify fail");
                } else if (i == -2) {
                    TXUGCRecord.this.callbackRecordFail(-9);
                    TXLog.m27375e(TXUGCRecord.TAG, "composeRecord, quick joiner result err");
                }
                bVar.m27490a((C13007b.AbstractC13012a) null);
                bVar.m27480c();
                bVar.m27478d();
                TXUGCRecord.this.mTXFFQuickJoiner = null;
                TXUGCRecord.this.mRecordState = 1;
            }

            @Override // com.tencent.liteav.videoediter.ffmpeg.C13007b.AbstractC13012a
            /* renamed from: a */
            public void mo26399a(C13007b bVar, float f) {
                TXCLog.m29915i(TXUGCRecord.TAG, "joiner progress " + f);
            }
        });
        if (this.mTXFFQuickJoiner.m27483a(this.mTXUGCPartsManager.getPartsPathList()) != 0) {
            TXLog.m27375e(TAG, "composeRecord, quick joiner set src path err");
            return -4;
        } else if (this.mTXFFQuickJoiner.m27484a(this.mVideoFilePath) != 0) {
            TXLog.m27375e(TAG, "composeRecord, quick joiner set dst path err, mVideoFilePath = " + this.mVideoFilePath);
            return -5;
        } else if (this.mTXFFQuickJoiner.m27482b() == 0) {
            return 0;
        } else {
            TXLog.m27375e(TAG, "composeRecord, quick joiner start fail");
            return -6;
        }
    }

    public void release() {
        TXCAudioUGCRecorder.getInstance().stopRecord();
        TXCAudioUGCRecorder.getInstance().setChangerType(-1, -1);
        TXCAudioUGCRecorder.getInstance().setReverbType(0);
        this.mTXCloudVideoView = null;
        this.mRecordState = 1;
        this.mRenderMode = 0;
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29622a((AbstractC12548e) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int stopRecordForClip() {
        int i;
        if (!this.mRecording) {
            TXCLog.m29916e(TAG, "stopRecordForClip: there is no existing uncompleted record task");
            return -2;
        }
        this.mRecording = false;
        TXCAudioUGCRecorder.getInstance().pause();
        C13025b bVar = this.mVideoEncoder;
        if (bVar != null) {
            bVar.m27417b();
        }
        this.mStartMuxer = false;
        stopEncoder(this.mVideoEncoder);
        this.mVideoEncoder = null;
        synchronized (this) {
            if (this.mMP4Muxer != null) {
                i = this.mMP4Muxer.mo28229b();
                this.mMP4Muxer = null;
            } else {
                i = 0;
            }
        }
        File file = new File(this.mVideoFileCurTempPath);
        if (i != 0) {
            if (file.exists()) {
                asyncDeleteFile(this.mVideoFileCurTempPath);
                this.mVideoFileCurTempPath = null;
            }
            TXCLog.m29916e(TAG, "stopRecordForClip, maybe mMP4Muxer not write data");
            if (!TextUtils.isEmpty(this.mBGMPath)) {
                this.mBGMDeletePart = true;
            }
            if (!this.needCompose && !this.isReachedMaxDuration) {
                return -3;
            }
        }
        if (TextUtils.isEmpty(this.mVideoFileCurTempPath) || !file.exists() || file.length() == 0) {
            TXCLog.m29916e(TAG, "stopRecordForClip, file err ---> path = " + this.mVideoFileCurTempPath);
            if (!TextUtils.isEmpty(this.mBGMPath)) {
                this.mBGMDeletePart = true;
            }
            if (!this.needCompose && !this.isReachedMaxDuration) {
                return -3;
            }
        } else {
            TXCLog.m29915i(TAG, "stopRecordForClip, tempVideoFile exist, path = " + this.mVideoFileCurTempPath + ", length = " + file.length());
            PartInfo partInfo = new PartInfo();
            partInfo.setPath(this.mVideoFileCurTempPath);
            partInfo.setDuration(this.mCurrentRecordDuration);
            this.mTXUGCPartsManager.addClipInfo(partInfo);
            if (!TextUtils.isEmpty(this.mBGMPath)) {
                long curPosition = TXCUGCBGMPlayer.getInstance().getCurPosition() - TXCAudioUGCRecorder.getInstance().getPcmCacheLen();
                TXCLog.m29915i(TAG, "stopRecordForClip, bgmCurProgress = " + curPosition + ", bgm player position = " + TXCUGCBGMPlayer.getInstance().getCurPosition() + ", record bgm cache = " + TXCAudioUGCRecorder.getInstance().getPcmCacheLen());
                this.mBgmPartBytesList.add(Long.valueOf(curPosition));
                this.mBGMDeletePart = false;
            }
            callbackEvent(1, null);
        }
        String str = this.mCoverCurTempPath;
        if (!TextUtils.isEmpty(str)) {
            this.mCoverCurTempPath = null;
        }
        asyncGenCoverAndDetermineCompose(str);
        return 0;
    }

    private void asyncGenCoverAndDetermineCompose(final String str) {
        AsyncTask.execute(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!TextUtils.isEmpty(TXUGCRecord.this.mVideoFileCurTempPath) && !TextUtils.isEmpty(str)) {
                        C12462b.m29889a(TXUGCRecord.this.mVideoFileCurTempPath, str);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                TXUGCRecord.this.mMainHandler.post(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TXCLog.m29915i(TXUGCRecord.TAG, "stopRecordForClip, isReachedMaxDuration = " + TXUGCRecord.this.isReachedMaxDuration + ", needCompose = " + TXUGCRecord.this.needCompose);
                        if (TXUGCRecord.this.isReachedMaxDuration) {
                            TXUGCRecord.this.mRecordRetCode = 2;
                            int composeRecord = TXUGCRecord.this.composeRecord();
                            if (composeRecord != 0) {
                                TXUGCRecord.this.callbackRecordFail(composeRecord);
                            }
                        } else if (TXUGCRecord.this.needCompose) {
                            TXUGCRecord.this.mRecordRetCode = 0;
                            TXUGCRecord.this.needCompose = false;
                            int composeRecord2 = TXUGCRecord.this.composeRecord();
                            if (composeRecord2 != 0) {
                                TXUGCRecord.this.callbackRecordFail(composeRecord2);
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackRecordFail(int i) {
        TXRecordCommon.TXRecordResult tXRecordResult = new TXRecordCommon.TXRecordResult();
        tXRecordResult.retCode = i;
        tXRecordResult.descMsg = "record video failed";
        TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener = this.mVideoRecordListener;
        if (iTXVideoRecordListener != null) {
            iTXVideoRecordListener.onRecordComplete(tXRecordResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackRecordSuccess() {
        TXRecordCommon.TXRecordResult tXRecordResult = new TXRecordCommon.TXRecordResult();
        if (this.mTXUGCPartsManager.getDuration() < this.mMinDuration) {
            this.mRecordRetCode = 1;
        }
        tXRecordResult.retCode = this.mRecordRetCode;
        tXRecordResult.descMsg = "record success";
        tXRecordResult.videoPath = this.mVideoFilePath;
        tXRecordResult.coverPath = this.mCoverPath;
        TXRecordCommon.ITXVideoRecordListener iTXVideoRecordListener = this.mVideoRecordListener;
        if (iTXVideoRecordListener != null) {
            iTXVideoRecordListener.onRecordComplete(tXRecordResult);
        }
    }

    private String getDefaultDir() {
        if ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) {
            String str = Environment.getExternalStorageDirectory() + File.separator + OUTPUT_DIR_NAME;
            File file = new File(str);
            if (!file.exists()) {
                file.mkdir();
            }
            return str;
        }
        File filesDir = this.mContext.getFilesDir();
        if (filesDir != null) {
            return filesDir.getPath();
        }
        return null;
    }

    private String getTimeString() {
        return new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date(System.currentTimeMillis()));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.tencent.ugc.TXUGCRecord$9] */
    private void asyncDeleteFile(final String str) {
        if (str != null && !str.isEmpty()) {
            try {
                new AsyncTask() { // from class: com.tencent.ugc.TXUGCRecord.9
                    @Override // android.os.AsyncTask
                    protected Object doInBackground(Object[] objArr) {
                        File file = new File(str);
                        if (!file.isFile() || !file.exists()) {
                            return null;
                        }
                        file.delete();
                        return null;
                    }
                }.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Object[0]);
            } catch (Exception e) {
                TXCLog.m29917d(TAG, "asyncDeleteFile, exception = " + e);
            }
        }
    }

    public int pauseRecord() {
        if (!this.mRecording) {
            TXCLog.m29916e(TAG, "pauseRecord: there is no existing uncompleted record task");
            return -2;
        }
        TXCLog.m29915i(TAG, "pauseRecord called");
        this.mRecordState = 3;
        return stopRecordForClip();
    }

    public int resumeRecord() {
        if (this.mRecording) {
            TXCLog.m29916e(TAG, "resumeRecord: there is existing uncompleted record task");
            return -1;
        }
        TXCLog.m29915i(TAG, "resumeRecord called");
        this.mVideoFileCurTempPath = this.mVideoFileTempDir + File.separator + String.format("temp_TXUGC_%s.mp4", getTimeString());
        int startRecordInternal = startRecordInternal();
        callbackEvent(2, null);
        return startRecordInternal;
    }

    private void changeRecordSpeed() {
        int i = this.mRecordSpeed;
        if (i == 0) {
            TXCUGCBGMPlayer.getInstance().setSpeedRate(PLAY_SPEED_SLOWEST);
            TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_SLOWEST);
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42482bl, this.mRecordSpeed, "SLOWEST");
        } else if (i == 1) {
            TXCUGCBGMPlayer.getInstance().setSpeedRate(PLAY_SPEED_SLOW);
            TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_SLOW);
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42482bl, this.mRecordSpeed, "SLOW");
        } else if (i == 2) {
            TXCUGCBGMPlayer.getInstance().setSpeedRate(1.0f);
            TXCAudioUGCRecorder.getInstance().setSpeedRate(1.0f);
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42482bl, this.mRecordSpeed, "NORMAL");
        } else if (i == 3) {
            TXCUGCBGMPlayer.getInstance().setSpeedRate(PLAY_SPEED_FAST);
            TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_FAST);
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42482bl, this.mRecordSpeed, "FAST");
        } else if (i == 4) {
            TXCUGCBGMPlayer.getInstance().setSpeedRate(PLAY_SPEED_FASTEST);
            TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_FASTEST);
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42472bb);
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42482bl, this.mRecordSpeed, "FASTEST");
        }
    }

    public boolean setMicVolume(float f) {
        TXCAudioUGCRecorder.getInstance().setVolume(f);
        return true;
    }

    public boolean switchCamera(final boolean z) {
        this.mConfig.f44398o = z;
        TXCGLSurfaceView tXCGLSurfaceView = this.mVideoView;
        if (tXCGLSurfaceView == null) {
            return true;
        }
        tXCGLSurfaceView.m28013b(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.10
            @Override // java.lang.Runnable
            public void run() {
                if (TXUGCRecord.this.mCameraCapture != null) {
                    TXUGCRecord.this.mCameraCapture.m29402b();
                    TXUGCRecord.this.mVideoView.mo28017a(false);
                    TXUGCRecord.this.mCameraCapture.m29404a(TXUGCRecord.this.mVideoView.getSurfaceTexture());
                    if (TXUGCRecord.this.mCameraCapture.m29397c(z) == 0) {
                        TXUGCRecord.this.mCapturing = true;
                    } else {
                        TXUGCRecord.this.mCapturing = false;
                        TXUGCRecord.this.callbackEvent(3, null);
                    }
                    TXUGCRecord.this.mVideoView.mo28027a(TXUGCRecord.this.mConfig.f44386c);
                }
                TXUGCRecord tXUGCRecord = TXUGCRecord.this;
                tXUGCRecord.setWatermark(tXUGCRecord.mWatermarkBitmap, TXUGCRecord.this.mTxWaterMarkRect);
            }
        });
        return true;
    }

    public void setAspectRatio(int i) {
        this.mDisplayType = i;
        if (i == 0) {
            this.mCropWidth = this.mConfig.f44390g;
            this.mCropHeight = this.mConfig.f44391h;
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42474bd);
        } else if (i == 1) {
            this.mCropHeight = (((int) ((this.mConfig.f44390g * 4.0f) / 3.0f)) / 16) * 16;
            this.mCropWidth = this.mConfig.f44390g;
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42473bc);
        } else if (i == 2) {
            this.mCropHeight = this.mConfig.f44390g;
            this.mCropWidth = this.mConfig.f44390g;
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42472bb);
        }
    }

    private boolean checkLicenseMatch() {
        int a = C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        if (a != 0) {
            TXCLog.m29916e(TAG, "checkLicenseMatch, checkErrCode = " + a);
            return false;
        } else if (C12410e.m30122a().m30103c() != 2 || this.mSmartLicenseSupport) {
            return true;
        } else {
            TXCLog.m29916e(TAG, "checkLicenseMatch, called UnSupported method!");
            return true;
        }
    }

    private boolean isSmartLicense() {
        C12410e.m30122a().m30114a((C12412f) null, this.mContext);
        if (C12410e.m30122a().m30103c() == -1) {
            TXCLog.m29915i(TAG, "isSmartLicense, license type is = " + C12410e.m30122a().m30103c());
            this.mSmartLicenseSupport = false;
        } else if (C12410e.m30122a().m30103c() == 2) {
            return true;
        }
        return false;
    }

    public void snapshot(final TXRecordCommon.ITXSnapshotListener iTXSnapshotListener) {
        if (checkLicenseMatch() && !this.mSnapshotRunning && iTXSnapshotListener != null) {
            this.mSnapshotRunning = true;
            TXCGLSurfaceView tXCGLSurfaceView = this.mVideoView;
            if (tXCGLSurfaceView != null) {
                tXCGLSurfaceView.m28024a(new AbstractC12449n() { // from class: com.tencent.ugc.TXUGCRecord.11
                    @Override // com.tencent.liteav.basic.p363e.AbstractC12449n
                    public void onTakePhotoComplete(Bitmap bitmap) {
                        iTXSnapshotListener.onSnapshot(bitmap);
                    }
                });
            }
            this.mSnapshotRunning = false;
        }
    }

    public void setRecordSpeed(int i) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setRecordSpeed is not supported in UGC_Smart license");
            return;
        }
        this.mRecordSpeed = i;
        if (!TextUtils.isEmpty(this.mBGMPath)) {
            changeRecordSpeed();
        }
    }

    public void setVideoProcessListener(VideoCustomProcessListener videoCustomProcessListener) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setVideoProcessListener is not supported in UGC_Smart license");
        } else {
            this.mCustomProcessListener = videoCustomProcessListener;
        }
    }

    public void setReverb(int i) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setReverb is not supported in UGC_Smart license");
            return;
        }
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42485bo, i, "");
        TXCAudioUGCRecorder.getInstance().setReverbType(i);
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42463az);
    }

    public void setVoiceChangerType(int i) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setVoiceChangerType is not supported in UGC_Smart license");
            return;
        }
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
            default:
                this.mVoiceKind = -1;
                this.mVoiceEnvironment = -1;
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
        }
        TXCDRApi.txReportDAU(this.mContext, C12415a.f42484bn, i, "");
        TXCAudioUGCRecorder.getInstance().setChangerType(this.mVoiceKind, this.mVoiceEnvironment);
    }

    public int setBGM(String str) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBGM is not supported in UGC_Smart license");
            return -1;
        } else if (TextUtils.isEmpty(str)) {
            TXCLog.m29916e(TAG, "setBGM, path is empty");
            stopBGM();
            TXCUGCBGMPlayer.getInstance().setOnPlayListener(null);
            return 0;
        } else {
            this.mBGMPath = str;
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42483bm);
            if (this.mBGMNotifyProxy == null) {
                this.mBGMNotifyProxy = new AbstractC12336e() { // from class: com.tencent.ugc.TXUGCRecord.12
                    @Override // com.tencent.liteav.audio.AbstractC12336e
                    /* renamed from: a */
                    public void mo26418a() {
                        TXUGCRecord.this.mBGMPlayStop = false;
                        if (TXUGCRecord.this.mBGMNotify != null) {
                            TXUGCRecord.this.mBGMNotify.onBGMStart();
                        }
                    }

                    @Override // com.tencent.liteav.audio.AbstractC12336e
                    /* renamed from: a */
                    public void mo26417a(int i) {
                        if (TXUGCRecord.this.mBGMNotify != null) {
                            TXUGCRecord.this.mBGMNotify.onBGMComplete(0);
                        }
                        TXUGCRecord.this.mMainHandler.post(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.12.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (TXUGCRecord.this.mRecording) {
                                    TXCUGCBGMPlayer.getInstance().stopPlay();
                                    TXCUGCBGMPlayer.getInstance().playFromTime(TXUGCRecord.this.mBGMStartTime, TXUGCRecord.this.mBGMEndTime);
                                    TXCUGCBGMPlayer.getInstance().startPlay(TXUGCRecord.this.mBGMPath);
                                }
                            }
                        });
                    }

                    @Override // com.tencent.liteav.audio.AbstractC12336e
                    /* renamed from: a */
                    public void mo26416a(long j, long j2) {
                        if (TXUGCRecord.this.mBGMNotify != null) {
                            TXUGCRecord.this.mBGMNotify.onBGMProgress(j, j2);
                        }
                    }
                };
            }
            TXCUGCBGMPlayer.getInstance().setOnPlayListener(this.mBGMNotifyProxy);
            return (int) TXCUGCBGMPlayer.getDurationMS(str);
        }
    }

    public void setBGMNofify(TXRecordCommon.ITXBGMNotify iTXBGMNotify) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBGMNofify is not supported in UGC_Smart license");
        } else if (iTXBGMNotify == null) {
            this.mBGMNotify = null;
        } else {
            this.mBGMNotify = iTXBGMNotify;
        }
    }

    public boolean playBGMFromTime(int i, int i2) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "playBGMFromTime is not supported in UGC_Smart license");
            return false;
        } else if (TextUtils.isEmpty(this.mBGMPath)) {
            TXCLog.m29916e(TAG, "playBGMFromTime, path is empty");
            return false;
        } else if (i < 0 || i2 < 0) {
            TXCLog.m29916e(TAG, "playBGMFromTime, time is negative number");
            return false;
        } else if (i >= i2) {
            TXCLog.m29916e(TAG, "playBGMFromTime, start time is bigger than end time");
            return false;
        } else {
            long j = i;
            this.mBGMStartTime = j;
            long j2 = i2;
            this.mBGMEndTime = j2;
            this.mBGMDeletePart = false;
            this.mTXUGCPartsManager.setPartsManagerObserver(this);
            changeRecordSpeed();
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42412aA);
            if (TXCAudioUGCRecorder.getInstance().isRecording()) {
                TXCAudioUGCRecorder.getInstance().enableBGMRecord(true);
                TXCAudioUGCRecorder.getInstance().setChannels(1);
                TXCAudioUGCRecorder.getInstance().startRecord(this.mContext);
            }
            TXCUGCBGMPlayer.getInstance().playFromTime(j, j2);
            TXCUGCBGMPlayer.getInstance().startPlay(this.mBGMPath);
            return true;
        }
    }

    public boolean stopBGM() {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "stopBGM is not supported in UGC_Smart license");
            return false;
        }
        this.mBGMPath = null;
        this.mTXUGCPartsManager.removePartsManagerObserver(this);
        TXCUGCBGMPlayer.getInstance().stopPlay();
        TXCAudioUGCRecorder.getInstance().enableBGMRecord(false);
        TXCUGCBGMPlayer.getInstance().setOnPlayListener(null);
        return true;
    }

    public boolean pauseBGM() {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "pauseBGM is not supported in UGC_Smart license");
            return false;
        }
        TXCUGCBGMPlayer.getInstance().pause();
        return true;
    }

    public boolean resumeBGM() {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "resumeBGM is not supported in UGC_Smart license");
            return false;
        } else if (TextUtils.isEmpty(this.mBGMPath)) {
            TXCLog.m29916e(TAG, "resumeBGM, mBGMPath is empty");
            return false;
        } else {
            changeRecordSpeed();
            if (this.mBGMDeletePart) {
                long j = 0;
                if (this.mBgmPartBytesList.size() > 0) {
                    CopyOnWriteArrayList<Long> copyOnWriteArrayList = this.mBgmPartBytesList;
                    j = copyOnWriteArrayList.get(copyOnWriteArrayList.size() - 1).longValue();
                }
                TXCLog.m29915i(TAG, "resumeBGM, curBGMBytesProgress = " + j);
                if (this.mBGMPlayStop) {
                    TXCUGCBGMPlayer.getInstance().startPlay(this.mBGMPath);
                }
                TXCUGCBGMPlayer.getInstance().seekBytes(j);
                TXCAudioUGCRecorder.getInstance().clearCache();
            }
            TXCUGCBGMPlayer.getInstance().resume();
            return true;
        }
    }

    public boolean seekBGM(int i, int i2) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "seekBGM is not supported in UGC_Smart license");
            return false;
        }
        TXCUGCBGMPlayer.getInstance().playFromTime(i, i2);
        return true;
    }

    public boolean setBGMVolume(float f) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setBGMVolume is not supported in UGC_Smart license");
            return false;
        }
        TXCUGCBGMPlayer.getInstance().setVolume(f);
        return true;
    }

    public int getMusicDuration(String str) {
        if (!isSmartLicense()) {
            return (int) TXCUGCBGMPlayer.getDurationMS(str);
        }
        TXCLog.m29916e(TAG, "getMusicDuration is not supported in UGC_Smart license");
        return 0;
    }

    public void setWatermark(Bitmap bitmap, TXVideoEditConstants.TXRect tXRect) {
        if (isSmartLicense()) {
            TXCLog.m29916e(TAG, "setWatermark is not supported in UGC_Smart license");
            return;
        }
        C12542d dVar = this.mVideoPreprocessor;
        if (!(dVar == null || bitmap == null || tXRect == null)) {
            dVar.m29627a(bitmap, tXRect.f46636x, tXRect.f46637y, tXRect.width);
        }
        this.mWatermarkBitmap = bitmap;
        this.mTxWaterMarkRect = tXRect;
    }

    public void setMotionTmpl(String str) {
        C12542d dVar;
        if (C12410e.m30122a().m30103c() >= 4 && (dVar = this.mVideoPreprocessor) != null) {
            dVar.m29620a(str);
        }
    }

    public void setMotionMute(boolean z) {
        C12542d dVar;
        if (C12410e.m30122a().m30103c() >= 4 && (dVar = this.mVideoPreprocessor) != null) {
            dVar.m29611b(z);
        }
    }

    @TargetApi(18)
    public void setGreenScreenFile(String str, boolean z) {
        if (Build.VERSION.SDK_INT >= 18) {
            if (C12410e.m30122a().m30103c() != 5) {
                TXCLog.m29916e(TAG, "setGreenScreenFile is only supported in EnterprisePro license");
                return;
            }
            C12542d dVar = this.mVideoPreprocessor;
            if (dVar != null) {
                dVar.m29619a(str, z);
            }
        }
    }

    public void setFaceVLevel(int i) {
        if (C12410e.m30122a().m30103c() != 5) {
            TXCLog.m29916e(TAG, "setFaceVLevel is only supported in EnterprisePro license");
            return;
        }
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29604i(i);
        }
    }

    public void setFaceShortLevel(int i) {
        if (C12410e.m30122a().m30103c() != 5) {
            TXCLog.m29916e(TAG, "setFaceShortLevel is only supported in EnterprisePro license");
            return;
        }
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29603j(i);
        }
    }

    public void setChinLevel(int i) {
        if (C12410e.m30122a().m30103c() != 5) {
            TXCLog.m29916e(TAG, "setChinLevel is only supported in EnterprisePro license");
            return;
        }
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29602k(i);
        }
    }

    public void setNoseSlimLevel(int i) {
        if (C12410e.m30122a().m30103c() != 5) {
            TXCLog.m29916e(TAG, "setNoseSlimLevel is only supported in EnterprisePro license");
            return;
        }
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29601l(i);
        }
    }

    public void setEyeScaleLevel(float f) {
        if (C12410e.m30122a().m30103c() != 5) {
            TXCLog.m29916e(TAG, "setEyeScaleLevel is only supported in EnterprisePro license");
            return;
        }
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29606g((int) f);
        }
    }

    public void setFaceScaleLevel(float f) {
        if (C12410e.m30122a().m30103c() != 5) {
            TXCLog.m29916e(TAG, "setFaceScaleLevel is only supported in EnterprisePro license");
            return;
        }
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29605h((int) f);
        }
    }

    public void setBeautyStyle(int i) {
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29612b(i);
        }
    }

    public void setBeautyDepth(int i, int i2, int i3, int i4) {
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29612b(i);
            this.mVideoPreprocessor.m29610c(i2);
            this.mVideoPreprocessor.m29609d(i3);
            this.mVideoPreprocessor.m29608e(i4);
        }
    }

    public void setFilter(Bitmap bitmap) {
        setFilter(bitmap, this.mSpecialRadio, null, 0.0f, 1.0f);
    }

    public void setFilter(Bitmap bitmap, float f, Bitmap bitmap2, float f2, float f3) {
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29633a(f3, bitmap, f, bitmap2, f2);
        }
    }

    public void setSpecialRatio(float f) {
        this.mSpecialRadio = f;
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29634a(f);
        }
    }

    private void setSharpenLevel(int i) {
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29607f(i);
        }
    }

    public boolean toggleTorch(boolean z) {
        C12576a aVar = this.mCameraCapture;
        if (aVar == null) {
            return true;
        }
        aVar.m29403a(z);
        return true;
    }

    public int getMaxZoom() {
        return this.mCameraCapture.m29409a();
    }

    public boolean setZoom(int i) {
        C12576a aVar = this.mCameraCapture;
        if (aVar != null) {
            return aVar.m29398c(i);
        }
        return false;
    }

    public void setFocusPosition(float f, float f2) {
        this.mTouchFocusRunnable.m26415a(f, f2);
        this.mMainHandler.postDelayed(this.mTouchFocusRunnable, 100L);
    }

    public void setVideoRenderMode(int i) {
        if (i == 1) {
            this.mRenderMode = 1;
        } else {
            this.mRenderMode = 0;
        }
    }

    private int startCameraPreviewInternal(TXCloudVideoView tXCloudVideoView, C12778j jVar) {
        TXCLog.m29915i(TAG, "ugcRecord, startCameraPreviewInternal");
        this.mStartPreview = true;
        TXCloudVideoView tXCloudVideoView2 = this.mTXCloudVideoView;
        if (tXCloudVideoView2 != null) {
            tXCloudVideoView2.removeVideoView();
            this.mTXCloudVideoView.removeFocusIndicatorView();
        }
        this.mTXCloudVideoView = tXCloudVideoView;
        initConfig();
        calcVideoEncInfo();
        initModules();
        this.mInitCompelete = false;
        this.mVideoView.setRendMode(this.mRenderMode);
        this.mVideoView.setSurfaceTextureListener(this);
        return 0;
    }

    public void setHomeOrientation(int i) {
        this.mCameraOrientationReadyChange = i;
        resetRotation();
    }

    public void setRenderRotation(int i) {
        this.mRenderRotationReadyChange = i;
        resetRotation();
    }

    private void resetRotation() {
        TXCGLSurfaceView tXCGLSurfaceView = this.mVideoView;
        if (tXCGLSurfaceView != null) {
            tXCGLSurfaceView.m28013b(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.13
                @Override // java.lang.Runnable
                public void run() {
                    if (TXUGCRecord.this.mRenderRotationReadyChange != -1) {
                        TXUGCRecord.this.mConfig.f44402s = TXUGCRecord.this.mRenderRotationReadyChange;
                        TXUGCRecord.this.mRenderRotationReadyChange = -1;
                    }
                    if (TXUGCRecord.this.mCameraOrientationReadyChange != -1) {
                        TXUGCRecord.this.mConfig.f44401r = TXUGCRecord.this.mCameraOrientationReadyChange;
                        TXUGCRecord.this.mCameraCapture.m29395d(TXUGCRecord.this.mConfig.f44401r);
                        TXUGCRecord.this.mCameraOrientationReadyChange = -1;
                    }
                }
            });
            return;
        }
        C12778j jVar = this.mConfig;
        jVar.f44402s = this.mRenderRotationReadyChange;
        jVar.f44401r = this.mCameraOrientationReadyChange;
    }

    @TargetApi(16)
    private void addAudioTrack() {
        MediaFormat a = C12462b.m29894a(TXCAudioUGCRecorder.getInstance().getSampleRate(), TXCAudioUGCRecorder.getInstance().getChannels(), 2);
        C12833c cVar = this.mMP4Muxer;
        if (cVar != null) {
            cVar.mo28228b(a);
        }
    }

    private void initModules() {
        this.mVideoView = this.mTXCloudVideoView.getGLSurfaceView();
        if (this.mVideoView == null) {
            this.mVideoView = new TXCGLSurfaceView(this.mTXCloudVideoView.getContext());
            this.mTXCloudVideoView.addVideoView(this.mVideoView);
        }
        if (this.mCameraCapture == null) {
            this.mCameraCapture = new C12576a();
        }
        this.mCameraCapture.m29405a(this.mConfig.f44400q ? 7 : this.mCameraResolution);
        this.mCameraCapture.m29401b(this.mConfig.f44386c);
        if (this.mVideoPreprocessor == null) {
            this.mVideoPreprocessor = new C12542d(this.mContext, true);
        }
        this.mVideoPreprocessor.m29622a((AbstractC12548e) this);
        this.mVideoEncoder = null;
    }

    private boolean startCapture(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            TXCLog.m29915i(TAG, "startCapture, mCapturing = " + this.mCapturing + ", mCameraCapture = " + this.mCameraCapture);
            if (surfaceTexture == null || this.mCapturing) {
                return false;
            }
            this.mCameraCapture.m29404a(surfaceTexture);
            this.mCameraCapture.m29401b(this.mConfig.f44386c);
            this.mCameraCapture.m29400b(this.mConfig.f44389f);
            TXCLog.m29915i(TAG, "startCapture, setHomeOriention = " + this.mConfig.f44401r);
            this.mCameraCapture.m29395d(this.mConfig.f44401r);
            if (this.mCameraCapture.m29397c(this.mConfig.f44398o) == 0) {
                this.mCapturing = true;
                if (this.mVideoView != null) {
                    this.mVideoView.setFPS(this.mConfig.f44386c);
                    this.mVideoView.setSurfaceTextureListener(this);
                    this.mVideoView.setNotifyListener(this);
                    this.mVideoView.mo28027a(this.mConfig.f44386c);
                }
                return true;
            }
            this.mCapturing = false;
            TXLog.m27375e(TAG, "startCapture fail!");
            onRecordError();
            return false;
        }
    }

    private void stopEncoder(final C13025b bVar) {
        TXCGLSurfaceView tXCGLSurfaceView = this.mVideoView;
        if (tXCGLSurfaceView != null) {
            tXCGLSurfaceView.m28013b(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.14
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bVar != null) {
                            bVar.m27436a();
                            bVar.m27421a((AbstractC13034d) null);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private void startEncoder(int i, int i2) {
        TXCLog.m29915i(TAG, "New encode size width = " + i + " height = " + i2 + ", mVideoView = " + this.mVideoView);
        stopEncoder(this.mVideoEncoder);
        this.mVideoEncoder = null;
        EGLContext eglGetCurrentContext = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
        tXSVideoEncoderParam.width = i;
        tXSVideoEncoderParam.height = i2;
        tXSVideoEncoderParam.fps = this.mConfig.f44386c;
        tXSVideoEncoderParam.fullIFrame = this.mConfig.f44404u;
        tXSVideoEncoderParam.glContext = eglGetCurrentContext;
        tXSVideoEncoderParam.annexb = true;
        tXSVideoEncoderParam.appendSpsPps = false;
        if (this.mUseSWEncoder) {
            this.mVideoEncoder = new C13025b(2);
            tXSVideoEncoderParam.encoderMode = 1;
            tXSVideoEncoderParam.encoderProfile = 3;
        } else {
            this.mVideoEncoder = new C13025b(1);
            tXSVideoEncoderParam.encoderMode = 3;
            tXSVideoEncoderParam.encoderProfile = 1;
        }
        tXSVideoEncoderParam.record = true;
        if (!this.mConfig.f44404u) {
            this.mVideoEncoder.m27435a(this.mConfig.f44387d);
        } else if (this.mUseSWEncoder) {
            this.mVideoEncoder.m27435a(24000);
        } else {
            this.mVideoEncoder.m27435a(15000);
        }
        tXSVideoEncoderParam.realTime = true;
        tXSVideoEncoderParam.enableBlackList = false;
        this.mVideoEncoder.m27421a((AbstractC13034d) this);
        this.mVideoEncoder.m27429a(tXSVideoEncoderParam);
    }

    private void encodeFrame(int i, int i2, int i3) {
        if (!(this.mVideoEncoder != null && this.mVideoWidth == i2 && this.mVideoHeight == i3)) {
            startEncoder(i2, i3);
        }
        this.mVideoEncoder.m27433a(i, i2, i3, TXCTimeUtil.getTimeTick());
    }

    private void onRecordError() {
        if (this.mVideoRecordListener != null && this.mRecording) {
            this.mMainHandler.post(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.2
                @Override // java.lang.Runnable
                public void run() {
                    TXUGCRecord.this.stopRecordForClip();
                }
            });
            TXCUGCBGMPlayer.getInstance().pause();
            this.mRecording = false;
            this.mMainHandler.post(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.3
                @Override // java.lang.Runnable
                public void run() {
                    TXRecordCommon.TXRecordResult tXRecordResult = new TXRecordCommon.TXRecordResult();
                    tXRecordResult.descMsg = "record video failed";
                    tXRecordResult.retCode = -1;
                    if (TXUGCRecord.this.mVideoRecordListener != null) {
                        TXUGCRecord.this.mVideoRecordListener.onRecordComplete(tXRecordResult);
                    }
                }
            });
        }
    }

    private void initConfig() {
        if (this.mConfig.f44384a >= 0) {
            int i = this.mConfig.f44384a;
            if (i == 0) {
                C12778j jVar = this.mConfig;
                jVar.f44385b = 0;
                jVar.f44390g = 360;
                jVar.f44391h = 640;
                jVar.f44387d = 2400;
                this.mCameraResolution = 4;
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42475be);
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42479bi, 2400, "");
            } else if (i == 1) {
                C12778j jVar2 = this.mConfig;
                jVar2.f44385b = 1;
                jVar2.f44390g = 540;
                jVar2.f44391h = 960;
                jVar2.f44387d = 6500;
                this.mCameraResolution = 5;
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42476bf);
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42479bi, 6500, "");
            } else if (i != 2) {
                C12778j jVar3 = this.mConfig;
                jVar3.f44385b = 1;
                jVar3.f44390g = 540;
                jVar3.f44391h = 960;
                jVar3.f44387d = 6500;
                this.mCameraResolution = 5;
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42476bf);
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42479bi, 6500, "");
            } else {
                C12778j jVar4 = this.mConfig;
                jVar4.f44385b = 2;
                jVar4.f44390g = 720;
                jVar4.f44391h = C10678bc.f36266a;
                jVar4.f44387d = 9600;
                this.mCameraResolution = 6;
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42477bg);
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42479bi, 9600, "");
            }
            this.mConfig.f44386c = this.mFps;
            TXCDRApi.txReportDAU(this.mContext, C12415a.f42480bj, this.mFps, "");
        } else {
            int i2 = this.mConfig.f44385b;
            if (i2 == 0) {
                C12778j jVar5 = this.mConfig;
                jVar5.f44390g = 360;
                jVar5.f44391h = 640;
                this.mCameraResolution = 4;
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42475be, 360, "360x640");
            } else if (i2 == 1) {
                C12778j jVar6 = this.mConfig;
                jVar6.f44390g = 540;
                jVar6.f44391h = 960;
                this.mCameraResolution = 5;
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42476bf, 540, "540x960");
            } else if (i2 == 2) {
                C12778j jVar7 = this.mConfig;
                jVar7.f44390g = 720;
                jVar7.f44391h = C10678bc.f36266a;
                this.mCameraResolution = 6;
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42477bg, 720, "720x1280");
            } else if (i2 != 3) {
                C12778j jVar8 = this.mConfig;
                jVar8.f44390g = 540;
                jVar8.f44391h = 960;
                this.mCameraResolution = 5;
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42476bf, 720, "720x1280");
            } else {
                C12778j jVar9 = this.mConfig;
                jVar9.f44390g = 1080;
                jVar9.f44391h = 1920;
                this.mCameraResolution = 7;
                TXCDRApi.txReportDAU(this.mContext, C12415a.f42478bh, 1080, "1080x1920");
            }
        }
        TXCLog.m29913w(TAG, "record:camera init record param, width:" + this.mConfig.f44390g + ",height:" + this.mConfig.f44391h + ",bitrate:" + this.mConfig.f44387d + ",fps:" + this.mConfig.f44386c);
    }

    private void calcVideoEncInfo() {
        int i;
        int i2;
        if (this.mConfig.f44391h != 0) {
            double d = this.mConfig.f44390g;
            double d2 = this.mConfig.f44391h;
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = d / d2;
            C12778j jVar = this.mConfig;
            jVar.f44390g = ((jVar.f44390g + 15) / 16) * 16;
            C12778j jVar2 = this.mConfig;
            jVar2.f44391h = ((jVar2.f44391h + 15) / 16) * 16;
            double d4 = this.mConfig.f44390g;
            double d5 = this.mConfig.f44391h;
            Double.isNaN(d4);
            Double.isNaN(d5);
            double d6 = d4 / d5;
            double d7 = this.mConfig.f44390g + 16;
            double d8 = this.mConfig.f44391h;
            Double.isNaN(d7);
            Double.isNaN(d8);
            double d9 = d7 / d8;
            double d10 = this.mConfig.f44390g - 16;
            double d11 = this.mConfig.f44391h;
            Double.isNaN(d10);
            Double.isNaN(d11);
            double d12 = d10 / d11;
            C12778j jVar3 = this.mConfig;
            double d13 = d6 - d3;
            double d14 = d9 - d3;
            if (Math.abs(d13) < Math.abs(d14)) {
                if (Math.abs(d13) < Math.abs(d12 - d3)) {
                    i = this.mConfig.f44390g;
                    jVar3.f44390g = i;
                }
                i2 = this.mConfig.f44390g;
                i = i2 - 16;
                jVar3.f44390g = i;
            } else if (Math.abs(d14) < Math.abs(d12 - d3)) {
                i = this.mConfig.f44390g + 16;
                jVar3.f44390g = i;
            } else {
                i2 = this.mConfig.f44390g;
                i = i2 - 16;
                jVar3.f44390g = i;
            }
        }
    }

    private boolean onRecordProgress(long j) {
        float f;
        float f2;
        TXCLog.m29915i(TAG, "onRecordProgress = " + j);
        int i = this.mRecordSpeed;
        if (i != 2) {
            if (i == 3) {
                f = (float) j;
                f2 = ENCODE_SPEED_FAST;
            } else if (i == 4) {
                f = (float) j;
                f2 = ENCODE_SPEED_FASTEST;
            } else if (i == 1) {
                f = (float) j;
                f2 = ENCODE_SPEED_SLOW;
            } else if (i == 0) {
                f = (float) j;
                f2 = ENCODE_SPEED_SLOWEST;
            }
            j = f / f2;
        }
        this.mCurrentRecordDuration = j;
        final long duration = this.mTXUGCPartsManager.getDuration() + this.mCurrentRecordDuration;
        this.mMainHandler.post(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.4
            @Override // java.lang.Runnable
            public void run() {
                if (TXUGCRecord.this.mVideoRecordListener != null) {
                    TXUGCRecord.this.mVideoRecordListener.onRecordProgress(duration);
                }
            }
        });
        if (duration >= this.mMaxDuration) {
            this.isReachedMaxDuration = true;
            this.mMainHandler.post(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.5
                @Override // java.lang.Runnable
                public void run() {
                    TXUGCRecord.this.stopRecordForClip();
                }
            });
            return false;
        }
        this.isReachedMaxDuration = false;
        return true;
    }

    private int getSreenRotation() {
        Context context = this.mContext;
        return (context == null || context.getResources().getConfiguration().orientation != 2) ? 0 : 90;
    }

    private int getRecordState() {
        int minBufferSize = AudioRecord.getMinBufferSize(TXRecordCommon.AUDIO_SAMPLERATE_44100, 16, 2);
        AudioRecord audioRecord = new AudioRecord(0, TXRecordCommon.AUDIO_SAMPLERATE_44100, 16, 2, minBufferSize * 100);
        short[] sArr = new short[minBufferSize];
        try {
            audioRecord.startRecording();
            if (audioRecord.getRecordingState() != 3) {
                audioRecord.stop();
                audioRecord.release();
                TXCLog.m29915i("CheckAudioPermission", "录音机被占用");
                return 1;
            } else if (audioRecord.read(sArr, 0, sArr.length) <= 0) {
                audioRecord.stop();
                audioRecord.release();
                TXCLog.m29915i("CheckAudioPermission", "录音的结果为空");
                return -1;
            } else {
                audioRecord.stop();
                audioRecord.release();
                return 0;
            }
        } catch (Exception unused) {
            audioRecord.release();
            TXCLog.m29915i("CheckAudioPermission", "无法进入录音初始状态");
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackEvent(final int i, final Bundle bundle) {
        this.mMainHandler.post(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.6
            @Override // java.lang.Runnable
            public void run() {
                if (TXUGCRecord.this.mVideoRecordListener != null) {
                    TXUGCRecord.this.mVideoRecordListener.onRecordEvent(i, bundle);
                }
            }
        });
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordEncData(byte[] bArr, long j, int i, int i2, int i3) {
        C12833c cVar = this.mMP4Muxer;
        if (cVar != null && this.mRecording) {
            cVar.mo28230a(bArr, 0, bArr.length, j * 1000, 0);
        }
    }

    @Override // com.tencent.liteav.audio.AbstractC12335d
    public void onRecordError(int i, String str) {
        if (i == TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT) {
            TXLog.m27375e(TAG, "onRecordError, audio no mic permit");
            onRecordError();
        }
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12448m
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture) {
        TXCLog.m29915i(TAG, "ugcRecord, onSurfaceTextureAvailable, surfaceTexture = " + surfaceTexture + ", mCapturing = " + this.mCapturing + ", mStartPreview = " + this.mStartPreview);
        if (this.mStartPreview && surfaceTexture != null) {
            if (!startCapture(surfaceTexture)) {
                callbackEvent(3, null);
            } else if (TXCAudioUGCRecorder.getInstance().isRecording()) {
                this.mInitCompelete = true;
                return;
            } else if (getRecordState() == -1) {
                callbackEvent(4, null);
            }
            this.mInitCompelete = true;
        }
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12448m
    public void onSurfaceTextureDestroy(SurfaceTexture surfaceTexture) {
        TXCLog.m29915i(TAG, "ugcRecord, onSurfaceTextureDestroy, surfaceTexture = " + surfaceTexture + ", mCapturing = " + this.mCapturing);
        VideoCustomProcessListener videoCustomProcessListener = this.mCustomProcessListener;
        if (videoCustomProcessListener != null) {
            videoCustomProcessListener.onTextureDestroyed();
        }
        C12542d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.m29635a();
        }
        C13025b bVar = this.mVideoEncoder;
        if (bVar != null) {
            bVar.m27436a();
            this.mVideoEncoder.m27421a((AbstractC13034d) null);
            this.mVideoEncoder = null;
        }
    }

    @Override // com.tencent.liteav.beauty.AbstractC12548e
    public int willAddWatermark(int i, int i2, int i3) {
        VideoCustomProcessListener videoCustomProcessListener = this.mCustomProcessListener;
        if (videoCustomProcessListener != null) {
            i = videoCustomProcessListener.onTextureCustomProcess(i, i2, i3);
        }
        TXCGLSurfaceView tXCGLSurfaceView = this.mVideoView;
        if (tXCGLSurfaceView != null) {
            tXCGLSurfaceView.mo28025a(i, false, this.mConfig.f44402s, i2, i3);
        }
        return i;
    }

    @Override // com.tencent.liteav.beauty.AbstractC12548e
    public void didProcessFrame(int i, int i2, int i3, long j) {
        if (this.mRecording) {
            encodeFrame(i, i2, i3);
        }
    }

    public void didDetectFacePoints(float[] fArr) {
        VideoCustomProcessListener videoCustomProcessListener = this.mCustomProcessListener;
        if (videoCustomProcessListener != null) {
            videoCustomProcessListener.onDetectFacePoints(fArr);
        }
    }

    @Override // com.tencent.liteav.videoencoder.AbstractC13034d
    public void onEncodeNAL(C12455b bVar, int i) {
        if (i == 0) {
            synchronized (this) {
                if (this.mMP4Muxer != null) {
                    if (!(bVar == null || bVar.nalData == null)) {
                        if (this.mStartMuxer) {
                            recordVideoData(bVar, bVar.nalData);
                        } else if (bVar.nalType == 0) {
                            MediaFormat a = C12462b.m29884a(bVar.nalData, this.mVideoWidth, this.mVideoHeight);
                            if (a != null) {
                                this.mMP4Muxer.mo28234a(a);
                                this.mMP4Muxer.mo28237a();
                                this.mStartMuxer = true;
                                this.mRecordStartTime = 0L;
                                TXLog.m27374i(TAG, "onEncodeNAL, mMP4Muxer.start(), mStartMuxer = true");
                            }
                            recordVideoData(bVar, bVar.nalData);
                        }
                    }
                    return;
                }
                return;
            }
        }
        TXCLog.m29916e(TAG, "onEncodeNAL error: " + i);
    }

    @Override // com.tencent.liteav.videoencoder.AbstractC13034d
    public void onEncodeFormat(MediaFormat mediaFormat) {
        synchronized (this) {
            Log.i(TAG, "onEncodeFormat: " + mediaFormat.toString());
            if (this.mMP4Muxer != null) {
                this.mMP4Muxer.mo28234a(mediaFormat);
                if (!this.mStartMuxer) {
                    this.mMP4Muxer.mo28237a();
                    this.mStartMuxer = true;
                    TXLog.m27374i(TAG, "onEncodeFormat, mMP4Muxer.start(), mStartMuxer = true");
                }
            }
        }
    }

    private void recordVideoData(C12455b bVar, byte[] bArr) {
        int i;
        if (this.mRecordStartTime == 0) {
            this.mRecordStartTime = bVar.pts;
        }
        if (bVar.info == null) {
            i = bVar.nalType == 0 ? 1 : 0;
        } else {
            i = bVar.info.flags;
        }
        if (onRecordProgress(bVar.pts - this.mRecordStartTime)) {
            this.mMP4Muxer.mo28226b(bArr, 0, bArr.length, bVar.pts * 1000, i);
        }
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12448m
    public int onTextureProcess(int i, float[] fArr) {
        if (this.mVideoPreprocessor != null) {
            int i2 = this.mConfig.f44390g;
            int i3 = this.mConfig.f44391h;
            int i4 = this.mCropWidth;
            int i5 = this.mCropHeight;
            if (this.mConfig.f44401r == 2 || this.mConfig.f44401r == 0) {
                i2 = this.mConfig.f44391h;
                i3 = this.mConfig.f44390g;
                i4 = this.mCropHeight;
                i5 = this.mCropWidth;
            }
            if (this.mDisplayType != 0) {
                this.mVideoPreprocessor.m29625a(C12462b.m29893a(this.mCameraCapture.m29394e(), this.mCameraCapture.m29392f(), this.mCropHeight, this.mCropWidth));
                this.mVideoPreprocessor.m29631a(i4, i5);
                this.mVideoView.setRendMode(1);
            } else {
                this.mVideoPreprocessor.m29625a(C12462b.m29893a(this.mCameraCapture.m29394e(), this.mCameraCapture.m29392f(), this.mConfig.f44391h, this.mConfig.f44390g));
                this.mVideoPreprocessor.m29631a(i2, i3);
                this.mVideoView.setRendMode(this.mRenderMode);
            }
            this.mVideoPreprocessor.m29617a(false);
            this.mVideoPreprocessor.m29632a(this.mCameraCapture.m29399c());
            this.mVideoPreprocessor.m29615a(fArr);
            this.mVideoPreprocessor.m29629a(i, this.mCameraCapture.m29394e(), this.mCameraCapture.m29392f(), this.mCameraCapture.m29399c(), 4, 0);
        }
        return 0;
    }
}
