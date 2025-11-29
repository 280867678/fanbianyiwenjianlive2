package com.niming.weipa.p298ui.hot_video;

import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.like.LikeButton;
import com.like.OnLikeListener;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.MainEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.RecommendV2Adapter;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.FireBaseUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.TimeUtil;
import com.niming.weipa.utils.p315a.CountDownTimer;
import com.niming.weipa.utils.p315a.TimerListener;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.hot_video.k */
/* loaded from: classes2.dex */
public class RecommendV2Manager {

    /* renamed from: a */
    private Context f30940a;

    /* renamed from: b */
    private RecommendV2Adapter.C5895b f30941b;

    /* renamed from: c */
    private VideoDetails f30942c;

    /* renamed from: d */
    private HotVideoV2Fragment f30943d;

    /* renamed from: e */
    private HomeData2 f30944e;

    /* renamed from: f */
    private CountDownTimer f30945f;

    public RecommendV2Manager(HotVideoV2Fragment gVar, Context context, RecommendV2Adapter.C5895b bVar, VideoDetails videoDetails, HomeData2 homeData2, CountDownTimer aVar) {
        this.f30940a = context;
        this.f30941b = bVar;
        this.f30942c = videoDetails;
        this.f30943d = gVar;
        this.f30944e = homeData2;
        this.f30945f = aVar;
        m8866a(bVar, videoDetails);
    }

    /* renamed from: a */
    private void m8866a(RecommendV2Adapter.C5895b bVar, VideoDetails videoDetails) {
        bVar.f30929k.setVisibility(8);
        m8868a(videoDetails.getCountdown());
        m8867a(videoDetails);
        m8857b();
    }

    /* renamed from: a */
    public void m8867a(VideoDetails videoDetails) {
        m8872a();
        int i = 0;
        this.f30941b.f30937s.setVisibility(videoDetails.getIs_attention() ? 4 : 0);
        TextView textView = this.f30941b.f30935q;
        StringBuilder sb = new StringBuilder();
        if (videoDetails.getLike() >= 0) {
            i = videoDetails.getLike();
        }
        sb.append(i);
        sb.append("");
        textView.setText(NumericFormatUtils.m6673a(sb.toString()));
        this.f30941b.f30934p.setLiked(Boolean.valueOf(videoDetails.getIs_like()));
        if (!videoDetails.getIs_attention()) {
            ImageLoaderUtils.m11508b(this.f30940a, (int) R.drawable.icon_home_add_blue, this.f30941b.f30937s);
        }
    }

