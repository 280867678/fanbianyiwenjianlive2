package com.niming.weipa.p298ui.focus_on.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.CommentsDataBean;
import com.niming.weipa.model.LoufenModel2;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.ShopInfoModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.feedback.ChatMessageActivity;
import com.niming.weipa.p298ui.focus_on.activity.ChooseLouFenAddressActivity;
import com.niming.weipa.p298ui.focus_on.activity.DiscussZoneActivity;
import com.niming.weipa.p298ui.focus_on.activity.MMShowDetailsActivity;
import com.niming.weipa.p298ui.focus_on.adapter.LouFengDetailAdapter;
import com.niming.weipa.p298ui.focus_on.adapter.LouFengVideoView;
import com.niming.weipa.p298ui.focus_on.adapter.YuePaoTiYanAdapter;
import com.niming.weipa.p298ui.focus_on.widget.CommentsBindView;
import com.niming.weipa.p298ui.publish.adapter.DateCenterAdapter;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.MyAppUtil;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.OnLazyClickListener;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.niming.weipa.widget.TipView;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailActivity2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001TB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0011H\u0002J\b\u00104\u001a\u00020\u0011H\u0016J\b\u00105\u001a\u000202H\u0002J\u0010\u00106\u001a\u0002022\u0006\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u000202H\u0002J\b\u0010:\u001a\u000202H\u0002J\u0012\u0010;\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0010\u0010>\u001a\u0002022\u0006\u0010.\u001a\u00020\u000bH\u0002J\"\u0010?\u001a\u0002022\u0006\u0010@\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010BH\u0014J\b\u0010C\u001a\u000202H\u0016J\u0010\u0010D\u001a\u0002022\u0006\u0010E\u001a\u00020FH\u0016J\b\u0010G\u001a\u000202H\u0014J\b\u0010H\u001a\u000202H\u0014J\u0010\u0010I\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010J\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010K\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010L\u001a\u0002022\u0006\u0010M\u001a\u00020\u0011H\u0002J\b\u0010N\u001a\u000202H\u0002J\u0010\u0010O\u001a\u0002022\u0006\u0010P\u001a\u00020QH\u0002J\u0010\u0010R\u001a\u0002022\u0006\u0010.\u001a\u00020\u000bH\u0002J \u0010S\u001a\u0002022\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000fR\u001a\u0010+\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\r\"\u0004\b-\u0010\u000fR\u001a\u0010.\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u000f¨\u0006U"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/LouFengDetailActivity2;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "adapter", "Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "currentPosition", "", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "data", "Lcom/niming/weipa/model/ShopInfoModel;", "getData", "()Lcom/niming/weipa/model/ShopInfoModel;", "setData", "(Lcom/niming/weipa/model/ShopInfoModel;)V", "discussAdapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getDiscussAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setDiscussAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "experienceAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;", "getExperienceAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;", "setExperienceAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;)V", "province", "getProvince", "setProvince", "searchTypeJson", "getSearchTypeJson", "setSearchTypeJson", "shop_code", "getShop_code", "setShop_code", "floorLike", "", "videoId", "getViewRes", "initListener", "initPhotoViewPager", FileDownloadBroadcastHandler.f27633b, "Lcom/niming/weipa/model/ShopInfoModel$TopMmInfoBean;", "initRecyclerView", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "loadData", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onDestroy", "onLazyClick", "v", "Landroid/view/View;", "onPause", "onResume", "renderHeart", "renderRvDiscuss", "renderUI", "sendIsResumeMessage", "videoState", FirebaseAnalytics.C4374a.f24905s, "updateLikeUI", "isLike", "", "yuepaShopInfo", "yuepaShopMMList", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2 */
/* loaded from: classes2.dex */
public final class LouFengDetailActivity2 extends BaseActivity implements OnLazyClickListener {

    /* renamed from: a */
    public static final C5527a f29968a = new C5527a(null);
    @Nullable

    /* renamed from: b */
    private ShopInfoModel f29969b;

    /* renamed from: c */
    private int f29970c;
    @Nullable

    /* renamed from: e */
    private YuePaoTiYanAdapter f29972e;
    @Nullable

    /* renamed from: f */
    private DateCenterAdapter f29973f;

    /* renamed from: k */
    private HashMap f29978k;
    @NotNull

    /* renamed from: d */
    private BaseBinderAdapter f29971d = new BaseBinderAdapter(null, 1, null);
    @NotNull

    /* renamed from: g */
    private String f29974g = "";
    @NotNull

    /* renamed from: h */
    private String f29975h = "";
    @NotNull

    /* renamed from: i */
    private String f29976i = "";
    @NotNull

    /* renamed from: j */
    private String f29977j = "";

