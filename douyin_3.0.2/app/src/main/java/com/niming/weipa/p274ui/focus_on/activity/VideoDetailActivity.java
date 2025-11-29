package com.niming.weipa.p274ui.focus_on.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lili.dwalulu.R;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.EventUtils;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.C4800R;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.CountDown;
import com.niming.weipa.model.HomePageAttentionStatusBus;
import com.niming.weipa.model.HotSearchModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.model.VideoBuyModel;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.discovered.DiscoveredDetailActivity2;
import com.niming.weipa.p274ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p274ui.focus_on.BaseVideoDetailActivity;
import com.niming.weipa.p274ui.focus_on.MoreTAVideoFragment;
import com.niming.weipa.p274ui.focus_on.RecommendVideoFragment;
import com.niming.weipa.p274ui.main.MainActivity;
import com.niming.weipa.p274ui.profile.FocusOnActivity;
import com.niming.weipa.p274ui.profile.adapter.CommonViewPagerAdapter;
import com.niming.weipa.p274ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.p274ui.search.view.HistorySearchView2;
import com.niming.weipa.p274ui.search.view.HistorySearchViewListener;
import com.niming.weipa.p274ui.vip.DiamondDetailActivity;
import com.niming.weipa.p274ui.vip.VipDetailActivity3;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.BannerImageLoader;
import com.niming.weipa.utils.OnLazyClickListener;
import com.niming.weipa.utils.TimeUtil;
import com.niming.weipa.widget.CircleImageView;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.xsl.exvideolib.view.XVideoPlayer;
import com.youth.banner.Banner;
import com.youth.banner.p311a.OnBannerListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VideoDetailActivity.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001?B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fH\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\u000e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0019J\u001a\u0010\u001d\u001a\u00020\u00162\u0010\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u001fH\u0002J\b\u0010 \u001a\u00020\u0016H\u0002J\b\u0010!\u001a\u00020\u0016H\u0002J\b\u0010\"\u001a\u00020\u0016H\u0002J\b\u0010#\u001a\u00020\u0016H\u0002J\u0012\u0010$\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010&H\u0017J\b\u0010'\u001a\u00020\u0016H\u0002J\b\u0010(\u001a\u00020\u0016H\u0016J\u0010\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020.H\u0014J\b\u0010/\u001a\u00020\u0016H\u0002J\u0010\u00100\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u00101\u001a\u00020\u0016H\u0002J\u0010\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u00020\bH\u0002J\u0010\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020\bH\u0002J\u0010\u00106\u001a\u00020\u00162\u0006\u00107\u001a\u00020\bH\u0002J\u0018\u00108\u001a\u00020\u00162\u0006\u00109\u001a\u00020\u00192\u0006\u0010:\u001a\u00020\u0019H\u0002J\b\u0010;\u001a\u00020\u0016H\u0002J\u0010\u0010<\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\u0019H\u0002J\u0010\u0010>\u001a\u00020\u00162\u0006\u0010*\u001a\u00020+H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/activity/VideoDetailActivity;", "Lcom/niming/weipa/ui/focus_on/BaseVideoDetailActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "fragmentList", "", "Lcom/niming/weipa/base/BaseFragment;", "isAttion", "", "isBackToMain", "isBuyedVideo", "titleList", "", "videoDetails", "Lcom/niming/weipa/model/VideoDetails;", "getVideoDetails", "()Lcom/niming/weipa/model/VideoDetails;", "setVideoDetails", "(Lcom/niming/weipa/model/VideoDetails;)V", "videoInfo2", "Lcom/niming/weipa/model/VideoInfo2;", "getUserFollow", "", FocusOnActivity.f28185e, "getViewRes", "", "goHomeActivity", "handleTab", "position", "initBanner", "arrayList", "Ljava/util/ArrayList;", "initLabel", "initTab", "initUI", "initVideoUI", "initView", "savedInstanceState", "Landroid/os/Bundle;", "initViewPager", "onBackPressed", "onLazyClick", "v", "Landroid/view/View;", "onNewIntent", "intent", "Landroid/content/Intent;", "redenUnlockUI", "renderFishUser", FirebaseAnalytics.C4011a.f22879s, "showUnLockUI", "lock", "updateFlowUI", "follow", "updateLikeUI", "isLike", "videoBuy", CacheEntity.KEY, "video_id", "videoInfo", "videoLike", "videoId", "viewListener", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity */
/* loaded from: classes2.dex */
public final class VideoDetailActivity extends BaseVideoDetailActivity implements OnLazyClickListener {

    /* renamed from: c */
    public static final C5001a f27502c = new C5001a(null);

    /* renamed from: d */
    private VideoInfo2 f27503d;

    /* renamed from: e */
    private final List<AbstractC4808a> f27504e = new ArrayList();

    /* renamed from: f */
    private final List<String> f27505f = new ArrayList();

    /* renamed from: g */
    private boolean f27506g;
    @Nullable

