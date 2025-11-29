package com.niming.weipa.p274ui.hot_video;

import android.app.Activity;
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
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.hot_video.RecommendAdapter;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageActivity;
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

/* renamed from: com.niming.weipa.ui.hot_video.e */
/* loaded from: classes2.dex */
public class RecommendManager {

    /* renamed from: a */
    private Context f27867a;

    /* renamed from: b */
    private RecommendAdapter.C5097a f27868b;

    /* renamed from: c */
    private VideoDetails f27869c;

    /* renamed from: d */
    private HotVideoFragment f27870d;

    /* renamed from: e */
    private VideoInfo2 f27871e;

    /* renamed from: f */
    private int f27872f;

    /* renamed from: g */
    private CountDownTimer f27873g;

    public RecommendManager(HotVideoFragment bVar, Context context, RecommendAdapter.C5097a aVar, VideoDetails videoDetails, VideoInfo2 videoInfo2, int i) {
        this.f27867a = context;
        this.f27868b = aVar;
        this.f27869c = videoDetails;
        this.f27870d = bVar;
        this.f27871e = videoInfo2;
        this.f27872f = i;
        m7897a(aVar, videoDetails);
    }

    /* renamed from: a */
    private void m7897a(RecommendAdapter.C5097a aVar, VideoDetails videoDetails) {
        m7898a(videoDetails);
        m7899a(videoDetails.getCountdown());
        m7903a();
        m7888b();
    }

