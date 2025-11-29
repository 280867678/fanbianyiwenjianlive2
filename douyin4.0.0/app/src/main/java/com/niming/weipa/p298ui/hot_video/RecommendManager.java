package com.niming.weipa.p298ui.hot_video;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.like.LikeButton;
import com.like.OnLikeListener;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.hot_video.RecommendAdapter;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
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

/* renamed from: com.niming.weipa.ui.hot_video.i */
/* loaded from: classes2.dex */
public class RecommendManager {

    /* renamed from: a */
    private Context f30878a;

    /* renamed from: b */
    private RecommendAdapter.C5878a f30879b;

    /* renamed from: c */
    private VideoDetails f30880c;

    /* renamed from: d */
    private HotShortVideoFragment f30881d;

    /* renamed from: e */
    private VideoInfo2 f30882e;

    /* renamed from: f */
    private int f30883f;

    /* renamed from: g */
    private CountDownTimer f30884g;

    public RecommendManager(HotShortVideoFragment cVar, Context context, RecommendAdapter.C5878a aVar, VideoDetails videoDetails, VideoInfo2 videoInfo2, int i, CountDownTimer aVar2) {
        this.f30878a = context;
        this.f30879b = aVar;
        this.f30880c = videoDetails;
        this.f30881d = cVar;
        this.f30882e = videoInfo2;
        this.f30883f = i;
        this.f30884g = aVar2;
        m8898a(aVar, videoDetails);
    }

    /* renamed from: a */
    private void m8898a(RecommendAdapter.C5878a aVar, VideoDetails videoDetails) {
        m8899a(videoDetails);
        m8900a(videoDetails.getCountdown());
        m8904a();
        m8889b();
    }

    /* renamed from: a */
    public void m8899a(VideoDetails videoDetails) {
        this.f30879b.f30876n.setVisibility(8);
        m8904a();
        int i = 0;
        this.f30879b.f30871i.setVisibility(videoDetails.getIs_attention() ? 4 : 0);
        TextView textView = this.f30879b.f30867e;
        StringBuilder sb = new StringBuilder();
        if (videoDetails.getLike() >= 0) {
            i = videoDetails.getLike();
        }
        sb.append(i);
        sb.append("");
        textView.setText(NumericFormatUtils.m6673a(sb.toString()));
        this.f30879b.f30866d.setLiked(Boolean.valueOf(videoDetails.getIs_like()));
        if (!videoDetails.getIs_attention()) {
            ImageLoaderUtils.m11508b(this.f30878a, (int) R.drawable.icon_home_add_blue, this.f30879b.f30871i);
        }
    }