    /* renamed from: h */
    private VideoDetails f27507h;

    /* renamed from: i */
    private boolean f27508i;

    /* renamed from: j */
    private boolean f27509j;

    /* renamed from: k */
    private HashMap f27510k;

    /* renamed from: b */
    public View m8371b(int i) {
        if (this.f27510k == null) {
            this.f27510k = new HashMap();
        }
        View view = (View) this.f27510k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27510k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: c */
    public void m8365c() {
        HashMap hashMap = this.f27510k;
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
        OnLazyClickListener.C5523a.m6366a(this, view);
    }

    /* renamed from: a */
    public final void m8382a(@Nullable VideoDetails videoDetails) {
        this.f27507h = videoDetails;
    }

    @Nullable
    /* renamed from: b */
    public final VideoDetails m8372b() {
        return this.f27507h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, "intent");
        Serializable serializableExtra = intent.getSerializableExtra("videoInfo2");
        if (serializableExtra != null) {
            int id = ((VideoInfo2) serializableExtra).getId();
            VideoInfo2 videoInfo2 = this.f27503d;
            if (videoInfo2 == null) {
                Intrinsics.throwNpe();
            }
            if (id == videoInfo2.getId()) {
                ToastUtils.m26594a("您已選中當前視頻", new Object[0]);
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
            this.f27503d = (VideoInfo2) serializableExtra;
            this.f27509j = getIntent().getBooleanExtra("isBackToMain", false);
            m8357e();
            m8356f();
            m8355g();
            m8354h();
            m8351k();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.model.VideoInfo2");
    }

    @Override // com.niming.weipa.p274ui.focus_on.BaseVideoDetailActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f27509j) {
            m8360d();
        } else {
            super.onBackPressed();
        }
    }

    /* renamed from: d */
    private final void m8360d() {
        MainActivity.m7649a(this.activity);
        finish();
    }