    /* renamed from: a */
    private void m8868a(final CountDown countDown) {
        if (countDown != null) {
            if (countDown.getCountdown_time() > 0) {
                this.f30941b.f30929k.setVisibility(0);
                if (countDown.getCountdown_display() == 1) {
                    this.f30945f.m6656a(countDown.getCountdown_time());
                    this.f30945f.m6651b(1000L);
                    this.f30945f.m6653a(new TimerListener() { // from class: com.niming.weipa.ui.hot_video.k.1
                        @Override // com.niming.weipa.utils.p315a.TimerListener
                        /* renamed from: a */
                        public void mo6639a() {
                        }

                        @Override // com.niming.weipa.utils.p315a.TimerListener
                        /* renamed from: b */
                        public void mo6637b() {
                            RecommendV2Manager.this.f30941b.f30929k.setVisibility(8);
                        }

                        @Override // com.niming.weipa.utils.p315a.TimerListener
                        /* renamed from: a */
                        public void mo6638a(long j) {
                            RecommendV2Manager.this.f30941b.f30929k.setText(countDown.getCountdown_intro() + " " + TimeUtil.m6625a(j / 1000));
                            if (RecommendV2Manager.this.f30941b.f30929k.getVisibility() == 8) {
                                RecommendV2Manager.this.f30941b.f30929k.setVisibility(0);
                            }
                        }
                    });
                    this.f30945f.m6657a();
                } else {
                    this.f30941b.f30929k.setText(countDown.getCountdown_intro());
                }
                this.f30941b.f30929k.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.k.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (RecommendV2Manager.this.f30942c.getCoins() > 0) {
                            DiamondDetailActivity.f32216b.m7016a(RecommendV2Manager.this.f30940a);
                        } else {
                            VipDetailActivity4.f32256b.m6939a(RecommendV2Manager.this.f30940a);
                        }
                    }
                });
            } else {
                this.f30941b.f30929k.setVisibility(8);
            }
            LogUtils.m31413b("initCountDown");
        }
    }

    /* renamed from: a */
    private void m8872a() {
        VideoDetails.AuthError auth_error = this.f30942c.getAuth_error();
        if (auth_error != null) {
            int key = auth_error.getKey();
            String a = CommonUtil.m5519a(this.f30942c.getDuration());
            switch (key) {
                case 1001:
                    TextView textView = this.f30941b.f30924f;
                    textView.setText("開通會員,看完整版 " + a);
                    break;
                case 1002:
                    int coins = this.f30942c.getCoins();
                    TextView textView2 = this.f30941b.f30924f;
                    textView2.setText(coins + "鉆石,看完整版 " + a);
                    break;
            }
            this.f30941b.f30924f.setVisibility(0);
            return;
        }
        this.f30941b.f30924f.setVisibility(8);
    }

    /* renamed from: b */
    private void m8857b() {
        this.f30941b.f30924f.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.k.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VideoDetails.AuthError auth_error = RecommendV2Manager.this.f30942c.getAuth_error();
                if (auth_error != null) {
                    final int key = auth_error.getKey();
                    String info = auth_error.getInfo();
                    switch (key) {
                        case 1001:
                            VipDetailActivity4.f32256b.m6939a(RecommendV2Manager.this.f30940a);
                            return;
                        case 1002:
                            RecommendV2Manager kVar = RecommendV2Manager.this;
                            kVar.m8871a(key, kVar.f30942c.getId());
                            return;
                        default:
                            RecommendV2Manager.this.f30941b.f30924f.setVisibility(0);
                            VideoTipsDialogFragment a = VideoTipsDialogFragment.f32941g.m6207a(info, "");
                            a.show(RecommendV2Manager.this.f30943d.getFragmentManager(), "VideoTipsDialogFragment");
                            a.m6215b(new VideoTipsDialogFragment.AbstractC6604b() { // from class: com.niming.weipa.ui.hot_video.k.6.1
                                @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC6604b
                                /* renamed from: a */
                                public void mo6206a() {
                                    switch (key) {
                                        case 1001:
                                            VipDetailActivity4.f32256b.m6939a(RecommendV2Manager.this.f30940a);
                                            return;
                                        case 1002:
                                            DiamondDetailActivity.f32216b.m7016a(RecommendV2Manager.this.f30940a);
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
        this.f30941b.f30937s.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.k.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserInfo2 a = CommonExt.m6550a();
                FireBaseUtil.m6459a().m6456a("首页视频-点击关注");
                if (a.getCode().equals(RecommendV2Manager.this.f30942c.getUid())) {
                    ToastUtils.m30055a("自己不能关注自己");
                    return;
                }
                RecommendV2Manager kVar = RecommendV2Manager.this;
                kVar.m8859a(kVar.f30942c.getUid());
            }
        });
        this.f30941b.f30933o.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.k.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RecommendV2Manager.this.f30943d.m8919r() == 0) {
                    FireBaseUtil.m6459a().m6456a("首页免费视频-点击头像");
                } else {
                    FireBaseUtil.m6459a().m6456a("首页推荐视频-点击头像");
                }
                EventUtils.m12180c(new MainEvent(2, Integer.valueOf(RecommendV2Manager.this.f30943d.m8919r())));
            }
        });
        this.f30941b.f30934p.setOnLikeListener(new OnLikeListener() { // from class: com.niming.weipa.ui.hot_video.k.9
            @Override // com.like.OnLikeListener
            /* renamed from: a */
            public void mo8850a(LikeButton likeButton) {
                RecommendV2Manager kVar = RecommendV2Manager.this;
                kVar.m8869a(likeButton, kVar.f30942c.getId(), RecommendV2Manager.this.f30942c.getIs_long());
                FireBaseUtil.m6459a().m6456a("首页视频-点击喜欢");
            }

            @Override // com.like.OnLikeListener
            /* renamed from: b */
            public void mo8849b(LikeButton likeButton) {
                RecommendV2Manager kVar = RecommendV2Manager.this;
                kVar.m8869a(likeButton, kVar.f30942c.getId(), RecommendV2Manager.this.f30942c.getIs_long());
                FireBaseUtil.m6459a().m6456a("首页视频-点击不喜欢");
            }
        });
        this.f30941b.f30936r.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.k.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RecommendV2Manager.this.m8855c();
                FireBaseUtil.m6459a().m6456a("首页视频-点击右下角分享");
            }
        });
        this.f30941b.f30931m.setSampleCoverVideoListener(new SampleCoverVideoListener() { // from class: com.niming.weipa.ui.hot_video.k.11
            @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
            /* renamed from: a */
            public void mo8848a() {
                RecommendV2Manager.this.f30941b.f30931m.m9175n();
            }

            @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
            /* renamed from: b */
            public void mo8846b() {
                RecommendV2Manager.this.m8855c();
                FireBaseUtil.m6459a().m6456a("首页视频-点击视频中间分享");
            }

            @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
            /* renamed from: a */
            public void mo8847a(boolean z) {
                RecommendV2Manager kVar = RecommendV2Manager.this;
                kVar.m8858a(z, kVar.f30941b);
            }

            @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
            /* renamed from: c */
            public void mo8845c() {
                VipDetailActivity4.f32256b.m6939a(RecommendV2Manager.this.f30940a);
                FireBaseUtil.m6459a().m6456a("首页视频-点击去充值VIP");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8855c() {
        ShareActivity.newInstance(this.f30940a, new ShareViewModel.ShareText(this.f30943d.m11488l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8858a(boolean z, RecommendV2Adapter.C5895b bVar) {
        if (z) {
            bVar.f30938t.setVisibility(8);
            bVar.f30922d.setVisibility(8);
            bVar.f30927i.setVisibility(8);
            bVar.f30932n.setVisibility(8);
            return;
        }
        bVar.f30938t.setVisibility(0);
        bVar.f30922d.setVisibility(0);
        bVar.f30927i.setVisibility(0);
        bVar.f30932n.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8870a(final View view) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(AdaptiveTrackSelection.f19676f);
        view.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.niming.weipa.ui.hot_video.k.12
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
    public void m8859a(String str) {
        HttpHelper2.m11293a().m11179m(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.k.2
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (!result.isOk()) {
                    ToastUtils.m30055a(result.getMessage());
                } else if (Boolean.valueOf(result.getData()).booleanValue()) {
                    RecommendV2Manager.this.f30941b.f30937s.setImageResource(R.drawable.focus_ok_icon);
                    RecommendV2Manager kVar = RecommendV2Manager.this;
                    kVar.m8870a(kVar.f30941b.f30937s);
                } else {
                    RecommendV2Manager.this.f30941b.f30937s.setVisibility(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8869a(final LikeButton likeButton, int i, boolean z) {
        HttpHelper2.m11293a().m11283a(i, z, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.k.3
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    int intValue = Integer.valueOf(result.getData()).intValue();
                    int i2 = 0;
                    likeButton.setLiked(Boolean.valueOf(intValue == 1));
                    if (intValue == 1) {
                        RecommendV2Manager.this.f30942c.setLike(RecommendV2Manager.this.f30942c.getLike() + 1);
                        EventUtils.m12180c(new RefreshEvent(7, RecommendV2Manager.this.f30944e.getVideo()));
                    } else {
                        RecommendV2Manager.this.f30942c.setLike(RecommendV2Manager.this.f30942c.getLike() - 1 < 0 ? 0 : RecommendV2Manager.this.f30942c.getLike() - 1);
                        EventUtils.m12180c(new RefreshEvent(6, RecommendV2Manager.this.f30944e.getVideo()));
                    }
                    TextView textView = RecommendV2Manager.this.f30941b.f30935q;
                    StringBuilder sb = new StringBuilder();
                    if (RecommendV2Manager.this.f30942c.getLike() >= 0) {
                        i2 = RecommendV2Manager.this.f30942c.getLike();
                    }
                    sb.append(i2);
                    sb.append("");
                    textView.setText(NumericFormatUtils.m6673a(sb.toString()));
                    return;
                }
                ToastUtils.m30055a(result.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8871a(final int i, int i2) {
        this.f30943d.m11484p();
        HttpHelper2.m11293a().m11184l(i2, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.k.4
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                RecommendV2Manager.this.f30943d.m11483q();
                if (result.isOk()) {
                    VideoBuyModel videoBuyModel = (VideoBuyModel) JSONUtil.m12169a(result.getData(), VideoBuyModel.class);
                    RecommendV2Manager.this.f30942c.setMu(videoBuyModel.getU());
                    RecommendV2Manager.this.f30944e.getVideo().setMu(videoBuyModel.getU());
                    RecommendV2Manager.this.f30941b.f30931m.mo5029a(videoBuyModel.getU(), true, "这是title");
                    RecommendV2Manager.this.f30941b.f30931m.m9183a(RecommendV2Manager.this.f30944e.getVideo());
                    UserInfo2 a = CommonExt.m6550a();
                    a.setCoins(a.getCoins() - RecommendV2Manager.this.f30942c.getCoins());
                    ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, a);
                    EventUtils.m12180c(new RefreshEvent(26));
                    RecommendV2Manager.this.f30941b.f30924f.setVisibility(8);
                    ToastUtils.m30055a("购买成功");
                    return;
                }
                VideoTipsDialogFragment a2 = VideoTipsDialogFragment.f32941g.m6207a(result.getMessage(), "充值鉆石");
                a2.show(RecommendV2Manager.this.f30943d.getFragmentManager(), "VideoTipsDialogFragment");
                a2.m6215b(new VideoTipsDialogFragment.AbstractC6604b() { // from class: com.niming.weipa.ui.hot_video.k.4.1
                    @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC6604b
                    /* renamed from: a */
                    public void mo6206a() {
                        switch (i) {
                            case 1001:
                                VipDetailActivity4.f32256b.m6939a(RecommendV2Manager.this.f30940a);
                                return;
                            case 1002:
                                DiamondDetailActivity.f32216b.m7016a(RecommendV2Manager.this.f30940a);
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