    /* renamed from: a */
    private void m8900a(final CountDown countDown) {
        if (countDown != null) {
            if (countDown.getCountdown_time() > 0) {
                this.f30879b.f30876n.setVisibility(0);
                if (countDown.getCountdown_display() == 1) {
                    this.f30884g.m6656a(countDown.getCountdown_time());
                    this.f30884g.m6651b(1000L);
                    this.f30884g.m6653a(new TimerListener() { // from class: com.niming.weipa.ui.hot_video.i.1
                        @Override // com.niming.weipa.utils.p315a.TimerListener
                        /* renamed from: a */
                        public void mo6639a() {
                        }

                        @Override // com.niming.weipa.utils.p315a.TimerListener
                        /* renamed from: b */
                        public void mo6637b() {
                            RecommendManager.this.f30879b.f30876n.setVisibility(8);
                        }

                        @Override // com.niming.weipa.utils.p315a.TimerListener
                        /* renamed from: a */
                        public void mo6638a(long j) {
                            RecommendManager.this.f30879b.f30876n.setText(countDown.getCountdown_intro() + " " + TimeUtil.m6625a(j / 1000));
                            if (RecommendManager.this.f30879b.f30876n.getVisibility() == 8) {
                                RecommendManager.this.f30879b.f30876n.setVisibility(0);
                            }
                        }
                    });
                    this.f30884g.m6657a();
                } else {
                    this.f30879b.f30876n.setText(countDown.getCountdown_intro());
                }
                this.f30879b.f30876n.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.i.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (RecommendManager.this.f30880c.getCoins() > 0) {
                            DiamondDetailActivity.f32216b.m7016a(RecommendManager.this.f30878a);
                        } else {
                            VipDetailActivity4.f32256b.m6939a(RecommendManager.this.f30878a);
                        }
                    }
                });
                return;
            }
            this.f30879b.f30876n.setVisibility(8);
        }
    }

    /* renamed from: a */
    private void m8904a() {
        VideoDetails.AuthError auth_error = this.f30880c.getAuth_error();
        if (auth_error != null) {
            int key = auth_error.getKey();
            String a = CommonUtil.m5519a(this.f30880c.getDuration());
            switch (key) {
                case 1001:
                    TextView textView = this.f30879b.f30875m;
                    textView.setText("開通會員,看完整版 " + a);
                    break;
                case 1002:
                    int coins = this.f30880c.getCoins();
                    TextView textView2 = this.f30879b.f30875m;
                    textView2.setText(coins + "钻石,看完整版 " + a);
                    break;
            }
            this.f30879b.f30875m.setVisibility(0);
            return;
        }
        this.f30879b.f30875m.setVisibility(8);
    }

    /* renamed from: b */
    private void m8889b() {
        this.f30879b.f30875m.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.i.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                String str = "";
                VideoDetails.AuthError auth_error = RecommendManager.this.f30880c.getAuth_error();
                if (auth_error != null) {
                    final int key = auth_error.getKey();
                    String info = auth_error.getInfo();
                    switch (key) {
                        case 1001:
                            VipDetailActivity4.f32256b.m6939a(RecommendManager.this.f30878a);
                            return;
                        case 1002:
                            if (CommonExt.m6550a().getCoins() < RecommendManager.this.f30880c.getCoins()) {
                                info = info.replace("{{coins}}", RecommendManager.this.f30880c.getCoins() + "");
                                str = "充值鉆石";
                                break;
                            } else {
                                RecommendManager iVar = RecommendManager.this;
                                iVar.m8903a(iVar.f30880c.getId());
                                return;
                            }
                    }
                    RecommendManager.this.f30879b.f30875m.setVisibility(0);
                    VideoTipsDialogFragment a = VideoTipsDialogFragment.f32941g.m6207a(info, str);
                    a.show(RecommendManager.this.f30881d.getFragmentManager(), "VideoTipsDialogFragment");
                    a.m6215b(new VideoTipsDialogFragment.AbstractC6604b() { // from class: com.niming.weipa.ui.hot_video.i.6.1
                        @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC6604b
                        /* renamed from: a */
                        public void mo6206a() {
                            switch (key) {
                                case 1001:
                                    VipDetailActivity4.f32256b.m6939a(RecommendManager.this.f30878a);
                                    return;
                                case 1002:
                                    DiamondDetailActivity.f32216b.m7016a(RecommendManager.this.f30878a);
                                    return;
                                default:
                                    return;
                            }
                        }
                    });
                }
            }
        });
        this.f30879b.f30871i.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.i.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CommonExt.m6550a().getCode().equals(RecommendManager.this.f30880c.getUid())) {
                    ToastUtils.m30055a("自己不能關註自己");
                    return;
                }
                FireBaseUtil.m6459a().m6456a("次级视频-点击关注");
                RecommendManager iVar = RecommendManager.this;
                iVar.m8891a(iVar.f30880c.getUid());
            }
        });
        this.f30879b.f30865c.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.i.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FireBaseUtil.m6459a().m6456a("次级视频-点击头像");
                if (RecommendManager.this.f30883f == 9) {
                    ((Activity) RecommendManager.this.f30878a).finish();
                } else {
                    PersonalHomePageActivity.f31430a.m8153a(RecommendManager.this.f30878a, RecommendManager.this.f30882e);
                }
            }
        });
        this.f30879b.f30866d.setOnLikeListener(new OnLikeListener() { // from class: com.niming.weipa.ui.hot_video.i.9
            @Override // com.like.OnLikeListener
            /* renamed from: a */
            public void mo8850a(LikeButton likeButton) {
                FireBaseUtil.m6459a().m6456a("次级视频-点击喜欢");
                RecommendManager iVar = RecommendManager.this;
                iVar.m8901a(likeButton, iVar.f30880c.getId(), RecommendManager.this.f30880c.getIs_long());
            }

            @Override // com.like.OnLikeListener
            /* renamed from: b */
            public void mo8849b(LikeButton likeButton) {
                FireBaseUtil.m6459a().m6456a("次级视频-点击不喜欢");
                RecommendManager iVar = RecommendManager.this;
                iVar.m8901a(likeButton, iVar.f30880c.getId(), RecommendManager.this.f30880c.getIs_long());
            }
        });
        this.f30879b.f30868f.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.hot_video.i.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FireBaseUtil.m6459a().m6456a("次级视频-点击右下角");
                RecommendManager.this.m8887c();
            }
        });
        this.f30879b.f30863a.setSampleCoverVideoListener(new SampleCoverVideoListener() { // from class: com.niming.weipa.ui.hot_video.i.11
            @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
            /* renamed from: a */
            public void mo8848a() {
                RecommendManager.this.f30879b.f30863a.m9175n();
            }

            @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
            /* renamed from: b */
            public void mo8846b() {
                FireBaseUtil.m6459a().m6456a("次级视频-点击视频中分享");
                RecommendManager.this.m8887c();
            }

            @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
            /* renamed from: a */
            public void mo8847a(boolean z) {
                RecommendManager iVar = RecommendManager.this;
                iVar.m8890a(z, iVar.f30879b);
            }

            @Override // com.niming.weipa.p298ui.hot_video.SampleCoverVideoListener
            /* renamed from: c */
            public void mo8845c() {
                VipDetailActivity4.f32256b.m6939a(RecommendManager.this.f30878a);
                FireBaseUtil.m6459a().m6456a("次级视频-点击去充值VIP");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8887c() {
        ShareActivity.newInstance(this.f30878a, new ShareViewModel.ShareText(this.f30881d.m11488l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8890a(boolean z, RecommendAdapter.C5878a aVar) {
        if (z) {
            aVar.f30874l.setVisibility(8);
            aVar.f30869g.setVisibility(8);
            aVar.f30873k.setVisibility(8);
            aVar.f30864b.setVisibility(8);
            return;
        }
        aVar.f30874l.setVisibility(0);
        aVar.f30869g.setVisibility(0);
        aVar.f30873k.setVisibility(0);
        aVar.f30864b.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8902a(final View view) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(AdaptiveTrackSelection.f19676f);
        view.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.niming.weipa.ui.hot_video.i.12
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
    public void m8891a(String str) {
        HttpHelper2.m11293a().m11179m(str, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.i.2
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (!result.isOk()) {
                    ToastUtils.m30055a(result.getMessage());
                } else if (Boolean.valueOf(result.getData()).booleanValue()) {
                    RecommendManager.this.f30879b.f30871i.setImageResource(R.drawable.focus_ok_icon);
                    RecommendManager iVar = RecommendManager.this;
                    iVar.m8902a(iVar.f30879b.f30871i);
                } else {
                    RecommendManager.this.f30879b.f30871i.setVisibility(0);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8901a(final LikeButton likeButton, int i, boolean z) {
        HttpHelper2.m11293a().m11283a(i, z, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.i.3
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    int intValue = Integer.valueOf(result.getData()).intValue();
                    int i2 = 0;
                    likeButton.setLiked(Boolean.valueOf(intValue == 1));
                    if (intValue == 1) {
                        RecommendManager.this.f30880c.setLike(RecommendManager.this.f30880c.getLike() + 1);
                        EventUtils.m12180c(new RefreshEvent(7, RecommendManager.this.f30882e));
                    } else {
                        RecommendManager.this.f30880c.setLike(RecommendManager.this.f30880c.getLike() - 1 < 0 ? 0 : RecommendManager.this.f30880c.getLike() - 1);
                        EventUtils.m12180c(new RefreshEvent(6, RecommendManager.this.f30882e));
                    }
                    TextView textView = RecommendManager.this.f30879b.f30867e;
                    StringBuilder sb = new StringBuilder();
                    if (RecommendManager.this.f30880c.getLike() >= 0) {
                        i2 = RecommendManager.this.f30880c.getLike();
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
    public void m8903a(int i) {
        this.f30881d.m11484p();
        HttpHelper2.m11293a().m11184l(i, new AbsHttpCallback() { // from class: com.niming.weipa.ui.hot_video.i.4
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                RecommendManager.this.f30881d.m11483q();
                if (result.isOk()) {
                    VideoBuyModel videoBuyModel = (VideoBuyModel) JSONUtil.m12169a(result.getData(), VideoBuyModel.class);
                    RecommendManager.this.f30880c.setMu(videoBuyModel.getU());
                    RecommendManager.this.f30882e.setMu(videoBuyModel.getU());
                    RecommendManager.this.f30879b.f30863a.mo5029a(videoBuyModel.getU(), true, "这是title");
                    RecommendManager.this.f30879b.f30863a.m9183a(RecommendManager.this.f30882e);
                    UserInfo2 a = CommonExt.m6550a();
                    a.setCoins(a.getCoins() - RecommendManager.this.f30880c.getCoins());
                    ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, a);
                    EventUtils.m12180c(new RefreshEvent(26));
                    RecommendManager.this.f30879b.f30875m.setVisibility(8);
                    ToastUtils.m30055a("购买成功");
                }
            }
        });
    }
}
