package com.blmvl.blvl.videoplayer;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.support.p004v7.app.AppCompatActivity;
import android.support.p004v7.widget.TooltipCompatHandler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.BuyMemberActivity;
import com.blmvl.blvl.activity.MyQRCodeActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.dialog.RechargeCoinDialogFragment;
import com.blmvl.blvl.event.CurSelectVideoIdEvent;
import com.blmvl.blvl.videoplayer.HVideoPlayer;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.ResizableImageView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.util.HashMap;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p108f.UnlockFullVersionDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.PlayNumUtil;
import p067e.p103c.p104a.p113k.SpUtil;
import p067e.p130f.p131a.p135d.C4326m;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.L;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p130f.p131a.p135d.WordUtil;
import p067e.p291s.p292a.p295f.GSYVideoProgressListener;
import p522h.p523a.p524a.EventBus;

/* loaded from: classes.dex */
public class HVideoPlayer extends StandardGSYVideoPlayer implements View.OnClickListener {
    public boolean isSubmited = false;
    public TextView mBtnGoInvite;
    public CustomTextView mBtnPayCoin;
    public TextView mBtnRechargeVip;
    public int mCurSeconds;
    public int mCurVideoDuration;
    public ImageView mImgSeekBack;
    public ImageView mImgSeekTo;
    public ImageView mImgStatus;
    public ResizableImageView mImgThumb;
    public LinearLayout mLayoutCoinVideoHint;
    public LinearLayout mLayoutRunOutHint;
    public FrameLayout mLayoutWatchVideoHint;
    public RelativeLayout mSurfaceContainer;
    public CustomTextView mTvCoinNum;
    public VideoBean mVideoBean;

