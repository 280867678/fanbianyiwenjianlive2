package com.niming.weipa.p274ui.hot_video;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.like.LikeButton;
import com.like.OnLikeListener;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.MainEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.hot_video.RecommendV2Adapter;
import com.niming.weipa.p274ui.vip.DiamondDetailActivity;
import com.niming.weipa.p274ui.vip.VipDetailActivity3;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.TimeUtil;
import com.niming.weipa.widget.MyTextView;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;

/* renamed from: com.niming.weipa.ui.hot_video.g */
/* loaded from: classes2.dex */
public class RecommendV2Manager {

    /* renamed from: a */
    private Context f27929a;

    /* renamed from: b */
    private RecommendV2Adapter.C5136b f27930b;

    /* renamed from: c */
    private VideoDetails f27931c;

    /* renamed from: d */
    private HotVideoV2Fragment f27932d;

    /* renamed from: e */
    private HomeData2 f27933e;

    /* renamed from: f */
    private CountDownTimer f27934f;

    public RecommendV2Manager(HotVideoV2Fragment cVar, Context context, RecommendV2Adapter.C5136b bVar, VideoDetails videoDetails, HomeData2 homeData2) {
        this.f27929a = context;
        this.f27930b = bVar;
        this.f27931c = videoDetails;
        this.f27932d = cVar;
        this.f27933e = homeData2;
        m7864a(bVar, videoDetails);
    }

    /* renamed from: a */
    private void m7864a(RecommendV2Adapter.C5136b bVar, VideoDetails videoDetails) {
        m7866a(videoDetails.getCountdown());
        m7865a(videoDetails);
        m7855b();
    }

