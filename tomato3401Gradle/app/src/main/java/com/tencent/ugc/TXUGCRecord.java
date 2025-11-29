package com.tencent.ugc;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.liteav.audio.TXCAudioUGCRecorder;
import com.tencent.liteav.audio.TXCUGCBGMPlayer;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.audio.d;
import com.tencent.liteav.basic.c.f;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.e.m;
import com.tencent.liteav.basic.e.n;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import com.tencent.liteav.beauty.e;
import com.tencent.liteav.j;
import com.tencent.liteav.muxer.c;
import com.tencent.liteav.renderer.TXCGLSurfaceView;
import com.tencent.liteav.videoediter.ffmpeg.b;
import com.tencent.liteav.videoencoder.TXSVideoEncoderParam;
import com.tencent.rtmp.TXLog;
import com.tencent.rtmp.ui.TXCloudVideoView;
import com.tencent.ugc.TXRecordCommon;
import com.tencent.ugc.TXUGCPartsManager;
import com.tencent.ugc.TXVideoEditConstants;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes3.dex */
public class TXUGCRecord implements d, com.tencent.liteav.basic.d.a, m, e, com.tencent.liteav.videoencoder.d, TXUGCPartsManager.IPartsManagerListener {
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
    private b mTXFFQuickJoiner;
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
    private j mConfig = new j();
    private com.tencent.liteav.capturer.a mCameraCapture = null;
    private com.tencent.liteav.beauty.d mVideoPreprocessor = null;
    private com.tencent.liteav.videoencoder.b mVideoEncoder = null;
    private c mMP4Muxer = null;
    private com.tencent.liteav.videoediter.a.c mTXMultiMediaComposer = null;
    private int mRenderRotationReadyChange = -1;
    private int mCameraOrientationReadyChange = -1;
    private int mRenderMode = 0;
    private boolean isReachedMaxDuration = false;
    private com.tencent.liteav.audio.e mBGMNotifyProxy = null;
    private TXRecordCommon.ITXBGMNotify mBGMNotify = null;
    private boolean mBGMDeletePart = false;
    private int mRecordSpeed = 2;
    private boolean mInitCompelete = false;
    private boolean mSnapshotRunning = false;
    private int mVoiceKind = -1;
    private int mVoiceEnvironment = -1;
    private float mSpecialRadio = 0.5f;
    private boolean mSmartLicenseSupport = true;
    private a mTouchFocusRunnable = new a();

    /* loaded from: classes3.dex */
    public interface VideoCustomProcessListener {
        void onDetectFacePoints(float[] fArr);

        int onTextureCustomProcess(int i, int i2, int i3);

        void onTextureDestroyed();
    }

    @Override // com.tencent.liteav.beauty.e
    public void didProcessFrame(byte[] bArr, int i, int i2, int i3, long j) {
    }

    @Override // com.tencent.liteav.basic.d.a
    public void onNotifyEvent(int i, Bundle bundle) {
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordPcmData(byte[] bArr, long j, int i, int i2, int i3) {
    }

    @Override // com.tencent.liteav.audio.d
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
            com.tencent.liteav.basic.c.e.a().a((f) null, this.mContext);
        }
        this.mUseSWEncoder = com.tencent.liteav.basic.util.b.g();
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

    /* loaded from: classes3.dex */
    private class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        private float f1991b;
        private float c;

        private a() {
        }

