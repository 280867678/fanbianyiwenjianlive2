package com.niming.weipa.ui.focus_on.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SpanUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.base.BaseActivity;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.ui.focus_on.BaseVideoDetailActivity;
import com.niming.weipa.ui.focus_on.w;
import com.niming.weipa.ui.main.MainActivity3;
import com.niming.weipa.ui.profile.activity.FocusOnActivity;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.ui.search.view.HistorySearchView2;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.b0;
import com.niming.weipa.utils.v;
import com.niming.weipa.utils.x;
import com.niming.weipa.widget.MySpannableTextView;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.niming.weipa.widget.VideoVipPayDiamondDialogFragment;
import com.niming.weipa.widget.XVideoPlayer;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.youth.banner.Banner;
import com.youth.banner.indicator.CircleIndicator;
import com.youth.banner.listener.OnBannerListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoDetailActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001MB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018H\u0002J\b\u0010$\u001a\u00020\u0005H\u0016J\b\u0010%\u001a\u00020\"H\u0002J\u000e\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0005J\u0016\u0010(\u001a\u00020\"2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180*H\u0002J\b\u0010+\u001a\u00020\"H\u0002J\b\u0010,\u001a\u00020\"H\u0002J\b\u0010-\u001a\u00020\"H\u0002J\b\u0010.\u001a\u00020\"H\u0002J\u0012\u0010/\u001a\u00020\"2\b\u00100\u001a\u0004\u0018\u000101H\u0017J\b\u00102\u001a\u00020\"H\u0002J\b\u00103\u001a\u00020\"H\u0016J\b\u00104\u001a\u00020\"H\u0016J\u0010\u00105\u001a\u00020\"2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020:H\u0014J\b\u0010;\u001a\u00020\"H\u0014J\b\u0010<\u001a\u00020\"H\u0002J\b\u0010=\u001a\u00020\"H\u0002J\b\u0010>\u001a\u00020\"H\u0002J\u0010\u0010?\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020\u0011H\u0002J\u0010\u0010B\u001a\u00020\"2\u0006\u0010C\u001a\u00020\u0011H\u0002J\u0010\u0010D\u001a\u00020\"2\u0006\u0010E\u001a\u00020\u0011H\u0002J\u0010\u0010F\u001a\u00020\"2\u0006\u0010G\u001a\u00020\u0005H\u0002J\b\u0010H\u001a\u00020\"H\u0002J\u0010\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\u0005H\u0002J\b\u0010K\u001a\u00020\"H\u0002J\u0010\u0010L\u001a\u00020\"2\u0006\u00106\u001a\u000207H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/niming/weipa/ui/focus_on/activity/VideoDetailActivity;", "Lcom/niming/weipa/ui/focus_on/BaseVideoDetailActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "currentPositionWhenPlaying", "", "getCurrentPositionWhenPlaying", "()I", "setCurrentPositionWhenPlaying", "(I)V", "duration", "getDuration", "setDuration", "fragmentList", "", "Lcom/niming/weipa/base/BaseFragment;", "isAttion", "", "isBackToMain", "isBuyedVideo", "startDuration", "getStartDuration", "setStartDuration", "titleList", "", "videoDetails", "Lcom/niming/weipa/model/VideoDetails;", "getVideoDetails", "()Lcom/niming/weipa/model/VideoDetails;", "setVideoDetails", "(Lcom/niming/weipa/model/VideoDetails;)V", "videoInfo2", "Lcom/niming/weipa/model/VideoInfo2;", "getUserFollow", "", FocusOnActivity.z0, "getViewRes", "goHomeActivity", "handleTab", "position", "initBanner", "arrayList", "Ljava/util/ArrayList;", "initLabel", "initTab", "initUI", "initVideoUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", "onBackPressed", "onDestroy", "onLazyClick", "v", "Landroid/view/View;", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "redenUnlockUI", "renderFishUser", FirebaseAnalytics.a.s, "showPayTipDialog", "showUnLockUI", "lock", "updateFlowUI", "follow", "updateLikeUI", "isLike", "videoBuy", "video_id", "videoInfo", "videoLike", "videoId", "videoOption", "viewListener", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class VideoDetailActivity extends BaseVideoDetailActivity implements x {
    public static final a C0 = new a(null);
    private int A0;
    private HashMap B0;
    private VideoInfo2 r0;
    private final List<com.niming.weipa.base.a> s0 = new ArrayList();
    private final List<String> t0 = new ArrayList();
    private boolean u0;
    @Nullable
    private VideoDetails v0;
    private boolean w0;
    private boolean x0;
    private int y0;
    private int z0;

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2, boolean z) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(videoInfo2, "videoInfo2");
            Intent intent = new Intent(context, VideoDetailActivity.class);
            intent.putExtra("videoInfo2", videoInfo2);
            intent.putExtra("isBackToMain", z);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void a(a aVar, Context context, VideoInfo2 videoInfo2, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 0;
            }
            aVar.a(context, videoInfo2, i);
        }

        public final void a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(videoInfo2, "videoInfo2");
            Intent intent = new Intent(context, VideoDetailActivity.class);
            intent.putExtra("videoInfo2", videoInfo2);
            if (i > 0) {
                intent.putExtra("startDuration", i);
            }
            context.startActivity(intent);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
                videoDetailActivity.u0 = !videoDetailActivity.u0;
                VideoDetailActivity videoDetailActivity2 = VideoDetailActivity.this;
                videoDetailActivity2.c(videoDetailActivity2.u0);
            }
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c implements OnBannerListener<String> {
        c() {
            VideoDetailActivity.this = r1;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            List<Ad2> ad;
            Ad2 ad2;
            String link;
            String str2;
            List<Ad2> ad3;
            Ad2 ad22;
            VideoDetails i2 = VideoDetailActivity.this.i();
            if (i2 != null && (ad = i2.getAd()) != null && (ad2 = ad.get(i)) != null && (link = ad2.getLink()) != null) {
                Activity activity = ((BaseActivity) VideoDetailActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                VideoDetails i3 = VideoDetailActivity.this.i();
                if (i3 == null || (ad3 = i3.getAd()) == null || (ad22 = ad3.get(i)) == null || (str2 = ad22.getPosition()) == null) {
                    str2 = "";
                }
                com.niming.weipa.utils.b.a(activity, link, false, false, str2, 8, (Object) null);
            }
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.niming.weipa.ui.search.view.a {
        d() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.ui.search.view.a
        public void a() {
        }

        @Override // com.niming.weipa.ui.search.view.a
        public void a(@NotNull String key) {
            VideoInfo2.CategoryBean item;
            Intrinsics.checkParameterIsNotNull(key, "key");
            VideoInfo2 videoInfo2 = VideoDetailActivity.this.r0;
            if (videoInfo2 == null) {
                Intrinsics.throwNpe();
            }
            Iterator<VideoInfo2.CategoryBean> it = videoInfo2.getCategory().iterator();
            while (true) {
                if (!it.hasNext()) {
                    item = null;
                    break;
                }
                item = it.next();
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                if (Intrinsics.areEqual(item.getTitle(), key)) {
                    break;
                }
            }
            if (item == null) {
                ToastUtils.c("该视频标签没有东西", new Object[0]);
                return;
            }
            DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
            dataBean.setKeys_title(item.getTitle());
            dataBean.setKey_id(item.getType_id());
            DiscoveredDetailActivity2.a aVar = DiscoveredDetailActivity2.u0;
            Activity activity = ((BaseActivity) VideoDetailActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, dataBean);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.widget.c {
        final /* synthetic */ Ref.ObjectRef p0;
        final /* synthetic */ VideoDetailActivity q0;
        final /* synthetic */ SpanUtils r0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Ref.ObjectRef objectRef, DiscoverRecommendModel.DataBean dataBean, VideoDetailActivity videoDetailActivity, SpanUtils spanUtils) {
            super(dataBean);
            this.p0 = objectRef;
            this.q0 = videoDetailActivity;
            this.r0 = spanUtils;
        }

        @Override // com.niming.weipa.widget.c, android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            Intrinsics.checkParameterIsNotNull(widget, "widget");
            DiscoveredDetailActivity2.a aVar = DiscoveredDetailActivity2.u0;
            Activity activity = ((BaseActivity) this.q0).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity, (DiscoverRecommendModel.DataBean) this.p0.element);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements ViewPager.h {
        f() {
            VideoDetailActivity.this = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            VideoDetailActivity.this.b(i);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g implements VideoTipsDialogFragment.b {

        /* renamed from: b */
        final /* synthetic */ int f8599b;

        g(int i) {
            VideoDetailActivity.this = r1;
            this.f8599b = i;
        }

        @Override // com.niming.weipa.widget.VideoTipsDialogFragment.b
        public void a() {
            int i = this.f8599b;
            if (i == 1001) {
                VipDetailActivity4.a aVar = VipDetailActivity4.t0;
                Activity activity = ((BaseActivity) VideoDetailActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity);
            } else if (i == 1002) {
                DiamondDetailActivity.r0.a(VideoDetailActivity.this);
            }
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(long j, long j2) {
            super(j, j2);
            VideoDetailActivity.this = r1;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            TextView tvCountDownIntro = (TextView) VideoDetailActivity.this.a(R.id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro, "tvCountDownIntro");
            tvCountDownIntro.setVisibility(8);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            CountDown countdown;
            StringBuilder sb = new StringBuilder();
            VideoDetails i = VideoDetailActivity.this.i();
            sb.append((i == null || (countdown = i.getCountdown()) == null) ? null : countdown.getCountdown_intro());
            sb.append(" ");
            sb.append(b0.b(j / 1000));
            String sb2 = sb.toString();
            TextView tvCountDownIntro = (TextView) VideoDetailActivity.this.a(R.id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro, "tvCountDownIntro");
            tvCountDownIntro.setText(sb2);
            TextView tvCountDownIntro2 = (TextView) VideoDetailActivity.this.a(R.id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro2, "tvCountDownIntro");
            if (tvCountDownIntro2.getVisibility() == 8) {
                TextView tvCountDownIntro3 = (TextView) VideoDetailActivity.this.a(R.id.tvCountDownIntro);
                Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro3, "tvCountDownIntro");
                tvCountDownIntro3.setVisibility(0);
            }
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i implements VideoVipPayDiamondDialogFragment.b {

        /* renamed from: b */
        final /* synthetic */ VideoDetails f8602b;

        i(VideoDetails videoDetails) {
            VideoDetailActivity.this = r1;
            this.f8602b = videoDetails;
        }

        @Override // com.niming.weipa.widget.VideoVipPayDiamondDialogFragment.b
        public void a(@NotNull VideoVipPayDiamondDialogFragment dialog, boolean z) {
            Intrinsics.checkParameterIsNotNull(dialog, "dialog");
            if (z) {
                DiamondDetailActivity.a aVar = DiamondDetailActivity.r0;
                Activity activity = ((BaseActivity) VideoDetailActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity);
                return;
            }
            int coins = com.niming.weipa.utils.j.b().getCoins();
            VideoDetails videoDetails = this.f8602b;
            Integer num = null;
            Integer valueOf = videoDetails != null ? Integer.valueOf(videoDetails.getVip_coins()) : null;
            if (valueOf == null) {
                Intrinsics.throwNpe();
            }
            if (coins < valueOf.intValue()) {
                ToastUtils.c("余额不足，前去充值", new Object[0]);
                dialog.c("余额不足，前去充值");
                return;
            }
            dialog.dismissAllowingStateLoss();
            VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
            VideoDetails videoDetails2 = this.f8602b;
            if (videoDetails2 != null) {
                num = Integer.valueOf(videoDetails2.getId());
            }
            videoDetailActivity.f(num.intValue());
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends com.niming.weipa.e.a {
        j() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoBuyModel data = (VideoBuyModel) com.niming.framework.b.g.b(result.getData(), VideoBuyModel.class);
                VideoDetails i = VideoDetailActivity.this.i();
                if (i != null) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    i.setMu(data.getU());
                }
                VideoInfo2 videoInfo2 = VideoDetailActivity.this.r0;
                if (videoInfo2 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    videoInfo2.setMu(data.getU());
                }
                VideoInfo2 videoInfo22 = VideoDetailActivity.this.r0;
                if (videoInfo22 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    videoInfo22.setSmu(data.getU());
                }
                VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
                videoDetailActivity.a(videoDetailActivity.r0);
                UserInfo2 userInfo2 = VideoDetailActivity.this.getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                int coins = userInfo2.getCoins();
                VideoDetails i2 = VideoDetailActivity.this.i();
                if (i2 == null) {
                    Intrinsics.throwNpe();
                }
                userInfo2.setCoins(coins - i2.getCoins());
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.e, userInfo2);
                com.niming.framework.b.d.b(new RefreshEvent(26));
                VideoDetailActivity.this.b(true);
                VideoDetailActivity.this.detailVideoPlayer2.c(3);
                ToastUtils.c("购买成功，尽情观赏", new Object[0]);
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            VideoDetailActivity.this.hideLoading();
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k extends com.niming.weipa.e.a {
        k() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            VideoDetailActivity.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoDetails videoDetailsItem = (VideoDetails) com.niming.framework.b.g.b(result.getData(), VideoDetails.class);
                VideoDetailActivity.this.a(videoDetailsItem);
                VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(videoDetailsItem, "videoDetailsItem");
                videoDetailActivity.u0 = videoDetailsItem.getIs_attention();
                VideoDetailActivity videoDetailActivity2 = VideoDetailActivity.this;
                videoDetailActivity2.c(videoDetailActivity2.u0);
                VideoDetailActivity.this.d(videoDetailsItem.getIs_like());
                VideoDetails.AuthError auth_error = videoDetailsItem.getAuth_error();
                VideoDetailActivity.this.b(auth_error == null);
                if (auth_error == null) {
                    VideoInfo2 videoInfo2 = VideoDetailActivity.this.r0;
                    if (videoInfo2 == null) {
                        Intrinsics.throwNpe();
                    }
                    videoInfo2.setSmu(videoDetailsItem.getMu());
                }
                if (videoDetailsItem.getAd() != null && videoDetailsItem.getAd().size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (Ad2 item : videoDetailsItem.getAd()) {
                        Intrinsics.checkExpressionValueIsNotNull(item, "item");
                        arrayList.add(item.getCover());
                    }
                    VideoDetailActivity.this.a(arrayList);
                }
                VideoDetailActivity.this.m();
                VideoDetailActivity.this.n();
                VideoDetailActivity videoDetailActivity3 = VideoDetailActivity.this;
                videoDetailActivity3.a(videoDetailActivity3.r0, VideoDetailActivity.this.h(), videoDetailsItem);
                VideoDetailActivity.this.q();
            }
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class l extends com.niming.weipa.e.a {
        l() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            int i = 0;
            if (result.isOk()) {
                Integer like = Integer.valueOf(result.getData());
                boolean z = like != null && like.intValue() == 1;
                VideoDetails i2 = VideoDetailActivity.this.i();
                if (i2 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(like, "like");
                    i2.setIs_like(like.intValue());
                }
                if (like != null && like.intValue() == 1) {
                    VideoDetails i3 = VideoDetailActivity.this.i();
                    if (i3 != null) {
                        VideoDetails i4 = VideoDetailActivity.this.i();
                        if (i4 == null) {
                            Intrinsics.throwNpe();
                        }
                        i3.setLike(i4.getLike() + 1);
                    }
                } else {
                    VideoDetails i5 = VideoDetailActivity.this.i();
                    if (i5 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (i5.getLike() - 1 >= 0) {
                        VideoDetails i6 = VideoDetailActivity.this.i();
                        if (i6 == null) {
                            Intrinsics.throwNpe();
                        }
                        i = i6.getLike() - 1;
                    }
                    VideoDetails i7 = VideoDetailActivity.this.i();
                    if (i7 != null) {
                        i7.setLike(i);
                    }
                }
                TextView tvHeartNum = (TextView) VideoDetailActivity.this.a(R.id.tvHeartNum);
                Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
                StringBuilder sb = new StringBuilder();
                VideoDetails i8 = VideoDetailActivity.this.i();
                sb.append(String.valueOf(i8 != null ? Integer.valueOf(i8.getLike()) : null));
                sb.append("");
                tvHeartNum.setText(NumericFormatUtils.a(sb.toString()));
                VideoDetailActivity.this.d(z);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class n implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View p0;

        n(View view) {
            VideoDetailActivity.this = r1;
            this.p0 = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.p0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.p0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            VideoDetailActivity.this.b(0);
        }
    }

    private final void j() {
        MainActivity3.a aVar = MainActivity3.x0;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.a(activity);
        finish();
    }

    private final void k() {
        List<VideoInfo2.CategoryBean> category;
        VideoInfo2 videoInfo2 = this.r0;
        if (!(videoInfo2 == null || videoInfo2.getCategory() == null)) {
            VideoInfo2 videoInfo22 = this.r0;
            if (videoInfo22 == null || (category = videoInfo22.getCategory()) == null || category.size() != 0) {
                HistorySearchView2 hsvLabel = (HistorySearchView2) a(R.id.hsvLabel);
                Intrinsics.checkExpressionValueIsNotNull(hsvLabel, "hsvLabel");
                hsvLabel.setVisibility(0);
                ((HistorySearchView2) a(R.id.hsvLabel)).a(true);
                ArrayList a2 = com.niming.weipa.utils.j.a(new String[0]);
                VideoInfo2 videoInfo23 = this.r0;
                if (videoInfo23 == null) {
                    Intrinsics.throwNpe();
                }
                for (VideoInfo2.CategoryBean item : videoInfo23.getCategory()) {
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    a2.add(item.getTitle());
                }
                ((HistorySearchView2) a(R.id.hsvLabel)).setHistories(a2);
                ((HistorySearchView2) a(R.id.hsvLabel)).setHistorySearchViewListener(new d());
                return;
            }
            HistorySearchView2 hsvLabel2 = (HistorySearchView2) a(R.id.hsvLabel);
            Intrinsics.checkExpressionValueIsNotNull(hsvLabel2, "hsvLabel");
            hsvLabel2.setVisibility(8);
        }
    }

    private final void l() {
        ((SmartTabLayout) a(R.id.personalHomePageTab)).setViewPager((ViewPager) a(R.id.viewpager));
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [com.niming.weipa.ui.discovered.model.DiscoverRecommendModel$DataBean, T] */
    public final void m() {
        String str;
        String str2;
        List<VideoInfo2.CategoryBean> category;
        VideoInfo2.UserBean user;
        VideoInfo2.UserBean user2;
        Activity activity = this.activity;
        VideoDetails videoDetails = this.v0;
        Integer num = null;
        com.niming.weipa.c.a.a(activity, (videoDetails == null || (user2 = videoDetails.getUser()) == null) ? null : user2.getAvatar(), (ImageView) a(R.id.ivAvatar));
        TextView tvUserName = (TextView) a(R.id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
        VideoDetails videoDetails2 = this.v0;
        tvUserName.setText((videoDetails2 == null || (user = videoDetails2.getUser()) == null) ? null : user.getNick());
        SpanUtils spanUtils = new SpanUtils();
        VideoDetails videoDetails3 = this.v0;
        if (videoDetails3 == null || (str = videoDetails3.getTitle()) == null) {
            str = "";
        }
        spanUtils.a((CharSequence) str).a(new ForegroundColorSpan(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_text_white)));
        VideoDetails videoDetails4 = this.v0;
        if (!(videoDetails4 == null || (category = videoDetails4.getCategory()) == null)) {
            for (VideoInfo2.CategoryBean it : category) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new DiscoverRecommendModel.DataBean();
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                ((DiscoverRecommendModel.DataBean) objectRef.element).setKey_id(it.getType_id());
                ((DiscoverRecommendModel.DataBean) objectRef.element).setKeys_title(it.getTitle());
                SpanUtils b2 = spanUtils.b(20);
                b2.a((CharSequence) ('#' + it.getTitle())).a(new ForegroundColorSpan(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_30_65_255))).a(new e(objectRef, (DiscoverRecommendModel.DataBean) objectRef.element, this, spanUtils));
            }
        }
        MySpannableTextView tvVideoTitle = (MySpannableTextView) a(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle, "tvVideoTitle");
        tvVideoTitle.setText(spanUtils.b());
        com.niming.weipa.widget.a aVar = new com.niming.weipa.widget.a();
        ((MySpannableTextView) a(R.id.tvVideoTitle)).setLinkTouchMovementMethod(aVar);
        MySpannableTextView tvVideoTitle2 = (MySpannableTextView) a(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle2, "tvVideoTitle");
        tvVideoTitle2.setMovementMethod(aVar);
        TextView tvHeartNum = (TextView) a(R.id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        StringBuilder sb = new StringBuilder();
        VideoDetails videoDetails5 = this.v0;
        sb.append(String.valueOf(videoDetails5 != null ? Integer.valueOf(videoDetails5.getLike()) : null));
        sb.append("");
        tvHeartNum.setText(NumericFormatUtils.a(sb.toString()));
        VideoDetails videoDetails6 = this.v0;
        Integer valueOf = videoDetails6 != null ? Integer.valueOf(videoDetails6.getCoins()) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        if (valueOf.intValue() > 0) {
            str2 = "付费";
        } else {
            VideoDetails videoDetails7 = this.v0;
            str2 = (videoDetails7 == null || videoDetails7.getIs_free() != 1) ? "VIP" : "免费";
        }
        TextView tvVideoTime = (TextView) a(R.id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTime, "tvVideoTime");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("热度");
        VideoDetails videoDetails8 = this.v0;
        sb2.append(NumericFormatUtils.a(String.valueOf(videoDetails8 != null ? Integer.valueOf(videoDetails8.getHot()) : null)));
        sb2.append(" · 时长");
        VideoInfo2 videoInfo2 = this.r0;
        sb2.append(videoInfo2 != null ? com.shuyu.gsyvideoplayer.k.b.a(videoInfo2.getDuration()) : null);
        sb2.append(" · ");
        VideoDetails videoDetails9 = this.v0;
        if (videoDetails9 != null) {
            num = Integer.valueOf(videoDetails9.getPlay());
        }
        sb2.append(NumericFormatUtils.a(String.valueOf(num)));
        sb2.append("次播放 · ");
        sb2.append(str2);
        tvVideoTime.setText(sb2.toString());
        ((ImageView) a(R.id.ivAvatar)).setOnClickListener(this);
        ((TextView) a(R.id.tvAddFocusOn)).setOnClickListener(this);
        ((FrameLayout) a(R.id.backContainer)).setOnClickListener(this);
        a(R.id.viewHeartBg).setOnClickListener(this);
        a(R.id.viewEarnMoneyBg).setOnClickListener(this);
        ((TextView) a(R.id.tvCountDownIntro)).setOnClickListener(this);
    }

    public final void n() {
        XVideoPlayer detailVideoPlayer2 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer2, "detailVideoPlayer2");
        ImageView backButton = detailVideoPlayer2.getBackButton();
        Intrinsics.checkExpressionValueIsNotNull(backButton, "detailVideoPlayer2.backButton");
        backButton.setVisibility(8);
    }

    private final void o() {
        VideoInfo2 videoInfo2;
        VideoInfo2.UserBean user;
        VideoInfo2 videoInfo22;
        VideoInfo2 videoInfo23 = this.r0;
        VideoInfo2.UserBean user2 = videoInfo23 != null ? videoInfo23.getUser() : null;
        String str = "";
        if (user2 != null ? (videoInfo2 = this.r0) == null || (user = videoInfo2.getUser()) == null || (str = user.getCode()) == null : (videoInfo22 = this.r0) == null || (str = videoInfo22.getUid()) == null) {
        }
        this.s0.add(w.E0.a(str));
        this.t0.add("更多TA的视频");
        ViewPager viewPager = (ViewPager) a(R.id.viewpager);
        if (viewPager == null) {
            Intrinsics.throwNpe();
        }
        androidx.fragment.app.g supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        viewPager.setAdapter(new com.niming.weipa.ui.profile.adapter.a(supportFragmentManager, this.s0, this.t0));
        ((ViewPager) a(R.id.viewpager)).a(new f());
        SmartTabLayout personalHomePageTab = (SmartTabLayout) a(R.id.personalHomePageTab);
        Intrinsics.checkExpressionValueIsNotNull(personalHomePageTab, "personalHomePageTab");
        a(personalHomePageTab);
    }

    private final void p() {
        VideoDetails.AuthError auth_error;
        VideoDetails.AuthError auth_error2;
        if (this.w0) {
            ToastUtils.c("已购买，尽情观赏", new Object[0]);
            return;
        }
        VideoDetails videoDetails = this.v0;
        if (videoDetails != null && videoDetails != null && (auth_error = videoDetails.getAuth_error()) != null) {
            VideoDetails videoDetails2 = this.v0;
            String info = (videoDetails2 == null || (auth_error2 = videoDetails2.getAuth_error()) == null) ? null : auth_error2.getInfo();
            int key = auth_error.getKey();
            if (key == 1001) {
                VipDetailActivity4.a aVar = VipDetailActivity4.t0;
                Activity activity = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity);
            } else if (key != 1002) {
                VideoTipsDialogFragment.a aVar2 = VideoTipsDialogFragment.w0;
                if (info == null) {
                    Intrinsics.throwNpe();
                }
                VideoTipsDialogFragment a2 = aVar2.a(info, "");
                a2.show(getSupportFragmentManager(), "VideoTipsDialogFragment");
                a2.b(new g(key));
            } else {
                VideoDetails videoDetails3 = this.v0;
                if (videoDetails3 == null) {
                    Intrinsics.throwNpe();
                }
                f(videoDetails3.getId());
            }
        }
    }

    public final void q() {
        CountDown countdown;
        CountDown countdown2;
        CountDown countdown3;
        CountDown countdown4;
        VideoDetails videoDetails = this.v0;
        if (videoDetails == null) {
            TextView tvCountDownIntro = (TextView) a(R.id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro, "tvCountDownIntro");
            tvCountDownIntro.setVisibility(8);
            return;
        }
        String str = null;
        r3 = null;
        Long l2 = null;
        str = null;
        Long valueOf = (videoDetails == null || (countdown4 = videoDetails.getCountdown()) == null) ? null : Long.valueOf(countdown4.getCountdown_time());
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        if (valueOf.longValue() > 0) {
            TextView tvCountDownIntro2 = (TextView) a(R.id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro2, "tvCountDownIntro");
            tvCountDownIntro2.setVisibility(0);
            VideoDetails videoDetails2 = this.v0;
            if (videoDetails2 == null || (countdown2 = videoDetails2.getCountdown()) == null || countdown2.getCountdown_display() != 1) {
                VideoDetails videoDetails3 = this.v0;
                if (!(videoDetails3 == null || (countdown = videoDetails3.getCountdown()) == null)) {
                    str = countdown.getCountdown_intro();
                }
                TextView tvCountDownIntro3 = (TextView) a(R.id.tvCountDownIntro);
                Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro3, "tvCountDownIntro");
                tvCountDownIntro3.setText(str);
                return;
            }
            VideoDetails videoDetails4 = this.v0;
            if (!(videoDetails4 == null || (countdown3 = videoDetails4.getCountdown()) == null)) {
                l2 = Long.valueOf(countdown3.getCountdown_time());
            }
            if (l2 == null) {
                Intrinsics.throwNpe();
            }
            new h(l2.longValue(), 1000L).start();
            return;
        }
        TextView tvCountDownIntro4 = (TextView) a(R.id.tvCountDownIntro);
        Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro4, "tvCountDownIntro");
        tvCountDownIntro4.setVisibility(8);
    }

    private final void r() {
        ShareActivity.newInstance(this, new ShareViewModel.ShareText(getShareText()));
    }

    private final void s() {
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        VideoInfo2 videoInfo2 = this.r0;
        if (videoInfo2 == null) {
            Intrinsics.throwNpe();
        }
        b2.G(videoInfo2.getId(), new k());
    }

    private final void t() {
        this.detailVideoPlayer2.setOnErrorOption(new m());
    }

    public View a(int i2) {
        if (this.B0 == null) {
            this.B0 = new HashMap();
        }
        View view = (View) this.B0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.B0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void c() {
        HashMap hashMap = this.B0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final int g() {
        return this.z0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_video_detail;
    }

    public final int h() {
        return this.A0;
    }

    @Nullable
    public final VideoDetails i() {
        return this.v0;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    @RequiresApi(23)
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("videoInfo2");
        if (serializableExtra != null) {
            this.r0 = (VideoInfo2) serializableExtra;
            this.x0 = getIntent().getBooleanExtra("isBackToMain", false);
            this.A0 = getIntent().getIntExtra("startDuration", 0);
            o();
            l();
            setStatusLoading((AppBarLayout) a(R.id.app_bar));
            s();
            t();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    @Override // com.niming.weipa.ui.focus_on.BaseVideoDetailActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        XVideoPlayer detailVideoPlayer2 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer2, "detailVideoPlayer2");
        this.y0 = detailVideoPlayer2.getCurrentPositionWhenPlaying();
        XVideoPlayer detailVideoPlayer22 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer22, "detailVideoPlayer2");
        this.z0 = detailVideoPlayer22.getDuration();
        LogUtils.b("onBackPressed currentPositionWhenPlaying = " + this.y0 + " duration = " + this.z0);
        if (this.x0) {
            j();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.niming.weipa.utils.x, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        x.a.a(this, view);
    }

    @Override // com.niming.weipa.ui.focus_on.BaseVideoDetailActivity, com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        VideoInfo2 videoInfo2;
        List<VideoInfo2.CategoryBean> category;
        List<VideoInfo2.CategoryBean> category2;
        VideoInfo2.CategoryBean categoryBean;
        VideoDetails videoDetails = this.v0;
        if (videoDetails != null && videoDetails.getAuth_error() == null) {
            VideoInfo2 videoInfo22 = this.r0;
            List<VideoInfo2.CategoryBean> list = null;
            Integer valueOf = videoInfo22 != null ? Integer.valueOf(videoInfo22.getId()) : null;
            LogUtils.b("onDestroy currentPositionWhenPlaying = " + this.y0 + " duration = " + this.z0);
            if (this.y0 > this.z0 / 3 && valueOf != null) {
                int intValue = valueOf.intValue();
                StringBuilder sb = new StringBuilder();
                VideoInfo2 videoInfo23 = this.r0;
                if (videoInfo23 != null) {
                    list = videoInfo23.getCategory();
                }
                if (!(list == null || (videoInfo2 = this.r0) == null || (category = videoInfo2.getCategory()) == null)) {
                    for (VideoInfo2.CategoryBean it : category) {
                        VideoInfo2 videoInfo24 = this.r0;
                        if (!(videoInfo24 == null || (category2 = videoInfo24.getCategory()) == null || (categoryBean = (VideoInfo2.CategoryBean) CollectionsKt.last((List<? extends Object>) category2)) == null)) {
                            int type_id = categoryBean.getType_id();
                            Intrinsics.checkExpressionValueIsNotNull(it, "it");
                            if (type_id == it.getType_id()) {
                                sb.append(it.getType_id());
                            }
                        }
                        Intrinsics.checkExpressionValueIsNotNull(it, "it");
                        sb.append(it.getType_id());
                        sb.append(",");
                    }
                }
                v vVar = v.f9338a;
                int i2 = this.y0;
                String sb2 = sb.toString();
                Intrinsics.checkExpressionValueIsNotNull(sb2, "type_ids_builder.toString()");
                vVar.a(intValue, i2, 1, sb2);
            }
        }
        super.onDestroy();
    }

    @Override // com.niming.weipa.utils.x
    public void onLazyClick(@NotNull View v) {
        CountDown countdown;
        String countdown_link;
        CountDown countdown2;
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case com.wechat.zeroone_twenty_five_0125.R.id.backContainer /* 2131296378 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.back_button_img /* 2131296380 */:
                com.shuyu.gsyvideoplayer.d.z().j();
                if (this.x0) {
                    j();
                    return;
                } else {
                    finish();
                    return;
                }
            case com.wechat.zeroone_twenty_five_0125.R.id.ivAvatar /* 2131296701 */:
                PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
                Activity activity = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity, this.r0);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivIconZhuan /* 2131296739 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvZhuanHuiYuan /* 2131297448 */:
                r();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.llUnlockContainer /* 2131296877 */:
                p();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.tvAddFocusOn /* 2131297179 */:
                VideoInfo2 videoInfo2 = this.r0;
                if (videoInfo2 == null) {
                    Intrinsics.throwNpe();
                }
                VideoInfo2.UserBean user = videoInfo2.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user, "videoInfo2!!.user");
                String code = user.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "videoInfo2!!.user.code");
                b(code);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.tvCountDownIntro /* 2131297221 */:
                VideoDetails videoDetails = this.v0;
                Integer num = null;
                if (TextUtils.isEmpty((videoDetails == null || (countdown2 = videoDetails.getCountdown()) == null) ? null : countdown2.getCountdown_link())) {
                    VideoDetails videoDetails2 = this.v0;
                    if (videoDetails2 != null) {
                        num = Integer.valueOf(videoDetails2.getCoins());
                    }
                    if (num == null) {
                        Intrinsics.throwNpe();
                    }
                    if (num.intValue() > 0) {
                        DiamondDetailActivity.a aVar2 = DiamondDetailActivity.r0;
                        Activity activity2 = this.activity;
                        Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                        aVar2.a(activity2);
                        return;
                    }
                    VipDetailActivity4.a aVar3 = VipDetailActivity4.t0;
                    Activity activity3 = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                    aVar3.a(activity3);
                    return;
                }
                VideoDetails videoDetails3 = this.v0;
                if (videoDetails3 != null && (countdown = videoDetails3.getCountdown()) != null && (countdown_link = countdown.getCountdown_link()) != null) {
                    Activity activity4 = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity4, "activity");
                    com.niming.weipa.utils.b.a(activity4, countdown_link, false, false, "", 12, (Object) null);
                    return;
                }
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.viewEarnMoneyBg /* 2131297559 */:
                r();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.viewHeartBg /* 2131297563 */:
                VideoDetails videoDetails4 = this.v0;
                if (videoDetails4 != null) {
                    if (videoDetails4 == null) {
                        Intrinsics.throwNpe();
                    }
                    g(videoDetails4.getId());
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        Serializable serializableExtra = intent.getSerializableExtra("videoInfo2");
        if (serializableExtra != null) {
            int id = ((VideoInfo2) serializableExtra).getId();
            VideoInfo2 videoInfo2 = this.r0;
            if (videoInfo2 == null) {
                Intrinsics.throwNpe();
            }
            if (id == videoInfo2.getId()) {
                ToastUtils.c("您已选中当前视频", new Object[0]);
                super.onNewIntent(intent);
                return;
            }
            finish();
            startActivity(intent);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    @Override // com.niming.weipa.ui.focus_on.BaseVideoDetailActivity, com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        XVideoPlayer detailVideoPlayer2 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer2, "detailVideoPlayer2");
        this.y0 = detailVideoPlayer2.getCurrentPositionWhenPlaying();
        XVideoPlayer detailVideoPlayer22 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer22, "detailVideoPlayer2");
        this.z0 = detailVideoPlayer22.getDuration();
        LogUtils.b("onPause currentPositionWhenPlaying = " + this.y0 + " duration = " + this.z0);
    }

    public final void f(int i2) {
        showLoading();
        com.niming.weipa.e.c.b().C(i2, new j());
    }

    private final void g(int i2) {
        com.niming.weipa.e.c.b().a(i2, true, (com.niming.weipa.e.a) new l());
    }

    public final void e(int i2) {
        this.A0 = i2;
    }

    public final void c(int i2) {
        this.y0 = i2;
    }

    public final int d() {
        return this.y0;
    }

    public final void b(VideoDetails videoDetails) {
        Integer num;
        StringBuilder sb;
        int i2;
        VideoInfo2.UserBean user;
        VideoVipPayDiamondDialogFragment.a aVar = VideoVipPayDiamondDialogFragment.x0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("支持原创，付费给 ");
        Integer num2 = null;
        sb2.append((videoDetails == null || (user = videoDetails.getUser()) == null) ? null : user.getNick());
        String sb3 = sb2.toString();
        if (Intrinsics.areEqual(com.niming.weipa.utils.j.b().getIs_vip(), "y")) {
            sb = new StringBuilder();
            sb.append("VIP优惠价 ");
            if (videoDetails != null) {
                i2 = videoDetails.getVip_coins();
                num = Integer.valueOf(i2);
            }
            num = null;
        } else {
            sb = new StringBuilder();
            sb.append("非VIP");
            if (videoDetails != null) {
                i2 = videoDetails.getCoins();
                num = Integer.valueOf(i2);
            }
            num = null;
        }
        sb.append(num.intValue());
        sb.append("钻石购买");
        String sb4 = sb.toString();
        int intValue = (videoDetails != null ? Integer.valueOf(videoDetails.getVip_coins()) : null).intValue();
        if (videoDetails != null) {
            num2 = Integer.valueOf(videoDetails.getCoins());
        }
        aVar.a(sb3, sb4, intValue, num2.intValue()).b(new i(videoDetails)).c(this.activity);
    }

    public final void c(boolean z) {
        if (z) {
            TextView textView = (TextView) a(R.id.tvAddFocusOn);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setText("取消关注");
            TextView textView2 = (TextView) a(R.id.tvAddFocusOn);
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.drawable.shape_gray_bg_r14);
        } else {
            TextView textView3 = (TextView) a(R.id.tvAddFocusOn);
            if (textView3 == null) {
                Intrinsics.throwNpe();
            }
            textView3.setText("关注");
            TextView textView4 = (TextView) a(R.id.tvAddFocusOn);
            if (textView4 == null) {
                Intrinsics.throwNpe();
            }
            textView4.setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.drawable.shape_color_blue2_r14);
        }
        com.niming.framework.b.d.b(new HomePageAttentionStatusBus(z));
        TextView textView5 = (TextView) a(R.id.tvAddFocusOn);
        if (textView5 == null) {
            Intrinsics.throwNpe();
        }
        textView5.setVisibility(0);
    }

    public final void d(int i2) {
        this.z0 = i2;
    }

    /* compiled from: VideoDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class m implements XVideoPlayer.e {
        m() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.widget.XVideoPlayer.e
        public void a(@Nullable VideoDetails videoDetails, boolean z) {
            if (z) {
                DiamondDetailActivity.a aVar = DiamondDetailActivity.r0;
                Activity activity = ((BaseActivity) VideoDetailActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity);
                return;
            }
            UserInfo2 userInfo2 = VideoDetailActivity.this.getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            int coins = userInfo2.getCoins();
            Integer valueOf = videoDetails != null ? Integer.valueOf(videoDetails.getVip_coins()) : null;
            if (valueOf == null) {
                Intrinsics.throwNpe();
            }
            if (coins < valueOf.intValue()) {
                ToastUtils.c("余额不足，前去充值", new Object[0]);
                VideoDetailActivity.this.detailVideoPlayer2.setCoinNotEnoughtText("余额不足，前去充值");
                return;
            }
            VideoDetailActivity.this.b(videoDetails);
        }

        @Override // com.niming.weipa.widget.XVideoPlayer.e
        public void b() {
            VipDetailActivity4.a aVar = VipDetailActivity4.t0;
            Activity activity = ((BaseActivity) VideoDetailActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // com.niming.weipa.widget.XVideoPlayer.e
        public void a(@NotNull VideoDetails videoDetails) {
            Intrinsics.checkParameterIsNotNull(videoDetails, "videoDetails");
            VideoDetailActivity.this.b(videoDetails);
        }

        @Override // com.niming.weipa.widget.XVideoPlayer.e
        public void a() {
            VipDetailActivity4.a aVar = VipDetailActivity4.t0;
            Activity activity = ((BaseActivity) VideoDetailActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }
    }

    public final void d(boolean z) {
        ImageView imageView = (ImageView) a(R.id.ivHeart);
        if (imageView == null) {
            Intrinsics.throwNpe();
        }
        imageView.setImageResource(z ? com.wechat.zeroone_twenty_five_0125.R.drawable.red_heart : com.wechat.zeroone_twenty_five_0125.R.drawable.icon_video_detail_heart);
    }

    public final void a(@Nullable VideoDetails videoDetails) {
        this.v0 = videoDetails;
    }

    private final void a(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new n(view));
    }

    public final void a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            Banner ivAdBanner = (Banner) a(R.id.ivAdBanner);
            Intrinsics.checkExpressionValueIsNotNull(ivAdBanner, "ivAdBanner");
            ivAdBanner.setVisibility(8);
            return;
        }
        Banner ivAdBanner2 = (Banner) a(R.id.ivAdBanner);
        Intrinsics.checkExpressionValueIsNotNull(ivAdBanner2, "ivAdBanner");
        ivAdBanner2.setVisibility(0);
        com.niming.weipa.ui.focus_on.adapter.c cVar = new com.niming.weipa.ui.focus_on.adapter.c(arrayList, 0.0f, 2, null);
        ((Banner) a(R.id.ivAdBanner)).addBannerLifecycleObserver(this);
        Banner ivAdBanner3 = (Banner) a(R.id.ivAdBanner);
        Intrinsics.checkExpressionValueIsNotNull(ivAdBanner3, "ivAdBanner");
        ivAdBanner3.setIndicator(new CircleIndicator(this));
        Banner ivAdBanner4 = (Banner) a(R.id.ivAdBanner);
        Intrinsics.checkExpressionValueIsNotNull(ivAdBanner4, "ivAdBanner");
        ivAdBanner4.setAdapter(cVar);
        ((Banner) a(R.id.ivAdBanner)).setOnBannerListener(new c());
    }

    public final void b(int i2) {
        int size = this.t0.size();
        for (int i3 = 0; i3 < size; i3++) {
            TextView tvTitle = (TextView) ((SmartTabLayout) a(R.id.personalHomePageTab)).a(i3).findViewById(com.wechat.zeroone_twenty_five_0125.R.id.custom_text);
            if (i3 == i2) {
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
    }

    public final void b(boolean z) {
        this.w0 = z;
        this.detailVideoPlayer2.setClickEnable(z);
    }

    private final void b(String str) {
        com.niming.weipa.e.c.b().k(str, new b());
    }
}