    /* renamed from: a */
    public void m7898a(VideoDetails videoDetails) {
        m7903a();
        int i = 0;
        this.f27868b.f27800N.setVisibility(videoDetails.getIs_attention() ? 4 : 0);
        TextView textView = this.f27868b.f27796J;
        StringBuilder sb = new StringBuilder();
        if (videoDetails.getLike() >= 0) {
            i = videoDetails.getLike();
        }
        sb.append(i);
        sb.append("");
        textView.setText(NumericFormatUtils.m6498a(sb.toString()));
        this.f27868b.f27795I.setLiked(Boolean.valueOf(videoDetails.getIs_like()));
        if (!videoDetails.getIs_attention()) {
            ImageLoaderUtils.m9152b(this.f27867a, (int) R.drawable.icon_home_add_blue, this.f27868b.f27800N);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.niming.weipa.ui.hot_video.e$1] */
    /* renamed from: a */
    private void m7899a(final CountDown countDown) {
        if (countDown != null && countDown.getTime() >= 0) {
            CountDownTimer countDownTimer = this.f27873g;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
            if (this.f27873g == null) {
                LogUtils.m27671b("initFishCountDown");
                this.f27873g = new CountDownTimer(countDown.getTime(), 1000L) { // from class: com.niming.weipa.ui.hot_video.e.1
                    @Override // android.os.CountDownTimer
                    public void onTick(long j) {
                        MyTextView myTextView = RecommendManager.this.f27868b.f27805S;
                        myTextView.setText(countDown.getIntro() + " " + TimeUtil.m6331a(((int) j) / 1000));
                        if (RecommendManager.this.f27868b.f27805S.getVisibility() == 8) {
                            RecommendManager.this.f27868b.f27805S.setVisibility(0);
                        }
                    }

                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                        RecommendManager.this.f27868b.f27805S.setVisibility(8);
                    }
                }.start();
            }
            this.f27868b.f27805S.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.e.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (RecommendManager.this.f27869c.getCoins() > 0) {
                        DiamondDetailActivity.f28780b.m6755a(RecommendManager.this.f27867a);
                    } else {
                        VipDetailActivity3.f28800b.m6720a(RecommendManager.this.f27867a);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    private void m7903a() {
        VideoDetails.AuthError auth_error = this.f27869c.getAuth_error();
        if (auth_error != null) {
            int key = auth_error.getKey();
            String a = CommonUtil.m5598a(this.f27869c.getDuration());
            switch (key) {
                case 1001:
                    TextView textView = this.f27868b.f27804R;
                    textView.setText("開通會員,看完整版 " + a);
                    break;
                case 1002:
                    int coins = this.f27869c.getCoins();
                    TextView textView2 = this.f27868b.f27804R;
                    textView2.setText(coins + "钻石,看完整版 " + a);
                    break;
            }
            this.f27868b.f27804R.setVisibility(0);
            return;
        }
        this.f27868b.f27804R.setVisibility(8);
    }

    /* renamed from: b */
    private void m7888b() {
        this.f27868b.f27804R.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.e.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str = "";
                VideoDetails.AuthError auth_error = RecommendManager.this.f27869c.getAuth_error();
                if (auth_error != null) {
                    final int key = auth_error.getKey();
                    String info = auth_error.getInfo();
                    switch (key) {
                        case 1001:
                            VipDetailActivity3.f28800b.m6720a(RecommendManager.this.f27867a);
                            return;
                        case 1002:
                            if (CommonExt.m6452b().getCoins() < RecommendManager.this.f27869c.getCoins()) {
                                info = info.replace("{{coins}}", RecommendManager.this.f27869c.getCoins() + "");
                                str = "充值鉆石";
                                break;
                            } else {
                                RecommendManager eVar = RecommendManager.this;
                                eVar.m7902a(eVar.f27869c.getId());
                                return;
                            }
                    }
                    RecommendManager.this.f27868b.f27804R.setVisibility(0);
                    VideoTipsDialogFragment a = VideoTipsDialogFragment.f29354g.m6234a(info, str);
                    a.show(RecommendManager.this.f27870d.getFragmentManager(), "VideoTipsDialogFragment");
                    a.m6242b(new VideoTipsDialogFragment.AbstractC5548b() { // from class: com.niming.weipa.ui.hot_video.e.6.1
                        @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC5548b
                        /* renamed from: a */
                        public void mo6233a() {
                            switch (key) {
                                case 1001:
                                    VipDetailActivity3.f28800b.m6720a(RecommendManager.this.f27867a);
                                    return;
                                case 1002:
                                    DiamondDetailActivity.f28780b.m6755a(RecommendManager.this.f27867a);
                                    return;
                                default:
                                    return;
                            }
                        }
                    });
                }
            }
        });
        this.f27868b.f27800N.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.e.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommonExt.m6452b().getCode().equals(RecommendManager.this.f27869c.getUid())) {
                    ToastUtils.m26597a("自己不能關註自己");
                    return;
                }
                FireBaseUtil.m6407a().m6404a("次级视频-点击关注");
                RecommendManager eVar = RecommendManager.this;
                eVar.m7890a(eVar.f27869c.getUid());
            }
        });
        this.f27868b.f27794H.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.e.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FireBaseUtil.m6407a().m6404a("次级视频-点击头像");
                if (RecommendManager.this.f27872f == 9) {
                    ((Activity) RecommendManager.this.f27867a).finish();
                } else {
                    PersonalHomePageActivity.m7324a(RecommendManager.this.f27867a, RecommendManager.this.f27871e);
                }
            }
        });
        this.f27868b.f27795I.setOnLikeListener(new OnLikeListener() { // from class: com.niming.weipa.ui.hot_video.e.9
            @Override // com.like.OnLikeListener
            /* renamed from: a */
            public void mo7848a(LikeButton likeButton) {
                FireBaseUtil.m6407a().m6404a("次级视频-点击喜欢");
                RecommendManager eVar = RecommendManager.this;
                eVar.m7900a(likeButton, eVar.f27869c.getId(), RecommendManager.this.f27869c.getIs_long());
            }

            @Override // com.like.OnLikeListener
            /* renamed from: b */
            public void mo7847b(LikeButton likeButton) {
                FireBaseUtil.m6407a().m6404a("次级视频-点击不喜欢");
                RecommendManager eVar = RecommendManager.this;
                eVar.m7900a(likeButton, eVar.f27869c.getId(), RecommendManager.this.f27869c.getIs_long());
            }
        });
        this.f27868b.f27797K.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.e.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FireBaseUtil.m6407a().m6404a("次级视频-点击右下角");
                RecommendManager.this.m7886c();
            }
        });
        this.f27868b.f27792F.setSampleCoverVideoListener(new SampleCoverVideoListener() { // from class: com.niming.weipa.ui.hot_video.e.11
            @Override // com.niming.weipa.p274ui.hot_video.SampleCoverVideoListener
            /* renamed from: a */
            public void mo7846a() {
                RecommendManager.this.f27868b.f27792F.m8050n();
            }

            @Override // com.niming.weipa.p274ui.hot_video.SampleCoverVideoListener
            /* renamed from: b */
            public void mo7844b() {
                FireBaseUtil.m6407a().m6404a("次级视频-点击视频中分享");
                RecommendManager.this.m7886c();
            }

            @Override // com.niming.weipa.p274ui.hot_video.SampleCoverVideoListener
            /* renamed from: a */
            public void mo7845a(boolean z) {
                RecommendManager eVar = RecommendManager.this;
                eVar.m7889a(z, eVar.f27868b);
            }

            @Override // com.niming.weipa.p274ui.hot_video.SampleCoverVideoListener
            /* renamed from: c */
            public void mo7843c() {
                VipDetailActivity3.f28800b.m6720a(RecommendManager.this.f27867a);
                FireBaseUtil.m6407a().m6404a("次级视频-点击去充值VIP");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7886c() {
        ShareActivity.newInstance(this.f27867a, new ShareViewModel.ShareText(this.f27870d.m9136l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7889a(boolean z, RecommendAdapter.C5097a aVar) {
        if (z) {
            aVar.f27803Q.setVisibility(8);
            aVar.f27798L.setVisibility(8);
            aVar.f27802P.setVisibility(8);
            aVar.f27793G.setVisibility(8);
            return;
        }
        aVar.f27803Q.setVisibility(0);
        aVar.f27798L.setVisibility(0);
        aVar.f27802P.setVisibility(0);
        aVar.f27793G.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7901a(final View view) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(AdaptiveTrackSelection.f17650f);
        view.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.niming.weipa.ui.hot_video.e.12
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
    public void m7890a(String str) {
        HttpHelper2.m8877a().m8818j(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.e.2
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (!result.isOk()) {
                    ToastUtils.m26597a(result.getMessage());
                } else if (Boolean.valueOf(result.getData()).booleanValue()) {
                    RecommendManager.this.f27868b.f27800N.setImageResource(R.drawable.focus_ok_icon);
                    RecommendManager eVar = RecommendManager.this;
                    eVar.m7901a(eVar.f27868b.f27800N);
                } else {
                    RecommendManager.this.f27868b.f27800N.setVisibility(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7900a(final LikeButton likeButton, int i, boolean z) {
        HttpHelper2.m8877a().m8872a(i, z, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.e.3
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    int intValue = Integer.valueOf(result.getData()).intValue();
                    int i2 = 0;
                    likeButton.setLiked(Boolean.valueOf(intValue == 1));
                    if (intValue == 1) {
                        RecommendManager.this.f27869c.setLike(RecommendManager.this.f27869c.getLike() + 1);
                        EventUtils.m9790c(new RefreshEvent(7, RecommendManager.this.f27871e));
                    } else {
                        RecommendManager.this.f27869c.setLike(RecommendManager.this.f27869c.getLike() - 1 < 0 ? 0 : RecommendManager.this.f27869c.getLike() - 1);
                        EventUtils.m9790c(new RefreshEvent(6, RecommendManager.this.f27871e));
                    }
                    TextView textView = RecommendManager.this.f27868b.f27796J;
                    StringBuilder sb = new StringBuilder();
                    if (RecommendManager.this.f27869c.getLike() >= 0) {
                        i2 = RecommendManager.this.f27869c.getLike();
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
    public void m7902a(int i) {
        this.f27870d.m9132q();
        HttpHelper2.m8877a().m8831g(i, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.e.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                RecommendManager.this.f27870d.m9131r();
                if (result.isOk()) {
                    VideoBuyModel videoBuyModel = (VideoBuyModel) JSONUtil.m9779a(result.getData(), VideoBuyModel.class);
                    RecommendManager.this.f27869c.setMu(videoBuyModel.getU());
                    RecommendManager.this.f27871e.setMu(videoBuyModel.getU());
                    RecommendManager.this.f27868b.f27792F.mo5114a(videoBuyModel.getU(), true, "这是title");
                    RecommendManager.this.f27868b.f27792F.m8062a(RecommendManager.this.f27871e);
                    UserInfo2 b = CommonExt.m6452b();
                    b.setCoins(b.getCoins() - RecommendManager.this.f27869c.getCoins());
                    ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, b);
                    EventUtils.m9790c(new RefreshEvent(26));
                    RecommendManager.this.f27868b.f27804R.setVisibility(8);
                    ToastUtils.m26597a("购买成功");
                }
            }
        });
    }
}
