package com.niming.weipa.p298ui.focus_on.activity;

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
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SpanUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p298ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p298ui.focus_on.BaseVideoDetailActivity;
import com.niming.weipa.p298ui.focus_on.MoreTAVideoFragment;
import com.niming.weipa.p298ui.focus_on.adapter.BannerImageAdapter;
import com.niming.weipa.p298ui.main.MainActivity3;
import com.niming.weipa.p298ui.profile.activity.FocusOnActivity;
import com.niming.weipa.p298ui.profile.adapter.CommonViewPagerAdapter;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.p298ui.search.view.HistorySearchView2;
import com.niming.weipa.p298ui.search.view.HistorySearchViewListener;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.OnLazyClickListener;
import com.niming.weipa.utils.TimeUtil;
import com.niming.weipa.widget.LinkTouchMovementMethod;
import com.niming.weipa.widget.MyClickableSpan;
import com.niming.weipa.widget.MySpannableTextView;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.niming.weipa.widget.VideoVipPayDiamondDialogFragment;
import com.niming.weipa.widget.XVideoPlayer;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001MB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018H\u0002J\b\u0010$\u001a\u00020\u0005H\u0016J\b\u0010%\u001a\u00020\"H\u0002J\u000e\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0005J\u0016\u0010(\u001a\u00020\"2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180*H\u0002J\b\u0010+\u001a\u00020\"H\u0002J\b\u0010,\u001a\u00020\"H\u0002J\b\u0010-\u001a\u00020\"H\u0002J\b\u0010.\u001a\u00020\"H\u0002J\u0012\u0010/\u001a\u00020\"2\b\u00100\u001a\u0004\u0018\u000101H\u0017J\b\u00102\u001a\u00020\"H\u0002J\b\u00103\u001a\u00020\"H\u0016J\b\u00104\u001a\u00020\"H\u0016J\u0010\u00105\u001a\u00020\"2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020:H\u0014J\b\u0010;\u001a\u00020\"H\u0014J\b\u0010<\u001a\u00020\"H\u0002J\b\u0010=\u001a\u00020\"H\u0002J\b\u0010>\u001a\u00020\"H\u0002J\u0010\u0010?\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020\u0011H\u0002J\u0010\u0010B\u001a\u00020\"2\u0006\u0010C\u001a\u00020\u0011H\u0002J\u0010\u0010D\u001a\u00020\"2\u0006\u0010E\u001a\u00020\u0011H\u0002J\u0010\u0010F\u001a\u00020\"2\u0006\u0010G\u001a\u00020\u0005H\u0002J\b\u0010H\u001a\u00020\"H\u0002J\u0010\u0010I\u001a\u00020\"2\u0006\u0010J\u001a\u00020\u0005H\u0002J\b\u0010K\u001a\u00020\"H\u0002J\u0010\u0010L\u001a\u00020\"2\u0006\u00106\u001a\u000207H\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/VideoDetailActivity;", "Lcom/niming/weipa/ui/focus_on/BaseVideoDetailActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "currentPositionWhenPlaying", "", "getCurrentPositionWhenPlaying", "()I", "setCurrentPositionWhenPlaying", "(I)V", "duration", "getDuration", "setDuration", "fragmentList", "", "Lcom/niming/weipa/base/BaseFragment;", "isAttion", "", "isBackToMain", "isBuyedVideo", "startDuration", "getStartDuration", "setStartDuration", "titleList", "", "videoDetails", "Lcom/niming/weipa/model/VideoDetails;", "getVideoDetails", "()Lcom/niming/weipa/model/VideoDetails;", "setVideoDetails", "(Lcom/niming/weipa/model/VideoDetails;)V", "videoInfo2", "Lcom/niming/weipa/model/VideoInfo2;", "getUserFollow", "", FocusOnActivity.f31220e, "getViewRes", "goHomeActivity", "handleTab", "position", "initBanner", "arrayList", "Ljava/util/ArrayList;", "initLabel", "initTab", "initUI", "initVideoUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", "onBackPressed", "onDestroy", "onLazyClick", "v", "Landroid/view/View;", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "redenUnlockUI", "renderFishUser", FirebaseAnalytics.C4374a.f24905s, "showPayTipDialog", "showUnLockUI", "lock", "updateFlowUI", "follow", "updateLikeUI", "isLike", "videoBuy", "video_id", "videoInfo", "videoLike", "videoId", "videoOption", "viewListener", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity */
/* loaded from: classes2.dex */
public final class VideoDetailActivity extends BaseVideoDetailActivity implements OnLazyClickListener {

    /* renamed from: c */
    public static final C5539a f29995c = new C5539a(null);

    /* renamed from: d */
    private VideoInfo2 f29996d;

    /* renamed from: e */
    private final List<AbstractC5212a> f29997e = new ArrayList();

    /* renamed from: f */
    private final List<String> f29998f = new ArrayList();

    /* renamed from: g */
    private boolean f29999g;
    @Nullable

    /* renamed from: h */
    private VideoDetails f30000h;

    /* renamed from: i */
    private boolean f30001i;

    /* renamed from: j */
    private boolean f30002j;

    /* renamed from: k */
    private int f30003k;

    /* renamed from: l */
    private int f30004l;

    /* renamed from: m */
    private int f30005m;

    /* renamed from: n */
    private HashMap f30006n;