    public HVideoPlayer(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buyVideoByCoin() {
        VideoBean videoBean = this.mVideoBean;
        if (videoBean != null) {
            HttpUtil.m9741b(videoBean.getId(), new HttpCallback() { // from class: com.blmvl.blvl.videoplayer.HVideoPlayer.3
                @Override // p067e.p103c.p104a.p111i.HttpCallback
                public void onError() {
                    super.onError();
                }

                @Override // p067e.p103c.p104a.p111i.HttpCallback
                public void onException(int i, String str) {
                    super.onException(i, str);
                    if (i == 1008) {
                        try {
                            new RechargeCoinDialogFragment().show(((AppCompatActivity) HVideoPlayer.this.getContext()).getSupportFragmentManager(), String.valueOf(HVideoPlayer.this.mVideoBean.getId()));
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    if (!TextUtils.isEmpty(str)) {
                        ToastUtil.m9102c(HVideoPlayer.this.getContext(), str);
                    }
                }

                @Override // p067e.p103c.p104a.p111i.HttpCallback
                public void onNetworkError() {
                    super.onNetworkError();
                }

                @Override // p067e.p103c.p104a.p111i.HttpCallback
                public void onSuccess(String str, String str2, boolean z, boolean z2) {
                    super.onSuccess(str, str2, z, z2);
                    EventBus.m309d().m320a(new CurSelectVideoIdEvent(HVideoPlayer.this.mVideoBean.getId()));
                    ToastUtil.m9102c(HVideoPlayer.this.getContext(), HVideoPlayer.this.getContext().getString(R.string.str_buy_success));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buyVideoByTicket() {
        VideoBean videoBean = this.mVideoBean;
        if (videoBean != null) {
            HttpUtil.m9650q(videoBean.getId(), new HttpCallback() { // from class: com.blmvl.blvl.videoplayer.HVideoPlayer.2
                @Override // p067e.p103c.p104a.p111i.HttpCallback
                public void onException(int i, String str) {
                    super.onException(i, str);
                    try {
                        if (!TextUtils.isEmpty(str)) {
                            ToastUtil.m9102c(HVideoPlayer.this.getContext(), str);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                @Override // p067e.p103c.p104a.p111i.HttpCallback
                public void onSuccess(String str, String str2, boolean z, boolean z2) {
                    super.onSuccess(str, str2, z, z2);
                    try {
                        EventBus.m309d().m320a(new CurSelectVideoIdEvent(HVideoPlayer.this.mVideoBean.getId()));
                        ToastUtil.m9102c(HVideoPlayer.this.getContext(), HVideoPlayer.this.getContext().getString(R.string.str_buy_success));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
    }

    private void hideAllHintView() {
        this.mLayoutWatchVideoHint.setVisibility(8);
        this.mLayoutCoinVideoHint.setVisibility(8);
        this.mLayoutRunOutHint.setVisibility(8);
    }

    private void hideThumbView() {
        if (this.mImgThumb.getVisibility() == 0) {
            setViewShowState(this.mImgThumb, 8);
        }
    }

    private void initAction() {
        try {
            this.mImgStatus.setOnClickListener(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initSuperView() {
        this.mTitleTextView = (TextView) findViewById(R.id.title);
        this.mBackButton = (ImageView) findViewById(R.id.back);
        this.mCurrentTimeTextView = (TextView) findViewById(R.id.current);
        this.mProgressBar = (SeekBar) findViewById(R.id.progress);
        this.mTotalTimeTextView = (TextView) findViewById(R.id.total);
        this.mLockScreen = (ImageView) findViewById(R.id.lock_screen);
        this.mLoadingProgressBar = findViewById(R.id.loading);
        this.mBottomProgressBar = (ProgressBar) findViewById(R.id.bottom_progressbar);
        if (isIfCurrentIsFullscreen()) {
            this.mTitleTextView.setVisibility(0);
        } else {
            this.mTitleTextView.setVisibility(8);
        }
    }

    private void initViews() {
        initSuperView();
        this.mSurfaceContainer = (RelativeLayout) findViewById(R.id.surface_container);
        this.mImgStatus = (ImageView) findViewById(R.id.img_status);
        this.mFullscreenButton = (ImageView) findViewById(R.id.fullscreen);
        this.mImgThumb = (ResizableImageView) findViewById(R.id.img_thumb);
        this.mLayoutWatchVideoHint = (FrameLayout) findViewById(R.id.layout_watch_video_hint);
        this.mLayoutCoinVideoHint = (LinearLayout) findViewById(R.id.layout_coin_video_hint);
        this.mLayoutRunOutHint = (LinearLayout) findViewById(R.id.layout_run_out_hint);
        this.mTvCoinNum = (CustomTextView) findViewById(R.id.tv_coin_num);
        this.mBtnGoInvite = (TextView) findViewById(R.id.btn_go_invite);
        this.mBtnRechargeVip = (TextView) findViewById(R.id.btn_recharge_vip);
        this.mBtnGoInvite.setOnClickListener(this);
        this.mBtnRechargeVip.setOnClickListener(this);
        this.mLayoutCoinVideoHint.setPadding(DpUtil.m9101a(getContext(), 12), DpUtil.m9101a(getContext(), 12), DpUtil.m9101a(getContext(), 12), DpUtil.m9101a(getContext(), 12));
        this.mLayoutRunOutHint.setPadding(DpUtil.m9101a(getContext(), 12), DpUtil.m9101a(getContext(), 12), DpUtil.m9101a(getContext(), 12), DpUtil.m9101a(getContext(), 12));
        this.mBtnPayCoin = (CustomTextView) findViewById(R.id.btn_pay_coin);
        this.mBtnPayCoin.setOnClickListener(this);
        this.mImgSeekBack = (ImageView) findViewById(R.id.img_seek_back);
        this.mImgSeekTo = (ImageView) findViewById(R.id.img_seek_to);
        this.mImgSeekBack.setOnClickListener(this);
        this.mImgSeekTo.setOnClickListener(this);
        if (isIfCurrentIsFullscreen()) {
            this.mImgSeekBack.setVisibility(0);
            this.mImgSeekTo.setVisibility(0);
            return;
        }
        this.mImgSeekBack.setVisibility(8);
        this.mImgSeekTo.setVisibility(8);
    }

    private void showBuyDialog() {
        if (this.mVideoBean != null) {
            UnlockFullVersionDialog m0Var = new UnlockFullVersionDialog(getContext(), this.mVideoBean);
            m0Var.m9895a(new UnlockFullVersionDialog.AbstractC4144a() { // from class: com.blmvl.blvl.videoplayer.HVideoPlayer.1
                @Override // p067e.p103c.p104a.p108f.UnlockFullVersionDialog.AbstractC4144a
                public void onBuyTicket() {
                    HVideoPlayer.this.buyVideoByTicket();
                }

                @Override // p067e.p103c.p104a.p108f.UnlockFullVersionDialog.AbstractC4144a
                public void onConfirmBuy() {
                    HVideoPlayer.this.buyVideoByCoin();
                }
            });
            C4326m.m9108a(getContext(), m0Var);
        }
    }

    private void showCoinVideoHintView() {
        this.mLayoutWatchVideoHint.setVisibility(0);
        this.mLayoutCoinVideoHint.setVisibility(0);
        this.mLayoutRunOutHint.setVisibility(8);
    }

    private void showRunOutView() {
        this.mLayoutWatchVideoHint.setVisibility(0);
        this.mLayoutCoinVideoHint.setVisibility(8);
        this.mLayoutRunOutHint.setVisibility(0);
    }

    private void showThumbView() {
        if (this.mImgThumb.getVisibility() != 0) {
            setViewShowState(this.mImgThumb, 0);
        }
    }

    private void startPlayVideo(VideoBean videoBean) {
        try {
            if (!TextUtils.isEmpty(videoBean.getPlay_url())) {
                setUp(videoBean.getPlay_url(), true, WordUtil.m9084a(videoBean.getTitle()));
                startPlayLogic();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void subWatchLog() {
        try {
            if (this.mVideoBean == null) {
                return;
            }
            if (this.mVideoBean.getUser() == null || AppUser.getInstance().getUser() == null || this.mVideoBean.getUser().getUid() != AppUser.getInstance().getUser().getUid()) {
                HashMap hashMap = new HashMap();
                hashMap.put(String.valueOf(this.mVideoBean.getId()), Integer.valueOf(this.mCurSeconds));
                SpUtil.m9573D().m9528l(JSON.toJSONString(hashMap));
                PlayNumUtil.m9398b().m9400a(this.mVideoBean);
            }
        } catch (Exception e) {
            try {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void updateStartImg() {
        try {
            if (!(this.mCurrentState == 2 || this.mCurrentState == 0 || this.mCurrentState == 1 || this.mCurrentState == 3)) {
                this.mImgStatus.setImageResource(R.drawable.icon_video_play);
            }
            this.mImgStatus.setImageResource(R.drawable.icon_video_pause);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20177a(int i, int i2, int i3, int i4) {
        try {
            this.mCurSeconds = i3 / 1000;
            this.mCurVideoDuration = i4 / 1000;
            this.mProgressBar.setProgress(i);
            this.mProgressBar.setSecondaryProgress(i2);
            if (this.mCurSeconds > 0 && !this.isSubmited) {
                this.isSubmited = true;
                subWatchLog();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToClear() {
        super.changeUiToClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToCompleteClear() {
        super.changeUiToCompleteClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPauseClear() {
        super.changeUiToPauseClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingBufferingClear() {
        super.changeUiToPlayingBufferingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPrepareingClear() {
        super.changeUiToPrepareingClear();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.view_h_video_player;
    }

    public ImageView getLockView() {
        return this.mLockScreen;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void hideAllWidget() {
        super.hideAllWidget();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        try {
            initViews();
            initAction();
            setGSYVideoProgressListener(new GSYVideoProgressListener() { // from class: e.c.a.l.a
                @Override // p067e.p291s.p292a.p295f.GSYVideoProgressListener
                /* renamed from: a */
                public final void mo4673a(int i, int i2, int i3, int i4) {
                    HVideoPlayer.this.m20177a(i, i2, i3, i4);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.img_status) {
            clickStartIcon();
        } else if (view.getId() == R.id.back) {
            if (!isIfCurrentIsFullscreen()) {
                ((Activity) getContext()).finish();
            }
        } else if (view.getId() == R.id.btn_go_invite) {
            if (isIfCurrentIsFullscreen()) {
                onBackFullscreen();
            } else {
                MyQRCodeActivity.m21004a(getContext());
            }
        } else if (view.getId() == R.id.btn_recharge_vip) {
            if (isIfCurrentIsFullscreen()) {
                onBackFullscreen();
            } else {
                BuyMemberActivity.m21257a(getContext());
            }
        } else if (view.getId() == R.id.btn_pay_coin) {
            try {
                if (isIfCurrentIsFullscreen()) {
                    onBackFullscreen();
                } else {
                    showBuyDialog();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (view.getId() == R.id.img_seek_back) {
            if (this.mCurrentState == 2) {
                getGSYVideoManager().seekTo(Math.max(getGSYVideoManager().getCurrentPosition() - TooltipCompatHandler.HOVER_HIDE_TIMEOUT_MS, 0L));
            }
        } else if (view.getId() == R.id.img_seek_to && this.mCurrentState == 2) {
            getGSYVideoManager().seekTo(Math.min(getGSYVideoManager().getCurrentPosition() + TooltipCompatHandler.HOVER_HIDE_TIMEOUT_MS, getGSYVideoManager().getDuration()));
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void onClickUiToggle() {
        if (isIfCurrentIsFullscreen()) {
            super.onClickUiToggle();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, p067e.p291s.p292a.p298i.p301d.p302b.IGSYSurfaceListener
    public void onSurfaceUpdated(Surface surface) {
        super.onSurfaceUpdated(surface);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void release() {
        super.release();
        this.isSubmited = false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void resolveUIState(int i) {
        try {
            super.resolveUIState(i);
            if (i == 0) {
                L.m9079a("----------CURRENT_STATE_NORMAL-------");
                changeUiToNormal();
                showThumbView();
                cancelDismissControlViewTimer();
            } else if (i == 1) {
                L.m9079a("----------CURRENT_STATE_PREPAREING-------");
                changeUiToPreparingShow();
                showThumbView();
                if (isIfCurrentIsFullscreen()) {
                    startDismissControlViewTimer();
                } else {
                    cancelDismissControlViewTimer();
                }
            } else if (i == 2) {
                L.m9079a("----------CURRENT_STATE_PLAYING-------");
                changeUiToPlayingShow();
                hideThumbView();
                if (isIfCurrentIsFullscreen()) {
                    startDismissControlViewTimer();
                } else {
                    cancelDismissControlViewTimer();
                }
            } else if (i == 3) {
                L.m9079a("----CURRENT_STATE_PLAYING_BUFFERING_START----");
                changeUiToPlayingBufferingShow();
                hideThumbView();
            } else if (i == 5) {
                L.m9079a("----------CURRENT_STATE_PAUSE-------");
                changeUiToPauseShow();
                hideThumbView();
                cancelDismissControlViewTimer();
            } else if (i == 6) {
                L.m9079a("----------CURRENT_STATE_AUTO_COMPLETE-------");
                changeUiToCompleteShow();
                showThumbView();
                cancelDismissControlViewTimer();
                if (isIfCurrentIsFullscreen()) {
                    backFromFull(getContext());
                }
            } else if (i == 7) {
                L.m9079a("----------CURRENT_STATE_ERROR-------");
                try {
                    showThumbView();
                    changeUiToError();
                    ToastUtil.m9102c(getContext(), getContext().getString(R.string.str_play_fail_hint));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            updateStartImg();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
        startPlayVideo(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setVideoData(com.blmvl.blvl.bean.VideoBean r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = ""
            r1 = 1
            r2 = 0
            if (r7 == 0) goto L_0x000d
            r5.isSubmited = r2     // Catch: Exception -> 0x0082
            r5.setUp(r0, r1, r0)     // Catch: Exception -> 0x0082
            r5.mCurSeconds = r2     // Catch: Exception -> 0x0082
        L_0x000d:
            r5.mVideoBean = r6     // Catch: Exception -> 0x0082
            r5.hideAllHintView()     // Catch: Exception -> 0x0082
            android.content.Context r0 = r5.getContext()     // Catch: Exception -> 0x0082
            java.lang.String r3 = r6.getCover_thumb_url()     // Catch: Exception -> 0x0082
            java.lang.String r3 = p067e.p130f.p131a.p135d.WordUtil.m9084a(r3)     // Catch: Exception -> 0x0082
            com.comod.baselib.view.ResizableImageView r4 = r5.mImgThumb     // Catch: Exception -> 0x0082
            p067e.p103c.p104a.p113k.ImgLoader.m9423c(r0, r3, r4)     // Catch: Exception -> 0x0082
            int r0 = r6.getCoins()     // Catch: Exception -> 0x0082
            if (r0 <= 0) goto L_0x006e
            int r0 = r6.getIs_pay()     // Catch: Exception -> 0x0082
            if (r0 == r1) goto L_0x0068
            com.blmvl.blvl.bean.UserBean r0 = r6.getUser()     // Catch: Exception -> 0x0082
            int r0 = r0.getUid()     // Catch: Exception -> 0x0082
            com.blmvl.blvl.bean.AppUser r3 = com.blmvl.blvl.bean.AppUser.getInstance()     // Catch: Exception -> 0x0082
            com.blmvl.blvl.bean.UserBean r3 = r3.getUser()     // Catch: Exception -> 0x0082
            int r3 = r3.getUid()     // Catch: Exception -> 0x0082
            if (r0 != r3) goto L_0x0046
            goto L_0x0068
        L_0x0046:
            r5.showCoinVideoHintView()     // Catch: Exception -> 0x0082
            com.comod.baselib.view.CustomTextView r6 = r5.mTvCoinNum     // Catch: Exception -> 0x0082
            java.lang.String r7 = "该视频需要花费%s%s"
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: Exception -> 0x0082
            com.blmvl.blvl.bean.VideoBean r3 = r5.mVideoBean     // Catch: Exception -> 0x0082
            int r3 = r3.getCoins()     // Catch: Exception -> 0x0082
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: Exception -> 0x0082
            r0[r2] = r3     // Catch: Exception -> 0x0082
            java.lang.String r2 = "鑽石"
            r0[r1] = r2     // Catch: Exception -> 0x0082
            java.lang.String r7 = java.lang.String.format(r7, r0)     // Catch: Exception -> 0x0082
            r6.setText(r7)     // Catch: Exception -> 0x0082
            goto L_0x0086
        L_0x0068:
            if (r7 == 0) goto L_0x0086
            r5.startPlayVideo(r6)     // Catch: Exception -> 0x0082
            goto L_0x0086
        L_0x006e:
            e.c.a.k.x r0 = p067e.p103c.p104a.p113k.PlayNumUtil.m9398b()     // Catch: Exception -> 0x0082
            boolean r0 = r0.m9397b(r6)     // Catch: Exception -> 0x0082
            if (r0 == 0) goto L_0x007e
            if (r7 == 0) goto L_0x0086
            r5.startPlayVideo(r6)     // Catch: Exception -> 0x0082
            goto L_0x0086
        L_0x007e:
            r5.showRunOutView()     // Catch: Exception -> 0x0082
            goto L_0x0086
        L_0x0082:
            r6 = move-exception
            r6.printStackTrace()
        L_0x0086:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blmvl.blvl.videoplayer.HVideoPlayer.setVideoData(com.blmvl.blvl.bean.VideoBean, boolean):void");
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        super.setViewShowState(view, i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void startDismissControlViewTimer() {
        if (isIfCurrentIsFullscreen()) {
            super.startDismissControlViewTimer();
        }
    }

    public HVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public HVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
