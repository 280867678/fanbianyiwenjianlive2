package com.wasai.openlive.activities;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.support.p025v4.graphics.drawable.RoundedBitmapDrawable;
import android.support.p025v4.graphics.drawable.RoundedBitmapDrawableFactory;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.openlive.Constants;
import com.wasai.openlive.p442b.LocalStatsData;
import com.wasai.openlive.p442b.RemoteStatsData;
import com.wasai.openlive.p442b.StatsData;
import com.wasai.openlive.p444ui.VideoGridContainer;
import io.agora.rtc.IRtcEngineEventHandler;
import io.agora.rtc.video.VideoEncoderConfiguration;

/* loaded from: classes2.dex */
public class LiveActivity extends RtcBaseActivity {
    private static final String TAG = "LiveActivity";
    private ImageView mMuteAudioBtn;
    private ImageView mMuteVideoBtn;
    private VideoEncoderConfiguration.VideoDimensions mVideoDimension;
    private VideoGridContainer mVideoGridContainer;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return null;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onJoinChannelSuccess(String str, int i, int i2) {
    }

    public void onMoreClicked(View view) {
    }

    public void onPushStreamClicked(View view) {
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onUserJoined(int i, int i2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.openlive.activities.RtcBaseActivity, com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.support.p025v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_live_room);
        initUI();
        initData();
    }

    private void initUI() {
        TextView textView = (TextView) findViewById(R.id.live_room_name);
        textView.setText(config().m3327b());
        textView.setSelected(true);
        initUserIcon();
        int intExtra = getIntent().getIntExtra("key_client_role", 2);
        boolean z = intExtra == 1;
        this.mMuteVideoBtn = (ImageView) findViewById(R.id.live_btn_mute_video);
        this.mMuteVideoBtn.setActivated(z);
        this.mMuteAudioBtn = (ImageView) findViewById(R.id.live_btn_mute_audio);
        this.mMuteAudioBtn.setActivated(z);
        ImageView imageView = (ImageView) findViewById(R.id.live_btn_beautification);
        imageView.setActivated(true);
        rtcEngine().setBeautyEffectOptions(imageView.isActivated(), Constants.f23585a);
        this.mVideoGridContainer = (VideoGridContainer) findViewById(R.id.live_video_grid_layout);
        this.mVideoGridContainer.setStatsManager(statsManager());
        rtcEngine().setClientRole(intExtra);
        if (z) {
            startBroadcast();
        }
    }

    private void initUserIcon() {
        RoundedBitmapDrawable a = RoundedBitmapDrawableFactory.m24179a(getResources(), BitmapFactory.decodeResource(getResources(), R.drawable.default_head));
        a.m24184a(true);
        ((ImageView) findViewById(R.id.live_name_board_icon)).setImageDrawable(a);
    }

