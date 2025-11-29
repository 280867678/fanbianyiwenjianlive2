package com.wasai.apk.activity;

import android.support.constraint.ConstraintLayout;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import butterknife.BindView;
import butterknife.OnClick;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.view.ThridSwitchSeekBar;
import com.wasai.openlive.p443c.BeautyConstants;
import io.agora.rtc.RtcEngine;
import io.agora.rtc.video.VideoCanvas;

/* loaded from: classes2.dex */
public class SetBeautyActivity extends BaseActivity {
    @BindView
    ImageView beautyBtn;
    private BeautyConstants beautyConstants;
    @BindView

    /* renamed from: ff */
    FrameLayout f21191ff;
    private boolean isOpen;
    public int l_seekBar;
    @BindView
    SeekBar lightening;
    public int lighteningContrastLevel;
    @BindView
    ThridSwitchSeekBar lighteningContrastLevel_seekbar;
    public float lighteningLevel;
    @BindView
    ConstraintLayout mContentFl;
    private RtcEngine mRtcEngine;
    @BindView
    SeekBar redness;
    public float rednessLevel;
    @BindView
    SeekBar smoothness;
    public float smoothnessLevel;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_set_beauty_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initBeautyView();
        initStart();
    }

    private void initStart() {
        this.mRtcEngine = AppManager.m4489h().m4499b();
        if (this.mRtcEngine != null) {
            rtcEngine().setChannelProfile(1);
            this.mRtcEngine.enableVideo();
            this.mRtcEngine.setClientRole(1);
            this.mRtcEngine.startPreview();
            delayShow();
        }
    }

    private void delayShow() {
        getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.SetBeautyActivity.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    RtcEngine unused = SetBeautyActivity.this.mRtcEngine;
                    SurfaceView CreateRendererView = RtcEngine.CreateRendererView(SetBeautyActivity.this);
                    SetBeautyActivity.this.mRtcEngine.setupLocalVideo(new VideoCanvas(CreateRendererView, 1, Integer.parseInt(SetBeautyActivity.this.getUserId()), SetBeautyActivity.this.getRequestedOrientation()));
                    SetBeautyActivity.this.mContentFl.addView(CreateRendererView);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }, 10L);
    }

    @OnClick
    public void onClick(View view) {
        RtcEngine rtcEngine;
        int id = view.getId();
        if (id == R.id.finish_iv) {
            RtcEngine rtcEngine2 = this.mRtcEngine;
            if (rtcEngine2 != null) {
                rtcEngine2.leaveChannel();
                this.mRtcEngine = null;
            }
            finish();
        } else if (id == R.id.live_btn_beautification) {
            ImageView imageView = this.beautyBtn;
            imageView.setSelected(!imageView.isSelected());
            this.isOpen = this.beautyBtn.isSelected();
            rtcEngine().setBeautyEffectOptions(this.isOpen, this.beautyConstants);
        } else if (id == R.id.switch_iv && (rtcEngine = this.mRtcEngine) != null) {
            rtcEngine.switchCamera();
        }
    }

    private void initBeautyView() {
        this.isOpen = SharedPreferenceHelper.m4311p(this);
        this.beautyBtn.setSelected(SharedPreferenceHelper.m4311p(this));
        this.lighteningContrastLevel = SharedPreferenceHelper.m4310q(this);
        this.lighteningLevel = SharedPreferenceHelper.m4316l(this, "lighteningLevel");
        this.smoothnessLevel = SharedPreferenceHelper.m4316l(this, "smoothnessLevel");
        this.rednessLevel = SharedPreferenceHelper.m4316l(this, "rednessLevel");
        int i = this.lighteningContrastLevel;
        if (i == 1) {
            i = 1;
        }
        float f = this.lighteningLevel;
        if (f == 0.7f) {
            f = 0.7f;
        }
        float f2 = this.smoothnessLevel;
        if (f2 == 0.5f) {
            f2 = 0.5f;
        }
        float f3 = this.rednessLevel;
        if (f3 == 0.1f) {
            f3 = 0.1f;
        }
        this.beautyConstants = new BeautyConstants(i, f, f2, f3);
        onBeautyClick(this.beautyBtn, this.beautyConstants);
        this.lighteningContrastLevel_seekbar.setProgress(this.l_seekBar);
        this.lighteningContrastLevel_seekbar.setSeekTouchListenr(new ThridSwitchSeekBar.AbstractC6106a() { // from class: com.wasai.apk.activity.SetBeautyActivity.2
            @Override // com.wasai.apk.view.ThridSwitchSeekBar.AbstractC6106a
            /* renamed from: a */
            public void mo3626a(SeekBar seekBar) {
                SetBeautyActivity.this.beautyConstants.m3271a(2);
                SetBeautyActivity setBeautyActivity = SetBeautyActivity.this;
                setBeautyActivity.onBeautyClick(setBeautyActivity.beautyBtn, SetBeautyActivity.this.beautyConstants);
                SetBeautyActivity setBeautyActivity2 = SetBeautyActivity.this;
                setBeautyActivity2.lighteningContrastLevel = 2;
                setBeautyActivity2.l_seekBar = 5;
            }

            @Override // com.wasai.apk.view.ThridSwitchSeekBar.AbstractC6106a
            /* renamed from: b */
            public void mo3625b(SeekBar seekBar) {
                SetBeautyActivity.this.beautyConstants.m3271a(1);
                SetBeautyActivity setBeautyActivity = SetBeautyActivity.this;
                setBeautyActivity.onBeautyClick(setBeautyActivity.beautyBtn, SetBeautyActivity.this.beautyConstants);
                SetBeautyActivity setBeautyActivity2 = SetBeautyActivity.this;
                setBeautyActivity2.lighteningContrastLevel = 1;
                setBeautyActivity2.l_seekBar = 50;
            }

            @Override // com.wasai.apk.view.ThridSwitchSeekBar.AbstractC6106a
            /* renamed from: c */
            public void mo3624c(SeekBar seekBar) {
                SetBeautyActivity.this.beautyConstants.m3271a(0);
                SetBeautyActivity setBeautyActivity = SetBeautyActivity.this;
                setBeautyActivity.lighteningContrastLevel = 0;
                setBeautyActivity.l_seekBar = 95;
            }
        });
        this.lightening.setProgress((int) (this.lighteningLevel * 100.0f));
        this.lightening.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.wasai.apk.activity.SetBeautyActivity.3
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                float f4 = i2 / 100.0f;
                SetBeautyActivity.this.beautyConstants.m3272a(f4);
                SetBeautyActivity setBeautyActivity = SetBeautyActivity.this;
                setBeautyActivity.onBeautyClick(setBeautyActivity.beautyBtn, SetBeautyActivity.this.beautyConstants);
                SetBeautyActivity.this.lighteningLevel = f4;
            }
        });
        this.smoothness.setProgress((int) (this.smoothnessLevel * 100.0f));
        this.smoothness.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.wasai.apk.activity.SetBeautyActivity.4
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                float f4 = i2 / 100.0f;
                SetBeautyActivity.this.beautyConstants.m3270b(f4);
                SetBeautyActivity setBeautyActivity = SetBeautyActivity.this;
                setBeautyActivity.onBeautyClick(setBeautyActivity.beautyBtn, SetBeautyActivity.this.beautyConstants);
                SetBeautyActivity.this.smoothnessLevel = f4;
            }
        });
        this.redness.setProgress((int) (this.rednessLevel * 100.0f));
        this.redness.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.wasai.apk.activity.SetBeautyActivity.5
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i2, boolean z) {
                float f4 = i2 / 100.0f;
                SetBeautyActivity.this.beautyConstants.m3269c(f4);
                SetBeautyActivity setBeautyActivity = SetBeautyActivity.this;
                setBeautyActivity.onBeautyClick(setBeautyActivity.beautyBtn, SetBeautyActivity.this.beautyConstants);
                SetBeautyActivity.this.rednessLevel = f4;
            }
        });
    }

    public void onBeautyClick(View view, BeautyConstants aVar) {
        rtcEngine().setBeautyEffectOptions(view.isSelected(), aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.mRtcEngine != null) {
            this.mRtcEngine = null;
        }
        SharedPreferenceHelper.m4334d(this, this.isOpen);
        if (this.isOpen) {
            SharedPreferenceHelper.m4340c(this, this.lighteningContrastLevel);
            SharedPreferenceHelper.m4350a(this, "lighteningLevel", this.lighteningLevel);
            SharedPreferenceHelper.m4350a(this, "smoothnessLevel", this.smoothnessLevel);
            SharedPreferenceHelper.m4350a(this, "rednessLevel", this.rednessLevel);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }
}