    /* renamed from: a */
    public void m7865a(VideoDetails videoDetails) {
        m7870a();
        int i = 0;
        this.f27930b.f27926X.setVisibility(videoDetails.getIs_attention() ? 4 : 0);
        TextView textView = this.f27930b.f27924V;
        StringBuilder sb = new StringBuilder();
        if (videoDetails.getLike() >= 0) {
            i = videoDetails.getLike();
        }
        sb.append(i);
        sb.append("");
        textView.setText(NumericFormatUtils.m6498a(sb.toString()));
        this.f27930b.f27923U.setLiked(Boolean.valueOf(videoDetails.getIs_like()));
        if (!videoDetails.getIs_attention()) {
            ImageLoaderUtils.m9152b(this.f27929a, (int) R.drawable.icon_home_add_blue, this.f27930b.f27926X);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.niming.weipa.ui.hot_video.g$1] */
    /* renamed from: a */
    private void m7866a(final CountDown countDown) {
        if (countDown != null && countDown.getTime() >= 0) {
            CountDownTimer countDownTimer = this.f27934f;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            if (this.f27934f == null) {
                LogUtils.m27671b("initFishCountDown");
                this.f27934f = new CountDownTimer(countDown.getTime(), 1000L) { // from class: com.niming.weipa.ui.hot_video.g.1
                    @Override // android.os.CountDownTimer
                    public void onTick(long j) {
                        MyTextView myTextView = RecommendV2Manager.this.f27930b.f27918P;
                        myTextView.setText(countDown.getIntro() + " " + TimeUtil.m6331a(((int) j) / 1000));
                        if (RecommendV2Manager.this.f27930b.f27918P.getVisibility() == 8) {
                            RecommendV2Manager.this.f27930b.f27918P.setVisibility(0);
                        }
                    }

                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                        RecommendV2Manager.this.f27930b.f27918P.setVisibility(8);
                    }
                }.start();
            }
            this.f27930b.f27918P.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.g.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (RecommendV2Manager.this.f27931c.getCoins() > 0) {
                        DiamondDetailActivity.f28780b.m6755a(RecommendV2Manager.this.f27929a);
                    } else {
                        VipDetailActivity3.f28800b.m6720a(RecommendV2Manager.this.f27929a);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private void m7870a() {
        VideoDetails.AuthError auth_error = this.f27931c.getAuth_error();
        if (auth_error != null) {
            int key = auth_error.getKey();
            String a = CommonUtil.m5598a(this.f27931c.getDuration());
            switch (key) {
                case 1001:
                    TextView textView = this.f27930b.f27913K;
                    textView.setText("開通會員,看完整版 " + a);
                    break;
                case 1002:
                    int coins = this.f27931c.getCoins();
                    TextView textView2 = this.f27930b.f27913K;
                    textView2.setText(coins + "鉆石,看完整版 " + a);
                    break;
            }
            this.f27930b.f27913K.setVisibility(0);
            return;
        }
        this.f27930b.f27913K.setVisibility(8);
    }

    /* renamed from: b */
    private void m7855b() {
        this.f27930b.f27913K.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.g.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoDetails.AuthError auth_error = RecommendV2Manager.this.f27931c.getAuth_error();
                if (auth_error != null) {
                    final int key = auth_error.getKey();
                    String info = auth_error.getInfo();
                    switch (key) {
                        case 1001:
                            VipDetailActivity3.f28800b.m6720a(RecommendV2Manager.this.f27929a);
                            return;
                        case 1002:
                            RecommendV2Manager gVar = RecommendV2Manager.this;
                            gVar.m7869a(key, gVar.f27931c.getId());
                            return;
                        default:
                            RecommendV2Manager.this.f27930b.f27913K.setVisibility(0);
                            VideoTipsDialogFragment a = VideoTipsDialogFragment.f29354g.m6234a(info, "");
                            a.show(RecommendV2Manager.this.f27932d.getFragmentManager(), "VideoTipsDialogFragment");
                            a.m6242b(new VideoTipsDialogFragment.AbstractC5548b() { // from class: com.niming.weipa.ui.hot_video.g.6.1
                                @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC5548b
                                /* renamed from: a */
                                public void mo6233a() {
                                    switch (key) {
                                        case 1001:
                                            VipDetailActivity3.f28800b.m6720a(RecommendV2Manager.this.f27929a);
                                            return;
                                        case 1002:
                                            DiamondDetailActivity.f28780b.m6755a(RecommendV2Manager.this.f27929a);
                                            return;
                                        default:
                                            return;
                                    }
                                }
                            });
                            return;
                    }
                }
            }
        });
        this.f27930b.f27926X.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.g.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserInfo2 b = CommonExt.m6452b();
                FireBaseUtil.m6407a().m6404a("首页视频-点击关注");
                if (b.getCode().equals(RecommendV2Manager.this.f27931c.getUid())) {
                    ToastUtils.m26597a("自己不能关注自己");
                    return;
                }
                RecommendV2Manager gVar = RecommendV2Manager.this;
                gVar.m7857a(gVar.f27931c.getUid());
            }
        });
        this.f27930b.f27922T.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.g.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RecommendV2Manager.this.f27932d.m7972s() == 0) {
                    FireBaseUtil.m6407a().m6404a("首页免费视频-点击头像");
                } else {
                    FireBaseUtil.m6407a().m6404a("首页推荐视频-点击头像");
                }
                EventUtils.m9790c(new MainEvent(2, Integer.valueOf(RecommendV2Manager.this.f27932d.m7972s())));
            }
        });
        this.f27930b.f27923U.setOnLikeListener(new OnLikeListener() { // from class: com.niming.weipa.ui.hot_video.g.9
            @Override // com.like.OnLikeListener
            /* renamed from: a */
            public void mo7848a(LikeButton likeButton) {
                RecommendV2Manager gVar = RecommendV2Manager.this;
                gVar.m7867a(likeButton, gVar.f27931c.getId(), RecommendV2Manager.this.f27931c.getIs_long());
                FireBaseUtil.m6407a().m6404a("首页视频-点击喜欢");
            }

            @Override // com.like.OnLikeListener
            /* renamed from: b */
            public void mo7847b(LikeButton likeButton) {
                RecommendV2Manager gVar = RecommendV2Manager.this;
                gVar.m7867a(likeButton, gVar.f27931c.getId(), RecommendV2Manager.this.f27931c.getIs_long());
                FireBaseUtil.m6407a().m6404a("首页视频-点击不喜欢");
            }
        });
        this.f27930b.f27925W.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.g.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RecommendV2Manager.this.m7853c();
                FireBaseUtil.m6407a().m6404a("首页视频-点击右下角分享");
            }
        });
        this.f27930b.f27920R.setSampleCoverVideoListener(new SampleCoverVideoListener() { // from class: com.niming.weipa.ui.hot_video.g.11
            @Override // com.niming.weipa.p274ui.hot_video.SampleCoverVideoListener
            /* renamed from: a */
            public void mo7846a() {
                RecommendV2Manager.this.f27930b.f27920R.m8050n();
            }

            @Override // com.niming.weipa.p274ui.hot_video.SampleCoverVideoListener
            /* renamed from: b */
            public void mo7844b() {
                RecommendV2Manager.this.m7853c();
                FireBaseUtil.m6407a().m6404a("首页视频-点击视频中间分享");
            }

            @Override // com.niming.weipa.p274ui.hot_video.SampleCoverVideoListener
            /* renamed from: a */
            public void mo7845a(boolean z) {
                RecommendV2Manager gVar = RecommendV2Manager.this;
                gVar.m7856a(z, gVar.f27930b);
            }

            @Override // com.niming.weipa.p274ui.hot_video.SampleCoverVideoListener
            /* renamed from: c */
            public void mo7843c() {
                VipDetailActivity3.f28800b.m6720a(RecommendV2Manager.this.f27929a);
                FireBaseUtil.m6407a().m6404a("首页视频-点击去充值VIP");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7853c() {
        ShareActivity.newInstance(this.f27929a, new ShareViewModel.ShareText(this.f27932d.m9136l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7856a(boolean z, RecommendV2Adapter.C5136b bVar) {
        if (z) {
            bVar.f27927Y.setVisibility(8);
            bVar.f27911I.setVisibility(8);
            bVar.f27916N.setVisibility(8);
            bVar.f27921S.setVisibility(8);
            return;
        }
        bVar.f27927Y.setVisibility(0);
        bVar.f27911I.setVisibility(0);
        bVar.f27916N.setVisibility(0);
        bVar.f27921S.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7868a(final View view) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(AdaptiveTrackSelection.f17650f);
        view.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.niming.weipa.ui.hot_video.g.12
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                view.setVisibility(4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7857a(String str) {
        HttpHelper2.m8877a().m8818j(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.g.2
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (!result.isOk()) {
                    ToastUtils.m26597a(result.getMessage());
                } else if (Boolean.valueOf(result.getData()).booleanValue()) {
                    RecommendV2Manager.this.f27930b.f27926X.setImageResource(R.drawable.focus_ok_icon);
                    RecommendV2Manager gVar = RecommendV2Manager.this;
                    gVar.m7868a(gVar.f27930b.f27926X);
                } else {
                    RecommendV2Manager.this.f27930b.f27926X.setVisibility(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7867a(final LikeButton likeButton, int i, boolean z) {
        HttpHelper2.m8877a().m8872a(i, z, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.g.3
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    int intValue = Integer.valueOf(result.getData()).intValue();
                    int i2 = 0;
                    likeButton.setLiked(Boolean.valueOf(intValue == 1));
                    if (intValue == 1) {
                        RecommendV2Manager.this.f27931c.setLike(RecommendV2Manager.this.f27931c.getLike() + 1);
                        EventUtils.m9790c(new RefreshEvent(7, RecommendV2Manager.this.f27933e.getVideo()));
                    } else {
                        RecommendV2Manager.this.f27931c.setLike(RecommendV2Manager.this.f27931c.getLike() - 1 < 0 ? 0 : RecommendV2Manager.this.f27931c.getLike() - 1);
                        EventUtils.m9790c(new RefreshEvent(6, RecommendV2Manager.this.f27933e.getVideo()));
                    }
                    TextView textView = RecommendV2Manager.this.f27930b.f27924V;
                    StringBuilder sb = new StringBuilder();
                    if (RecommendV2Manager.this.f27931c.getLike() >= 0) {
                        i2 = RecommendV2Manager.this.f27931c.getLike();
                    }
                    sb.append(i2);
                    sb.append("");
                    textView.setText(NumericFormatUtils.m6498a(sb.toString()));
                    return;
                }
                ToastUtils.m26597a(result.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7869a(final int i, int i2) {
        this.f27932d.m9132q();
        HttpHelper2.m8877a().m8831g(i2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.g.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                RecommendV2Manager.this.f27932d.m9131r();
                if (result.isOk()) {
                    VideoBuyModel videoBuyModel = (VideoBuyModel) JSONUtil.m9779a(result.getData(), VideoBuyModel.class);
                    RecommendV2Manager.this.f27931c.setMu(videoBuyModel.getU());
                    RecommendV2Manager.this.f27933e.getVideo().setMu(videoBuyModel.getU());
                    RecommendV2Manager.this.f27930b.f27920R.mo5114a(videoBuyModel.getU(), true, "这是title");
                    RecommendV2Manager.this.f27930b.f27920R.m8062a(RecommendV2Manager.this.f27933e.getVideo());
                    UserInfo2 b = CommonExt.m6452b();
                    b.setCoins(b.getCoins() - RecommendV2Manager.this.f27931c.getCoins());
                    ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, b);
                    EventUtils.m9790c(new RefreshEvent(26));
                    RecommendV2Manager.this.f27930b.f27913K.setVisibility(8);
                    ToastUtils.m26597a("购买成功");
                    return;
                }
                VideoTipsDialogFragment a = VideoTipsDialogFragment.f29354g.m6234a(result.getMessage(), "充值鉆石");
                a.show(RecommendV2Manager.this.f27932d.getFragmentManager(), "VideoTipsDialogFragment");
                a.m6242b(new VideoTipsDialogFragment.AbstractC5548b() { // from class: com.niming.weipa.ui.hot_video.g.4.1
                    @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC5548b
                    /* renamed from: a */
                    public void mo6233a() {
                        switch (i) {
                            case 1001:
                                VipDetailActivity3.f28800b.m6720a(RecommendV2Manager.this.f27929a);
                                return;
                            case 1002:
                                DiamondDetailActivity.f28780b.m6755a(RecommendV2Manager.this.f27929a);
                                return;
                            default:
                                return;
                        }
                    }
                });
            }
        });
    }
}