    private void initData() {
        this.mVideoDimension = Constants.f23586b[config().m3330a()];
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onGlobalLayoutCompleted() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.live_room_top_layout);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.height = this.mStatusBarHeight + relativeLayout.getMeasuredHeight();
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setPadding(0, this.mStatusBarHeight, 0, 0);
    }

    private void startBroadcast() {
        rtcEngine().setClientRole(1);
        this.mVideoGridContainer.m3263a(0, prepareRtcVideo(0, true), true);
        this.mMuteAudioBtn.setActivated(true);
    }

    private void stopBroadcast() {
        rtcEngine().setClientRole(2);
        removeRtcVideo(0, true);
        this.mVideoGridContainer.m3262a(0, true);
        this.mMuteAudioBtn.setActivated(false);
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onUserOffline(final int i, int i2) {
        runOnUiThread(new Runnable() { // from class: com.wasai.openlive.activities.LiveActivity.1
            @Override // java.lang.Runnable
            public void run() {
                LiveActivity.this.removeRemoteUser(i);
            }
        });
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onFirstRemoteVideoDecoded(final int i, int i2, int i3, int i4) {
        runOnUiThread(new Runnable() { // from class: com.wasai.openlive.activities.LiveActivity.2
            @Override // java.lang.Runnable
            public void run() {
                LiveActivity.this.renderRemoteUser(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderRemoteUser(int i) {
        this.mVideoGridContainer.m3263a(i, prepareRtcVideo(i, false), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRemoteUser(int i) {
        removeRtcVideo(i, false);
        this.mVideoGridContainer.m3262a(i, false);
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onLocalVideoStats(IRtcEngineEventHandler.LocalVideoStats localVideoStats) {
        LocalStatsData aVar;
        if (statsManager().m3279a() && (aVar = (LocalStatsData) statsManager().m3274b(0)) != null) {
            aVar.m3288h(this.mVideoDimension.width);
            aVar.m3287i(this.mVideoDimension.height);
            aVar.m3285j(localVideoStats.sentFrameRate);
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onRtcStats(IRtcEngineEventHandler.RtcStats rtcStats) {
        LocalStatsData aVar;
        if (statsManager().m3279a() && (aVar = (LocalStatsData) statsManager().m3274b(0)) != null) {
            aVar.m3317a(rtcStats.lastmileDelay);
            aVar.m3314b(rtcStats.txVideoKBitRate);
            aVar.m3312c(rtcStats.rxVideoKBitRate);
            aVar.m3310d(rtcStats.txAudioKBitRate);
            aVar.m3308e(rtcStats.rxAudioKBitRate);
            aVar.m3318a(rtcStats.cpuAppUsage);
            aVar.m3315b(rtcStats.cpuAppUsage);
            aVar.m3306f(rtcStats.txPacketLossRate);
            aVar.m3304g(rtcStats.rxPacketLossRate);
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onNetworkQuality(int i, int i2, int i3) {
        StatsData b;
        if (statsManager().m3279a() && (b = statsManager().m3274b(i)) != null) {
            b.m3289c(statsManager().m3273c(i2));
            b.m3290b(statsManager().m3273c(i3));
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onRemoteVideoStats(IRtcEngineEventHandler.RemoteVideoStats remoteVideoStats) {
        RemoteStatsData bVar;
        if (statsManager().m3279a() && (bVar = (RemoteStatsData) statsManager().m3274b(remoteVideoStats.uid)) != null) {
            bVar.m3288h(remoteVideoStats.width);
            bVar.m3287i(remoteVideoStats.height);
            bVar.m3285j(remoteVideoStats.rendererOutputFrameRate);
            bVar.m3300a(remoteVideoStats.delay);
        }
    }

    @Override // com.wasai.apk.base.BaseActivity, com.wasai.openlive.p441a.EventHandler
    public void onRemoteAudioStats(IRtcEngineEventHandler.RemoteAudioStats remoteAudioStats) {
        RemoteStatsData bVar;
        if (statsManager().m3279a() && (bVar = (RemoteStatsData) statsManager().m3274b(remoteAudioStats.uid)) != null) {
            bVar.m3297b(remoteAudioStats.networkTransportDelay);
            bVar.m3295c(remoteAudioStats.jitterBufferDelay);
            bVar.m3293d(remoteAudioStats.audioLossRate);
            bVar.m3299a(statsManager().m3273c(remoteAudioStats.quality));
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        statsManager().m3275b();
    }

    public void onLeaveClicked(View view) {
        finish();
    }

    public void onSwitchCameraClicked(View view) {
        rtcEngine().switchCamera();
    }

    public void onBeautyClicked(View view) {
        view.setActivated(!view.isActivated());
        rtcEngine().setBeautyEffectOptions(view.isActivated(), Constants.f23585a);
    }

    public void onMuteAudioClicked(View view) {
        if (this.mMuteVideoBtn.isActivated()) {
            rtcEngine().muteLocalAudioStream(view.isActivated());
            view.setActivated(!view.isActivated());
        }
    }

    public void onMuteVideoClicked(View view) {
        if (view.isActivated()) {
            stopBroadcast();
        } else {
            startBroadcast();
        }
        view.setActivated(!view.isActivated());
    }
}