    /* renamed from: b */
    public View m10315b(int i) {
        if (this.f29978k == null) {
            this.f29978k = new HashMap();
        }
        View view = (View) this.f29978k.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29978k.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activty_loufeng_detail2;
    }

    /* renamed from: j */
    public void m10295j() {
        HashMap hashMap = this.f29978k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        OnLazyClickListener.C6567a.m6403a(this, view);
    }

    @Nullable
    /* renamed from: a */
    public final ShopInfoModel m10333a() {
        return this.f29969b;
    }

    /* renamed from: a */
    public final void m10329a(@Nullable ShopInfoModel shopInfoModel) {
        this.f29969b = shopInfoModel;
    }

    /* renamed from: a */
    public final void m10332a(int i) {
        this.f29970c = i;
    }

    /* renamed from: b */
    public final int m10316b() {
        return this.f29970c;
    }

    /* renamed from: a */
    public final void m10331a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29971d = aVar;
    }

    @NotNull
    /* renamed from: c */
    public final BaseBinderAdapter m10310c() {
        return this.f29971d;
    }

    /* renamed from: a */
    public final void m10321a(@Nullable YuePaoTiYanAdapter afVar) {
        this.f29972e = afVar;
    }

    @Nullable
    /* renamed from: d */
    public final YuePaoTiYanAdapter m10306d() {
        return this.f29972e;
    }

    /* renamed from: a */
    public final void m10320a(@Nullable DateCenterAdapter aVar) {
        this.f29973f = aVar;
    }

    @Nullable
    /* renamed from: e */
    public final DateCenterAdapter m10302e() {
        return this.f29973f;
    }

    /* renamed from: a */
    public final void m10319a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29974g = str;
    }

    @NotNull
    /* renamed from: f */
    public final String m10300f() {
        return this.f29974g;
    }

    /* renamed from: b */
    public final void m10311b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29975h = str;
    }

    @NotNull
    /* renamed from: g */
    public final String m10298g() {
        return this.f29975h;
    }

    /* renamed from: c */
    public final void m10307c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29976i = str;
    }

    @NotNull
    /* renamed from: h */
    public final String m10297h() {
        return this.f29976i;
    }

    /* renamed from: d */
    public final void m10303d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29977j = str;
    }

    @NotNull
    /* renamed from: i */
    public final String m10296i() {
        return this.f29977j;
    }

    /* compiled from: LouFengDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/LouFengDetailActivity2$Companion;", "", "()V", "startIntent", "", "context", "Landroid/content/Context;", "shop_code", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2$a */
    /* loaded from: classes2.dex */
    public static final class C5527a {
        private C5527a() {
        }

        public /* synthetic */ C5527a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10290a(@NotNull Context context, @NotNull String shop_code) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(shop_code, "shop_code");
            Intent intent = new Intent(context, LouFengDetailActivity2.class);
            intent.putExtra("shop_code", shop_code);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        BarUtils.m29529b(this.activity, false);
        String stringExtra = getIntent().getStringExtra("shop_code");
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(\"shop_code\")");
        this.f29976i = stringExtra;
        NestedScrollView scrollView = (NestedScrollView) m10315b(C5205R.C5207id.scrollView);
        Intrinsics.checkExpressionValueIsNotNull(scrollView, "scrollView");
        scrollView.setSmoothScrollingEnabled(false);
        setStatusLoading((NestedScrollView) m10315b(C5205R.C5207id.scrollView));
        m10293l();
        m10301e(this.f29976i);
        m10294k();
    }

    /* renamed from: k */
    private final void m10294k() {
        LouFengDetailActivity2 louFengDetailActivity2 = this;
        ((TextView) m10315b(C5205R.C5207id.tvAddDiscuss)).setOnClickListener(louFengDetailActivity2);
        ((ImageView) m10315b(C5205R.C5207id.ivDiscussArrow)).setOnClickListener(louFengDetailActivity2);
        m10315b(C5205R.C5207id.viewHeartBg).setOnClickListener(louFengDetailActivity2);
        m10315b(C5205R.C5207id.viewEarnMoneyBg).setOnClickListener(louFengDetailActivity2);
        ((ImageView) m10315b(C5205R.C5207id.ivAdOne)).setOnClickListener(louFengDetailActivity2);
        ((TipView) m10315b(C5205R.C5207id.tvAddress)).setOnClickListener(louFengDetailActivity2);
        ((TextView) m10315b(C5205R.C5207id.tvDouyinGuide)).setOnClickListener(louFengDetailActivity2);
        ((TextView) m10315b(C5205R.C5207id.tvContactTa)).setOnClickListener(louFengDetailActivity2);
    }

    /* renamed from: l */
    private final void m10293l() {
        ((XRefreshLayout) m10315b(C5205R.C5207id.refreshLayout)).mo5864O(false);
        ((XRefreshLayout) m10315b(C5205R.C5207id.refreshLayout)).mo5849b(new C5532f());
        ((XRefreshLayout) m10315b(C5205R.C5207id.refreshLayout)).mo5851b(new C5533g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2$f */
    /* loaded from: classes2.dex */
    public static final class C5532f implements OnRefreshListener {
        C5532f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            LouFengDetailActivity2.this.currentPage = 1;
            LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
            louFengDetailActivity2.m10318a(louFengDetailActivity2.m10297h(), LouFengDetailActivity2.this.m10300f(), LouFengDetailActivity2.this.m10298g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2$g */
    /* loaded from: classes2.dex */
    public static final class C5533g implements AbstractC6691b {
        C5533g() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            LouFengDetailActivity2.this.currentPage++;
            LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
            louFengDetailActivity2.m10318a(louFengDetailActivity2.m10297h(), LouFengDetailActivity2.this.m10300f(), LouFengDetailActivity2.this.m10298g());
        }
    }

    /* renamed from: e */
    private final void m10301e(String str) {
        m10299f(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10330a(ShopInfoModel.TopMmInfoBean topMmInfoBean) {
        List<String> images = topMmInfoBean.getImages();
        if (!TextUtils.isEmpty(topMmInfoBean.getVideo())) {
            images.add(0, topMmInfoBean.getVideo());
        }
        ViewPager vpPhotoContainer = (ViewPager) m10315b(C5205R.C5207id.vpPhotoContainer);
        Intrinsics.checkExpressionValueIsNotNull(vpPhotoContainer, "vpPhotoContainer");
        vpPhotoContainer.setOffscreenPageLimit(images.size());
        if (images != null) {
            LouFengDetailAdapter rVar = new LouFengDetailAdapter((ArrayList) images);
            rVar.m10054b(false);
            ViewPager vpPhotoContainer2 = (ViewPager) m10315b(C5205R.C5207id.vpPhotoContainer);
            Intrinsics.checkExpressionValueIsNotNull(vpPhotoContainer2, "vpPhotoContainer");
            vpPhotoContainer2.setAdapter(rVar);
            ((ViewPager) m10315b(C5205R.C5207id.vpPhotoContainer)).m35130a(new C5529c(images));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<kotlin.String> /* = java.util.ArrayList<kotlin.String> */");
    }

    /* compiled from: LouFengDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity2$initPhotoViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2$c */
    /* loaded from: classes2.dex */
    public static final class C5529c implements ViewPager.AbstractC1246d {

        /* renamed from: b */
        final /* synthetic */ List f29981b;

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C5529c(List list) {
            this.f29981b = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            LouFengDetailActivity2.this.m10332a(i);
            if (i == 0) {
                LouFengDetailActivity2.this.m10309c(LouFengVideoView.f30032a.m10200a());
            } else {
                LouFengDetailActivity2.this.m10309c(LouFengVideoView.f30032a.m10198b());
            }
            TextView tvPagerIndicator = (TextView) LouFengDetailActivity2.this.m10315b(C5205R.C5207id.tvPagerIndicator);
            Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
            StringBuilder sb = new StringBuilder();
            sb.append(i + 1);
            sb.append('/');
            sb.append(this.f29981b.size());
            tvPagerIndicator.setText(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m10309c(int i) {
        int i2;
        ShopInfoModel.TopMmInfoBean top_mm_info;
        ShopInfoModel shopInfoModel = this.f29969b;
        if (!TextUtils.isEmpty((shopInfoModel == null || (top_mm_info = shopInfoModel.getTop_mm_info()) == null) ? null : top_mm_info.getVideo())) {
            if (this.f29970c == 0 && i == LouFengVideoView.f30032a.m10200a()) {
                i2 = LouFengVideoView.f30032a.m10200a();
            } else if (i == LouFengVideoView.f30032a.m10198b()) {
                i2 = LouFengVideoView.f30032a.m10198b();
            } else if (i == LouFengVideoView.f30032a.m10196c()) {
                i2 = LouFengVideoView.f30032a.m10196c();
            } else {
                i2 = LouFengVideoView.f30032a.m10198b();
            }
            LogUtils.m31413b("state = " + i2);
            EventUtils.m12180c(new RefreshEvent(29, Integer.valueOf(i2)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m10309c(LouFengVideoView.f30032a.m10198b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m10309c(LouFengVideoView.f30032a.m10200a());
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m10309c(LouFengVideoView.f30032a.m10196c());
    }

    /* compiled from: LouFengDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity2$yuepaShopMMList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2$i */
    /* loaded from: classes2.dex */
    public static final class C5535i extends AbsHttpCallback {
        C5535i() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) LouFengDetailActivity2.this.m10315b(C5205R.C5207id.refreshLayout)).mo5828p();
            ((XRefreshLayout) LouFengDetailActivity2.this.m10315b(C5205R.C5207id.refreshLayout)).mo5826q();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            DateCenterAdapter e;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), LoufenModel2.class);
                if (LouFengDetailActivity2.this.currentPage == 1) {
                    DateCenterAdapter e2 = LouFengDetailActivity2.this.m10302e();
                    if (e2 != null) {
                        e2.clear();
                    }
                    if (b.size() > 0 && (e = LouFengDetailActivity2.this.m10302e()) != null) {
                        e.replaceAll(b);
                    }
                } else if (b.size() > 0) {
                    DateCenterAdapter e3 = LouFengDetailActivity2.this.m10302e();
                    if (e3 != null) {
                        e3.addAll(b);
                    }
                } else {
                    LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
                    louFengDetailActivity2.currentPage--;
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10318a(String str, String str2, String str3) {
        HttpHelper2.m11293a().m11261a(str, str2, str3, this.currentPage, new C5535i());
    }

    /* compiled from: LouFengDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity2$yuepaShopInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2$h */
    /* loaded from: classes2.dex */
    public static final class C5534h extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ String f29987b;

        C5534h(String str) {
            this.f29987b = str;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            LouFengDetailActivity2.this.setStatusComplete();
            LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
            louFengDetailActivity2.m10318a(this.f29987b, louFengDetailActivity2.m10300f(), LouFengDetailActivity2.this.m10298g());
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ShopInfoModel parseObject = (ShopInfoModel) JSONUtil.m12169a(result.getData(), ShopInfoModel.class);
                LouFengDetailActivity2.this.m10329a(parseObject);
                LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
                String dataStr = result.getDataStr("mm_citydata");
                Intrinsics.checkExpressionValueIsNotNull(dataStr, "result.getDataStr(\"mm_citydata\")");
                louFengDetailActivity2.m10303d(dataStr);
                LouFengDetailActivity2 louFengDetailActivity22 = LouFengDetailActivity2.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                ShopInfoModel.TopMmInfoBean top_mm_info = parseObject.getTop_mm_info();
                Intrinsics.checkExpressionValueIsNotNull(top_mm_info, "parseObject.top_mm_info");
                louFengDetailActivity22.m10330a(top_mm_info);
                LouFengDetailActivity2.this.m10314b(parseObject);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: f */
    private final void m10299f(String str) {
        HttpHelper2 a = HttpHelper2.m11293a();
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String channel = userInfo2.getChannel();
        UserInfo2 userInfo22 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        a.m11243b(channel, userInfo22.getIs_vip(), str, new C5534h(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m10314b(ShopInfoModel shopInfoModel) {
        ShopInfoModel.UserInfoBean user_info = shopInfoModel.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        ImageLoaderUtils.m11498f(this.activity, user_info.getAvatar(), (ImageView) m10315b(C5205R.C5207id.ivAvatar));
        TextView tvNickname = (TextView) m10315b(C5205R.C5207id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
        ShopInfoModel.UserInfoBean user_info2 = shopInfoModel.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
        tvNickname.setText(user_info2.getNick());
        TextView tvDescribe = (TextView) m10315b(C5205R.C5207id.tvDescribe);
        Intrinsics.checkExpressionValueIsNotNull(tvDescribe, "tvDescribe");
        ShopInfoModel.TopMmInfoBean top_mm_info = shopInfoModel.getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info, "data.top_mm_info");
        tvDescribe.setText(top_mm_info.getTitle());
        TextView tvPagerIndicator = (TextView) m10315b(C5205R.C5207id.tvPagerIndicator);
        Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
        StringBuilder sb = new StringBuilder();
        sb.append("1/");
        ShopInfoModel.TopMmInfoBean top_mm_info2 = shopInfoModel.getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info2, "data.top_mm_info");
        sb.append(top_mm_info2.getImages().size());
        tvPagerIndicator.setText(sb.toString());
        m10304d(shopInfoModel);
        m10308c(shopInfoModel);
        LouFengDetailActivity2 louFengDetailActivity2 = this;
        ((FrameLayout) m10315b(C5205R.C5207id.backContainer)).setOnClickListener(louFengDetailActivity2);
        ShopInfoModel.ShopInfoBean shop_info = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info, "data.shop_info");
        String str = shop_info.getType() == 1 ? "官方认证经济人" : "官方认证女神";
        TextView tvPosition = (TextView) m10315b(C5205R.C5207id.tvPosition);
        Intrinsics.checkExpressionValueIsNotNull(tvPosition, "tvPosition");
        tvPosition.setText(str);
        TextView tvDepositMoney = (TextView) m10315b(C5205R.C5207id.tvDepositMoney);
        Intrinsics.checkExpressionValueIsNotNull(tvDepositMoney, "tvDepositMoney");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("已缴纳");
        ShopInfoModel.ShopInfoBean shop_info2 = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info2, "data.shop_info");
        sb2.append(shop_info2.getDeposit_money());
        sb2.append("保证金");
        tvDepositMoney.setText(sb2.toString());
        if (shopInfoModel.getIs_look_contact() == 0) {
            TextView tvContactDetail = (TextView) m10315b(C5205R.C5207id.tvContactDetail);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetail, "tvContactDetail");
            tvContactDetail.setVisibility(0);
            ((TextView) m10315b(C5205R.C5207id.tvContactDetail)).setOnClickListener(louFengDetailActivity2);
            TextView tvContactDetailShow = (TextView) m10315b(C5205R.C5207id.tvContactDetailShow);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetailShow, "tvContactDetailShow");
            tvContactDetailShow.setVisibility(8);
        } else {
            TextView tvContactDetail2 = (TextView) m10315b(C5205R.C5207id.tvContactDetail);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetail2, "tvContactDetail");
            tvContactDetail2.setVisibility(8);
            TextView tvContactDetailShow2 = (TextView) m10315b(C5205R.C5207id.tvContactDetailShow);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetailShow2, "tvContactDetailShow");
            tvContactDetailShow2.setVisibility(0);
            TextView tvContactDetailShow3 = (TextView) m10315b(C5205R.C5207id.tvContactDetailShow);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetailShow3, "tvContactDetailShow");
            ShopInfoModel.ShopInfoBean shop_info3 = shopInfoModel.getShop_info();
            Intrinsics.checkExpressionValueIsNotNull(shop_info3, "data.shop_info");
            tvContactDetailShow3.setText(shop_info3.getContact());
        }
        TextView tvServiceDetail = (TextView) m10315b(C5205R.C5207id.tvServiceDetail);
        Intrinsics.checkExpressionValueIsNotNull(tvServiceDetail, "tvServiceDetail");
        ShopInfoModel.ShopInfoBean shop_info4 = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info4, "data.shop_info");
        tvServiceDetail.setText(shop_info4.getServing_intro());
        if (shopInfoModel.getAd() == null || shopInfoModel.getAd().size() == 0) {
            ImageView ivAdOne = (ImageView) m10315b(C5205R.C5207id.ivAdOne);
            Intrinsics.checkExpressionValueIsNotNull(ivAdOne, "ivAdOne");
            ivAdOne.setVisibility(8);
        } else {
            ImageView ivAdOne2 = (ImageView) m10315b(C5205R.C5207id.ivAdOne);
            Intrinsics.checkExpressionValueIsNotNull(ivAdOne2, "ivAdOne");
            ivAdOne2.setVisibility(0);
            Ad2 ad2 = shopInfoModel.getAd().get(0);
            Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad[0]");
            ImageLoaderUtils.m11497g(this.activity, ad2.getCover(), (ImageView) m10315b(C5205R.C5207id.ivAdOne));
        }
        TextView tvTips = (TextView) m10315b(C5205R.C5207id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
        tvTips.setText(MyAppUtil.f32702a.m6438a());
        TextView tvMMNumAndLocation = (TextView) m10315b(C5205R.C5207id.tvMMNumAndLocation);
        Intrinsics.checkExpressionValueIsNotNull(tvMMNumAndLocation, "tvMMNumAndLocation");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("MM");
        ShopInfoModel.ShopInfoBean shop_info5 = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info5, "data.shop_info");
        sb3.append(shop_info5.getMm_count());
        sb3.append("人·可提供以下地区的服务");
        tvMMNumAndLocation.setText(sb3.toString());
        ((TipView) m10315b(C5205R.C5207id.tvAddress)).setTip("全国");
        m10292m();
    }

    /* renamed from: m */
    private final void m10292m() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f29973f = new DateCenterAdapter(activity, false);
        RecyclerView recyclerView = (RecyclerView) m10315b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f29973f);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.activity, 2);
        RecyclerView recyclerView2 = (RecyclerView) m10315b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(10.0f));
        fVar.m6065b(false);
        fVar.m6066a(false);
        ((RecyclerView) m10315b(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        gridLayoutManager.m36811a(new C5531e());
        DateCenterAdapter aVar = this.f29973f;
        if (aVar != null) {
            aVar.setOnItemClickListener(new C5530d());
        }
    }

    /* compiled from: LouFengDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity2$initRecyclerView$onSpanSizeLookup$1", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "getSpanSize", "", "position", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2$e */
    /* loaded from: classes2.dex */
    public static final class C5531e extends GridLayoutManager.AbstractC0916b {
        C5531e() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0916b
        /* renamed from: a */
        public int mo7704a(int i) {
            List<LoufenModel2> data;
            DateCenterAdapter e = LouFengDetailActivity2.this.m10302e();
            return (e == null || (data = e.getData()) == null || data.size() != 0) ? 1 : 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2$d */
    /* loaded from: classes2.dex */
    public static final class C5530d implements BaseAdapter.AbstractC5107a {
        C5530d() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            List<LoufenModel2> data;
            LoufenModel2 loufenModel2;
            DateCenterAdapter e = LouFengDetailActivity2.this.m10302e();
            if (e != null && (data = e.getData()) != null && (loufenModel2 = data.get(i)) != null) {
                MMShowDetailsActivity.C5536a aVar = MMShowDetailsActivity.f29989a;
                Activity activity = LouFengDetailActivity2.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m10280a(activity, loufenModel2);
            }
        }
    }

    /* renamed from: c */
    private final void m10308c(ShopInfoModel shopInfoModel) {
        RecyclerView rvDiscuss = (RecyclerView) m10315b(C5205R.C5207id.rvDiscuss);
        Intrinsics.checkExpressionValueIsNotNull(rvDiscuss, "rvDiscuss");
        rvDiscuss.setAdapter(this.f29971d);
        RecyclerView rvDiscuss2 = (RecyclerView) m10315b(C5205R.C5207id.rvDiscuss);
        Intrinsics.checkExpressionValueIsNotNull(rvDiscuss2, "rvDiscuss");
        rvDiscuss2.setLayoutManager(new LinearLayoutManager(this.activity));
        this.f29971d.m27167a(CommentsDataBean.class, new CommentsBindView(), (DiffUtil.AbstractC1018e) null);
        if (shopInfoModel.getComments_data().isEmpty()) {
            RecyclerView rvDiscuss3 = (RecyclerView) m10315b(C5205R.C5207id.rvDiscuss);
            Intrinsics.checkExpressionValueIsNotNull(rvDiscuss3, "rvDiscuss");
            rvDiscuss3.setVisibility(8);
            TextView tvNoDiscuss = (TextView) m10315b(C5205R.C5207id.tvNoDiscuss);
            Intrinsics.checkExpressionValueIsNotNull(tvNoDiscuss, "tvNoDiscuss");
            tvNoDiscuss.setVisibility(0);
        } else {
            BaseBinderAdapter aVar = this.f29971d;
            List<CommentsDataBean> comments_data = shopInfoModel.getComments_data();
            Intrinsics.checkExpressionValueIsNotNull(comments_data, "data.comments_data");
            aVar.mo27079b((Collection) comments_data);
        }
        if (shopInfoModel.getComment_count() == 0) {
            TextView tvCommentZone = (TextView) m10315b(C5205R.C5207id.tvCommentZone);
            Intrinsics.checkExpressionValueIsNotNull(tvCommentZone, "tvCommentZone");
            tvCommentZone.setText("评论区");
            return;
        }
        TextView tvCommentZone2 = (TextView) m10315b(C5205R.C5207id.tvCommentZone);
        Intrinsics.checkExpressionValueIsNotNull(tvCommentZone2, "tvCommentZone");
        tvCommentZone2.setText("评论区(" + shopInfoModel.getComment_count() + ')');
    }

    /* renamed from: d */
    private final void m10304d(ShopInfoModel shopInfoModel) {
        TextView tvHeartNum = (TextView) m10315b(C5205R.C5207id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        ShopInfoModel.ShopInfoBean shop_info = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info, "data.shop_info");
        tvHeartNum.setText(NumericFormatUtils.m6673a(String.valueOf(shop_info.getLike_count())));
        boolean z = true;
        if (shopInfoModel.getIs_like() != 1) {
            z = false;
        }
        m10317a(z);
        ((ImageView) m10315b(C5205R.C5207id.ivHeart)).setOnClickListener(this);
    }

    /* renamed from: n */
    private final void m10291n() {
        ShareActivity.newInstance(this, new ShareViewModel.ShareText(getShareText()));
    }

    /* compiled from: LouFengDetailActivity2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity2$floorLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity2$b */
    /* loaded from: classes2.dex */
    public static final class C5528b extends AbsHttpCallback {
        C5528b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            ShopInfoModel.ShopInfoBean shop_info;
            Intrinsics.checkParameterIsNotNull(result, "result");
            int i = 0;
            if (result.isOk()) {
                Integer like = Integer.valueOf(result.getData());
                boolean z = like != null && like.intValue() == 1;
                ShopInfoModel a = LouFengDetailActivity2.this.m10333a();
                if (a != null) {
                    Intrinsics.checkExpressionValueIsNotNull(like, "like");
                    a.setIs_like(like.intValue());
                }
                if (like != null && like.intValue() == 1) {
                    ShopInfoModel a2 = LouFengDetailActivity2.this.m10333a();
                    if (a2 == null) {
                        Intrinsics.throwNpe();
                    }
                    ShopInfoModel.ShopInfoBean shop_info2 = a2.getShop_info();
                    Intrinsics.checkExpressionValueIsNotNull(shop_info2, "data!!.shop_info");
                    ShopInfoModel a3 = LouFengDetailActivity2.this.m10333a();
                    if (a3 == null) {
                        Intrinsics.throwNpe();
                    }
                    ShopInfoModel.ShopInfoBean shop_info3 = a3.getShop_info();
                    Intrinsics.checkExpressionValueIsNotNull(shop_info3, "data!!.shop_info");
                    shop_info2.setLike_count(shop_info3.getLike_count() + 1);
                } else {
                    ShopInfoModel a4 = LouFengDetailActivity2.this.m10333a();
                    if (a4 == null) {
                        Intrinsics.throwNpe();
                    }
                    ShopInfoModel.ShopInfoBean shop_info4 = a4.getShop_info();
                    Intrinsics.checkExpressionValueIsNotNull(shop_info4, "data!!.shop_info");
                    if (shop_info4.getLike_count() - 1 >= 0) {
                        ShopInfoModel a5 = LouFengDetailActivity2.this.m10333a();
                        if (a5 == null) {
                            Intrinsics.throwNpe();
                        }
                        ShopInfoModel.ShopInfoBean shop_info5 = a5.getShop_info();
                        Intrinsics.checkExpressionValueIsNotNull(shop_info5, "data!!.shop_info");
                        i = shop_info5.getLike_count() - 1;
                    }
                    ShopInfoModel a6 = LouFengDetailActivity2.this.m10333a();
                    if (a6 == null) {
                        Intrinsics.throwNpe();
                    }
                    ShopInfoModel.ShopInfoBean shop_info6 = a6.getShop_info();
                    Intrinsics.checkExpressionValueIsNotNull(shop_info6, "data!!.shop_info");
                    shop_info6.setLike_count(i);
                }
                TextView textView = (TextView) LouFengDetailActivity2.this.m10315b(C5205R.C5207id.tvHeartNum);
                if (textView == null) {
                    Intrinsics.throwNpe();
                }
                StringBuilder sb = new StringBuilder();
                ShopInfoModel a7 = LouFengDetailActivity2.this.m10333a();
                sb.append(String.valueOf((a7 == null || (shop_info = a7.getShop_info()) == null) ? null : Integer.valueOf(shop_info.getLike_count())));
                sb.append("");
                textView.setText(sb.toString());
                LouFengDetailActivity2.this.m10317a(z);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: d */
    private final void m10305d(int i) {
        HttpHelper2.m11293a().m11312B(i, new C5528b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10317a(boolean z) {
        ImageView imageView = (ImageView) m10315b(C5205R.C5207id.ivHeart);
        if (imageView == null) {
            Intrinsics.throwNpe();
        }
        imageView.setImageResource(z ? R.drawable.red_heart : R.drawable.icon_video_detail_heart);
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        List<Ad2> ad;
        Ad2 ad2;
        String link;
        ShopInfoModel.ShopInfoBean shop_info;
        ShopInfoModel.UserInfoBean user_info;
        ShopInfoModel.UserInfoBean user_info2;
        ShopInfoModel.UserInfoBean user_info3;
        ShopInfoModel.UserInfoBean user_info4;
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case R.id.backContainer /* 2131296378 */:
                finish();
                return;
            case R.id.ivAdOne /* 2131296690 */:
                ShopInfoModel shopInfoModel = this.f29969b;
                if (shopInfoModel != null && (ad = shopInfoModel.getAd()) != null && (ad2 = ad.get(0)) != null && (link = ad2.getLink()) != null) {
                    Activity activity = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    ActivityJumpUtil.m6610a(activity, link, false, false, 8, null);
                    return;
                }
                return;
            case R.id.ivDiscussArrow /* 2131296719 */:
            case R.id.tvAddDiscuss /* 2131297170 */:
                ShopInfoModel shopInfoModel2 = this.f29969b;
                if (shopInfoModel2 == null) {
                    Intrinsics.throwNpe();
                }
                ShopInfoModel.ShopInfoBean shop_info2 = shopInfoModel2.getShop_info();
                Intrinsics.checkExpressionValueIsNotNull(shop_info2, "data!!.shop_info");
                int id = shop_info2.getId();
                ShopInfoModel shopInfoModel3 = this.f29969b;
                if (shopInfoModel3 != null) {
                    int comment_count = shopInfoModel3.getComment_count();
                    DiscussZoneActivity.C5507a aVar = DiscussZoneActivity.f29938a;
                    Activity activity2 = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                    aVar.m10373a(activity2, String.valueOf(id), comment_count);
                    return;
                }
                return;
            case R.id.ivHeart /* 2131296731 */:
            case R.id.viewHeartBg /* 2131297550 */:
                ShopInfoModel shopInfoModel4 = this.f29969b;
                if (shopInfoModel4 != null && (shop_info = shopInfoModel4.getShop_info()) != null) {
                    m10305d(shop_info.getId());
                    return;
                }
                return;
            case R.id.signInHistory /* 2131297052 */:
            default:
                return;
            case R.id.tvAddress /* 2131297173 */:
                ChooseLouFenAddressActivity.C5504a aVar2 = ChooseLouFenAddressActivity.f29928a;
                Activity activity3 = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                ChooseLouFenAddressActivity.C5504a.m10399a(aVar2, activity3, this.f29977j, false, false, 12, null);
                return;
            case R.id.tvContactDetail /* 2131297206 */:
                VipDetailActivity4.C6440a aVar3 = VipDetailActivity4.f32256b;
                Activity activity4 = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity4, "activity");
                aVar3.m6939a(activity4);
                return;
            case R.id.tvContactTa /* 2131297210 */:
                UserInfo2 userInfo2 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                String code = userInfo2.getCode();
                ShopInfoModel shopInfoModel5 = this.f29969b;
                String str = null;
                if (Intrinsics.areEqual(code, (shopInfoModel5 == null || (user_info4 = shopInfoModel5.getUser_info()) == null) ? null : user_info4.getCode())) {
                    ToastUtils.m30052a("不能私信自己呢", new Object[0]);
                    return;
                }
                UserInfo2 userInfo22 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                if (Intrinsics.areEqual(userInfo22.getIs_vip(), "y")) {
                    ChatMessageActivity.C5392a aVar4 = ChatMessageActivity.f29636a;
                    Activity activity5 = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity5, "activity");
                    Activity activity6 = activity5;
                    ShopInfoModel shopInfoModel6 = this.f29969b;
                    String code2 = (shopInfoModel6 == null || (user_info3 = shopInfoModel6.getUser_info()) == null) ? null : user_info3.getCode();
                    ShopInfoModel shopInfoModel7 = this.f29969b;
                    String nick = (shopInfoModel7 == null || (user_info2 = shopInfoModel7.getUser_info()) == null) ? null : user_info2.getNick();
                    ShopInfoModel shopInfoModel8 = this.f29969b;
                    if (!(shopInfoModel8 == null || (user_info = shopInfoModel8.getUser_info()) == null)) {
                        str = user_info.getAvatar();
                    }
                    aVar4.m10757a(activity6, code2, nick, str);
                    return;
                }
                MyAppUtil vVar = MyAppUtil.f32702a;
                Activity activity7 = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity7, "activity");
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
                vVar.m6434a("会员用户才能发私信呢", activity7, supportFragmentManager);
                return;
            case R.id.tvDouyinGuide /* 2131297241 */:
                ActivityJumpUtil.f32629a.m6601d(this.activity);
                return;
            case R.id.viewEarnMoneyBg /* 2131297546 */:
                m10291n();
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        String str;
        String str2;
        super.onActivityResult(i, i2, intent);
        if (i == ChooseLouFenAddressActivity.f29928a.m10402a() && i2 == ChooseLouFenAddressActivity.f29928a.m10398b()) {
            if (intent == null || (str = intent.getStringExtra("province")) == null) {
                str = "";
            }
            if (intent == null || (str2 = intent.getStringExtra("city")) == null) {
                str2 = "";
            }
            this.f29974g = str2;
            this.f29975h = str;
            if (Intrinsics.areEqual(str, "全部")) {
                this.f29975h = "";
                this.f29974g = "";
                ((TipView) m10315b(C5205R.C5207id.tvAddress)).setTip("全部");
            } else {
                ((TipView) m10315b(C5205R.C5207id.tvAddress)).setTip(CollectionsKt.joinToString$default(CommonExt.m6539a(str, str2), "·", null, null, 0, null, null, 62, null));
            }
            LogUtils.m31413b("province = " + str + "  city = " + str2);
            this.currentPage = 1;
            m10318a(this.f29976i, this.f29974g, this.f29975h);
        }
    }
}