    /* renamed from: e */
    private final void m8357e() {
        VideoInfo2.UserBean user;
        Activity activity = this.activity;
        VideoInfo2 videoInfo2 = this.f27503d;
        if (videoInfo2 == null) {
            Intrinsics.throwNpe();
        }
        VideoInfo2.UserBean user2 = videoInfo2.getUser();
        Intrinsics.checkExpressionValueIsNotNull(user2, "videoInfo2!!.user");
        ImageLoaderUtils.m9144e(activity, user2.getAvatar(), (CircleImageView) m8371b(C4800R.C4802id.ivAvatar));
        TextView tvUserName = (TextView) m8371b(C4800R.C4802id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
        VideoInfo2 videoInfo22 = this.f27503d;
        String str = null;
        tvUserName.setText((videoInfo22 == null || (user = videoInfo22.getUser()) == null) ? null : user.getNick());
        TextView tvVideoTitle = (TextView) m8371b(C4800R.C4802id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTitle, "tvVideoTitle");
        VideoInfo2 videoInfo23 = this.f27503d;
        tvVideoTitle.setText(videoInfo23 != null ? videoInfo23.getTitle() : null);
        TextView tvDiamondNum = (TextView) m8371b(C4800R.C4802id.tvDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
        StringBuilder sb = new StringBuilder();
        VideoInfo2 videoInfo24 = this.f27503d;
        sb.append(String.valueOf(videoInfo24 != null ? Integer.valueOf(videoInfo24.getCoins()) : null));
        sb.append("");
        tvDiamondNum.setText(sb.toString());
        TextView tvHeartNum = (TextView) m8371b(C4800R.C4802id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        StringBuilder sb2 = new StringBuilder();
        VideoInfo2 videoInfo25 = this.f27503d;
        sb2.append(String.valueOf(videoInfo25 != null ? Integer.valueOf(videoInfo25.getLike()) : null));
        sb2.append("");
        tvHeartNum.setText(sb2.toString());
        TextView tvVideoTime = (TextView) m8371b(C4800R.C4802id.tvVideoTime);
        Intrinsics.checkExpressionValueIsNotNull(tvVideoTime, "tvVideoTime");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("視頻時常 ");
        VideoInfo2 videoInfo26 = this.f27503d;
        if (videoInfo26 != null) {
            str = CommonUtil.m5598a(videoInfo26.getDuration());
        }
        sb3.append(str);
        tvVideoTime.setText(sb3.toString());
        VideoDetailActivity videoDetailActivity = this;
        ((CircleImageView) m8371b(C4800R.C4802id.ivAvatar)).setOnClickListener(videoDetailActivity);
        ((TextView) m8371b(C4800R.C4802id.tvAddFocusOn)).setOnClickListener(videoDetailActivity);
        ((LinearLayout) m8371b(C4800R.C4802id.llUnlockContainer)).setOnClickListener(videoDetailActivity);
        ((ImageView) m8371b(C4800R.C4802id.ivIconZhuan)).setOnClickListener(videoDetailActivity);
        ((FrameLayout) m8371b(C4800R.C4802id.backContainer)).setOnClickListener(videoDetailActivity);
        ((ImageView) m8371b(C4800R.C4802id.ivHeart)).setOnClickListener(videoDetailActivity);
    }

    /* renamed from: f */
    private final void m8356f() {
        String str;
        VideoInfo2.UserBean user;
        VideoInfo2 videoInfo2 = this.f27503d;
        if (videoInfo2 == null || (user = videoInfo2.getUser()) == null || (str = user.getCode()) == null) {
            str = "";
        }
        this.f27504e.add(MoreTAVideoFragment.f27598j.m8187a(str));
        this.f27504e.add(RecommendVideoFragment.f27626j.m8148a());
        this.f27505f.add("更多TA的視頻");
        this.f27505f.add("推薦視頻");
        ViewPager viewPager = (ViewPager) m8371b(C4800R.C4802id.viewpager);
        if (viewPager == null) {
            Intrinsics.throwNpe();
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        viewPager.setAdapter(new CommonViewPagerAdapter(supportFragmentManager, this.f27504e, this.f27505f));
        ((ViewPager) m8371b(C4800R.C4802id.viewpager)).m31144a(new C5005e());
        SmartTabLayout personalHomePageTab = (SmartTabLayout) m8371b(C4800R.C4802id.personalHomePageTab);
        Intrinsics.checkExpressionValueIsNotNull(personalHomePageTab, "personalHomePageTab");
        m8383a(personalHomePageTab);
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5005e implements ViewPager.AbstractC1085d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
        }

        C5005e() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            VideoDetailActivity.this.m8385a(i);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$l */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5013l implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f27527b;

        ViewTreeObserver$OnGlobalLayoutListenerC5013l(View view) {
            this.f27527b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f27527b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f27527b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            VideoDetailActivity.this.m8385a(0);
        }
    }

    /* renamed from: a */
    private final void m8383a(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5013l(view));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8373a(boolean z) {
        if (z) {
            TextView textView = (TextView) m8371b(C4800R.C4802id.tvAddFocusOn);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            textView.setText("取消關註");
            TextView textView2 = (TextView) m8371b(C4800R.C4802id.tvAddFocusOn);
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setBackgroundResource(R.drawable.shape_gray_bg_r5);
        } else {
            TextView textView3 = (TextView) m8371b(C4800R.C4802id.tvAddFocusOn);
            if (textView3 == null) {
                Intrinsics.throwNpe();
            }
            textView3.setText("關註");
            TextView textView4 = (TextView) m8371b(C4800R.C4802id.tvAddFocusOn);
            if (textView4 == null) {
                Intrinsics.throwNpe();
            }
            textView4.setBackgroundResource(R.drawable.shape_color_blue2_r5);
        }
        EventUtils.m9790c(new HomePageAttentionStatusBus(z));
        TextView textView5 = (TextView) m8371b(C4800R.C4802id.tvAddFocusOn);
        if (textView5 == null) {
            Intrinsics.throwNpe();
        }
        textView5.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8366b(boolean z) {
        ImageView imageView = (ImageView) m8371b(C4800R.C4802id.ivHeart);
        if (imageView == null) {
            Intrinsics.throwNpe();
        }
        imageView.setImageResource(z ? R.drawable.home_praise_icon : R.drawable.icon_video_detail_heart);
    }

    /* renamed from: g */
    private final void m8355g() {
        ((SmartTabLayout) m8371b(C4800R.C4802id.personalHomePageTab)).setViewPager((ViewPager) m8371b(C4800R.C4802id.viewpager));
    }

    /* renamed from: h */
    private final void m8354h() {
        List<VideoInfo2.CategoryBean> category;
        VideoInfo2 videoInfo2 = this.f27503d;
        if (!(videoInfo2 == null || videoInfo2.getCategory() == null)) {
            VideoInfo2 videoInfo22 = this.f27503d;
            if (videoInfo22 == null || (category = videoInfo22.getCategory()) == null || category.size() != 0) {
                HistorySearchView2 hsvLabel = (HistorySearchView2) m8371b(C4800R.C4802id.hsvLabel);
                Intrinsics.checkExpressionValueIsNotNull(hsvLabel, "hsvLabel");
                hsvLabel.setVisibility(0);
                ((HistorySearchView2) m8371b(C4800R.C4802id.hsvLabel)).m6912a(true);
                ArrayList arrayList = new ArrayList();
                VideoInfo2 videoInfo23 = this.f27503d;
                if (videoInfo23 == null) {
                    Intrinsics.throwNpe();
                }
                for (VideoInfo2.CategoryBean item : videoInfo23.getCategory()) {
                    HotSearchModel hotSearchModel = new HotSearchModel();
                    Intrinsics.checkExpressionValueIsNotNull(item, "item");
                    hotSearchModel.setKeyword(item.getTitle());
                    arrayList.add(hotSearchModel);
                }
                ((HistorySearchView2) m8371b(C4800R.C4802id.hsvLabel)).setHistories(arrayList);
                ((HistorySearchView2) m8371b(C4800R.C4802id.hsvLabel)).setHistorySearchViewListener(new C5004d());
                return;
            }
            HistorySearchView2 hsvLabel2 = (HistorySearchView2) m8371b(C4800R.C4802id.hsvLabel);
            Intrinsics.checkExpressionValueIsNotNull(hsvLabel2, "hsvLabel");
            hsvLabel2.setVisibility(8);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$initLabel$1", "Lcom/niming/weipa/ui/search/view/HistorySearchViewListener;", "clickCell", "", CacheEntity.KEY, "", "clickClearAll", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5004d implements HistorySearchViewListener {
        @Override // com.niming.weipa.p274ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo6883a() {
        }

        C5004d() {
        }

        @Override // com.niming.weipa.p274ui.search.view.HistorySearchViewListener
        /* renamed from: a */
        public void mo6882a(@NotNull String key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            VideoInfo2.CategoryBean categoryBean = null;
            VideoInfo2 videoInfo2 = VideoDetailActivity.this.f27503d;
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
                ToastUtils.m26594a("該視頻標簽沒有東西", new Object[0]);
                return;
            }
            DiscoverRecommendModel.DataBean dataBean = new DiscoverRecommendModel.DataBean();
            dataBean.setKeys_title(categoryBean.getTitle());
            dataBean.setKey_id(categoryBean.getType_id());
            DiscoveredDetailActivity2.C4871a aVar = DiscoveredDetailActivity2.f27116c;
            Activity activity = VideoDetailActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m8751a(activity, dataBean);
        }
    }

    /* renamed from: a */
    public final void m8385a(int i) {
        int size = this.f27505f.size();
        for (int i2 = 0; i2 < size; i2++) {
            TextView tvTitle = (TextView) ((SmartTabLayout) m8371b(C4800R.C4802id.personalHomePageTab)).m6115a(i2).findViewById(R.id.custom_text);
            if (i2 == i) {
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(1));
            } else {
                Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
                tvTitle.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m8361c(boolean z) {
        VideoDetails.AuthError auth_error;
        VideoDetails.AuthError auth_error2;
        this.f27508i = z;
        ((XVideoPlayer) m8371b(C4800R.C4802id.detailVideoPlayer)).setClickEnable(z);
        if (z) {
            UserInfo2 userInfo2 = getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (userInfo2.getIs_vip()) {
                TextView textView = (TextView) m8371b(C4800R.C4802id.tvUnlock);
                if (textView == null) {
                    Intrinsics.throwNpe();
                }
                textView.setText("VIP專享，敬請觀看️");
            } else {
                VideoDetails videoDetails = this.f27507h;
                if (videoDetails != null && videoDetails.getIs_free() == 1) {
                    TextView textView2 = (TextView) m8371b(C4800R.C4802id.tvUnlock);
                    if (textView2 == null) {
                        Intrinsics.throwNpe();
                    }
                    textView2.setText("免費視頻，敬請觀看️");
                } else if (this.f27508i) {
                    TextView textView3 = (TextView) m8371b(C4800R.C4802id.tvUnlock);
                    if (textView3 == null) {
                        Intrinsics.throwNpe();
                    }
                    textView3.setText("妳已解鎖，敬請觀看️");
                }
            }
            TextView textView4 = (TextView) m8371b(C4800R.C4802id.tvDiamondNum);
            if (textView4 == null) {
                Intrinsics.throwNpe();
            }
            textView4.setVisibility(8);
            ImageView imageView = (ImageView) m8371b(C4800R.C4802id.ivDiamondIcon);
            if (imageView == null) {
                Intrinsics.throwNpe();
            }
            imageView.setVisibility(8);
            return;
        }
        VideoDetails videoDetails2 = this.f27507h;
        if (videoDetails2 == null || (auth_error2 = videoDetails2.getAuth_error()) == null || auth_error2.getKey() != 1001) {
            VideoDetails videoDetails3 = this.f27507h;
            if (videoDetails3 != null && (auth_error = videoDetails3.getAuth_error()) != null && auth_error.getKey() == 1002) {
                TextView textView5 = (TextView) m8371b(C4800R.C4802id.tvUnlock);
                if (textView5 == null) {
                    Intrinsics.throwNpe();
                }
                VideoDetails videoDetails4 = this.f27507h;
                textView5.setText(StringsKt.replace$default("解鎖看完整版", "{{coins}}", String.valueOf(videoDetails4 != null ? Integer.valueOf(videoDetails4.getCoins()) : null), false, 4, (Object) null));
                TextView textView6 = (TextView) m8371b(C4800R.C4802id.tvDiamondNum);
                if (textView6 == null) {
                    Intrinsics.throwNpe();
                }
                textView6.setVisibility(0);
                ImageView imageView2 = (ImageView) m8371b(C4800R.C4802id.ivDiamondIcon);
                if (imageView2 == null) {
                    Intrinsics.throwNpe();
                }
                imageView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView7 = (TextView) m8371b(C4800R.C4802id.tvUnlock);
        if (textView7 == null) {
            Intrinsics.throwNpe();
        }
        textView7.setText("開通會員，查看完整版");
        TextView textView8 = (TextView) m8371b(C4800R.C4802id.tvDiamondNum);
        if (textView8 == null) {
            Intrinsics.throwNpe();
        }
        textView8.setVisibility(8);
        ImageView imageView3 = (ImageView) m8371b(C4800R.C4802id.ivDiamondIcon);
        if (imageView3 == null) {
            Intrinsics.throwNpe();
        }
        imageView3.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8374a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            Banner ivAdBanner = (Banner) m8371b(C4800R.C4802id.ivAdBanner);
            Intrinsics.checkExpressionValueIsNotNull(ivAdBanner, "ivAdBanner");
            ivAdBanner.setVisibility(8);
            return;
        }
        Banner ivAdBanner2 = (Banner) m8371b(C4800R.C4802id.ivAdBanner);
        Intrinsics.checkExpressionValueIsNotNull(ivAdBanner2, "ivAdBanner");
        ivAdBanner2.setVisibility(0);
        ((Banner) m8371b(C4800R.C4802id.ivAdBanner)).m4089a(new BannerImageLoader());
        ((Banner) m8371b(C4800R.C4802id.ivAdBanner)).m4090a(new C5003c());
        ((Banner) m8371b(C4800R.C4802id.ivAdBanner)).m4079b(arrayList);
        ((Banner) m8371b(C4800R.C4802id.ivAdBanner)).m4097a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "", "OnBannerClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5003c implements OnBannerListener {
        C5003c() {
        }

        @Override // com.youth.banner.p311a.OnBannerListener
        /* renamed from: a */
        public final void mo4049a(int i) {
            Activity activity = VideoDetailActivity.this.activity;
            VideoDetails b = VideoDetailActivity.this.m8372b();
            if (b == null) {
                Intrinsics.throwNpe();
            }
            Ad2 ad2 = b.getAd().get(i);
            Intrinsics.checkExpressionValueIsNotNull(ad2, "videoDetails!!.ad[it]");
            ActivityJumpUtil.m6492a(activity, ad2.getLink(), false);
        }
    }

    /* renamed from: i */
    private final void m8353i() {
        VideoDetails.AuthError auth_error;
        VideoDetails.AuthError auth_error2;
        if (this.f27508i) {
            ToastUtils.m26594a("已購買，盡情觀賞", new Object[0]);
            return;
        }
        VideoDetails videoDetails = this.f27507h;
        if (videoDetails != null && videoDetails != null && (auth_error = videoDetails.getAuth_error()) != null) {
            VideoDetails videoDetails2 = this.f27507h;
            String info = (videoDetails2 == null || (auth_error2 = videoDetails2.getAuth_error()) == null) ? null : auth_error2.getInfo();
            int key = auth_error.getKey();
            switch (key) {
                case 1001:
                    VipDetailActivity3.C5418a aVar = VipDetailActivity3.f28800b;
                    Activity activity = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.m6720a(activity);
                    return;
                case 1002:
                    VideoDetails videoDetails3 = this.f27507h;
                    if (videoDetails3 == null) {
                        Intrinsics.throwNpe();
                    }
                    m8384a(key, videoDetails3.getId());
                    return;
                default:
                    VideoTipsDialogFragment.C5547a aVar2 = VideoTipsDialogFragment.f29354g;
                    if (info == null) {
                        Intrinsics.throwNpe();
                    }
                    VideoTipsDialogFragment a = aVar2.m6234a(info, "");
                    a.show(getSupportFragmentManager(), "VideoTipsDialogFragment");
                    a.m6242b(new C5006f(key));
                    return;
            }
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$redenUnlockUI$1", "Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "clickMakeSure", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5006f implements VideoTipsDialogFragment.AbstractC5548b {

        /* renamed from: b */
        final /* synthetic */ int f27516b;

        C5006f(int i) {
            this.f27516b = i;
        }

        @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC5548b
        /* renamed from: a */
        public void mo6233a() {
            switch (this.f27516b) {
                case 1001:
                    VipDetailActivity3.C5418a aVar = VipDetailActivity3.f28800b;
                    Activity activity = VideoDetailActivity.this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.m6720a(activity);
                    return;
                case 1002:
                    DiamondDetailActivity.f28780b.m6755a(VideoDetailActivity.this);
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: j */
    private final void m8352j() {
        ShareActivity.newInstance(this, new ShareViewModel.ShareText(getShareText()));
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$videoBuy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$i */
    /* loaded from: classes2.dex */
    public static final class C5009i extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ int f27522b;

        C5009i(int i) {
            this.f27522b = i;
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoBuyModel data = (VideoBuyModel) JSONUtil.m9779a(result.getData(), VideoBuyModel.class);
                VideoDetails b = VideoDetailActivity.this.m8372b();
                if (b != null) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    b.setMu(data.getU());
                }
                VideoInfo2 videoInfo2 = VideoDetailActivity.this.f27503d;
                if (videoInfo2 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    videoInfo2.setMu(data.getU());
                }
                VideoInfo2 videoInfo22 = VideoDetailActivity.this.f27503d;
                if (videoInfo22 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    videoInfo22.setSmu(data.getU());
                }
                VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
                videoDetailActivity.m8491a(videoDetailActivity.f27503d);
                UserInfo2 userInfo2 = VideoDetailActivity.this.getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                int coins = userInfo2.getCoins();
                VideoDetails b2 = VideoDetailActivity.this.m8372b();
                if (b2 == null) {
                    Intrinsics.throwNpe();
                }
                userInfo2.setCoins(coins - b2.getCoins());
                ConfigUtil.m9667a().m9664a(AbstractC4806a.f26849e, userInfo2);
                EventUtils.m9790c(new RefreshEvent(26));
                VideoDetailActivity.this.m8361c(true);
                ToastUtils.m26594a("購買成功，盡情觀賞", new Object[0]);
            } else {
                VideoTipsDialogFragment.C5547a aVar = VideoTipsDialogFragment.f29354g;
                String message = result.getMessage();
                Intrinsics.checkExpressionValueIsNotNull(message, "result.message");
                VideoTipsDialogFragment a = aVar.m6234a(message, "充值鉆石");
                a.show(VideoDetailActivity.this.getSupportFragmentManager(), "VideoTipsDialogFragment");
                a.m6242b(new C5010a());
            }
            VideoDetailActivity.this.hideLoading();
        }

        /* compiled from: VideoDetailActivity.kt */
        @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$videoBuy$1$onSuccess$1", "Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "clickMakeSure", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$i$a */
        /* loaded from: classes2.dex */
        public static final class C5010a implements VideoTipsDialogFragment.AbstractC5548b {
            C5010a() {
            }

            @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC5548b
            /* renamed from: a */
            public void mo6233a() {
                switch (C5009i.this.f27522b) {
                    case 1001:
                        VipDetailActivity3.C5418a aVar = VipDetailActivity3.f28800b;
                        Activity activity = VideoDetailActivity.this.activity;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        aVar.m6720a(activity);
                        return;
                    case 1002:
                        DiamondDetailActivity.f28780b.m6755a(VideoDetailActivity.this);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* renamed from: a */
    private final void m8384a(int i, int i2) {
        showLoading();
        HttpHelper2.m8877a().m8831g(i2, new C5009i(i));
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5002b extends AbsHttpCallback {
        C5002b() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
                videoDetailActivity.f27506g = !videoDetailActivity.f27506g;
                VideoDetailActivity videoDetailActivity2 = VideoDetailActivity.this;
                videoDetailActivity2.m8373a(videoDetailActivity2.f27506g);
            }
        }
    }

    /* renamed from: a */
    private final void m8375a(String str) {
        HttpHelper2.m8877a().m8818j(str, new C5002b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m8370b(VideoDetails videoDetails) {
        LinearLayout llFishCountDownContainer = (LinearLayout) m8371b(C4800R.C4802id.llFishCountDownContainer);
        Intrinsics.checkExpressionValueIsNotNull(llFishCountDownContainer, "llFishCountDownContainer");
        llFishCountDownContainer.setVisibility(8);
        if (videoDetails.getCountdown() != null) {
            CountDown countdown = videoDetails.getCountdown();
            Intrinsics.checkExpressionValueIsNotNull(countdown, "videoDetails.countdown");
            if (countdown.getTime() >= 0) {
                TextView tvCountDownIntro = (TextView) m8371b(C4800R.C4802id.tvCountDownIntro);
                Intrinsics.checkExpressionValueIsNotNull(tvCountDownIntro, "tvCountDownIntro");
                CountDown countdown2 = videoDetails.getCountdown();
                Intrinsics.checkExpressionValueIsNotNull(countdown2, "videoDetails.countdown");
                tvCountDownIntro.setText(countdown2.getIntro());
                CountDown countdown3 = videoDetails.getCountdown();
                Intrinsics.checkExpressionValueIsNotNull(countdown3, "videoDetails.countdown");
                new CountDownTimerC5007g(videoDetails, countdown3.getTime(), 1000L).start();
                ((LinearLayout) m8371b(C4800R.C4802id.llFishCountDownContainer)).setOnClickListener(new View$OnClickListenerC5008h(videoDetails));
            }
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$renderFishUser$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$g */
    /* loaded from: classes2.dex */
    public static final class CountDownTimerC5007g extends CountDownTimer {

        /* renamed from: b */
        final /* synthetic */ VideoDetails f27518b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CountDownTimerC5007g(VideoDetails videoDetails, long j, long j2) {
            super(j, j2);
            this.f27518b = videoDetails;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            String parseTime = TimeUtil.m6331a(((int) j) / 1000);
            Intrinsics.checkExpressionValueIsNotNull(parseTime, "parseTime");
            List split$default = StringsKt.split$default((CharSequence) parseTime, new String[]{":"}, false, 0, 6, (Object) null);
            TextView tvCountDownHouse = (TextView) VideoDetailActivity.this.m8371b(C4800R.C4802id.tvCountDownHouse);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownHouse, "tvCountDownHouse");
            tvCountDownHouse.setText((CharSequence) split$default.get(0));
            TextView tvCountDownMinute = (TextView) VideoDetailActivity.this.m8371b(C4800R.C4802id.tvCountDownMinute);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownMinute, "tvCountDownMinute");
            tvCountDownMinute.setText((CharSequence) split$default.get(1));
            TextView tvCountDownSeconds = (TextView) VideoDetailActivity.this.m8371b(C4800R.C4802id.tvCountDownSeconds);
            Intrinsics.checkExpressionValueIsNotNull(tvCountDownSeconds, "tvCountDownSeconds");
            tvCountDownSeconds.setText((CharSequence) split$default.get(2));
            LinearLayout llFishCountDownContainer = (LinearLayout) VideoDetailActivity.this.m8371b(C4800R.C4802id.llFishCountDownContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishCountDownContainer, "llFishCountDownContainer");
            if (llFishCountDownContainer.getVisibility() == 8) {
                LinearLayout llFishCountDownContainer2 = (LinearLayout) VideoDetailActivity.this.m8371b(C4800R.C4802id.llFishCountDownContainer);
                Intrinsics.checkExpressionValueIsNotNull(llFishCountDownContainer2, "llFishCountDownContainer");
                llFishCountDownContainer2.setVisibility(0);
            }
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            LinearLayout llFishCountDownContainer = (LinearLayout) VideoDetailActivity.this.m8371b(C4800R.C4802id.llFishCountDownContainer);
            Intrinsics.checkExpressionValueIsNotNull(llFishCountDownContainer, "llFishCountDownContainer");
            llFishCountDownContainer.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$h */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5008h implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ VideoDetails f27520b;

        View$OnClickListenerC5008h(VideoDetails videoDetails) {
            this.f27520b = videoDetails;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (this.f27520b.getCoins() > 0) {
                DiamondDetailActivity.C5405a aVar = DiamondDetailActivity.f28780b;
                Activity activity = VideoDetailActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m6755a(activity);
                return;
            }
            VipDetailActivity3.C5418a aVar2 = VipDetailActivity3.f28800b;
            Activity activity2 = VideoDetailActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
            aVar2.m6720a(activity2);
        }
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$videoInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$j */
    /* loaded from: classes2.dex */
    public static final class C5011j extends AbsHttpCallback {
        C5011j() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoDetails videoDetailsItem = (VideoDetails) JSONUtil.m9779a(result.getData(), VideoDetails.class);
                VideoDetailActivity.this.m8382a(videoDetailsItem);
                VideoDetailActivity videoDetailActivity = VideoDetailActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(videoDetailsItem, "videoDetailsItem");
                videoDetailActivity.f27506g = videoDetailsItem.getIs_attention();
                VideoDetailActivity videoDetailActivity2 = VideoDetailActivity.this;
                videoDetailActivity2.m8373a(videoDetailActivity2.f27506g);
                VideoDetailActivity.this.m8366b(videoDetailsItem.getIs_like());
                VideoDetails.AuthError auth_error = videoDetailsItem.getAuth_error();
                VideoDetailActivity.this.m8361c(auth_error == null);
                if (auth_error == null) {
                    VideoInfo2 videoInfo2 = VideoDetailActivity.this.f27503d;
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
                    VideoDetailActivity.this.m8374a(arrayList);
                }
                VideoDetailActivity.this.m8350l();
                VideoDetailActivity videoDetailActivity3 = VideoDetailActivity.this;
                videoDetailActivity3.m8491a(videoDetailActivity3.f27503d);
                VideoDetailActivity.this.m8370b(videoDetailsItem);
            }
        }
    }

    /* renamed from: k */
    private final void m8351k() {
        HttpHelper2 a = HttpHelper2.m8877a();
        VideoInfo2 videoInfo2 = this.f27503d;
        if (videoInfo2 == null) {
            Intrinsics.throwNpe();
        }
        a.m8843d(videoInfo2.getId(), new C5011j());
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/activity/VideoDetailActivity$videoLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$k */
    /* loaded from: classes2.dex */
    public static final class C5012k extends AbsHttpCallback {
        C5012k() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            int i = 0;
            if (result.isOk()) {
                Integer like = Integer.valueOf(result.getData());
                boolean z = like != null && like.intValue() == 1;
                VideoDetails b = VideoDetailActivity.this.m8372b();
                if (b != null) {
                    Intrinsics.checkExpressionValueIsNotNull(like, "like");
                    b.setIs_like(like.intValue());
                }
                if (like != null && like.intValue() == 1) {
                    VideoDetails b2 = VideoDetailActivity.this.m8372b();
                    if (b2 == null) {
                        Intrinsics.throwNpe();
                    }
                    VideoDetails b3 = VideoDetailActivity.this.m8372b();
                    if (b3 == null) {
                        Intrinsics.throwNpe();
                    }
                    b2.setLike(b3.getLike() + 1);
                } else {
                    VideoDetails b4 = VideoDetailActivity.this.m8372b();
                    if (b4 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (b4.getLike() - 1 >= 0) {
                        VideoDetails b5 = VideoDetailActivity.this.m8372b();
                        if (b5 == null) {
                            Intrinsics.throwNpe();
                        }
                        i = b5.getLike() - 1;
                    }
                    VideoDetails b6 = VideoDetailActivity.this.m8372b();
                    if (b6 == null) {
                        Intrinsics.throwNpe();
                    }
                    b6.setLike(i);
                }
                TextView textView = (TextView) VideoDetailActivity.this.m8371b(C4800R.C4802id.tvHeartNum);
                if (textView == null) {
                    Intrinsics.throwNpe();
                }
                StringBuilder sb = new StringBuilder();
                VideoDetails b7 = VideoDetailActivity.this.m8372b();
                sb.append(String.valueOf(b7 != null ? Integer.valueOf(b7.getLike()) : null));
                sb.append("");
                textView.setText(sb.toString());
                VideoDetailActivity.this.m8366b(z);
                return;
            }
            ToastUtils.m26594a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: c */
    private final void m8364c(int i) {
        HttpHelper2.m8877a().m8872a(i, true, (AbsHttpCallback) new C5012k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public final void m8350l() {
        XVideoPlayer detailVideoPlayer = (XVideoPlayer) m8371b(C4800R.C4802id.detailVideoPlayer);
        Intrinsics.checkExpressionValueIsNotNull(detailVideoPlayer, "detailVideoPlayer");
        ImageView backButton = detailVideoPlayer.getBackButton();
        Intrinsics.checkExpressionValueIsNotNull(backButton, "detailVideoPlayer.backButton");
        backButton.setVisibility(8);
    }

    /* compiled from: VideoDetailActivity.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/activity/VideoDetailActivity$Companion;", "", "()V", "newInstance", "", "context", "Landroid/content/Context;", "videoInfo2", "Lcom/niming/weipa/model/VideoInfo2;", "newInstanceBackToMain", "isBackToMain", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.VideoDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5001a {
        private C5001a() {
        }

        public /* synthetic */ C5001a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m8348a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2, boolean z) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(videoInfo2, "videoInfo2");
            Intent intent = new Intent(context, VideoDetailActivity.class);
            intent.putExtra("videoInfo2", videoInfo2);
            intent.putExtra("isBackToMain", z);
            context.startActivity(intent);
        }

        /* renamed from: a */
        public final void m8349a(@NotNull Context context, @NotNull VideoInfo2 videoInfo2) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(videoInfo2, "videoInfo2");
            Intent intent = new Intent(context, VideoDetailActivity.class);
            intent.putExtra("videoInfo2", videoInfo2);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case R.id.backContainer /* 2131296360 */:
            case R.id.back_button_img /* 2131296362 */:
                GSYVideoManager.m5666a().mo5054j();
                if (this.f27509j) {
                    m8360d();
                    return;
                } else {
                    finish();
                    return;
                }
            case R.id.ivAvatar /* 2131296615 */:
                PersonalHomePageActivity.m7324a(this.activity, this.f27503d);
                return;
            case R.id.ivHeart /* 2131296633 */:
                VideoDetails videoDetails = this.f27507h;
                if (videoDetails != null) {
                    if (videoDetails == null) {
                        Intrinsics.throwNpe();
                    }
                    m8364c(videoDetails.getId());
                    return;
                }
                return;
            case R.id.ivIconZhuan /* 2131296636 */:
            case R.id.tvZhuanHuiYuan /* 2131297144 */:
                m8352j();
                return;
            case R.id.llUnlockContainer /* 2131296742 */:
                m8353i();
                return;
            case R.id.tvAddFocusOn /* 2131297020 */:
                VideoInfo2 videoInfo2 = this.f27503d;
                if (videoInfo2 == null) {
                    Intrinsics.throwNpe();
                }
                VideoInfo2.UserBean user = videoInfo2.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user, "videoInfo2!!.user");
                String code = user.getCode();
                Intrinsics.checkExpressionValueIsNotNull(code, "videoInfo2!!.user.code");
                m8375a(code);
                return;
            default:
                return;
        }
    }
}
