package com.wasai.openlive.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.SurfaceView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.openlive.Constants;
import com.wasai.openlive.p441a.EventHandler;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;
import io.agora.rtc.video.VideoEncoderConfiguration;

/* loaded from: classes2.dex */
public abstract class RtcBaseActivity extends BaseActivity implements EventHandler {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        registerRtcEventHandler(this);
    }

    private void configVideo() {
        VideoEncoderConfiguration videoEncoderConfiguration = new VideoEncoderConfiguration(Constants.f23586b[config().m3330a()], VideoEncoderConfiguration.FRAME_RATE.FRAME_RATE_FPS_15, 0, VideoEncoderConfiguration.ORIENTATION_MODE.ORIENTATION_MODE_FIXED_PORTRAIT);
        videoEncoderConfiguration.mirrorMode = Constants.f23587c[config().m3320f()];
        rtcEngine().setVideoEncoderConfiguration(videoEncoderConfiguration);
    }

    public void joinChannel() {
        String string = getString(R.string.agora_access_token);
        if (!TextUtils.isEmpty(string)) {
            TextUtils.equals(string, "#YOUR ACCESS TOKEN#");
        }
        rtcEngine().setChannelProfile(1);
        rtcEngine().enableVideo();
        configVideo();
        rtcEngine().joinChannel(config().m3327b(), config().m3327b(), "", 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SurfaceView prepareRtcVideo(int i, boolean z) {
        SurfaceView CreateRendererView = RtcEngine.CreateRendererView(getApplicationContext());
        if (z) {
            rtcEngine().setupLocalVideo(new VideoCanvas(CreateRendererView, 1, 0, Constants.f23587c[config().m3323d()]));
        } else {
            rtcEngine().setupRemoteVideo(new VideoCanvas(CreateRendererView, 1, i, Constants.f23587c[config().m3321e()]));
        }
        return CreateRendererView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void removeRtcVideo(int i, boolean z) {
        if (z) {
            rtcEngine().setupLocalVideo(null);
        } else {
            rtcEngine().setupRemoteVideo(new VideoCanvas(null, 1, i));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeRtcEventHandler(this);
        rtcEngine().leaveChannel();
    }
}
