package com.gg.ssp.ggs;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.gg.ssp.R;
import com.gg.ssp.a.g;
import com.gg.ssp.config.d;
import com.gg.ssp.config.l;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.listener.SspSimpleCallback;
import com.gg.ssp.net.c;
import com.gg.ssp.ui.view.SspVideoView;
import com.gg.ssp.ui.view.a;
import com.gg.ssp.ui.widget.SspRoundProgressBar;
import com.gg.ssp.ui.widget.skip.b;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.util.List;

public class SspBaseActivity extends AppCompatActivity {
    protected static final String AD_BINDSBEAN_KEY = "AD_BINDSBEAN_KEY";
    protected static final String AD_VIDEO_TYPE_KEY = "AD_VIDEO_TYPE_KEY";
    private a clickListener = new a() {
        /* class com.gg.ssp.ggs.SspBaseActivity.AnonymousClass7 */

        /* access modifiers changed from: protected */
        @Override // com.gg.ssp.ui.view.a
        public void onNoDoubleClick(View view) {
            if (view.getId() == R.id.ssp_ad_video_volumeview) {
                if (SspBaseActivity.this.mSspVideoView == null) {
                    return;
                }
                if (!SspBaseActivity.this.mVolmeLayout.isSelected()) {
                    SspBaseActivity.this.mSspVideoView.setVolume(false);
                    SspBaseActivity.this.mVolmeLayout.setSelected(true);
                    return;
                }
                SspBaseActivity.this.mSspVideoView.setVolume(true);
                SspBaseActivity.this.mVolmeLayout.setSelected(false);
            } else if (view.getId() == R.id.ssp_ad_video_timer_skipview) {
                SspBaseActivity.this.skip();
            }
        }
    };
    private Runnable externalTimerRunnable = new Runnable() {
        /* class com.gg.ssp.ggs.SspBaseActivity.AnonymousClass4 */

        public void run() {
            if (SspBaseActivity.this.mSspVideoView != null && SspBaseActivity.this.mSspVideoView.b()) {
                if (SspBaseActivity.this.mDurationSeconds != 0) {
                    SspBaseActivity.access$1110(SspBaseActivity.this);
                    SspBaseActivity.this.mHandler.postDelayed(SspBaseActivity.this.externalTimerRunnable, 1000);
                } else if (!SspBaseActivity.this.mSspVideoView.d()) {
                    SspBaseActivity.this.setTimeoutError();
                }
            }
        }
    };
    private boolean isCanSkip;
    private boolean isRewardType;
    private SspEntity.BidsBean mBidsBean;
    private LinearLayout mBottomLayout;
    private LinearLayout mCloseView;
    private int mDurationSeconds;
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private SspRoundProgressBar mProgressBar;
    private FrameLayout mProgressLayout;
    private TextView mProgressTv;
    private TextView mSkipView;
    private SspSimpleCallback mSspSimpleCallback = new SspSimpleCallback() {
        /* class com.gg.ssp.ggs.SspBaseActivity.AnonymousClass2 */

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoStart() {
            super.onVideoStart();
            if (!(SspBaseActivity.this.mVolmeLayout == null || SspBaseActivity.this.mVolmeLayout.getVisibility() == 0)) {
                SspBaseActivity.this.mVolmeLayout.setVisibility(0);
            }
            if (SspBaseActivity.this.isRewardType) {
                if (SspBaseActivity.this.mProgressBar != null) {
                    SspBaseActivity.this.mProgressBar.setMax(SspBaseActivity.this.mSspVideoView.getDuration());
                }
                if (!(SspBaseActivity.this.mProgressLayout == null || SspBaseActivity.this.mProgressLayout.getVisibility() == 0)) {
                    SspBaseActivity.this.mProgressLayout.setVisibility(0);
                }
            } else if (!(SspBaseActivity.this.mSkipView == null || SspBaseActivity.this.mSkipView.getVisibility() == 0)) {
                SspBaseActivity.this.mSkipView.setVisibility(0);
            }
            if (!SspBaseActivity.this.isRewardType) {
                SspBaseActivity.this.startCountTimer();
            }
            if (SspBaseActivity.this.mHandler != null) {
                SspBaseActivity.this.mHandler.removeCallbacks(SspBaseActivity.this.timeOutRunnable);
            }
            if (SspBaseActivity.this.mDurationSeconds == 0) {
                int a = l.a().a("SP_VIDEO_TIMEOUT_WAITEXTRA_KEY", 15);
                SspBaseActivity sspBaseActivity = SspBaseActivity.this;
                sspBaseActivity.mDurationSeconds = (sspBaseActivity.mSspVideoView.getDuration() / 1000) + a;
                SspBaseActivity.this.mHandler.post(SspBaseActivity.this.externalTimerRunnable);
            }
            d.a().a(1);
            if (SspBaseActivity.this.mBottomLayout != null) {
                SspBaseActivity.this.mBottomLayout.postDelayed(new Runnable() {
                    /* class com.gg.ssp.ggs.SspBaseActivity.AnonymousClass2.AnonymousClass1 */

                    public void run() {
                        SspBaseActivity.this.showBottomInfoView();
                    }
                }, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoReward() {
            super.onVideoReward();
            d.a().a(4);
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoComplete() {
            super.onVideoComplete();
            d.a().a(3);
            SspBaseActivity.this.showLastInfoView();
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoCompleteGone() {
            super.onVideoCompleteGone();
            if (SspBaseActivity.this.mProgressLayout.getVisibility() != 8) {
                SspBaseActivity.this.mProgressLayout.setVisibility(8);
            }
            if (SspBaseActivity.this.mSkipView.getVisibility() != 8) {
                SspBaseActivity.this.mSkipView.setVisibility(8);
            }
            if (SspBaseActivity.this.mVolmeLayout.getVisibility() != 8) {
                SspBaseActivity.this.mVolmeLayout.setVisibility(8);
            }
            if (SspBaseActivity.this.mCloseView.getVisibility() != 0) {
                SspBaseActivity.this.mCloseView.setVisibility(0);
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoPause() {
            super.onVideoPause();
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoError(int i, String str) {
            super.onVideoError(i, str);
            if (SspBaseActivity.this.mSspVideoView != null) {
                SspBaseActivity.this.mSspVideoView.i();
            }
            d.a().a(2, i, str);
            SspBaseActivity.this.finish();
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoCountdown(int i, String str) {
            super.onVideoCountdown(i, str);
            if (i == 0) {
                try {
                    if (SspBaseActivity.this.mSspVideoView != null) {
                        SspBaseActivity.this.mSspVideoView.f();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (SspBaseActivity.this.isRewardType && SspBaseActivity.this.mProgressBar != null && SspBaseActivity.this.mProgressTv != null) {
                SspBaseActivity.this.mProgressBar.setProgress(i);
                SspBaseActivity.this.mProgressTv.setText(str);
            }
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoVolumeMute() {
            super.onVideoVolumeMute();
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoVolumeUnMute() {
            super.onVideoVolumeUnMute();
        }

        @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
        public void onVideoClose() {
            super.onVideoClose();
            d.a().a(5);
            SspBaseActivity.this.finish();
        }
    };
    private SspVideoView mSspVideoView;
    private FrameLayout mVolmeLayout;
    private boolean showBottomInfoViewTag;
    private boolean showLastInfoViewTag;
    private Runnable timeOutRunnable = new Runnable() {
        /* class com.gg.ssp.ggs.SspBaseActivity.AnonymousClass3 */

        public void run() {
            SspBaseActivity.this.setTimeoutError();
        }
    };

    @Override // android.support.v4.app.FragmentActivity
    public void onBackPressed() {
    }

    static /* synthetic */ int access$1110(SspBaseActivity sspBaseActivity) {
        int i = sspBaseActivity.mDurationSeconds;
        sspBaseActivity.mDurationSeconds = i - 1;
        return i;
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.SupportActivity, android.support.v4.app.FragmentActivity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.ssp_activity_fullvideo_layout);
        Intent intent = getIntent();
        if (intent != null) {
            this.mBidsBean = (SspEntity.BidsBean) intent.getParcelableExtra(AD_BINDSBEAN_KEY);
            this.isRewardType = intent.getBooleanExtra(AD_VIDEO_TYPE_KEY, false);
        }
        initView();
        initData();
    }

    private void initView() {
        this.mBottomLayout = (LinearLayout) findViewById(R.id.full_video_bottom_layout);
        this.mSspVideoView = (SspVideoView) findViewById(R.id.ssp_ad_video_videoview);
        this.mSspVideoView.setSspSimpleCallback(this.mSspSimpleCallback);
        this.mSspVideoView.a(findViewById(R.id.ssp_ad_video_bgview));
        this.mCloseView = (LinearLayout) findViewById(R.id.ssp_ad_video_closeview);
        this.mVolmeLayout = (FrameLayout) findViewById(R.id.ssp_ad_video_volumeview);
        this.mVolmeLayout.setOnClickListener(this.clickListener);
        this.mProgressLayout = (FrameLayout) findViewById(R.id.ssp_ad_video_progress_layout);
        this.mProgressBar = (SspRoundProgressBar) findViewById(R.id.ssp_ad_video_timer_progressbar);
        this.mProgressBar.setRoundColor(Color.parseColor("#666666"));
        this.mProgressBar.setRoundProgressColor(Color.parseColor("#FFFFFF"));
        this.mProgressBar.setRoundWidth(g.b(2.0f));
        this.mProgressTv = (TextView) findViewById(R.id.ssp_ad_video_timer_tv);
        this.mSkipView = (TextView) findViewById(R.id.ssp_ad_video_timer_skipview);
        this.mCloseView.setOnTouchListener(new com.gg.ssp.ui.widget.skip.a(new MySspTouchCallback(true), true));
        this.mSspVideoView.setOnTouchListener(new com.gg.ssp.ui.widget.skip.a(new MySspTouchCallback(false), true));
        this.mSspVideoView.a(findViewById(R.id.full_video_last_info_layout));
    }

    private void initData() {
        List<SspEntity.BidsBean.NativeBean.AssetsBean> assets;
        SspEntity.BidsBean bidsBean = this.mBidsBean;
        if (bidsBean != null) {
            SspEntity.BidsBean.NativeBean nativeX = bidsBean.getNativeX();
            if (this.mBidsBean != null && (assets = nativeX.getAssets()) != null) {
                SspEntity.BidsBean.NativeBean.AssetsBean.VideoBean a = d.a(nativeX.getAssets());
                if (a != null) {
                    String url = a.getUrl();
                    long size = a.getSize();
                    if (!TextUtils.isEmpty(url)) {
                        this.mSspVideoView.a(this.mBidsBean, true, false);
                        this.mSspVideoView.a(url, size);
                    }
                } else {
                    d.a().a(2, "video url is null");
                }
                String f = d.f(assets);
                if (!TextUtils.isEmpty(f)) {
                    c.a(f, (ImageView) findViewById(R.id.full_video_bottom_img));
                    c.a(f, (ImageView) findViewById(R.id.full_video_last_info_img));
                }
                String d = d.d(assets);
                if (!TextUtils.isEmpty(d)) {
                    ((TextView) findViewById(R.id.full_video_bottom_title_txt)).setText(d);
                    ((TextView) findViewById(R.id.full_video_last_info_title)).setText(d);
                }
                String e = d.e(assets);
                if (!TextUtils.isEmpty(e)) {
                    ((TextView) findViewById(R.id.full_video_bottom_desc_txt)).setText(e);
                    ((TextView) findViewById(R.id.full_video_last_info_desc)).setText(e);
                }
                this.mBottomLayout.setOnTouchListener(new com.gg.ssp.ui.widget.skip.a(new b() {
                    /* class com.gg.ssp.ggs.SspBaseActivity.AnonymousClass1 */

                    @Override // com.gg.ssp.ui.widget.skip.b
                    public void click(String str, String str2, String str3, String str4, String str5, String str6) {
                        if (SspBaseActivity.this.mBidsBean != null) {
                            d a = d.a();
                            SspBaseActivity sspBaseActivity = SspBaseActivity.this;
                            a.a(sspBaseActivity, sspBaseActivity.mBidsBean, str, str2, str3, str4, str5, str6);
                            d.a().a(9);
                        }
                    }
                }, true));
                startTimeout();
            }
        }
    }

    private void startTimeout() {
        this.mHandler.postDelayed(this.timeOutRunnable, (long) l.a().a("SP_VIDEO_TIMEOUT_BUFFER_KEY", 15000));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setTimeoutError() {
        SspSimpleCallback sspSimpleCallback = this.mSspSimpleCallback;
        if (sspSimpleCallback != null) {
            sspSimpleCallback.onVideoError(1038, "timeout");
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void startCountTimer() {
        if (!this.isCanSkip) {
            this.isCanSkip = true;
            new CountDownTimer(6000, 1000) {
                /* class com.gg.ssp.ggs.SspBaseActivity.AnonymousClass5 */

                public void onTick(long j) {
                    if (SspBaseActivity.this.mSkipView != null) {
                        int i = (int) (j / 1000);
                        if (i == 0) {
                            SspBaseActivity.this.mSkipView.setText(SspBaseActivity.this.getString(R.string.ssp_skip_bt_txt));
                            SspBaseActivity.this.mSkipView.setOnClickListener(SspBaseActivity.this.clickListener);
                            return;
                        }
                        SspBaseActivity.this.mSkipView.setText(String.valueOf(i));
                    }
                }

                public void onFinish() {
                    if (SspBaseActivity.this.mSkipView != null) {
                        SspBaseActivity.this.mSkipView.setText(SspBaseActivity.this.getString(R.string.ssp_skip_bt_txt));
                        SspBaseActivity.this.mSkipView.setOnClickListener(SspBaseActivity.this.clickListener);
                    }
                }
            }.start();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showBottomInfoView() {
        if (!this.showBottomInfoViewTag) {
            this.showBottomInfoViewTag = true;
            this.mBottomLayout.setVisibility(0);
            Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.ssp_bottom_in);
            loadAnimation.setDuration(300);
            this.mBottomLayout.startAnimation(loadAnimation);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showLastInfoView() {
        if (!this.showLastInfoViewTag) {
            this.showLastInfoViewTag = true;
            Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.ssp_bottom_out);
            loadAnimation.setDuration(300);
            loadAnimation.setAnimationListener(new Animation.AnimationListener() {
                /* class com.gg.ssp.ggs.SspBaseActivity.AnonymousClass6 */

                public void onAnimationRepeat(Animation animation) {
                }

                public void onAnimationStart(Animation animation) {
                }

                public void onAnimationEnd(Animation animation) {
                    SspBaseActivity.this.mBottomLayout.setVisibility(8);
                }
            });
            this.mBottomLayout.startAnimation(loadAnimation);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            getWindow().getDecorView().setSystemUiVisibility(hideBar(1));
        }
    }

    private int hideBar(int i) {
        int i2 = 256;
        if (Build.VERSION.SDK_INT >= 16) {
            if (i == 1) {
                i2 = 774;
            } else if (i == 2) {
                i2 = 1284;
            } else if (i == 3) {
                i2 = 770;
            }
        }
        return i2 | 4096;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void skip() {
        SspSimpleCallback sspSimpleCallback = this.mSspSimpleCallback;
        if (sspSimpleCallback != null) {
            sspSimpleCallback.onVideoSkip();
        }
        SspVideoView sspVideoView = this.mSspVideoView;
        if (sspVideoView != null) {
            sspVideoView.j();
        }
        closeVideo();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void closeVideo() {
        SspSimpleCallback sspSimpleCallback = this.mSspSimpleCallback;
        if (sspSimpleCallback != null) {
            sspSimpleCallback.onVideoClose();
        }
        SspVideoView sspVideoView = this.mSspVideoView;
        if (sspVideoView != null) {
            sspVideoView.k();
        }
    }

    /* access modifiers changed from: package-private */
    public class MySspTouchCallback implements b {
        private boolean isClose;

        private MySspTouchCallback(boolean z) {
            this.isClose = z;
        }

        @Override // com.gg.ssp.ui.widget.skip.b
        public void click(String str, String str2, String str3, String str4, String str5, String str6) {
            if (this.isClose) {
                if (l.a().b("SP_VIDEO_FRIST_CLICK_CLOSE_KEY", false) && SspBaseActivity.this.mBidsBean != null) {
                    String crid = SspBaseActivity.this.mBidsBean.getCrid();
                    if (!d.a().a(crid)) {
                        d a = d.a();
                        SspBaseActivity sspBaseActivity = SspBaseActivity.this;
                        a.a(sspBaseActivity, sspBaseActivity.mBidsBean, str, str2, str3, str4, str5, str6);
                        d.a().b(crid);
                        d.a().a(9);
                    }
                }
                SspBaseActivity.this.closeVideo();
            } else if (SspBaseActivity.this.mSspVideoView != null && SspBaseActivity.this.mSspVideoView.d() && SspBaseActivity.this.mBidsBean != null) {
                d a2 = d.a();
                SspBaseActivity sspBaseActivity2 = SspBaseActivity.this;
                a2.a(sspBaseActivity2, sspBaseActivity2.mBidsBean, str, str2, str3, str4, str5, str6);
                d.a().a(9);
            }
        }
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity
    public void onPause() {
        super.onPause();
        SspVideoView sspVideoView = this.mSspVideoView;
        if (sspVideoView != null) {
            sspVideoView.g();
        }
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity
    public void onResume() {
        super.onResume();
        SspVideoView sspVideoView = this.mSspVideoView;
        if (sspVideoView != null) {
            sspVideoView.h();
        }
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        SspVideoView sspVideoView = this.mSspVideoView;
        if (sspVideoView != null) {
            sspVideoView.i();
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.ssp_page_in_left, R.anim.ssp_page_out_right);
    }
}