    /* renamed from: e */
    public View m10247e(int i) {
        if (this.f30006n == null) {
            this.f30006n = new HashMap();
        }
        View view = (View) this.f30006n.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30006n.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: f */
    public void m10245f() {
        HashMap hashMap = this.f30006n;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_video_detail;
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        OnLazyClickListener.C6567a.m6403a(this, view);
    }

    /* renamed from: a */
    public final void m10276a(@Nullable VideoDetails videoDetails) {
        this.f30000h = videoDetails;
    }

    @Nullable
    /* renamed from: b */
    public final VideoDetails m10264b() {
        return this.f30000h;
    }

    /* renamed from: a */
    public final void m10278a(int i) {
        this.f30003k = i;
    }

    /* renamed from: c */
    public final int m10257c() {
        return this.f30003k;
    }

    /* renamed from: b */
    public final void m10263b(int i) {
        this.f30004l = i;
    }

    /* renamed from: d */
    public final int m10252d() {
        return this.f30004l;
    }

    /* renamed from: c */
    public final void m10256c(int i) {
        this.f30005m = i;
    }

    /* renamed from: e */
    public final int m10248e() {
        return this.f30005m;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        Serializable serializableExtra = intent.getSerializableExtra("videoInfo2");
        if (serializableExtra != null) {
            int id = ((VideoInfo2) serializableExtra).getId();
            VideoInfo2 videoInfo2 = this.f29996d;
            if (videoInfo2 == null) {
                Intrinsics.throwNpe();
            }
            if (id == videoInfo2.getId()) {
                ToastUtils.m30052a("您已选中当前视频", new Object[0]);
                super.onNewIntent(intent);
                return;
            }
            finish();
            startActivity(intent);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    @RequiresApi(23)
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("videoInfo2");
        if (serializableExtra != null) {
            this.f29996d = (VideoInfo2) serializableExtra;
            this.f30002j = getIntent().getBooleanExtra("isBackToMain", false);
            this.f30005m = getIntent().getIntExtra("startDuration", 0);
            m10238j();
            m10237k();
            setStatusLoading((AppBarLayout) m10247e(C5205R.C5207id.app_bar));
            m10232p();
            m10242g();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    /* renamed from: b */
    public final void m10262b(VideoDetails videoDetails) {
        Integer num;
        StringBuilder sb;
        int i;
        VideoInfo2.UserBean user;
        VideoVipPayDiamondDialogFragment.C6606a aVar = VideoVipPayDiamondDialogFragment.f32949e;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("支持原创，付费给 ");
        Integer num2 = null;
        sb2.append((videoDetails == null || (user = videoDetails.getUser()) == null) ? null : user.getNick());
        String sb3 = sb2.toString();
        if (Intrinsics.areEqual(CommonExt.m6550a().getIs_vip(), "y")) {
            sb = new StringBuilder();
            sb.append("VIP优惠价 ");
            if (videoDetails != null) {
                i = videoDetails.getVip_coins();
                num = Integer.valueOf(i);
            }
            num = null;
        } else {
            sb = new StringBuilder();
            sb.append("非VIP");
            if (videoDetails != null) {
                i = videoDetails.getCoins();
                num = Integer.valueOf(i);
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
        aVar.m6188a(sb3, sb4, intValue, num2.intValue()).m6199b(new C5547i(videoDetails)).m6204a(this.activity);
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$showPayTipDialog$1", "Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment$OnClickMakeSure;", "clickMakeSure", "", "dialog", "Lcom/niming/weipa/widget/VideoVipPayDiamondDialogFragment;", "diamondNotEnough", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$i */
    /* loaded from: classes2.dex */
    public static final class C5547i implements VideoVipPayDiamondDialogFragment.AbstractC6607b {

        /* renamed from: b */
        final /* synthetic */ VideoDetails f30018b;

        C5547i(VideoDetails videoDetails) {
            VideoDetailActivity.this = r1;
            this.f30018b = videoDetails;
        }

        @Override // com.niming.weipa.widget.VideoVipPayDiamondDialogFragment.AbstractC6607b
        /* renamed from: a */
        public void mo6187a(@NotNull VideoVipPayDiamondDialogFragment dialog, boolean z) {
            Intrinsics.checkParameterIsNotNull(dialog, "dialog");
            if (z) {
                DiamondDetailActivity.C6420a aVar = DiamondDetailActivity.f32216b;
                Activity activity = VideoDetailActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m7016a(activity);
                return;
            }
            int coins = CommonExt.m6550a().getCoins();
            VideoDetails videoDetails = this.f30018b;
            Integer num = null;
            Integer valueOf = videoDetails != null ? Integer.valueOf(videoDetails.getVip_coins()) : null;
            if (valueOf == null) {
                Intrinsics.throwNpe();
            }
            if (coins < valueOf.intValue()) {
                ToastUtils.m30052a("余额不足，前去充值", new Object[0]);
                dialog.m6196c("余额不足，前去充值");
                return;
            }
            dialog.dismissAllowingStateLoss();
            VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
            VideoDetails videoDetails2 = this.f30018b;
            if (videoDetails2 != null) {
                num = Integer.valueOf(videoDetails2.getId());
            }
            videoDetailActivity.m10244f(num.intValue());
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$videoOption$1", "Lcom/niming/weipa/widget/XVideoPlayer$OnErrorOption;", "onDiamondNoVipOpen", "", "onDiamondNoVipPay", "videoDetails", "Lcom/niming/weipa/model/VideoDetails;", "onDiamondVipPayCoin", "diamondNotEnough", "", "onNeedVip", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$m */
    /* loaded from: classes2.dex */
    public static final class C5551m implements XVideoPlayer.AbstractC6624a {
        C5551m() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.widget.XVideoPlayer.AbstractC6624a
        /* renamed from: a */
        public void mo6142a() {
            VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
            Activity activity = VideoDetailActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6939a(activity);
        }

        @Override // com.niming.weipa.widget.XVideoPlayer.AbstractC6624a
        /* renamed from: a */
        public void mo6140a(@Nullable VideoDetails videoDetails, boolean z) {
            if (z) {
                DiamondDetailActivity.C6420a aVar = DiamondDetailActivity.f32216b;
                Activity activity = VideoDetailActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m7016a(activity);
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
                ToastUtils.m30052a("余额不足，前去充值", new Object[0]);
                VideoDetailActivity.this.detailVideoPlayer2.setCoinNotEnoughtText("余额不足，前去充值");
                return;
            }
            VideoDetailActivity.this.m10262b(videoDetails);
        }

        @Override // com.niming.weipa.widget.XVideoPlayer.AbstractC6624a
        /* renamed from: a */
        public void mo6141a(@NotNull VideoDetails videoDetails) {
            Intrinsics.checkParameterIsNotNull(videoDetails, "videoDetails");
            VideoDetailActivity.this.m10262b(videoDetails);
        }

        @Override // com.niming.weipa.widget.XVideoPlayer.AbstractC6624a
        /* renamed from: b */
        public void mo6139b() {
            VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
            Activity activity = VideoDetailActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6939a(activity);
        }
    }

    /* renamed from: g */
    private final void m10242g() {
        this.detailVideoPlayer2.setOnErrorOption(new C5551m());
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseVideoDetailActivity, com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        XVideoPlayer detailVideoPlayer2 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer2, "detailVideoPlayer2");
        this.f30003k = detailVideoPlayer2.getCurrentPositionWhenPlaying();
        XVideoPlayer detailVideoPlayer22 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer22, "detailVideoPlayer2");
        this.f30004l = detailVideoPlayer22.getDuration();
        LogUtils.m31413b("onPause currentPositionWhenPlaying = " + this.f30003k + " duration = " + this.f30004l);
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseVideoDetailActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        XVideoPlayer detailVideoPlayer2 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer2, "detailVideoPlayer2");
        this.f30003k = detailVideoPlayer2.getCurrentPositionWhenPlaying();
        XVideoPlayer detailVideoPlayer22 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer22, "detailVideoPlayer2");
        this.f30004l = detailVideoPlayer22.getDuration();
        LogUtils.m31413b("onBackPressed currentPositionWhenPlaying = " + this.f30003k + " duration = " + this.f30004l);
        if (this.f30002j) {
            m10240h();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.niming.weipa.p298ui.focus_on.BaseVideoDetailActivity, com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        VideoInfo2 videoInfo2;
        List<VideoInfo2.CategoryBean> category;
        List<VideoInfo2.CategoryBean> category2;
        VideoInfo2.CategoryBean categoryBean;
        VideoDetails videoDetails = this.f30000h;
        if (videoDetails != null && videoDetails.getAuth_error() == null) {
            VideoInfo2 videoInfo22 = this.f29996d;
            List<VideoInfo2.CategoryBean> list = null;
            Integer valueOf = videoInfo22 != null ? Integer.valueOf(videoInfo22.getId()) : null;
            LogUtils.m31413b("onDestroy currentPositionWhenPlaying = " + this.f30003k + " duration = " + this.f30004l);
            if (this.f30003k > this.f30004l / 3 && valueOf != null) {
                int intValue = valueOf.intValue();
                StringBuilder sb = new StringBuilder();
                VideoInfo2 videoInfo23 = this.f29996d;
                if (videoInfo23 != null) {
                    list = videoInfo23.getCategory();
                }
                if (!(list == null || (videoInfo2 = this.f29996d) == null || (category = videoInfo2.getCategory()) == null)) {
                    for (VideoInfo2.CategoryBean it : category) {
                        VideoInfo2 videoInfo24 = this.f29996d;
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
                MyAppUtil vVar = MyAppUtil.f32702a;
                int i = this.f30003k;
                String sb2 = sb.toString();
                Intrinsics.checkExpressionValueIsNotNull(sb2, "type_ids_builder.toString()");
                vVar.m6437a(intValue, i, 1, sb2);
            }
        }
        super.onDestroy();
    }

    /* renamed from: h */
    private final void m10240h() {
        MainActivity3.C5936a aVar = MainActivity3.f31138a;
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        aVar.m8645a(activity);
        finish();
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [com.niming.weipa.ui.discovered.model.DiscoverRecommendModel$DataBean, T] */
    /* renamed from: i */
    public final void m10239i() {
        String str;
        String str2;
        List<VideoInfo2.CategoryBean> category;
        VideoInfo2.UserBean user;
        VideoInfo2.UserBean user2;
        Activity activity = this.activity;
        VideoDetails videoDetails = this.f30000h;
        Integer num = null;
        ImageLoaderUtils.m11498f(activity, (videoDetails == null || (user2 = videoDetails.getUser()) == null) ? null : user2.getAvatar(), (ImageView) m10247e(C5205R.C5207id.ivAvatar));
        TextView tvUserName = (TextView) m10247e(C5205R.C5207id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
        VideoDetails videoDetails2 = this.f30000h;
        tvUserName.setText((videoDetails2 == null || (user = videoDetails2.getUser()) == null) ? null : user.getNick());
        SpanUtils spanUtils = new SpanUtils();
        VideoDetails videoDetails3 = this.f30000h;
        if (videoDetails3 == null || (str = videoDetails3.getTitle()) == null) {
            str = "";
        }
        spanUtils.m31160a((CharSequence) str).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white)));
        VideoDetails videoDetails4 = this.f30000h;
        if (!(videoDetails4 == null || (category = videoDetails4.getCategory()) == null)) {
            for (VideoInfo2.CategoryBean it : category) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = new DiscoverRecommendModel.DataBean();
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                ((DiscoverRecommendModel.DataBean) objectRef.element).setKey_id(it.getType_id());
                ((DiscoverRecommendModel.DataBean) objectRef.element).setKeys_title(it.getTitle());
                SpanUtils j = spanUtils.m31133j(20);
                j.m31160a((CharSequence) ('#' + it.getTitle())).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_30_65_255))).m31162a(new C5543e(objectRef, (DiscoverRecommendModel.DataBean) objectRef.element, this, spanUtils));
            }
        }
        MySpannableTextView tvVideoTitle = (MySpannableTextView) m10247e(C5205R.C5207id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle, "tvVideoTitle");
        tvVideoTitle.setText(spanUtils.m31134j());
        LinkTouchMovementMethod aVar = new LinkTouchMovementMethod();
        ((MySpannableTextView) m10247e(C5205R.C5207id.tvVideoTitle)).setLinkTouchMovementMethod(aVar);
        MySpannableTextView tvVideoTitle2 = (MySpannableTextView) m10247e(C5205R.C5207id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle2, "tvVideoTitle");
        tvVideoTitle2.setMovementMethod(aVar);
        TextView tvHeartNum = (TextView) m10247e(C5205R.C5207id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        StringBuilder sb = new StringBuilder();
        VideoDetails videoDetails5 = this.f30000h;
        sb.append(String.valueOf(videoDetails5 != null ? Integer.valueOf(videoDetails5.getLike()) : null));
        sb.append("");
        tvHeartNum.setText(NumericFormatUtils.m6673a(sb.toString()));
        VideoDetails videoDetails6 = this.f30000h;
        Integer valueOf = videoDetails6 != null ? Integer.valueOf(videoDetails6.getCoins()) : null;
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        if (valueOf.intValue() > 0) {
            str2 = "付费";
        } else {
            VideoDetails videoDetails7 = this.f30000h;
            str2 = (videoDetails7 == null || videoDetails7.getIs_free() != 1) ? "VIP" : "免费";
        }
        TextView tvVideoTime = (TextView) m10247e(C5205R.C5207id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTime, "tvVideoTime");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("热度");
        VideoDetails videoDetails8 = this.f30000h;
        sb2.append(NumericFormatUtils.m6673a(String.valueOf(videoDetails8 != null ? Integer.valueOf(videoDetails8.getHot()) : null)));
        sb2.append(" · 时长");
        VideoInfo2 videoInfo2 = this.f29996d;
        sb2.append(videoInfo2 != null ? CommonUtil.m5519a(videoInfo2.getDuration()) : null);
        sb2.append(" · ");
        VideoDetails videoDetails9 = this.f30000h;
        if (videoDetails9 != null) {
            num = Integer.valueOf(videoDetails9.getPlay());
        }
        sb2.append(NumericFormatUtils.m6673a(String.valueOf(num)));
        sb2.append("次播放 · ");
        sb2.append(str2);
        tvVideoTime.setText(sb2.toString());
        VideoDetailActivity videoDetailActivity = this;
        ((ImageView) m10247e(C5205R.C5207id.ivAvatar)).setOnClickListener(videoDetailActivity);
        ((TextView) m10247e(C5205R.C5207id.tvAddFocusOn)).setOnClickListener(videoDetailActivity);
        ((FrameLayout) m10247e(C5205R.C5207id.backContainer)).setOnClickListener(videoDetailActivity);
        m10247e(C5205R.C5207id.viewHeartBg).setOnClickListener(videoDetailActivity);
        m10247e(C5205R.C5207id.viewEarnMoneyBg).setOnClickListener(videoDetailActivity);
        ((TextView) m10247e(C5205R.C5207id.tvCountDownIntro)).setOnClickListener(videoDetailActivity);
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$initUI$1$1", "Lcom/niming/weipa/widget/MyClickableSpan;", "onClick", "", "widget", "Landroid/view/View;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5543e extends MyClickableSpan {

        /* renamed from: a */
        final /* synthetic */ Ref.ObjectRef f30010a;

        /* renamed from: b */
        final /* synthetic */ VideoDetailActivity f30011b;

        /* renamed from: c */
        final /* synthetic */ SpanUtils f30012c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5543e(Ref.ObjectRef objectRef, DiscoverRecommendModel.DataBean dataBean, VideoDetailActivity videoDetailActivity, SpanUtils spanUtils) {
            super(dataBean);
            this.f30010a = objectRef;
            this.f30011b = videoDetailActivity;
            this.f30012c = spanUtils;
        }

        @Override // com.niming.weipa.widget.MyClickableSpan, android.text.style.ClickableSpan
        public void onClick(@NotNull View widget) {
            Intrinsics.checkParameterIsNotNull(widget, "widget");
            DiscoveredDetailActivity2.C5314a aVar = DiscoveredDetailActivity2.f29447c;
            Activity activity = this.f30011b.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10961a(activity, (DiscoverRecommendModel.DataBean) this.f30010a.element);
        }
    }

    /* renamed from: j */
    private final void m10238j() {
        String str;
        VideoInfo2.UserBean user;
        VideoInfo2 videoInfo2 = this.f29996d;
        if ((videoInfo2 != null ? videoInfo2.getUser() : null) == null) {
            VideoInfo2 videoInfo22 = this.f29996d;
            if (videoInfo22 == null || (str = videoInfo22.getUid()) == null) {
                str = "";
            }
        } else {
            VideoInfo2 videoInfo23 = this.f29996d;
            if (videoInfo23 == null || (user = videoInfo23.getUser()) == null || (str = user.getCode()) == null) {
                str = "";
            }
        }
        this.f29997e.add(MoreTAVideoFragment.f30297j.m9709a(str));
        this.f29998f.add("更多TA的视频");
        ViewPager viewPager = (ViewPager) m10247e(C5205R.C5207id.viewpager);
        if (viewPager == null) {
            Intrinsics.throwNpe();
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        viewPager.setAdapter(new CommonViewPagerAdapter(supportFragmentManager, this.f29997e, this.f29998f));
        ((ViewPager) m10247e(C5205R.C5207id.viewpager)).m35130a(new C5544f());
        SmartTabLayout personalHomePageTab = (SmartTabLayout) m10247e(C5205R.C5207id.personalHomePageTab);
        Intrinsics.checkExpressionValueIsNotNull(personalHomePageTab, "personalHomePageTab");
        m10277a(personalHomePageTab);
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5544f implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C5544f() {
            VideoDetailActivity.this = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            VideoDetailActivity.this.m10251d(i);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$n */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5552n implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f30024b;

        ViewTreeObserver$OnGlobalLayoutListenerC5552n(View view) {
            VideoDetailActivity.this = r1;
            this.f30024b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f30024b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f30024b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            VideoDetailActivity.this.m10251d(0);
        }
    }

    /* renamed from: a */
    private final void m10277a(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5552n(view));
    }

    /* renamed from: a */
    public final void m10265a(boolean z) {
        if (z) {
            TextView textView = (TextView) m10247e(C5205R.C5207id.tvAddFocusOn);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setText("取消关注");
            TextView textView2 = (TextView) m10247e(C5205R.C5207id.tvAddFocusOn);
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setBackgroundResource(R.drawable.shape_gray_bg_r14);
        } else {
            TextView textView3 = (TextView) m10247e(C5205R.C5207id.tvAddFocusOn);
            if (textView3 == null) {
                Intrinsics.throwNpe();
            }
            textView3.setText("关注");
            TextView textView4 = (TextView) m10247e(C5205R.C5207id.tvAddFocusOn);
            if (textView4 == null) {
                Intrinsics.throwNpe();
            }
            textView4.setBackgroundResource(R.drawable.shape_color_blue2_r14);
        }
        EventUtils.m12180c(new HomePageAttentionStatusBus(z));
        TextView textView5 = (TextView) m10247e(C5205R.C5207id.tvAddFocusOn);
        if (textView5 == null) {
            Intrinsics.throwNpe();
        }
        textView5.setVisibility(0);
    }

    /* renamed from: b */
    public final void m10258b(boolean z) {
        ImageView imageView = (ImageView) m10247e(C5205R.C5207id.ivHeart);
        if (imageView == null) {
            Intrinsics.throwNpe();
        }
        imageView.setImageResource(z ? R.drawable.red_heart : R.drawable.icon_video_detail_heart);
    }

    /* renamed from: k */
    private final void m10237k() {
        ((SmartTabLayout) m10247e(C5205R.C5207id.personalHomePageTab)).setViewPager((ViewPager) m10247e(C5205R.C5207id.viewpager));
    }

    /* renamed from: l */
    private final void m10236l() {
        List<VideoInfo2.CategoryBean> category;
        VideoInfo2 videoInfo2 = this.f29996d;
        if (!(videoInfo2 == null || videoInfo2.getCategory() == null)) {
            VideoInfo2 videoInfo22 = this.f29996d;
            if (videoInfo22 == null || (category = videoInfo22.getCategory()) == null || category.size() != 0) {
                HistorySearchView2 hsvLabel = (HistorySearchView2) m10247e(C5205R.C5207id.hsvLabel);
                Intrinsics.checkExpressionValueIsNotNull(hsvLabel, "hsvLabel");
                hsvLabel.setVisibility(0);
                ((HistorySearchView2) m10247e(C5205R.C5207id.hsvLabel)).m7181a(true);
                ArrayList a = CommonExt.m6539a(new String[0]);
                VideoInfo2 videoInfo23 = this.f29996d;
                if (videoInfo23 == null) {
                    Intrinsics.throwNpe();
                }
                for (VideoInfo2.CategoryBean item : videoInfo23.getCategory()) {
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    a.add(item.getTitle());
                }
                ((HistorySearchView2) m10247e(C5205R.C5207id.hsvLabel)).setHistories(a);
                ((HistorySearchView2) m10247e(C5205R.C5207id.hsvLabel)).setHistorySearchViewListener(new C5542d());
                return;
            }
            HistorySearchView2 hsvLabel2 = (HistorySearchView2) m10247e(C5205R.C5207id.hsvLabel);
            Intrinsics.checkExpressionValueIsNotNull(hsvLabel2, "hsvLabel");
            hsvLabel2.setVisibility(8);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$initLabel$1", "Lcom/niming/weipa/ui/search/view/HistorySearchViewListener;", "clickCell", "", CacheEntity.KEY, "", "clickClearAll", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5542d implements HistorySearchViewListener {
        @Override // com.niming.weipa.p298ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo7156a() {
        }

        C5542d() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.p298ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo7155a(@NotNull String key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            VideoInfo2.CategoryBean categoryBean = null;
            VideoInfo2 videoInfo2 = VideoDetailActivity.this.f29996d;
            if (videoInfo2 == null) {
                Intrinsics.throwNpe();
            }
            Iterator<VideoInfo2.CategoryBean> it = videoInfo2.getCategory().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                VideoInfo2.CategoryBean item = it.next();
                Intrinsics.checkExpressionValueIsNotNull(item, "item");
                if (Intrinsics.areEqual(item.getTitle(), key)) {
                    categoryBean = item;
                    break;
                }
            }
            if (categoryBean == null) {
                ToastUtils.m30052a("该视频标签没有东西", new Object[0]);
                return;
            }
            DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
            dataBean.setKeys_title(categoryBean.getTitle());
            dataBean.setKey_id(categoryBean.getType_id());
            DiscoveredDetailActivity2.C5314a aVar = DiscoveredDetailActivity2.f29447c;
            Activity activity = VideoDetailActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m10961a(activity, dataBean);
        }
    }

    /* renamed from: d */
    public final void m10251d(int i) {
        int size = this.f29998f.size();
        for (int i2 = 0; i2 < size; i2++) {
            TextView tvTitle = (TextView) ((SmartTabLayout) m10247e(C5205R.C5207id.personalHomePageTab)).m6039a(i2).findViewById(R.id.custom_text);
            if (i2 == i) {
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
    }

    /* renamed from: c */
    public final void m10253c(boolean z) {
        this.f30001i = z;
        this.detailVideoPlayer2.setClickEnable(z);
    }

    /* renamed from: a */
    public final void m10266a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            Banner ivAdBanner = (Banner) m10247e(C5205R.C5207id.ivAdBanner);
            Intrinsics.checkExpressionValueIsNotNull(ivAdBanner, "ivAdBanner");
            ivAdBanner.setVisibility(8);
            return;
        }
        Banner ivAdBanner2 = (Banner) m10247e(C5205R.C5207id.ivAdBanner);
        Intrinsics.checkExpressionValueIsNotNull(ivAdBanner2, "ivAdBanner");
        ivAdBanner2.setVisibility(0);
        BannerImageAdapter cVar = new BannerImageAdapter(arrayList, 0.0f, 2, null);
        ((Banner) m10247e(C5205R.C5207id.ivAdBanner)).addBannerLifecycleObserver(this);
        Banner ivAdBanner3 = (Banner) m10247e(C5205R.C5207id.ivAdBanner);
        Intrinsics.checkExpressionValueIsNotNull(ivAdBanner3, "ivAdBanner");
        ivAdBanner3.setIndicator(new CircleIndicator(this));
        Banner ivAdBanner4 = (Banner) m10247e(C5205R.C5207id.ivAdBanner);
        Intrinsics.checkExpressionValueIsNotNull(ivAdBanner4, "ivAdBanner");
        ivAdBanner4.setAdapter(cVar);
        ((Banner) m10247e(C5205R.C5207id.ivAdBanner)).setOnBannerListener(new C5541c());
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$initBanner$1", "Lcom/youth/banner/listener/OnBannerListener;", "", "OnBannerClick", "", "str", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5541c implements OnBannerListener<String> {
        C5541c() {
            VideoDetailActivity.this = r1;
        }

        /* renamed from: a */
        public void OnBannerClick(@Nullable String str, int i) {
            List<Ad2> ad;
            Ad2 ad2;
            String link;
            VideoDetails b = VideoDetailActivity.this.m10264b();
            if (b != null && (ad = b.getAd()) != null && (ad2 = ad.get(i)) != null && (link = ad2.getLink()) != null) {
                Activity activity = VideoDetailActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                ActivityJumpUtil.m6610a(activity, link, false, false, 8, null);
            }
        }
    }

    /* renamed from: m */
    private final void m10235m() {
        VideoDetails.AuthError auth_error;
        VideoDetails.AuthError auth_error2;
        if (this.f30001i) {
            ToastUtils.m30052a("已购买，尽情观赏", new Object[0]);
            return;
        }
        VideoDetails videoDetails = this.f30000h;
        if (videoDetails != null && videoDetails != null && (auth_error = videoDetails.getAuth_error()) != null) {
            VideoDetails videoDetails2 = this.f30000h;
            String info = (videoDetails2 == null || (auth_error2 = videoDetails2.getAuth_error()) == null) ? null : auth_error2.getInfo();
            int key = auth_error.getKey();
            switch (key) {
                case 1001:
                    VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
                    Activity activity = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.m6939a(activity);
                    return;
                case 1002:
                    VideoDetails videoDetails3 = this.f30000h;
                    if (videoDetails3 == null) {
                        Intrinsics.throwNpe();
                    }
                    m10244f(videoDetails3.getId());
                    return;
                default:
                    VideoTipsDialogFragment.C6603a aVar2 = VideoTipsDialogFragment.f32941g;
                    if (info == null) {
                        Intrinsics.throwNpe();
                    }
                    VideoTipsDialogFragment a = aVar2.m6207a(info, "");
                    a.show(getSupportFragmentManager(), "VideoTipsDialogFragment");
                    a.m6215b(new C5545g(key));
                    return;
            }
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$redenUnlockUI$1", "Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "clickMakeSure", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$g */
    /* loaded from: classes2.dex */
    public static final class C5545g implements VideoTipsDialogFragment.AbstractC6604b {

        /* renamed from: b */
        final /* synthetic */ int f30015b;

        C5545g(int i) {
            VideoDetailActivity.this = r1;
            this.f30015b = i;
        }

        @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC6604b
        /* renamed from: a */
        public void mo6206a() {
            switch (this.f30015b) {
                case 1001:
                    VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
                    Activity activity = VideoDetailActivity.this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.m6939a(activity);
                    return;
                case 1002:
                    DiamondDetailActivity.f32216b.m7016a(VideoDetailActivity.this);
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: n */
    private final void m10234n() {
        ShareActivity.newInstance(this, new ShareViewModel.ShareText(getShareText()));
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$videoBuy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$j */
    /* loaded from: classes2.dex */
    public static final class C5548j extends AbsHttpCallback {
        C5548j() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoBuyModel data = (VideoBuyModel) JSONUtil.m12169a(result.getData(), VideoBuyModel.class);
                VideoDetails b = VideoDetailActivity.this.m10264b();
                if (b != null) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    b.setMu(data.getU());
                }
                VideoInfo2 videoInfo2 = VideoDetailActivity.this.f29996d;
                if (videoInfo2 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    videoInfo2.setMu(data.getU());
                }
                VideoInfo2 videoInfo22 = VideoDetailActivity.this.f29996d;
                if (videoInfo22 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    videoInfo22.setSmu(data.getU());
                }
                VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
                videoDetailActivity.m10641a(videoDetailActivity.f29996d);
                UserInfo2 userInfo2 = VideoDetailActivity.this.getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                int coins = userInfo2.getCoins();
                VideoDetails b2 = VideoDetailActivity.this.m10264b();
                if (b2 == null) {
                    Intrinsics.throwNpe();
                }
                userInfo2.setCoins(coins - b2.getCoins());
                ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, userInfo2);
                EventUtils.m12180c(new RefreshEvent(26));
                VideoDetailActivity.this.m10253c(true);
                VideoDetailActivity.this.detailVideoPlayer2.m6148a(3);
                ToastUtils.m30052a("购买成功，尽情观赏", new Object[0]);
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            VideoDetailActivity.this.hideLoading();
        }
    }

    /* renamed from: f */
    public final void m10244f(int i) {
        showLoading();
        HttpHelper2.m11293a().m11184l(i, new C5548j());
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5540b extends AbsHttpCallback {
        C5540b() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
                videoDetailActivity.f29999g = !videoDetailActivity.f29999g;
                VideoDetailActivity videoDetailActivity2 = VideoDetailActivity.this;
                videoDetailActivity2.m10265a(videoDetailActivity2.f29999g);
            }
        }
    }

    /* renamed from: a */
    private final void m10267a(String str) {
        HttpHelper2.m11293a().m11179m(str, new C5540b());
    }

    /* renamed from: o */
    public final void m10233o() {
        CountDown countdown;
        CountDown countdown2;
        CountDown countdown3;
        CountDown countdown4;
        VideoDetails videoDetails = this.f30000h;
        if (videoDetails == null) {
            TextView tvCountDownIntro = (TextView) m10247e(C5205R.C5207id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro, "tvCountDownIntro");
            tvCountDownIntro.setVisibility(8);
            return;
        }
        String str = null;
        r2 = null;
        Long l = null;
        str = null;
        Long valueOf = (videoDetails == null || (countdown4 = videoDetails.getCountdown()) == null) ? null : Long.valueOf(countdown4.getCountdown_time());
        if (valueOf == null) {
            Intrinsics.throwNpe();
        }
        if (valueOf.longValue() > 0) {
            TextView tvCountDownIntro2 = (TextView) m10247e(C5205R.C5207id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro2, "tvCountDownIntro");
            tvCountDownIntro2.setVisibility(0);
            VideoDetails videoDetails2 = this.f30000h;
            if (videoDetails2 == null || (countdown2 = videoDetails2.getCountdown()) == null || countdown2.getCountdown_display() != 1) {
                VideoDetails videoDetails3 = this.f30000h;
                if (!(videoDetails3 == null || (countdown = videoDetails3.getCountdown()) == null)) {
                    str = countdown.getCountdown_intro();
                }
                TextView tvCountDownIntro3 = (TextView) m10247e(C5205R.C5207id.tvCountDownIntro);
                Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro3, "tvCountDownIntro");
                tvCountDownIntro3.setText(str);
                return;
            }
            VideoDetails videoDetails4 = this.f30000h;
            if (!(videoDetails4 == null || (countdown3 = videoDetails4.getCountdown()) == null)) {
                l = Long.valueOf(countdown3.getCountdown_time());
            }
            if (l == null) {
                Intrinsics.throwNpe();
            }
            new CountDownTimerC5546h(l.longValue(), 1000L).start();
            return;
        }
        TextView tvCountDownIntro4 = (TextView) m10247e(C5205R.C5207id.tvCountDownIntro);
        Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro4, "tvCountDownIntro");
        tvCountDownIntro4.setVisibility(8);
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$renderFishUser$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$h */
    /* loaded from: classes2.dex */
    public static final class CountDownTimerC5546h extends CountDownTimer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5546h(long j, long j2) {
            super(j, j2);
            VideoDetailActivity.this = r1;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            CountDown countdown;
            StringBuilder sb = new StringBuilder();
            VideoDetails b = VideoDetailActivity.this.m10264b();
            sb.append((b == null || (countdown = b.getCountdown()) == null) ? null : countdown.getCountdown_intro());
            sb.append(" ");
            sb.append(TimeUtil.m6625a(j / 1000));
            String sb2 = sb.toString();
            TextView tvCountDownIntro = (TextView) VideoDetailActivity.this.m10247e(C5205R.C5207id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro, "tvCountDownIntro");
            tvCountDownIntro.setText(sb2);
            TextView tvCountDownIntro2 = (TextView) VideoDetailActivity.this.m10247e(C5205R.C5207id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro2, "tvCountDownIntro");
            if (tvCountDownIntro2.getVisibility() == 8) {
                TextView tvCountDownIntro3 = (TextView) VideoDetailActivity.this.m10247e(C5205R.C5207id.tvCountDownIntro);
                Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro3, "tvCountDownIntro");
                tvCountDownIntro3.setVisibility(0);
            }
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            TextView tvCountDownIntro = (TextView) VideoDetailActivity.this.m10247e(C5205R.C5207id.tvCountDownIntro);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro, "tvCountDownIntro");
            tvCountDownIntro.setVisibility(8);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$videoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$k */
    /* loaded from: classes2.dex */
    public static final class C5549k extends AbsHttpCallback {
        C5549k() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoDetails videoDetailsItem = (VideoDetails) JSONUtil.m12169a(result.getData(), VideoDetails.class);
                VideoDetailActivity.this.m10276a(videoDetailsItem);
                VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(videoDetailsItem, "videoDetailsItem");
                videoDetailActivity.f29999g = videoDetailsItem.getIs_attention();
                VideoDetailActivity videoDetailActivity2 = VideoDetailActivity.this;
                videoDetailActivity2.m10265a(videoDetailActivity2.f29999g);
                VideoDetailActivity.this.m10258b(videoDetailsItem.getIs_like());
                VideoDetails.AuthError auth_error = videoDetailsItem.getAuth_error();
                VideoDetailActivity.this.m10253c(auth_error == null);
                if (auth_error == null) {
                    VideoInfo2 videoInfo2 = VideoDetailActivity.this.f29996d;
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
                    VideoDetailActivity.this.m10266a(arrayList);
                }
                VideoDetailActivity.this.m10239i();
                VideoDetailActivity.this.m10231q();
                VideoDetailActivity videoDetailActivity3 = VideoDetailActivity.this;
                videoDetailActivity3.m10640a(videoDetailActivity3.f29996d, VideoDetailActivity.this.m10248e(), videoDetailsItem);
                VideoDetailActivity.this.m10233o();
            }
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            VideoDetailActivity.this.setStatusComplete();
        }
    }

    /* renamed from: p */
    private final void m10232p() {
        HttpHelper2 a = HttpHelper2.m11293a();
        VideoInfo2 videoInfo2 = this.f29996d;
        if (videoInfo2 == null) {
            Intrinsics.throwNpe();
        }
        a.m11195i(videoInfo2.getId(), new C5549k());
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$videoLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$l */
    /* loaded from: classes2.dex */
    public static final class C5550l extends AbsHttpCallback {
        C5550l() {
            VideoDetailActivity.this = r1;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            int i = 0;
            if (result.isOk()) {
                Integer like = Integer.valueOf(result.getData());
                boolean z = like != null && like.intValue() == 1;
                VideoDetails b = VideoDetailActivity.this.m10264b();
                if (b != null) {
                    Intrinsics.checkExpressionValueIsNotNull(like, "like");
                    b.setIs_like(like.intValue());
                }
                if (like != null && like.intValue() == 1) {
                    VideoDetails b2 = VideoDetailActivity.this.m10264b();
                    if (b2 != null) {
                        VideoDetails b3 = VideoDetailActivity.this.m10264b();
                        if (b3 == null) {
                            Intrinsics.throwNpe();
                        }
                        b2.setLike(b3.getLike() + 1);
                    }
                } else {
                    VideoDetails b4 = VideoDetailActivity.this.m10264b();
                    if (b4 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (b4.getLike() - 1 >= 0) {
                        VideoDetails b5 = VideoDetailActivity.this.m10264b();
                        if (b5 == null) {
                            Intrinsics.throwNpe();
                        }
                        i = b5.getLike() - 1;
                    }
                    VideoDetails b6 = VideoDetailActivity.this.m10264b();
                    if (b6 != null) {
                        b6.setLike(i);
                    }
                }
                TextView tvHeartNum = (TextView) VideoDetailActivity.this.m10247e(C5205R.C5207id.tvHeartNum);
                Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
                StringBuilder sb = new StringBuilder();
                VideoDetails b7 = VideoDetailActivity.this.m10264b();
                sb.append(String.valueOf(b7 != null ? Integer.valueOf(b7.getLike()) : null));
                sb.append("");
                tvHeartNum.setText(NumericFormatUtils.m6673a(sb.toString()));
                VideoDetailActivity.this.m10258b(z);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: g */
    private final void m10241g(int i) {
        HttpHelper2.m11293a().m11283a(i, true, (AbsHttpCallback) new C5550l());
    }

    /* renamed from: q */
    public final void m10231q() {
        XVideoPlayer detailVideoPlayer2 = this.detailVideoPlayer2;
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer2, "detailVideoPlayer2");
        ImageView backButton = detailVideoPlayer2.getBackButton();
        Intrinsics.checkExpressionValueIsNotNull(backButton, "detailVideoPlayer2.backButton");
        backButton.setVisibility(8);
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/VideoDetailActivity$Companion;", "", "()V", "newInstance", "", "context", "Landroid/content/Context;", "videoInfo2", "Lcom/niming/weipa/model/VideoInfo2;", "startDuration", "", "newInstanceBackToMain", "isBackToMain", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5539a {
        private C5539a() {
        }

        public /* synthetic */ C5539a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10229a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2, boolean z) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(videoInfo2, "videoInfo2");
            Intent intent = new Intent(context, VideoDetailActivity.class);
            intent.putExtra("videoInfo2", videoInfo2);
            intent.putExtra("isBackToMain", z);
            context.startActivity(intent);
        }

        /* renamed from: a */
        public static /* synthetic */ void m10228a(C5539a aVar, Context context, VideoInfo2 videoInfo2, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = 0;
            }
            aVar.m10230a(context, videoInfo2, i);
        }

        /* renamed from: a */
        public final void m10230a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2, int i) {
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

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        CountDown countdown;
        String countdown_link;
        CountDown countdown2;
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case R.id.backContainer /* 2131296378 */:
            case R.id.back_button_img /* 2131296380 */:
                GSYVideoManager.m5587a().mo4970j();
                if (this.f30002j) {
                    m10240h();
                    return;
                } else {
                    finish();
                    return;
                }
            case R.id.ivAvatar /* 2131296699 */:
                PersonalHomePageActivity.C6097a aVar = PersonalHomePageActivity.f31430a;
                Activity activity = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m8153a(activity, this.f29996d);
                return;
            case R.id.ivIconZhuan /* 2131296736 */:
            case R.id.tvZhuanHuiYuan /* 2131297439 */:
                m10234n();
                return;
            case R.id.llUnlockContainer /* 2131296872 */:
                m10235m();
                return;
            case R.id.tvAddFocusOn /* 2131297171 */:
                VideoInfo2 videoInfo2 = this.f29996d;
                if (videoInfo2 == null) {
                    Intrinsics.throwNpe();
                }
                VideoInfo2.UserBean user = videoInfo2.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user, "videoInfo2!!.user");
                String code = user.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "videoInfo2!!.user.code");
                m10267a(code);
                return;
            case R.id.tvCountDownIntro /* 2131297213 */:
                VideoDetails videoDetails = this.f30000h;
                Integer num = null;
                if (TextUtils.isEmpty((videoDetails == null || (countdown2 = videoDetails.getCountdown()) == null) ? null : countdown2.getCountdown_link())) {
                    VideoDetails videoDetails2 = this.f30000h;
                    if (videoDetails2 != null) {
                        num = Integer.valueOf(videoDetails2.getCoins());
                    }
                    if (num == null) {
                        Intrinsics.throwNpe();
                    }
                    if (num.intValue() > 0) {
                        DiamondDetailActivity.C6420a aVar2 = DiamondDetailActivity.f32216b;
                        Activity activity2 = this.activity;
                        Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                        aVar2.m7016a(activity2);
                        return;
                    }
                    VipDetailActivity4.C6440a aVar3 = VipDetailActivity4.f32256b;
                    Activity activity3 = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                    aVar3.m6939a(activity3);
                    return;
                }
                VideoDetails videoDetails3 = this.f30000h;
                if (videoDetails3 != null && (countdown = videoDetails3.getCountdown()) != null && (countdown_link = countdown.getCountdown_link()) != null) {
                    Activity activity4 = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity4, "activity");
                    ActivityJumpUtil.m6610a(activity4, countdown_link, false, false, 12, null);
                    return;
                }
                return;
            case R.id.viewEarnMoneyBg /* 2131297546 */:
                m10234n();
                return;
            case R.id.viewHeartBg /* 2131297550 */:
                VideoDetails videoDetails4 = this.f30000h;
                if (videoDetails4 != null) {
                    if (videoDetails4 == null) {
                        Intrinsics.throwNpe();
                    }
                    m10241g(videoDetails4.getId());
                    return;
                }
                return;
            default:
                return;
        }
    }
}
