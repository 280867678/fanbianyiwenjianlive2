package com.niming.weipa.ui.hot_video;

import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.like.LikeButton;
import com.niming.framework.net.Result;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.HomeData2;
import com.niming.weipa.model.MainEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.ui.hot_video.j;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.b0;
import com.niming.weipa.utils.q;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;

/* compiled from: RecommendV2Manager.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private Context f8870a;

    /* renamed from: b  reason: collision with root package name */
    private j.d f8871b;

    /* renamed from: c  reason: collision with root package name */
    private VideoDetails f8872c;

    /* renamed from: d  reason: collision with root package name */
    private com.niming.weipa.ui.hot_video.g f8873d;
    private HomeData2 e;
    private com.niming.weipa.utils.g0.a f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (!result.isOk()) {
                ToastUtils.d(result.getMessage());
            } else if (Boolean.valueOf(result.getData()).booleanValue()) {
                k.this.f8871b.g.setImageResource(R.drawable.focus_ok_icon);
                k kVar = k.this;
                kVar.a(kVar.f8871b.g);
            } else {
                k.this.f8871b.g.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class b extends com.niming.weipa.e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LikeButton f8875a;

        b(LikeButton likeButton) {
            this.f8875a = likeButton;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                int intValue = Integer.valueOf(result.getData()).intValue();
                int i = 0;
                this.f8875a.setLiked(Boolean.valueOf(intValue == 1));
                if (intValue == 1) {
                    k.this.f8872c.setLike(k.this.f8872c.getLike() + 1);
                    com.niming.framework.b.d.b(new RefreshEvent(7, k.this.e.getVideo()));
                } else {
                    k.this.f8872c.setLike(k.this.f8872c.getLike() - 1 < 0 ? 0 : k.this.f8872c.getLike() - 1);
                    com.niming.framework.b.d.b(new RefreshEvent(6, k.this.e.getVideo()));
                }
                TextView textView = k.this.f8871b.e;
                StringBuilder sb = new StringBuilder();
                if (k.this.f8872c.getLike() >= 0) {
                    i = k.this.f8872c.getLike();
                }
                sb.append(i);
                sb.append("");
                textView.setText(NumericFormatUtils.a(sb.toString()));
                return;
            }
            ToastUtils.d(result.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class c extends com.niming.weipa.e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8877a;

        /* compiled from: RecommendV2Manager.java */
        /* loaded from: classes2.dex */
        class a implements VideoTipsDialogFragment.b {
            a() {
            }

            @Override // com.niming.weipa.widget.VideoTipsDialogFragment.b
            public void a() {
                c cVar = c.this;
                int i = cVar.f8877a;
                if (i == 1001) {
                    VipDetailActivity4.t0.a(k.this.f8870a);
                } else if (i == 1002) {
                    DiamondDetailActivity.r0.a(k.this.f8870a);
                }
            }
        }

        c(int i) {
            this.f8877a = i;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            k.this.f8873d.o();
            if (result.isOk()) {
                VideoBuyModel videoBuyModel = (VideoBuyModel) com.niming.framework.b.g.b(result.getData(), VideoBuyModel.class);
                k.this.f8872c.setMu(videoBuyModel.getU());
                k.this.e.getVideo().setMu(videoBuyModel.getU());
                k.this.f8871b.f8866a.a(videoBuyModel.getU(), true, "这是title");
                k.this.f8871b.f8866a.a(k.this.e.getVideo());
                UserInfo2 b2 = com.niming.weipa.utils.j.b();
                b2.setCoins(b2.getCoins() - k.this.f8872c.getCoins());
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.e, b2);
                com.niming.framework.b.d.b(new RefreshEvent(26));
                k.this.f8871b.o.setVisibility(8);
                ToastUtils.d("购买成功");
                return;
            }
            VideoTipsDialogFragment a2 = VideoTipsDialogFragment.w0.a(result.getMessage(), "充值鉆石");
            a2.show(k.this.f8873d.getFragmentManager(), "VideoTipsDialogFragment");
            a2.b(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class d implements com.niming.weipa.utils.g0.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountDown f8880a;

        d(CountDown countDown) {
            this.f8880a = countDown;
        }

        @Override // com.niming.weipa.utils.g0.d
        public void a(long j) {
            k.this.f8871b.t.setText(this.f8880a.getCountdown_intro() + " " + b0.b(j / 1000));
            if (k.this.f8871b.t.getVisibility() == 8) {
                k.this.f8871b.t.setVisibility(0);
            }
        }

        @Override // com.niming.weipa.utils.g0.d
        public void onFinish() {
            k.this.f8871b.t.setVisibility(8);
        }

        @Override // com.niming.weipa.utils.g0.d
        public void onStart() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (k.this.f8872c.getCoins() > 0) {
                DiamondDetailActivity.r0.a(k.this.f8870a);
            } else {
                VipDetailActivity4.t0.a(k.this.f8870a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class f implements View.OnClickListener {

        /* compiled from: RecommendV2Manager.java */
        /* loaded from: classes2.dex */
        class a implements VideoTipsDialogFragment.b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f8882a;

            a(int i) {
                this.f8882a = i;
            }

            @Override // com.niming.weipa.widget.VideoTipsDialogFragment.b
            public void a() {
                int i = this.f8882a;
                if (i == 1001) {
                    VipDetailActivity4.t0.a(k.this.f8870a);
                } else if (i == 1002) {
                    DiamondDetailActivity.r0.a(k.this.f8870a);
                }
            }
        }

        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoDetails.AuthError auth_error = k.this.f8872c.getAuth_error();
            if (auth_error != null) {
                int key = auth_error.getKey();
                String info = auth_error.getInfo();
                if (key == 1001) {
                    VipDetailActivity4.t0.a(k.this.f8870a);
                } else if (key != 1002) {
                    k.this.f8871b.o.setVisibility(0);
                    VideoTipsDialogFragment a2 = VideoTipsDialogFragment.w0.a(info, "");
                    a2.show(k.this.f8873d.getFragmentManager(), "VideoTipsDialogFragment");
                    a2.b(new a(key));
                } else {
                    k kVar = k.this;
                    kVar.a(key, kVar.f8872c.getId());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserInfo2 b2 = com.niming.weipa.utils.j.b();
            q.b().c("首页视频-点击关注");
            if (b2.getCode().equals(k.this.f8872c.getUid())) {
                ToastUtils.d("自己不能关注自己");
                return;
            }
            k kVar = k.this;
            kVar.a(kVar.f8872c.getUid());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (k.this.f8873d.t() == 0) {
                q.b().c("首页免费视频-点击头像");
            } else {
                q.b().c("首页推荐视频-点击头像");
            }
            com.niming.framework.b.d.b(new MainEvent(2, Integer.valueOf(k.this.f8873d.t())));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class i implements com.like.c {
        i() {
        }

        @Override // com.like.c
        public void a(LikeButton likeButton) {
            k kVar = k.this;
            kVar.a(likeButton, kVar.f8872c.getId(), k.this.f8872c.getIs_long());
            q.b().c("首页视频-点击喜欢");
        }

        @Override // com.like.c
        public void b(LikeButton likeButton) {
            k kVar = k.this;
            kVar.a(likeButton, kVar.f8872c.getId(), k.this.f8872c.getIs_long());
            q.b().c("首页视频-点击不喜欢");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            k.this.c();
            q.b().c("首页视频-点击右下角分享");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* loaded from: classes2.dex */
    public class l implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f8886a;

        l(View view) {
            this.f8886a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f8886a.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public k(com.niming.weipa.ui.hot_video.g gVar, Context context, j.d dVar, VideoDetails videoDetails, HomeData2 homeData2, com.niming.weipa.utils.g0.a aVar) {
        this.f8870a = context;
        this.f8871b = dVar;
        this.f8872c = videoDetails;
        this.f8873d = gVar;
        this.e = homeData2;
        this.f = aVar;
        a(dVar, videoDetails);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendV2Manager.java */
    /* renamed from: com.niming.weipa.ui.hot_video.k$k  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0322k implements com.niming.weipa.ui.hot_video.l {
        C0322k() {
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void a() {
            k.this.c();
            q.b().c("首页视频-点击视频中间分享");
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void b() {
            k.this.f8871b.f8866a.Q0();
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void c() {
            VipDetailActivity4.t0.a(k.this.f8870a);
            q.b().c("首页视频-点击去充值VIP");
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void a(boolean z) {
            k kVar = k.this;
            kVar.a(z, kVar.f8871b);
        }
    }

    private void b() {
        this.f8871b.o.setOnClickListener(new f());
        this.f8871b.g.setOnClickListener(new g());
        this.f8871b.f8868c.setOnClickListener(new h());
        this.f8871b.f8869d.setOnLikeListener(new i());
        this.f8871b.f.setOnClickListener(new j());
        this.f8871b.f8866a.setSampleCoverVideoListener(new C0322k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        ShareActivity.newInstance(this.f8870a, new ShareViewModel.ShareText(this.f8873d.l()));
    }

    private void a(j.d dVar, VideoDetails videoDetails) {
        dVar.t.setVisibility(8);
        a(videoDetails.getCountdown());
        a(videoDetails);
        b();
    }

    public void a(VideoDetails videoDetails) {
        a();
        int i2 = 0;
        this.f8871b.g.setVisibility(videoDetails.getIs_attention() ? 4 : 0);
        TextView textView = this.f8871b.e;
        StringBuilder sb = new StringBuilder();
        if (videoDetails.getLike() >= 0) {
            i2 = videoDetails.getLike();
        }
        sb.append(i2);
        sb.append("");
        textView.setText(NumericFormatUtils.a(sb.toString()));
        this.f8871b.f8869d.setLiked(Boolean.valueOf(videoDetails.getIs_like()));
        if (!videoDetails.getIs_attention()) {
            com.niming.weipa.c.a.b(this.f8870a, (int) R.drawable.icon_home_add_blue, this.f8871b.g);
        }
    }

    private void a(CountDown countDown) {
        if (countDown != null) {
            if (countDown.getCountdown_time() > 0) {
                this.f8871b.t.setVisibility(0);
                if (countDown.getCountdown_display() == 1) {
                    this.f.b(countDown.getCountdown_time());
                    this.f.a(1000L);
                    this.f.a(new d(countDown));
                    this.f.d();
                } else {
                    this.f8871b.t.setText(countDown.getCountdown_intro());
                }
                this.f8871b.t.setOnClickListener(new e());
            } else {
                this.f8871b.t.setVisibility(8);
            }
            LogUtils.b("initCountDown");
        }
    }

    private void a() {
        VideoDetails.AuthError auth_error = this.f8872c.getAuth_error();
        if (auth_error != null) {
            int key = auth_error.getKey();
            String a2 = com.shuyu.gsyvideoplayer.k.b.a(this.f8872c.getDuration());
            if (key == 1001) {
                TextView textView = this.f8871b.o;
                textView.setText("開通會員,看完整版 " + a2);
            } else if (key == 1002) {
                int coins = this.f8872c.getCoins();
                TextView textView2 = this.f8871b.o;
                textView2.setText(coins + "鉆石,看完整版 " + a2);
            }
            this.f8871b.o.setVisibility(0);
            return;
        }
        this.f8871b.o.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, j.d dVar) {
        if (z) {
            dVar.h.setVisibility(8);
            dVar.m.setVisibility(8);
            dVar.r.setVisibility(8);
            dVar.f8867b.setVisibility(8);
            return;
        }
        dVar.h.setVisibility(0);
        dVar.m.setVisibility(0);
        dVar.r.setVisibility(0);
        dVar.f8867b.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(com.google.android.exoplayer2.trackselection.a.x);
        view.startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new l(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        com.niming.weipa.e.c.b().k(str, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LikeButton likeButton, int i2, boolean z) {
        com.niming.weipa.e.c.b().a(i2, z, new b(likeButton));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3) {
        this.f8873d.s();
        com.niming.weipa.e.c.b().C(i3, new c(i2));
    }
}