        public void a(float f, float f2) {
            this.f1991b = f;
            this.c = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TXUGCRecord.this.mTXCloudVideoView != null) {
                if (TXUGCRecord.this.mCameraCapture != null && TXUGCRecord.this.mConfig.f) {
                    TXUGCRecord.this.mCameraCapture.a(this.f1991b / TXUGCRecord.this.mTXCloudVideoView.getWidth(), this.c / TXUGCRecord.this.mTXCloudVideoView.getHeight());
                }
                if (TXUGCRecord.this.mConfig.f) {
                    TXUGCRecord.this.mTXCloudVideoView.onTouchFocus((int) this.f1991b, (int) this.c);
                }
            }
        }
    }

    public int startCameraSimplePreview(TXRecordCommon.TXUGCSimpleConfig tXUGCSimpleConfig, TXCloudVideoView tXCloudVideoView) {
        if (tXCloudVideoView == null || tXUGCSimpleConfig == null) {
            TXCLog.e(TAG, "startCameraPreview: invalid param");
            return -1;
        }
        j jVar = this.mConfig;
        jVar.u = tXUGCSimpleConfig.needEdit;
        jVar.f1223a = tXUGCSimpleConfig.videoQuality;
        jVar.o = tXUGCSimpleConfig.isFront;
        jVar.f = tXUGCSimpleConfig.touchFocus;
        this.mMinDuration = tXUGCSimpleConfig.minDuration;
        this.mMaxDuration = tXUGCSimpleConfig.maxDuration;
        startCameraPreviewInternal(tXCloudVideoView, jVar);
        return 0;
    }

    public int startCameraCustomPreview(TXRecordCommon.TXUGCCustomConfig tXUGCCustomConfig, TXCloudVideoView tXCloudVideoView) {
        j jVar = this.mConfig;
        jVar.u = tXUGCCustomConfig.needEdit;
        if (tXCloudVideoView == null || tXUGCCustomConfig == null) {
            TXCLog.e(TAG, "startCameraPreview: invalid param");
            return -1;
        }
        jVar.f1223a = -1;
        if (tXUGCCustomConfig.videoBitrate < 600) {
            tXUGCCustomConfig.videoBitrate = 600;
        }
        if (tXUGCCustomConfig.needEdit) {
            this.mConfig.d = ConstantUtils.MAX_ITEM_NUM;
        } else {
            this.mConfig.d = tXUGCCustomConfig.videoBitrate;
        }
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bi, this.mConfig.d, "");
        int i = tXUGCCustomConfig.videoFps;
        if (i < 15) {
            tXUGCCustomConfig.videoFps = 15;
        } else if (i > 30) {
            tXUGCCustomConfig.videoFps = 30;
        }
        j jVar2 = this.mConfig;
        jVar2.c = tXUGCCustomConfig.videoFps;
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bj, jVar2.c, "");
        int i2 = tXUGCCustomConfig.videoGop;
        if (i2 < 1) {
            tXUGCCustomConfig.videoGop = 1;
        } else if (i2 > 10) {
            tXUGCCustomConfig.videoGop = 10;
        }
        if (tXUGCCustomConfig.needEdit) {
            this.mConfig.e = 0;
        } else {
            this.mConfig.e = tXUGCCustomConfig.videoGop;
        }
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bk, this.mConfig.e, "");
        int i3 = tXUGCCustomConfig.audioSampleRate;
        if (i3 == 8000 || i3 == 16000 || i3 == 32000 || i3 == 44100 || i3 == 48000) {
            this.mConfig.t = tXUGCCustomConfig.audioSampleRate;
        } else {
            this.mConfig.t = TXRecordCommon.AUDIO_SAMPLERATE_48000;
        }
        j jVar3 = this.mConfig;
        jVar3.f1224b = tXUGCCustomConfig.videoResolution;
        jVar3.o = tXUGCCustomConfig.isFront;
        jVar3.f = tXUGCCustomConfig.touchFocus;
        jVar3.q = tXUGCCustomConfig.enableHighResolutionCapture;
        this.mMinDuration = tXUGCCustomConfig.minDuration;
        this.mMaxDuration = tXUGCCustomConfig.maxDuration;
        jVar3.u = tXUGCCustomConfig.needEdit;
        startCameraPreviewInternal(tXCloudVideoView, jVar3);
        return 0;
    }

    public void setVideoResolution(int i) {
        if (this.mRecordState != 1) {
            TXCLog.e(TAG, "setVideoResolution err, state not init");
        } else if (this.mTXCloudVideoView == null) {
            TXCLog.e(TAG, "setVideoResolution, mTXCloudVideoView is null");
        } else {
            j jVar = this.mConfig;
            if (jVar.f1224b == i) {
                TXCLog.i(TAG, "setVideoResolution, resolution not change");
                return;
            }
            jVar.f1223a = -1;
            jVar.f1224b = i;
            stopCameraPreview();
            startCameraPreviewInternal(this.mTXCloudVideoView, this.mConfig);
        }
    }

    public void setVideoBitrate(int i) {
        if (this.mRecordState != 1) {
            TXCLog.e(TAG, "setVideoBitrate err, state not init");
            return;
        }
        j jVar = this.mConfig;
        jVar.f1223a = -1;
        jVar.d = i;
    }

    public void stopCameraPreview() {
        try {
            TXCLog.i(TAG, "ugcRecord, stopCameraPreview");
            synchronized (this) {
                this.mCapturing = false;
                if (this.mCameraCapture != null) {
                    this.mCameraCapture.b();
                }
            }
            if (this.mVideoView != null) {
                this.mVideoView.b(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (TXUGCRecord.this.mVideoPreprocessor != null) {
                            TXUGCRecord.this.mVideoPreprocessor.a();
                        }
                    }
                });
                this.mVideoView.b(false);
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
            TXCLog.e(TAG, "API level is too low (record need 18, current is " + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (this.mRecording) {
            TXCLog.e(TAG, "startRecord: there is existing uncompleted record task");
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
            TXCLog.e(TAG, "API level is too low (record need 18, current is " + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (this.mRecording) {
            TXCLog.e(TAG, "startRecord: there is existing uncompleted record task");
            return -1;
        } else if (TextUtils.isEmpty(str)) {
            TXCLog.e(TAG, "startRecord: init videoRecord failed, videoFilePath is empty");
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
            TXCLog.e(TAG, "API level is too low (record need 18, current is " + Build.VERSION.SDK_INT + ")");
            return -3;
        } else if (this.mRecording) {
            TXCLog.e(TAG, "startRecord: there is existing uncompleted record task");
            return -1;
        } else if (TextUtils.isEmpty(str)) {
            TXCLog.e(TAG, "startRecord: init videoRecord failed, videoFilePath is empty");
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
            TXCLog.i(TAG, "startRecordInternal, mInitCompelete = " + this.mInitCompelete);
            return -4;
        } else if (!checkLicenseMatch()) {
            return -5;
        } else {
            TXCAudioUGCRecorder.getInstance().setAECType(TXEAudioDef.TXE_AEC_NONE, this.mContext);
            TXCAudioUGCRecorder.getInstance().setListener(this);
            TXCAudioUGCRecorder.getInstance().setChannels(1);
            TXCAudioUGCRecorder.getInstance().setSampleRate(this.mConfig.t);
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
            j jVar = this.mConfig;
            this.mUseSWEncoder = jVar.g < 1280 && jVar.h < 1280;
            if (this.mMP4Muxer == null) {
                this.mMP4Muxer = new c(this.mContext, this.mUseSWEncoder ? 0 : 2);
            }
            TXCLog.i(TAG, "startRecord");
            this.mMP4Muxer.a(this.mRecordSpeed);
            this.mMP4Muxer.a(this.mVideoFileCurTempPath);
            addAudioTrack();
            TXCDRApi.txReportDAU(this.mContext.getApplicationContext(), com.tencent.liteav.basic.datareport.a.au);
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
        TXCLog.i(TAG, "stopRecord called, mRecording = " + this.mRecording + ", needCompose = " + this.needCompose);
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
            this.mTXFFQuickJoiner = new b();
        }
        this.mTXFFQuickJoiner.a(new b.a() { // from class: com.tencent.ugc.TXUGCRecord.7
            @Override // com.tencent.liteav.videoediter.ffmpeg.b.a
            public void a(b bVar, int i, String str) {
                if (i == 0) {
                    TXUGCRecord.this.callbackRecordSuccess();
                } else if (i == 1) {
                    TXUGCRecord.this.callbackRecordFail(-7);
                    TXLog.e(TXUGCRecord.TAG, "composeRecord, quick joiner result cancel");
                } else if (i == -1) {
                    TXUGCRecord.this.callbackRecordFail(-8);
                    TXLog.e(TXUGCRecord.TAG, "composeRecord, quick joiner result verify fail");
                } else if (i == -2) {
                    TXUGCRecord.this.callbackRecordFail(-9);
                    TXLog.e(TXUGCRecord.TAG, "composeRecord, quick joiner result err");
                }
                bVar.a((b.a) null);
                bVar.c();
                bVar.d();
                TXUGCRecord.this.mTXFFQuickJoiner = null;
                TXUGCRecord.this.mRecordState = 1;
            }

            @Override // com.tencent.liteav.videoediter.ffmpeg.b.a
            public void a(b bVar, float f) {
                TXCLog.i(TXUGCRecord.TAG, "joiner progress " + f);
            }
        });
        if (this.mTXFFQuickJoiner.a(this.mTXUGCPartsManager.getPartsPathList()) != 0) {
            TXLog.e(TAG, "composeRecord, quick joiner set src path err");
            return -4;
        } else if (this.mTXFFQuickJoiner.a(this.mVideoFilePath) != 0) {
            TXLog.e(TAG, "composeRecord, quick joiner set dst path err, mVideoFilePath = " + this.mVideoFilePath);
            return -5;
        } else if (this.mTXFFQuickJoiner.b() == 0) {
            return 0;
        } else {
            TXLog.e(TAG, "composeRecord, quick joiner start fail");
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
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.a((e) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int stopRecordForClip() {
        int i;
        if (!this.mRecording) {
            TXCLog.e(TAG, "stopRecordForClip: there is no existing uncompleted record task");
            return -2;
        }
        this.mRecording = false;
        TXCAudioUGCRecorder.getInstance().pause();
        com.tencent.liteav.videoencoder.b bVar = this.mVideoEncoder;
        if (bVar != null) {
            bVar.b();
        }
        this.mStartMuxer = false;
        stopEncoder(this.mVideoEncoder);
        this.mVideoEncoder = null;
        synchronized (this) {
            if (this.mMP4Muxer != null) {
                i = this.mMP4Muxer.b();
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
            TXCLog.e(TAG, "stopRecordForClip, maybe mMP4Muxer not write data");
            if (!TextUtils.isEmpty(this.mBGMPath)) {
                this.mBGMDeletePart = true;
            }
            if (!this.needCompose && !this.isReachedMaxDuration) {
                return -3;
            }
        }
        if (TextUtils.isEmpty(this.mVideoFileCurTempPath) || !file.exists() || file.length() == 0) {
            TXCLog.e(TAG, "stopRecordForClip, file err ---> path = " + this.mVideoFileCurTempPath);
            if (!TextUtils.isEmpty(this.mBGMPath)) {
                this.mBGMDeletePart = true;
            }
            if (!this.needCompose && !this.isReachedMaxDuration) {
                return -3;
            }
        } else {
            TXCLog.i(TAG, "stopRecordForClip, tempVideoFile exist, path = " + this.mVideoFileCurTempPath + ", length = " + file.length());
            PartInfo partInfo = new PartInfo();
            partInfo.setPath(this.mVideoFileCurTempPath);
            partInfo.setDuration(this.mCurrentRecordDuration);
            this.mTXUGCPartsManager.addClipInfo(partInfo);
            if (!TextUtils.isEmpty(this.mBGMPath)) {
                long curPosition = TXCUGCBGMPlayer.getInstance().getCurPosition() - TXCAudioUGCRecorder.getInstance().getPcmCacheLen();
                TXCLog.i(TAG, "stopRecordForClip, bgmCurProgress = " + curPosition + ", bgm player position = " + TXCUGCBGMPlayer.getInstance().getCurPosition() + ", record bgm cache = " + TXCAudioUGCRecorder.getInstance().getPcmCacheLen());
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
                        com.tencent.liteav.basic.util.b.a(TXUGCRecord.this.mVideoFileCurTempPath, str);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                TXUGCRecord.this.mMainHandler.post(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TXCLog.i(TXUGCRecord.TAG, "stopRecordForClip, isReachedMaxDuration = " + TXUGCRecord.this.isReachedMaxDuration + ", needCompose = " + TXUGCRecord.this.needCompose);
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
                TXCLog.d(TAG, "asyncDeleteFile, exception = " + e);
            }
        }
    }

    public int pauseRecord() {
        if (!this.mRecording) {
            TXCLog.e(TAG, "pauseRecord: there is no existing uncompleted record task");
            return -2;
        }
        TXCLog.i(TAG, "pauseRecord called");
        this.mRecordState = 3;
        return stopRecordForClip();
    }

    public int resumeRecord() {
        if (this.mRecording) {
            TXCLog.e(TAG, "resumeRecord: there is existing uncompleted record task");
            return -1;
        }
        TXCLog.i(TAG, "resumeRecord called");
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
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bl, this.mRecordSpeed, "SLOWEST");
        } else if (i == 1) {
            TXCUGCBGMPlayer.getInstance().setSpeedRate(PLAY_SPEED_SLOW);
            TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_SLOW);
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bl, this.mRecordSpeed, "SLOW");
        } else if (i == 2) {
            TXCUGCBGMPlayer.getInstance().setSpeedRate(1.0f);
            TXCAudioUGCRecorder.getInstance().setSpeedRate(1.0f);
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bl, this.mRecordSpeed, "NORMAL");
        } else if (i == 3) {
            TXCUGCBGMPlayer.getInstance().setSpeedRate(PLAY_SPEED_FAST);
            TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_FAST);
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bl, this.mRecordSpeed, "FAST");
        } else if (i == 4) {
            TXCUGCBGMPlayer.getInstance().setSpeedRate(PLAY_SPEED_FASTEST);
            TXCAudioUGCRecorder.getInstance().setSpeedRate(ENCODE_SPEED_FASTEST);
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bb);
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bl, this.mRecordSpeed, "FASTEST");
        }
    }

    public boolean setMicVolume(float f) {
        TXCAudioUGCRecorder.getInstance().setVolume(f);
        return true;
    }

    public boolean switchCamera(final boolean z) {
        this.mConfig.o = z;
        TXCGLSurfaceView tXCGLSurfaceView = this.mVideoView;
        if (tXCGLSurfaceView == null) {
            return true;
        }
        tXCGLSurfaceView.b(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.10
            @Override // java.lang.Runnable
            public void run() {
                if (TXUGCRecord.this.mCameraCapture != null) {
                    TXUGCRecord.this.mCameraCapture.b();
                    TXUGCRecord.this.mVideoView.a(false);
                    TXUGCRecord.this.mCameraCapture.a(TXUGCRecord.this.mVideoView.getSurfaceTexture());
                    if (TXUGCRecord.this.mCameraCapture.c(z) == 0) {
                        TXUGCRecord.this.mCapturing = true;
                    } else {
                        TXUGCRecord.this.mCapturing = false;
                        TXUGCRecord.this.callbackEvent(3, null);
                    }
                    TXUGCRecord.this.mVideoView.a(TXUGCRecord.this.mConfig.c);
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
            j jVar = this.mConfig;
            this.mCropWidth = jVar.g;
            this.mCropHeight = jVar.h;
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bd);
        } else if (i == 1) {
            int i2 = this.mConfig.g;
            this.mCropHeight = (((int) ((i2 * 4.0f) / 3.0f)) / 16) * 16;
            this.mCropWidth = i2;
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bc);
        } else if (i == 2) {
            int i3 = this.mConfig.g;
            this.mCropHeight = i3;
            this.mCropWidth = i3;
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bb);
        }
    }

    private boolean checkLicenseMatch() {
        int a2 = com.tencent.liteav.basic.c.e.a().a((f) null, this.mContext);
        if (a2 != 0) {
            TXCLog.e(TAG, "checkLicenseMatch, checkErrCode = " + a2);
            return false;
        } else if (com.tencent.liteav.basic.c.e.a().c() != 2 || this.mSmartLicenseSupport) {
            return true;
        } else {
            TXCLog.e(TAG, "checkLicenseMatch, called UnSupported method!");
            return true;
        }
    }

    private boolean isSmartLicense() {
        com.tencent.liteav.basic.c.e.a().a((f) null, this.mContext);
        if (com.tencent.liteav.basic.c.e.a().c() == -1) {
            TXCLog.i(TAG, "isSmartLicense, license type is = " + com.tencent.liteav.basic.c.e.a().c());
            this.mSmartLicenseSupport = false;
        } else if (com.tencent.liteav.basic.c.e.a().c() == 2) {
            return true;
        }
        return false;
    }

    public void snapshot(final TXRecordCommon.ITXSnapshotListener iTXSnapshotListener) {
        if (checkLicenseMatch() && !this.mSnapshotRunning && iTXSnapshotListener != null) {
            this.mSnapshotRunning = true;
            TXCGLSurfaceView tXCGLSurfaceView = this.mVideoView;
            if (tXCGLSurfaceView != null) {
                tXCGLSurfaceView.a(new n() { // from class: com.tencent.ugc.TXUGCRecord.11
                    @Override // com.tencent.liteav.basic.e.n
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
            TXCLog.e(TAG, "setRecordSpeed is not supported in UGC_Smart license");
            return;
        }
        this.mRecordSpeed = i;
        if (!TextUtils.isEmpty(this.mBGMPath)) {
            changeRecordSpeed();
        }
    }

    public void setVideoProcessListener(VideoCustomProcessListener videoCustomProcessListener) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setVideoProcessListener is not supported in UGC_Smart license");
        } else {
            this.mCustomProcessListener = videoCustomProcessListener;
        }
    }

    public void setReverb(int i) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setReverb is not supported in UGC_Smart license");
            return;
        }
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bo, i, "");
        TXCAudioUGCRecorder.getInstance().setReverbType(i);
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.az);
    }

    public void setVoiceChangerType(int i) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setVoiceChangerType is not supported in UGC_Smart license");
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
        TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bn, i, "");
        TXCAudioUGCRecorder.getInstance().setChangerType(this.mVoiceKind, this.mVoiceEnvironment);
    }

    public int setBGM(String str) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBGM is not supported in UGC_Smart license");
            return -1;
        } else if (TextUtils.isEmpty(str)) {
            TXCLog.e(TAG, "setBGM, path is empty");
            stopBGM();
            TXCUGCBGMPlayer.getInstance().setOnPlayListener(null);
            return 0;
        } else {
            this.mBGMPath = str;
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bm);
            if (this.mBGMNotifyProxy == null) {
                this.mBGMNotifyProxy = new com.tencent.liteav.audio.e() { // from class: com.tencent.ugc.TXUGCRecord.12
                    @Override // com.tencent.liteav.audio.e
                    public void a() {
                        TXUGCRecord.this.mBGMPlayStop = false;
                        if (TXUGCRecord.this.mBGMNotify != null) {
                            TXUGCRecord.this.mBGMNotify.onBGMStart();
                        }
                    }

                    @Override // com.tencent.liteav.audio.e
                    public void a(int i) {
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

                    @Override // com.tencent.liteav.audio.e
                    public void a(long j, long j2) {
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
            TXCLog.e(TAG, "setBGMNofify is not supported in UGC_Smart license");
        } else if (iTXBGMNotify == null) {
            this.mBGMNotify = null;
        } else {
            this.mBGMNotify = iTXBGMNotify;
        }
    }

    public boolean playBGMFromTime(int i, int i2) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "playBGMFromTime is not supported in UGC_Smart license");
            return false;
        } else if (TextUtils.isEmpty(this.mBGMPath)) {
            TXCLog.e(TAG, "playBGMFromTime, path is empty");
            return false;
        } else if (i < 0 || i2 < 0) {
            TXCLog.e(TAG, "playBGMFromTime, time is negative number");
            return false;
        } else if (i >= i2) {
            TXCLog.e(TAG, "playBGMFromTime, start time is bigger than end time");
            return false;
        } else {
            long j = i;
            this.mBGMStartTime = j;
            long j2 = i2;
            this.mBGMEndTime = j2;
            this.mBGMDeletePart = false;
            this.mTXUGCPartsManager.setPartsManagerObserver(this);
            changeRecordSpeed();
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.aA);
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
            TXCLog.e(TAG, "stopBGM is not supported in UGC_Smart license");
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
            TXCLog.e(TAG, "pauseBGM is not supported in UGC_Smart license");
            return false;
        }
        TXCUGCBGMPlayer.getInstance().pause();
        return true;
    }

    public boolean resumeBGM() {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "resumeBGM is not supported in UGC_Smart license");
            return false;
        } else if (TextUtils.isEmpty(this.mBGMPath)) {
            TXCLog.e(TAG, "resumeBGM, mBGMPath is empty");
            return false;
        } else {
            changeRecordSpeed();
            if (this.mBGMDeletePart) {
                long j = 0;
                if (this.mBgmPartBytesList.size() > 0) {
                    CopyOnWriteArrayList<Long> copyOnWriteArrayList = this.mBgmPartBytesList;
                    j = copyOnWriteArrayList.get(copyOnWriteArrayList.size() - 1).longValue();
                }
                TXCLog.i(TAG, "resumeBGM, curBGMBytesProgress = " + j);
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
            TXCLog.e(TAG, "seekBGM is not supported in UGC_Smart license");
            return false;
        }
        TXCUGCBGMPlayer.getInstance().playFromTime(i, i2);
        return true;
    }

    public boolean setBGMVolume(float f) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setBGMVolume is not supported in UGC_Smart license");
            return false;
        }
        TXCUGCBGMPlayer.getInstance().setVolume(f);
        return true;
    }

    public int getMusicDuration(String str) {
        if (!isSmartLicense()) {
            return (int) TXCUGCBGMPlayer.getDurationMS(str);
        }
        TXCLog.e(TAG, "getMusicDuration is not supported in UGC_Smart license");
        return 0;
    }

    public void setWatermark(Bitmap bitmap, TXVideoEditConstants.TXRect tXRect) {
        if (isSmartLicense()) {
            TXCLog.e(TAG, "setWatermark is not supported in UGC_Smart license");
            return;
        }
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (!(dVar == null || bitmap == null || tXRect == null)) {
            dVar.a(bitmap, tXRect.x, tXRect.y, tXRect.width);
        }
        this.mWatermarkBitmap = bitmap;
        this.mTxWaterMarkRect = tXRect;
    }

    public void setMotionTmpl(String str) {
        com.tencent.liteav.beauty.d dVar;
        if (com.tencent.liteav.basic.c.e.a().c() >= 4 && (dVar = this.mVideoPreprocessor) != null) {
            dVar.a(str);
        }
    }

    public void setMotionMute(boolean z) {
        com.tencent.liteav.beauty.d dVar;
        if (com.tencent.liteav.basic.c.e.a().c() >= 4 && (dVar = this.mVideoPreprocessor) != null) {
            dVar.b(z);
        }
    }

    @TargetApi(18)
    public void setGreenScreenFile(String str, boolean z) {
        if (Build.VERSION.SDK_INT >= 18) {
            if (com.tencent.liteav.basic.c.e.a().c() != 5) {
                TXCLog.e(TAG, "setGreenScreenFile is only supported in EnterprisePro license");
                return;
            }
            com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
            if (dVar != null) {
                dVar.a(str, z);
            }
        }
    }

    public void setFaceVLevel(int i) {
        if (com.tencent.liteav.basic.c.e.a().c() != 5) {
            TXCLog.e(TAG, "setFaceVLevel is only supported in EnterprisePro license");
            return;
        }
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.i(i);
        }
    }

    public void setFaceShortLevel(int i) {
        if (com.tencent.liteav.basic.c.e.a().c() != 5) {
            TXCLog.e(TAG, "setFaceShortLevel is only supported in EnterprisePro license");
            return;
        }
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.j(i);
        }
    }

    public void setChinLevel(int i) {
        if (com.tencent.liteav.basic.c.e.a().c() != 5) {
            TXCLog.e(TAG, "setChinLevel is only supported in EnterprisePro license");
            return;
        }
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.k(i);
        }
    }

    public void setNoseSlimLevel(int i) {
        if (com.tencent.liteav.basic.c.e.a().c() != 5) {
            TXCLog.e(TAG, "setNoseSlimLevel is only supported in EnterprisePro license");
            return;
        }
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.l(i);
        }
    }

    public void setEyeScaleLevel(float f) {
        if (com.tencent.liteav.basic.c.e.a().c() != 5) {
            TXCLog.e(TAG, "setEyeScaleLevel is only supported in EnterprisePro license");
            return;
        }
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.g((int) f);
        }
    }

    public void setFaceScaleLevel(float f) {
        if (com.tencent.liteav.basic.c.e.a().c() != 5) {
            TXCLog.e(TAG, "setFaceScaleLevel is only supported in EnterprisePro license");
            return;
        }
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.h((int) f);
        }
    }

    public void setBeautyStyle(int i) {
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.b(i);
        }
    }

    public void setBeautyDepth(int i, int i2, int i3, int i4) {
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.b(i);
            this.mVideoPreprocessor.c(i2);
            this.mVideoPreprocessor.d(i3);
            this.mVideoPreprocessor.e(i4);
        }
    }

    public void setFilter(Bitmap bitmap) {
        setFilter(bitmap, this.mSpecialRadio, null, 0.0f, 1.0f);
    }

    public void setFilter(Bitmap bitmap, float f, Bitmap bitmap2, float f2, float f3) {
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.a(f3, bitmap, f, bitmap2, f2);
        }
    }

    public void setSpecialRatio(float f) {
        this.mSpecialRadio = f;
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.a(f);
        }
    }

    private void setSharpenLevel(int i) {
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.f(i);
        }
    }

    public boolean toggleTorch(boolean z) {
        com.tencent.liteav.capturer.a aVar = this.mCameraCapture;
        if (aVar == null) {
            return true;
        }
        aVar.a(z);
        return true;
    }

    public int getMaxZoom() {
        return this.mCameraCapture.a();
    }

    public boolean setZoom(int i) {
        com.tencent.liteav.capturer.a aVar = this.mCameraCapture;
        if (aVar != null) {
            return aVar.c(i);
        }
        return false;
    }

    public void setFocusPosition(float f, float f2) {
        this.mTouchFocusRunnable.a(f, f2);
        this.mMainHandler.postDelayed(this.mTouchFocusRunnable, 100L);
    }

    public void setVideoRenderMode(int i) {
        if (i == 1) {
            this.mRenderMode = 1;
        } else {
            this.mRenderMode = 0;
        }
    }

    private int startCameraPreviewInternal(TXCloudVideoView tXCloudVideoView, j jVar) {
        TXCLog.i(TAG, "ugcRecord, startCameraPreviewInternal");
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
            tXCGLSurfaceView.b(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.13
                @Override // java.lang.Runnable
                public void run() {
                    if (TXUGCRecord.this.mRenderRotationReadyChange != -1) {
                        TXUGCRecord.this.mConfig.s = TXUGCRecord.this.mRenderRotationReadyChange;
                        TXUGCRecord.this.mRenderRotationReadyChange = -1;
                    }
                    if (TXUGCRecord.this.mCameraOrientationReadyChange != -1) {
                        TXUGCRecord.this.mConfig.r = TXUGCRecord.this.mCameraOrientationReadyChange;
                        TXUGCRecord.this.mCameraCapture.d(TXUGCRecord.this.mConfig.r);
                        TXUGCRecord.this.mCameraOrientationReadyChange = -1;
                    }
                }
            });
            return;
        }
        j jVar = this.mConfig;
        jVar.s = this.mRenderRotationReadyChange;
        jVar.r = this.mCameraOrientationReadyChange;
    }

    @TargetApi(16)
    private void addAudioTrack() {
        MediaFormat a2 = com.tencent.liteav.basic.util.b.a(TXCAudioUGCRecorder.getInstance().getSampleRate(), TXCAudioUGCRecorder.getInstance().getChannels(), 2);
        c cVar = this.mMP4Muxer;
        if (cVar != null) {
            cVar.b(a2);
        }
    }

    private void initModules() {
        this.mVideoView = this.mTXCloudVideoView.getGLSurfaceView();
        if (this.mVideoView == null) {
            this.mVideoView = new TXCGLSurfaceView(this.mTXCloudVideoView.getContext());
            this.mTXCloudVideoView.addVideoView(this.mVideoView);
        }
        if (this.mCameraCapture == null) {
            this.mCameraCapture = new com.tencent.liteav.capturer.a();
        }
        this.mCameraCapture.a(this.mConfig.q ? 7 : this.mCameraResolution);
        this.mCameraCapture.b(this.mConfig.c);
        if (this.mVideoPreprocessor == null) {
            this.mVideoPreprocessor = new com.tencent.liteav.beauty.d(this.mContext, true);
        }
        this.mVideoPreprocessor.a((e) this);
        this.mVideoEncoder = null;
    }

    private boolean startCapture(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            TXCLog.i(TAG, "startCapture, mCapturing = " + this.mCapturing + ", mCameraCapture = " + this.mCameraCapture);
            if (surfaceTexture == null || this.mCapturing) {
                return false;
            }
            this.mCameraCapture.a(surfaceTexture);
            this.mCameraCapture.b(this.mConfig.c);
            this.mCameraCapture.b(this.mConfig.f);
            TXCLog.i(TAG, "startCapture, setHomeOriention = " + this.mConfig.r);
            this.mCameraCapture.d(this.mConfig.r);
            if (this.mCameraCapture.c(this.mConfig.o) == 0) {
                this.mCapturing = true;
                if (this.mVideoView != null) {
                    this.mVideoView.setFPS(this.mConfig.c);
                    this.mVideoView.setSurfaceTextureListener(this);
                    this.mVideoView.setNotifyListener(this);
                    this.mVideoView.a(this.mConfig.c);
                }
                return true;
            }
            this.mCapturing = false;
            TXLog.e(TAG, "startCapture fail!");
            onRecordError();
            return false;
        }
    }

    private void stopEncoder(final com.tencent.liteav.videoencoder.b bVar) {
        TXCGLSurfaceView tXCGLSurfaceView = this.mVideoView;
        if (tXCGLSurfaceView != null) {
            tXCGLSurfaceView.b(new Runnable() { // from class: com.tencent.ugc.TXUGCRecord.14
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bVar != null) {
                            bVar.a();
                            bVar.a((com.tencent.liteav.videoencoder.d) null);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private void startEncoder(int i, int i2) {
        TXCLog.i(TAG, "New encode size width = " + i + " height = " + i2 + ", mVideoView = " + this.mVideoView);
        stopEncoder(this.mVideoEncoder);
        this.mVideoEncoder = null;
        EGLContext eglGetCurrentContext = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        TXSVideoEncoderParam tXSVideoEncoderParam = new TXSVideoEncoderParam();
        tXSVideoEncoderParam.width = i;
        tXSVideoEncoderParam.height = i2;
        j jVar = this.mConfig;
        tXSVideoEncoderParam.fps = jVar.c;
        tXSVideoEncoderParam.fullIFrame = jVar.u;
        tXSVideoEncoderParam.glContext = eglGetCurrentContext;
        tXSVideoEncoderParam.annexb = true;
        tXSVideoEncoderParam.appendSpsPps = false;
        if (this.mUseSWEncoder) {
            this.mVideoEncoder = new com.tencent.liteav.videoencoder.b(2);
            tXSVideoEncoderParam.encoderMode = 1;
            tXSVideoEncoderParam.encoderProfile = 3;
        } else {
            this.mVideoEncoder = new com.tencent.liteav.videoencoder.b(1);
            tXSVideoEncoderParam.encoderMode = 3;
            tXSVideoEncoderParam.encoderProfile = 1;
        }
        tXSVideoEncoderParam.record = true;
        j jVar2 = this.mConfig;
        if (!jVar2.u) {
            this.mVideoEncoder.a(jVar2.d);
        } else if (this.mUseSWEncoder) {
            this.mVideoEncoder.a(24000);
        } else {
            this.mVideoEncoder.a(15000);
        }
        tXSVideoEncoderParam.realTime = true;
        tXSVideoEncoderParam.enableBlackList = false;
        this.mVideoEncoder.a((com.tencent.liteav.videoencoder.d) this);
        this.mVideoEncoder.a(tXSVideoEncoderParam);
    }

    private void encodeFrame(int i, int i2, int i3) {
        if (!(this.mVideoEncoder != null && this.mVideoWidth == i2 && this.mVideoHeight == i3)) {
            startEncoder(i2, i3);
        }
        this.mVideoEncoder.a(i, i2, i3, TXCTimeUtil.getTimeTick());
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
        j jVar = this.mConfig;
        int i = jVar.f1223a;
        if (i >= 0) {
            if (i == 0) {
                jVar.f1224b = 0;
                jVar.g = 360;
                jVar.h = 640;
                jVar.d = 2400;
                this.mCameraResolution = 4;
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.be);
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bi, 2400, "");
            } else if (i == 1) {
                jVar.f1224b = 1;
                jVar.g = 540;
                jVar.h = 960;
                jVar.d = 6500;
                this.mCameraResolution = 5;
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bf);
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bi, 6500, "");
            } else if (i != 2) {
                jVar.f1224b = 1;
                jVar.g = 540;
                jVar.h = 960;
                jVar.d = 6500;
                this.mCameraResolution = 5;
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bf);
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bi, 6500, "");
            } else {
                jVar.f1224b = 2;
                jVar.g = 720;
                jVar.h = 1280;
                jVar.d = 9600;
                this.mCameraResolution = 6;
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bg);
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bi, 9600, "");
            }
            j jVar2 = this.mConfig;
            int i2 = this.mFps;
            jVar2.c = i2;
            TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bj, i2, "");
        } else {
            int i3 = jVar.f1224b;
            if (i3 == 0) {
                jVar.g = 360;
                jVar.h = 640;
                this.mCameraResolution = 4;
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.be, 360, "360x640");
            } else if (i3 == 1) {
                jVar.g = 540;
                jVar.h = 960;
                this.mCameraResolution = 5;
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bf, 540, "540x960");
            } else if (i3 == 2) {
                jVar.g = 720;
                jVar.h = 1280;
                this.mCameraResolution = 6;
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bg, 720, "720x1280");
            } else if (i3 != 3) {
                jVar.g = 540;
                jVar.h = 960;
                this.mCameraResolution = 5;
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bf, 720, "720x1280");
            } else {
                jVar.g = 1080;
                jVar.h = 1920;
                this.mCameraResolution = 7;
                TXCDRApi.txReportDAU(this.mContext, com.tencent.liteav.basic.datareport.a.bh, 1080, "1080x1920");
            }
        }
        TXCLog.w(TAG, "record:camera init record param, width:" + this.mConfig.g + ",height:" + this.mConfig.h + ",bitrate:" + this.mConfig.d + ",fps:" + this.mConfig.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x004a, code lost:
        if (r5 < 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void calcVideoEncInfo() {
        int i;
        j jVar = this.mConfig;
        int i2 = jVar.h;
        if (i2 != 0) {
            int i3 = jVar.g;
            double d = i3 / i2;
            jVar.g = ((i3 + 15) / 16) * 16;
            jVar.h = ((i2 + 15) / 16) * 16;
            int i4 = jVar.g;
            int i5 = jVar.h;
            double d2 = (i4 - 16) / i5;
            double d3 = (i4 / i5) - d;
            double d4 = ((i4 + 16) / i5) - d;
            if (Math.abs(d3) < Math.abs(d4)) {
                int i6 = (Math.abs(d3) > Math.abs(d2 - d) ? 1 : (Math.abs(d3) == Math.abs(d2 - d) ? 0 : -1));
                i = this.mConfig.g;
            } else {
                int i7 = (Math.abs(d4) > Math.abs(d2 - d) ? 1 : (Math.abs(d4) == Math.abs(d2 - d) ? 0 : -1));
                i = this.mConfig.g;
                if (i7 < 0) {
                    i += 16;
                    jVar.g = i;
                }
                i -= 16;
                jVar.g = i;
            }
        }
    }

    private boolean onRecordProgress(long j) {
        float f;
        float f2;
        TXCLog.i(TAG, "onRecordProgress = " + j);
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
                TXCLog.i("CheckAudioPermission", "录音机被占用");
                return 1;
            } else if (audioRecord.read(sArr, 0, sArr.length) <= 0) {
                audioRecord.stop();
                audioRecord.release();
                TXCLog.i("CheckAudioPermission", "录音的结果为空");
                return -1;
            } else {
                audioRecord.stop();
                audioRecord.release();
                return 0;
            }
        } catch (Exception unused) {
            audioRecord.release();
            TXCLog.i("CheckAudioPermission", "无法进入录音初始状态");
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

    @Override // com.tencent.liteav.audio.d
    public void onRecordEncData(byte[] bArr, long j, int i, int i2, int i3) {
        c cVar = this.mMP4Muxer;
        if (cVar != null && this.mRecording) {
            cVar.a(bArr, 0, bArr.length, j * 1000, 0);
        }
    }

    @Override // com.tencent.liteav.audio.d
    public void onRecordError(int i, String str) {
        if (i == TXEAudioDef.TXE_AUDIO_RECORD_ERR_NO_MIC_PERMIT) {
            TXLog.e(TAG, "onRecordError, audio no mic permit");
            onRecordError();
        }
    }

    @Override // com.tencent.liteav.basic.e.m
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture) {
        TXCLog.i(TAG, "ugcRecord, onSurfaceTextureAvailable, surfaceTexture = " + surfaceTexture + ", mCapturing = " + this.mCapturing + ", mStartPreview = " + this.mStartPreview);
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

    @Override // com.tencent.liteav.basic.e.m
    public void onSurfaceTextureDestroy(SurfaceTexture surfaceTexture) {
        TXCLog.i(TAG, "ugcRecord, onSurfaceTextureDestroy, surfaceTexture = " + surfaceTexture + ", mCapturing = " + this.mCapturing);
        VideoCustomProcessListener videoCustomProcessListener = this.mCustomProcessListener;
        if (videoCustomProcessListener != null) {
            videoCustomProcessListener.onTextureDestroyed();
        }
        com.tencent.liteav.beauty.d dVar = this.mVideoPreprocessor;
        if (dVar != null) {
            dVar.a();
        }
        com.tencent.liteav.videoencoder.b bVar = this.mVideoEncoder;
        if (bVar != null) {
            bVar.a();
            this.mVideoEncoder.a((com.tencent.liteav.videoencoder.d) null);
            this.mVideoEncoder = null;
        }
    }

    @Override // com.tencent.liteav.beauty.e
    public int willAddWatermark(int i, int i2, int i3) {
        VideoCustomProcessListener videoCustomProcessListener = this.mCustomProcessListener;
        if (videoCustomProcessListener != null) {
            i = videoCustomProcessListener.onTextureCustomProcess(i, i2, i3);
        }
        TXCGLSurfaceView tXCGLSurfaceView = this.mVideoView;
        if (tXCGLSurfaceView != null) {
            tXCGLSurfaceView.a(i, false, this.mConfig.s, i2, i3);
        }
        return i;
    }

    @Override // com.tencent.liteav.beauty.e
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

    @Override // com.tencent.liteav.videoencoder.d
    public void onEncodeNAL(com.tencent.liteav.basic.g.b bVar, int i) {
        if (i == 0) {
            synchronized (this) {
                if (this.mMP4Muxer != null) {
                    if (!(bVar == null || bVar.nalData == null)) {
                        if (this.mStartMuxer) {
                            recordVideoData(bVar, bVar.nalData);
                        } else if (bVar.nalType == 0) {
                            MediaFormat a2 = com.tencent.liteav.basic.util.b.a(bVar.nalData, this.mVideoWidth, this.mVideoHeight);
                            if (a2 != null) {
                                this.mMP4Muxer.a(a2);
                                this.mMP4Muxer.a();
                                this.mStartMuxer = true;
                                this.mRecordStartTime = 0L;
                                TXLog.i(TAG, "onEncodeNAL, mMP4Muxer.start(), mStartMuxer = true");
                            }
                            recordVideoData(bVar, bVar.nalData);
                        }
                    }
                    return;
                }
                return;
            }
        }
        TXCLog.e(TAG, "onEncodeNAL error: " + i);
    }

    @Override // com.tencent.liteav.videoencoder.d
    public void onEncodeFormat(MediaFormat mediaFormat) {
        synchronized (this) {
            Log.i(TAG, "onEncodeFormat: " + mediaFormat.toString());
            if (this.mMP4Muxer != null) {
                this.mMP4Muxer.a(mediaFormat);
                if (!this.mStartMuxer) {
                    this.mMP4Muxer.a();
                    this.mStartMuxer = true;
                    TXLog.i(TAG, "onEncodeFormat, mMP4Muxer.start(), mStartMuxer = true");
                }
            }
        }
    }

    private void recordVideoData(com.tencent.liteav.basic.g.b bVar, byte[] bArr) {
        int i;
        if (this.mRecordStartTime == 0) {
            this.mRecordStartTime = bVar.pts;
        }
        MediaCodec.BufferInfo bufferInfo = bVar.info;
        if (bufferInfo == null) {
            i = bVar.nalType == 0 ? 1 : 0;
        } else {
            i = bufferInfo.flags;
        }
        if (onRecordProgress(bVar.pts - this.mRecordStartTime)) {
            this.mMP4Muxer.b(bArr, 0, bArr.length, bVar.pts * 1000, i);
        }
    }

    @Override // com.tencent.liteav.basic.e.m
    public int onTextureProcess(int i, float[] fArr) {
        if (this.mVideoPreprocessor != null) {
            j jVar = this.mConfig;
            int i2 = jVar.g;
            int i3 = jVar.h;
            int i4 = this.mCropWidth;
            int i5 = this.mCropHeight;
            int i6 = jVar.r;
            if (i6 == 2 || i6 == 0) {
                j jVar2 = this.mConfig;
                i2 = jVar2.h;
                i3 = jVar2.g;
                i4 = this.mCropHeight;
                i5 = this.mCropWidth;
            }
            if (this.mDisplayType != 0) {
                this.mVideoPreprocessor.a(com.tencent.liteav.basic.util.b.a(this.mCameraCapture.e(), this.mCameraCapture.f(), this.mCropHeight, this.mCropWidth));
                this.mVideoPreprocessor.a(i4, i5);
                this.mVideoView.setRendMode(1);
            } else {
                int e = this.mCameraCapture.e();
                int f = this.mCameraCapture.f();
                j jVar3 = this.mConfig;
                this.mVideoPreprocessor.a(com.tencent.liteav.basic.util.b.a(e, f, jVar3.h, jVar3.g));
                this.mVideoPreprocessor.a(i2, i3);
                this.mVideoView.setRendMode(this.mRenderMode);
            }
            this.mVideoPreprocessor.a(false);
            this.mVideoPreprocessor.a(this.mCameraCapture.c());
            this.mVideoPreprocessor.a(fArr);
            this.mVideoPreprocessor.a(i, this.mCameraCapture.e(), this.mCameraCapture.f(), this.mCameraCapture.c(), 4, 0);
        }
        return 0;
    }
}
