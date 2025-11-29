package com.wasai.agora.rtcwithfu.activities;

import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import cn.tillusory.sdk.TiSDKManager;
import cn.tillusory.tiui.TiPanelLayout;
import com.wasai.agora.p425a.RtcVideoConsumer;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.log.C6080Ls;
import io.agora.capture.video.camera.CameraVideoManager;
import io.agora.capture.video.camera.VideoCapture;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.agora.rtc.video.VideoEncoderConfiguration;

/* loaded from: classes2.dex */
public class TiChatActivity extends BaseActivity {
    private static final int CAPTURE_FRAME_RATE = 24;
    private static final int CAPTURE_HEIGHT = 720;
    private static final int CAPTURE_WIDTH = 1280;
    private static final String TAG = "TiChatActivity";
    private TextureView localVideo;
    private boolean mFinished;
    private int mRemoteUid = -1;
    private FrameLayout mRemoteViewContainer;
    private SensorManager mSensorManager;
    private CameraVideoManager mVideoManager;

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onError(int i) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onFirstRemoteVideoDecoded(int i, int i2, int i3, int i4) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onLastmileProbeResult(IRtcEngineEventHandler.LastmileProbeResult lastmileProbeResult) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onLastmileQuality(int i) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onLeaveChannel(IRtcEngineEventHandler.RtcStats rtcStats) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onLocalVideoStats(IRtcEngineEventHandler.LocalVideoStats localVideoStats) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onNetworkQuality(int i, int i2, int i3) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onRemoteAudioStats(IRtcEngineEventHandler.RemoteAudioStats remoteAudioStats) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onRemoteVideoStats(IRtcEngineEventHandler.RemoteVideoStats remoteVideoStats) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onRtcStats(IRtcEngineEventHandler.RtcStats rtcStats) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onUserEnableVideo(int i, boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            new TiPanelLayout(this).init(TiSDKManager.getInstance());
        } catch (Exception e) {
            e.printStackTrace();
        }
        addContentView(new TiPanelLayout(this).init(TiSDKManager.getInstance()), new FrameLayout.LayoutParams(-1, -1));
        initUI();
        initRoom();
        this.mSensorManager = (SensorManager) getSystemService("sensor");
        String sdkVersion = RtcEngine.getSdkVersion();
        String str = TAG;
        Log.i(str, "onCreate: agora sdk version " + sdkVersion);
    }

    private void initUI() {
        initRemoteViewLayout();
    }

    private void initRemoteViewLayout() {
        this.mRemoteViewContainer = (FrameLayout) findViewById(R.id.remote_video_view);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mRemoteViewContainer.getLayoutParams();
        layoutParams.width = displayMetrics.widthPixels / 3;
        layoutParams.height = displayMetrics.heightPixels / 3;
        this.mRemoteViewContainer.setLayoutParams(layoutParams);
    }

    private void initRoom() {
        initVideoModule();
        rtcEngine().setVideoSource(new RtcVideoConsumer());
        joinChannel();
    }

    private void initVideoModule() {
        this.mVideoManager = videoManager();
        this.mVideoManager.setCameraStateListener(new VideoCapture.VideoCaptureStateListener() { // from class: com.wasai.agora.rtcwithfu.activities.TiChatActivity.1
            @Override // io.agora.capture.video.camera.VideoCapture.VideoCaptureStateListener
            public void onFirstCapturedFrame(int i, int i2) {
                String str = TiChatActivity.TAG;
                Log.i(str, "onFirstCapturedFrame: " + i + "x" + i2);
            }

            @Override // io.agora.capture.video.camera.VideoCapture.VideoCaptureStateListener
            public void onCameraCaptureError(int i, String str) {
                String str2 = TiChatActivity.TAG;
                Log.i(str2, "onCameraCaptureError: error:" + i + " " + str);
                if (TiChatActivity.this.mVideoManager != null) {
                    TiChatActivity.this.mVideoManager.stopCapture();
                }
            }
        });
        this.mVideoManager.setPictureSize(CAPTURE_WIDTH, 720);
        this.mVideoManager.setFrameRate(24);
        this.mVideoManager.setFacing(0);
        this.mVideoManager.setLocalPreviewMirror(0);
        this.localVideo = (TextureView) findViewById(R.id.local_video_view);
        this.mVideoManager.setLocalPreview(this.localVideo);
    }

    private void joinChannel() {
        rtcEngine().setVideoEncoderConfiguration(new VideoEncoderConfiguration(VideoEncoderConfiguration.VD_640x360, VideoEncoderConfiguration.FRAME_RATE.FRAME_RATE_FPS_24, 0, VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_FIXED_PORTRAIT));
        rtcEngine().setClientRole(1);
        rtcEngine().enableLocalAudio(true);
        rtcEngine().joinChannel(null, getIntent().getStringExtra("ecHANEL"), null, 0);
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_close) {
            saveBitmapToSD();
            finish();
        } else if (id == R.id.btn_switch_camera) {
            onCameraChangeRequested();
        }
    }

    private void saveBitmapToSD() {
        try {
            if (this.localVideo != null) {
                C6080Ls.saveBitmapToSD("beauty.jpg", this.localVideo.getBitmap());
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        saveBitmapToSD();
        return super.onKeyUp(i, keyEvent);
    }

    private void onCameraChangeRequested() {
        this.mVideoManager.switchCamera();
    }

    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.mSensorManager.getDefaultSensor(1);
        this.mVideoManager.startCapture();
    }

    @Override // android.app.Activity
    public void finish() {
        this.mFinished = true;
        this.mVideoManager.stopCapture();
        rtcEngine().leaveChannel();
        super.finish();
    }

    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (!this.mFinished) {
            this.mVideoManager.stopCapture();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_base);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        setTitle(R.string.beauty_set);
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onJoinChannelSuccess(String str, int i, int i2) {
        String str2 = TAG;
        Log.i(str2, "onJoinChannelSuccess " + str + " " + (i & 4294967295L));
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onUserJoined(int i, int i2) {
        String str = TAG;
        Log.i(str, "onUserJoined " + (i & 4294967295L));
    }

    public void onRemoteVideoStateChanged(final int i, int i2, int i3, int i4) {
        String str = TAG;
        Log.i(str, "onRemoteVideoStateChanged " + (i & 4294967295L) + " " + i2 + " " + i3);
        if (this.mRemoteUid == -1 && i2 == 2) {
            runOnUiThread(new Runnable() { // from class: com.wasai.agora.rtcwithfu.activities.-$$Lambda$TiChatActivity$hpVKTwyf7kAhA4Q-goyLyi5cT34
                @Override // java.lang.Runnable
                public final void run() {
                    TiChatActivity.lambda$onRemoteVideoStateChanged$0(TiChatActivity.this, i);
                }
            });
        }
    }

    public static /* synthetic */ void lambda$onRemoteVideoStateChanged$0(TiChatActivity tiChatActivity, int i) {
        tiChatActivity.mRemoteUid = i;
        tiChatActivity.setRemoteVideoView(i);
    }

    private void setRemoteVideoView(int i) {
        SurfaceView CreateRendererView = RtcEngine.CreateRendererView(this);
        rtcEngine().setupRemoteVideo(new VideoCanvas(CreateRendererView, 1, i));
        this.mRemoteViewContainer.addView(CreateRendererView);
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onUserOffline(int i, int i2) {
        runOnUiThread(new Runnable() { // from class: com.wasai.agora.rtcwithfu.activities.-$$Lambda$TiChatActivity$ohR19uI44CJlwt2Lvcx3p2rj4Po
            @Override // java.lang.Runnable
            public final void run() {
                TiChatActivity.this.onRemoteUserLeft();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRemoteUserLeft() {
        this.mRemoteUid = -1;
        removeRemoteView();
    }

    private void removeRemoteView() {
        this.mRemoteViewContainer.removeAllViews();
    }
}
