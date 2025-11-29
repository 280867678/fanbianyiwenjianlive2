package com.niming.weipa.ui.hot_video;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.like.LikeButton;
import com.niming.framework.net.Result;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.ui.hot_video.h;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.b0;
import com.niming.weipa.utils.q;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.wechat.zeroone_twenty_five_0125.R;

/* compiled from: RecommendManager.java */
/* loaded from: classes2.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private Context f8846a;

    /* renamed from: b  reason: collision with root package name */
    private h.b f8847b;

    /* renamed from: c  reason: collision with root package name */
    private VideoDetails f8848c;

    /* renamed from: d  reason: collision with root package name */
    private com.niming.weipa.ui.hot_video.c f8849d;
    private VideoInfo2 e;
    private int f;
    private com.niming.weipa.utils.g0.a g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (!result.isOk()) {
                ToastUtils.d(result.getMessage());
            } else if (Boolean.valueOf(result.getData()).booleanValue()) {
                i.this.f8847b.i.setImageResource(R.drawable.focus_ok_icon);
                i iVar = i.this;
                iVar.a(iVar.f8847b.i);
            } else {
                i.this.f8847b.i.setVisibility(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class b extends com.niming.weipa.e.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LikeButton f8851a;

        b(LikeButton likeButton) {
            this.f8851a = likeButton;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                int intValue = Integer.valueOf(result.getData()).intValue();
                int i = 0;
                this.f8851a.setLiked(Boolean.valueOf(intValue == 1));
                if (intValue == 1) {
                    i.this.f8848c.setLike(i.this.f8848c.getLike() + 1);
                    com.niming.framework.b.d.b(new RefreshEvent(7, i.this.e));
                } else {
                    i.this.f8848c.setLike(i.this.f8848c.getLike() - 1 < 0 ? 0 : i.this.f8848c.getLike() - 1);
                    com.niming.framework.b.d.b(new RefreshEvent(6, i.this.e));
                }
                TextView textView = i.this.f8847b.e;
                StringBuilder sb = new StringBuilder();
                if (i.this.f8848c.getLike() >= 0) {
                    i = i.this.f8848c.getLike();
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
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            i.this.f8849d.o();
            if (result.isOk()) {
                VideoBuyModel videoBuyModel = (VideoBuyModel) com.niming.framework.b.g.b(result.getData(), VideoBuyModel.class);
                i.this.f8848c.setMu(videoBuyModel.getU());
                i.this.e.setMu(videoBuyModel.getU());
                i.this.f8847b.f8842a.a(videoBuyModel.getU(), true, "这是title");
                i.this.f8847b.f8842a.a(i.this.e);
                UserInfo2 b2 = com.niming.weipa.utils.j.b();
                b2.setCoins(b2.getCoins() - i.this.f8848c.getCoins());
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.e, b2);
                com.niming.framework.b.d.b(new RefreshEvent(26));
                i.this.f8847b.m.setVisibility(8);
                ToastUtils.d("购买成功");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class d implements com.niming.weipa.utils.g0.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountDown f8854a;

        d(CountDown countDown) {
            this.f8854a = countDown;
        }

        @Override // com.niming.weipa.utils.g0.d
        public void a(long j) {
            i.this.f8847b.n.setText(this.f8854a.getCountdown_intro() + " " + b0.b(j / 1000));
            if (i.this.f8847b.n.getVisibility() == 8) {
                i.this.f8847b.n.setVisibility(0);
            }
        }

        @Override // com.niming.weipa.utils.g0.d
        public void onFinish() {
            i.this.f8847b.n.setVisibility(8);
        }

        @Override // com.niming.weipa.utils.g0.d
        public void onStart() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (i.this.f8848c.getCoins() > 0) {
                DiamondDetailActivity.r0.a(i.this.f8846a);
            } else {
                VipDetailActivity4.t0.a(i.this.f8846a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class f implements View.OnClickListener {

        /* compiled from: RecommendManager.java */
        /* loaded from: classes2.dex */
        class a implements VideoTipsDialogFragment.b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f8856a;

            a(int i) {
                this.f8856a = i;
            }

            @Override // com.niming.weipa.widget.VideoTipsDialogFragment.b
            public void a() {
                int i = this.f8856a;
                if (i == 1001) {
                    VipDetailActivity4.t0.a(i.this.f8846a);
                } else if (i == 1002) {
                    DiamondDetailActivity.r0.a(i.this.f8846a);
                }
            }
        }

        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoDetails.AuthError auth_error = i.this.f8848c.getAuth_error();
            if (auth_error != null) {
                int key = auth_error.getKey();
                String info = auth_error.getInfo();
                if (key != 1001) {
                    String str = "";
                    if (key == 1002) {
                        if (com.niming.weipa.utils.j.b().getCoins() >= i.this.f8848c.getCoins()) {
                            i iVar = i.this;
                            iVar.a(iVar.f8848c.getId());
                            return;
                        }
                        info = info.replace("{{coins}}", i.this.f8848c.getCoins() + str);
                        str = "充值鉆石";
                    }
                    i.this.f8847b.m.setVisibility(0);
                    VideoTipsDialogFragment a2 = VideoTipsDialogFragment.w0.a(info, str);
                    a2.show(i.this.f8849d.getFragmentManager(), "VideoTipsDialogFragment");
                    a2.b(new a(key));
                    return;
                }
                VipDetailActivity4.t0.a(i.this.f8846a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (com.niming.weipa.utils.j.b().getCode().equals(i.this.f8848c.getUid())) {
                ToastUtils.d("自己不能關註自己");
                return;
            }
            q.b().c("次级视频-点击关注");
            i iVar = i.this;
            iVar.a(iVar.f8848c.getUid());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.b().c("次级视频-点击头像");
            if (i.this.f == 9) {
                ((Activity) i.this.f8846a).finish();
            } else {
                PersonalHomePageActivity.s0.a(i.this.f8846a, i.this.e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* renamed from: com.niming.weipa.ui.hot_video.i$i  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0321i implements com.like.c {
        C0321i() {
        }

        @Override // com.like.c
        public void a(LikeButton likeButton) {
            q.b().c("次级视频-点击喜欢");
            i iVar = i.this;
            iVar.a(likeButton, iVar.f8848c.getId(), i.this.f8848c.getIs_long());
        }

        @Override // com.like.c
        public void b(LikeButton likeButton) {
            q.b().c("次级视频-点击不喜欢");
            i iVar = i.this;
            iVar.a(likeButton, iVar.f8848c.getId(), i.this.f8848c.getIs_long());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.b().c("次级视频-点击右下角");
            i.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class l implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f8860a;

        l(View view) {
            this.f8860a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f8860a.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public i(com.niming.weipa.ui.hot_video.c cVar, Context context, h.b bVar, VideoDetails videoDetails, VideoInfo2 videoInfo2, int i, com.niming.weipa.utils.g0.a aVar) {
        this.f8846a = context;
        this.f8847b = bVar;
        this.f8848c = videoDetails;
        this.f8849d = cVar;
        this.e = videoInfo2;
        this.f = i;
        this.g = aVar;
        a(bVar, videoDetails);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RecommendManager.java */
    /* loaded from: classes2.dex */
    public class k implements com.niming.weipa.ui.hot_video.l {
        k() {
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void a() {
            q.b().c("次级视频-点击视频中分享");
            i.this.c();
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void b() {
            i.this.f8847b.f8842a.Q0();
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void c() {
            VipDetailActivity4.t0.a(i.this.f8846a);
            q.b().c("次级视频-点击去充值VIP");
        }

        @Override // com.niming.weipa.ui.hot_video.l
        public void a(boolean z) {
            i iVar = i.this;
            iVar.a(z, iVar.f8847b);
        }
    }

    private void b() {
        this.f8847b.m.setOnClickListener(new f());
        this.f8847b.i.setOnClickListener(new g());
        this.f8847b.f8844c.setOnClickListener(new h());
        this.f8847b.f8845d.setOnLikeListener(new C0321i());
        this.f8847b.f.setOnClickListener(new j());
        this.f8847b.f8842a.setSampleCoverVideoListener(new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        ShareActivity.newInstance(this.f8846a, new ShareViewModel.ShareText(this.f8849d.l()));
    }

    private void a(h.b bVar, VideoDetails videoDetails) {
        a(videoDetails);
        a(videoDetails.getCountdown());
        a();
        b();
    }

    public void a(VideoDetails videoDetails) {
        this.f8847b.n.setVisibility(8);
        a();
        int i = 0;
        this.f8847b.i.setVisibility(videoDetails.getIs_attention() ? 4 : 0);
        TextView textView = this.f8847b.e;
        StringBuilder sb = new StringBuilder();
        if (videoDetails.getLike() >= 0) {
            i = videoDetails.getLike();
        }
        sb.append(i);
        sb.append("");
        textView.setText(NumericFormatUtils.a(sb.toString()));
        this.f8847b.f8845d.setLiked(Boolean.valueOf(videoDetails.getIs_like()));
        if (!videoDetails.getIs_attention()) {
            com.niming.weipa.c.a.b(this.f8846a, (int) R.drawable.icon_home_add_blue, this.f8847b.i);
        }
    }

    private void a(CountDown countDown) {
        if (countDown != null) {
            if (countDown.getCountdown_time() > 0) {
                this.f8847b.n.setVisibility(0);
                if (countDown.getCountdown_display() == 1) {
                    this.g.b(countDown.getCountdown_time());
                    this.g.a(1000L);
                    this.g.a(new d(countDown));
                    this.g.d();
                } else {
                    this.f8847b.n.setText(countDown.getCountdown_intro());
                }
                this.f8847b.n.setOnClickListener(new e());
                return;
            }
            this.f8847b.n.setVisibility(8);
        }
    }

    private void a() {
        VideoDetails.AuthError auth_error = this.f8848c.getAuth_error();
        if (auth_error != null) {
            int key = auth_error.getKey();
            String a2 = com.shuyu.gsyvideoplayer.k.b.a(this.f8848c.getDuration());
            if (key == 1001) {
                TextView textView = this.f8847b.m;
                textView.setText("開通會員,看完整版 " + a2);
            } else if (key == 1002) {
                int coins = this.f8848c.getCoins();
                TextView textView2 = this.f8847b.m;
                textView2.setText(coins + "钻石,看完整版 " + a2);
            }
            this.f8847b.m.setVisibility(0);
            return;
        }
        this.f8847b.m.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, h.b bVar) {
        if (z) {
            bVar.l.setVisibility(8);
            bVar.g.setVisibility(8);
            bVar.k.setVisibility(8);
            bVar.f8843b.setVisibility(8);
            return;
        }
        bVar.l.setVisibility(0);
        bVar.g.setVisibility(0);
        bVar.k.setVisibility(0);
        bVar.f8843b.setVisibility(0);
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
    public void a(LikeButton likeButton, int i, boolean z) {
        com.niming.weipa.e.c.b().a(i, z, new b(likeButton));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        this.f8849d.s();
        com.niming.weipa.e.c.b().C(i, new c());
    }
}
