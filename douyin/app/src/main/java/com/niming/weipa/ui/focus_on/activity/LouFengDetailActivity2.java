package com.niming.weipa.ui.focus_on.activity;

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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.Ad2;
import com.niming.weipa.model.CommentsDataBean;
import com.niming.weipa.model.LoufenModel2;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.ShopInfoModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.ui.feedback.ChatMessageActivity;
import com.niming.weipa.ui.focus_on.activity.ChooseLouFenAddressActivity;
import com.niming.weipa.ui.focus_on.activity.DiscussZoneActivity;
import com.niming.weipa.ui.focus_on.activity.MMShowDetailsActivity;
import com.niming.weipa.ui.focus_on.adapter.LouFengVideoView;
import com.niming.weipa.ui.focus_on.adapter.f0;
import com.niming.weipa.ui.focus_on.adapter.r;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.v;
import com.niming.weipa.utils.x;
import com.niming.weipa.widget.TipView;
import com.scwang.smartrefresh.layout.b.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailActivity2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001TB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0011H\u0002J\b\u00104\u001a\u00020\u0011H\u0016J\b\u00105\u001a\u000202H\u0002J\u0010\u00106\u001a\u0002022\u0006\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u000202H\u0002J\b\u0010:\u001a\u000202H\u0002J\u0012\u0010;\u001a\u0002022\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0010\u0010>\u001a\u0002022\u0006\u0010.\u001a\u00020\u000bH\u0002J\"\u0010?\u001a\u0002022\u0006\u0010@\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010BH\u0014J\b\u0010C\u001a\u000202H\u0016J\u0010\u0010D\u001a\u0002022\u0006\u0010E\u001a\u00020FH\u0016J\b\u0010G\u001a\u000202H\u0014J\b\u0010H\u001a\u000202H\u0014J\u0010\u0010I\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010J\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010K\u001a\u0002022\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010L\u001a\u0002022\u0006\u0010M\u001a\u00020\u0011H\u0002J\b\u0010N\u001a\u000202H\u0002J\u0010\u0010O\u001a\u0002022\u0006\u0010P\u001a\u00020QH\u0002J\u0010\u0010R\u001a\u0002022\u0006\u0010.\u001a\u00020\u000bH\u0002J \u0010S\u001a\u0002022\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bH\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000fR\u001a\u0010+\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\r\"\u0004\b-\u0010\u000fR\u001a\u0010.\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u000f¨\u0006U"}, d2 = {"Lcom/niming/weipa/ui/focus_on/activity/LouFengDetailActivity2;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "adapter", "Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/publish/adapter/DateCenterAdapter;)V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "currentPosition", "", "getCurrentPosition", "()I", "setCurrentPosition", "(I)V", "data", "Lcom/niming/weipa/model/ShopInfoModel;", "getData", "()Lcom/niming/weipa/model/ShopInfoModel;", "setData", "(Lcom/niming/weipa/model/ShopInfoModel;)V", "discussAdapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getDiscussAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setDiscussAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "experienceAdapter", "Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;", "getExperienceAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;", "setExperienceAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/YuePaoTiYanAdapter;)V", "province", "getProvince", "setProvince", "searchTypeJson", "getSearchTypeJson", "setSearchTypeJson", "shop_code", "getShop_code", "setShop_code", "floorLike", "", "videoId", "getViewRes", "initListener", "initPhotoViewPager", com.liulishuo.filedownloader.services.f.f7999b, "Lcom/niming/weipa/model/ShopInfoModel$TopMmInfoBean;", "initRecyclerView", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "loadData", "onActivityResult", "requestCode", "resultCode", "Landroid/content/Intent;", "onDestroy", "onLazyClick", "v", "Landroid/view/View;", "onPause", "onResume", "renderHeart", "renderRvDiscuss", "renderUI", "sendIsResumeMessage", "videoState", FirebaseAnalytics.a.s, "updateLikeUI", "isLike", "", "yuepaShopInfo", "yuepaShopMMList", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class LouFengDetailActivity2 extends BaseActivity implements x {
    public static final a y0 = new a(null);
    @Nullable
    private ShopInfoModel o0;
    private int p0;
    @Nullable
    private f0 r0;
    @Nullable
    private com.niming.weipa.ui.publish.c.a s0;
    private HashMap x0;
    @NotNull
    private com.chad.library.adapter.base.a q0 = new com.chad.library.adapter.base.a(null, 1, null);
    @NotNull
    private String t0 = "";
    @NotNull
    private String u0 = "";
    @NotNull
    private String v0 = "";
    @NotNull
    private String w0 = "";

    /* compiled from: LouFengDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, @NotNull String shop_code) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(shop_code, "shop_code");
            Intent intent = new Intent(context, LouFengDetailActivity2.class);
            intent.putExtra("shop_code", shop_code);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: LouFengDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            ShopInfoModel.ShopInfoBean shop_info;
            Intrinsics.checkParameterIsNotNull(result, "result");
            int i = 0;
            if (result.isOk()) {
                Integer like = Integer.valueOf(result.getData());
                boolean z = like != null && like.intValue() == 1;
                ShopInfoModel h = LouFengDetailActivity2.this.h();
                if (h != null) {
                    Intrinsics.checkExpressionValueIsNotNull(like, "like");
                    h.setIs_like(like.intValue());
                }
                if (like != null && like.intValue() == 1) {
                    ShopInfoModel h2 = LouFengDetailActivity2.this.h();
                    if (h2 == null) {
                        Intrinsics.throwNpe();
                    }
                    ShopInfoModel.ShopInfoBean shop_info2 = h2.getShop_info();
                    Intrinsics.checkExpressionValueIsNotNull(shop_info2, "data!!.shop_info");
                    ShopInfoModel h3 = LouFengDetailActivity2.this.h();
                    if (h3 == null) {
                        Intrinsics.throwNpe();
                    }
                    ShopInfoModel.ShopInfoBean shop_info3 = h3.getShop_info();
                    Intrinsics.checkExpressionValueIsNotNull(shop_info3, "data!!.shop_info");
                    shop_info2.setLike_count(shop_info3.getLike_count() + 1);
                } else {
                    ShopInfoModel h4 = LouFengDetailActivity2.this.h();
                    if (h4 == null) {
                        Intrinsics.throwNpe();
                    }
                    ShopInfoModel.ShopInfoBean shop_info4 = h4.getShop_info();
                    Intrinsics.checkExpressionValueIsNotNull(shop_info4, "data!!.shop_info");
                    if (shop_info4.getLike_count() - 1 >= 0) {
                        ShopInfoModel h5 = LouFengDetailActivity2.this.h();
                        if (h5 == null) {
                            Intrinsics.throwNpe();
                        }
                        ShopInfoModel.ShopInfoBean shop_info5 = h5.getShop_info();
                        Intrinsics.checkExpressionValueIsNotNull(shop_info5, "data!!.shop_info");
                        i = shop_info5.getLike_count() - 1;
                    }
                    ShopInfoModel h6 = LouFengDetailActivity2.this.h();
                    if (h6 == null) {
                        Intrinsics.throwNpe();
                    }
                    ShopInfoModel.ShopInfoBean shop_info6 = h6.getShop_info();
                    Intrinsics.checkExpressionValueIsNotNull(shop_info6, "data!!.shop_info");
                    shop_info6.setLike_count(i);
                }
                TextView textView = (TextView) LouFengDetailActivity2.this.a(R.id.tvHeartNum);
                if (textView == null) {
                    Intrinsics.throwNpe();
                }
                StringBuilder sb = new StringBuilder();
                ShopInfoModel h7 = LouFengDetailActivity2.this.h();
                sb.append(String.valueOf((h7 == null || (shop_info = h7.getShop_info()) == null) ? null : Integer.valueOf(shop_info.getLike_count())));
                sb.append("");
                textView.setText(sb.toString());
                LouFengDetailActivity2.this.b(z);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: LouFengDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class c implements ViewPager.h {
        final /* synthetic */ List p0;

        c(List list) {
            this.p0 = list;
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            LouFengDetailActivity2.this.b(i);
            if (i == 0) {
                LouFengDetailActivity2.this.d(LouFengVideoView.u0.b());
            } else {
                LouFengDetailActivity2.this.d(LouFengVideoView.u0.a());
            }
            TextView tvPagerIndicator = (TextView) LouFengDetailActivity2.this.a(R.id.tvPagerIndicator);
            Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
            StringBuilder sb = new StringBuilder();
            sb.append(i + 1);
            sb.append('/');
            sb.append(this.p0.size());
            tvPagerIndicator.setText(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class d implements a.b {
        d() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            List<LoufenModel2> data;
            LoufenModel2 loufenModel2;
            com.niming.weipa.ui.publish.c.a c2 = LouFengDetailActivity2.this.c();
            if (c2 != null && (data = c2.getData()) != null && (loufenModel2 = data.get(i)) != null) {
                MMShowDetailsActivity.a aVar = MMShowDetailsActivity.r0;
                Activity activity = ((com.niming.framework.base.BaseActivity) LouFengDetailActivity2.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity, loufenModel2);
            }
        }
    }

    /* compiled from: LouFengDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class e extends GridLayoutManager.b {
        e() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int a(int i) {
            List<LoufenModel2> data;
            com.niming.weipa.ui.publish.c.a c2 = LouFengDetailActivity2.this.c();
            return (c2 == null || (data = c2.getData()) == null || data.size() != 0) ? 1 : 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.d {
        f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) LouFengDetailActivity2.this).currentPage = 1;
            LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
            louFengDetailActivity2.a(louFengDetailActivity2.m(), LouFengDetailActivity2.this.d(), LouFengDetailActivity2.this.k());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class g implements com.scwang.smartrefresh.layout.c.b {
        g() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) LouFengDetailActivity2.this).currentPage++;
            LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
            louFengDetailActivity2.a(louFengDetailActivity2.m(), LouFengDetailActivity2.this.d(), LouFengDetailActivity2.this.k());
        }
    }

    /* compiled from: LouFengDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8593b;

        h(String str) {
            this.f8593b = str;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            LouFengDetailActivity2.this.setStatusComplete();
            LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
            louFengDetailActivity2.a(this.f8593b, louFengDetailActivity2.d(), LouFengDetailActivity2.this.k());
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ShopInfoModel parseObject = (ShopInfoModel) com.niming.framework.b.g.b(result.getData(), ShopInfoModel.class);
                LouFengDetailActivity2.this.a(parseObject);
                LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
                String dataStr = result.getDataStr("mm_citydata");
                Intrinsics.checkExpressionValueIsNotNull(dataStr, "result.getDataStr(\"mm_citydata\")");
                louFengDetailActivity2.d(dataStr);
                LouFengDetailActivity2 louFengDetailActivity22 = LouFengDetailActivity2.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                ShopInfoModel.TopMmInfoBean top_mm_info = parseObject.getTop_mm_info();
                Intrinsics.checkExpressionValueIsNotNull(top_mm_info, "parseObject.top_mm_info");
                louFengDetailActivity22.a(top_mm_info);
                LouFengDetailActivity2.this.d(parseObject);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: LouFengDetailActivity2.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {
        i() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) LouFengDetailActivity2.this.a(R.id.refreshLayout)).b();
            ((XRefreshLayout) LouFengDetailActivity2.this.a(R.id.refreshLayout)).g();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            com.niming.weipa.ui.publish.c.a c2;
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), LoufenModel2.class);
                if (((BaseActivity) LouFengDetailActivity2.this).currentPage == 1) {
                    com.niming.weipa.ui.publish.c.a c3 = LouFengDetailActivity2.this.c();
                    if (c3 != null) {
                        c3.clear();
                    }
                    if (a2.size() > 0 && (c2 = LouFengDetailActivity2.this.c()) != null) {
                        c2.replaceAll(a2);
                    }
                } else if (a2.size() > 0) {
                    com.niming.weipa.ui.publish.c.a c4 = LouFengDetailActivity2.this.c();
                    if (c4 != null) {
                        c4.addAll(a2);
                    }
                } else {
                    LouFengDetailActivity2 louFengDetailActivity2 = LouFengDetailActivity2.this;
                    ((BaseActivity) louFengDetailActivity2).currentPage--;
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    private final void f(String str) {
        g(str);
    }

    private final void n() {
        ((TextView) a(R.id.tvAddDiscuss)).setOnClickListener(this);
        ((ImageView) a(R.id.ivDiscussArrow)).setOnClickListener(this);
        a(R.id.viewHeartBg).setOnClickListener(this);
        a(R.id.viewEarnMoneyBg).setOnClickListener(this);
        ((ImageView) a(R.id.ivAdOne)).setOnClickListener(this);
        ((TipView) a(R.id.tvAddress)).setOnClickListener(this);
        ((TextView) a(R.id.tvDouyinGuide)).setOnClickListener(this);
        ((TextView) a(R.id.tvContactTa)).setOnClickListener(this);
    }

    private final void o() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.s0 = new com.niming.weipa.ui.publish.c.a(activity, false);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.s0);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.activity, 2);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(gridLayoutManager);
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(10.0f));
        fVar.d(false);
        fVar.b(false);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        gridLayoutManager.a(new e());
        com.niming.weipa.ui.publish.c.a aVar = this.s0;
        if (aVar != null) {
            aVar.setOnItemClickListener(new d());
        }
    }

    private final void p() {
        ((XRefreshLayout) a(R.id.refreshLayout)).h(false);
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new f());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new g());
    }

    private final void q() {
        ShareActivity.newInstance(this, new ShareViewModel.ShareText(getShareText()));
    }

    public View a(int i2) {
        if (this.x0 == null) {
            this.x0 = new HashMap();
        }
        View view = (View) this.x0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.x0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.x0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final com.niming.weipa.ui.publish.c.a c() {
        return this.s0;
    }

    @NotNull
    public final String d() {
        return this.t0;
    }

    public final void e(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.v0 = str;
    }

    public final int g() {
        return this.p0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activty_loufeng_detail2;
    }

    @Nullable
    public final ShopInfoModel h() {
        return this.o0;
    }

    @NotNull
    public final com.chad.library.adapter.base.a i() {
        return this.q0;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        com.blankj.utilcode.util.e.c(this.activity, false);
        String stringExtra = getIntent().getStringExtra("shop_code");
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(\"shop_code\")");
        this.v0 = stringExtra;
        NestedScrollView scrollView = (NestedScrollView) a(R.id.scrollView);
        Intrinsics.checkExpressionValueIsNotNull(scrollView, "scrollView");
        scrollView.setSmoothScrollingEnabled(false);
        setStatusLoading((NestedScrollView) a(R.id.scrollView));
        p();
        f(this.v0);
        n();
    }

    @Nullable
    public final f0 j() {
        return this.r0;
    }

    @NotNull
    public final String k() {
        return this.u0;
    }

    @NotNull
    public final String l() {
        return this.w0;
    }

    @NotNull
    public final String m() {
        return this.v0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, @Nullable Intent intent) {
        String str;
        String str2;
        String joinToString$default;
        super.onActivityResult(i2, i3, intent);
        if (i2 == ChooseLouFenAddressActivity.x0.a() && i3 == ChooseLouFenAddressActivity.x0.b()) {
            if (intent == null || (str = intent.getStringExtra("province")) == null) {
                str = "";
            }
            if (intent == null || (str2 = intent.getStringExtra("city")) == null) {
                str2 = "";
            }
            this.t0 = str2;
            this.u0 = str;
            if (Intrinsics.areEqual(str, "全部")) {
                this.u0 = "";
                this.t0 = "";
                ((TipView) a(R.id.tvAddress)).setTip("全部");
            } else {
                joinToString$default = CollectionsKt___CollectionsKt.joinToString$default(com.niming.weipa.utils.j.a(str, str2), "·", null, null, 0, null, null, 62, null);
                ((TipView) a(R.id.tvAddress)).setTip(joinToString$default);
            }
            LogUtils.b("province = " + str + "  city = " + str2);
            ((BaseActivity) this).currentPage = 1;
            a(this.v0, this.t0, this.u0);
        }
    }

    @Override // com.niming.weipa.utils.x, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        x.a.a(this, view);
    }

    @Override // com.niming.weipa.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        d(LouFengVideoView.u0.c());
    }

    @Override // com.niming.weipa.utils.x
    public void onLazyClick(@NotNull View v) {
        List<Ad2> ad;
        Ad2 ad2;
        String link;
        String str;
        List<Ad2> ad3;
        Ad2 ad22;
        ShopInfoModel.ShopInfoBean shop_info;
        ShopInfoModel.UserInfoBean user_info;
        ShopInfoModel.UserInfoBean user_info2;
        ShopInfoModel.UserInfoBean user_info3;
        ShopInfoModel.UserInfoBean user_info4;
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case com.wechat.zeroone_twenty_five_0125.R.id.backContainer /* 2131296378 */:
                finish();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivAdOne /* 2131296692 */:
                ShopInfoModel shopInfoModel = this.o0;
                if (shopInfoModel != null && (ad = shopInfoModel.getAd()) != null && (ad2 = ad.get(0)) != null && (link = ad2.getLink()) != null) {
                    Activity activity = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    ShopInfoModel shopInfoModel2 = this.o0;
                    if (shopInfoModel2 == null || (ad3 = shopInfoModel2.getAd()) == null || (ad22 = ad3.get(0)) == null || (str = ad22.getPosition()) == null) {
                        str = "";
                    }
                    com.niming.weipa.utils.b.a(activity, link, false, false, str, 8, (Object) null);
                    return;
                }
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivDiscussArrow /* 2131296721 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvAddDiscuss /* 2131297178 */:
                ShopInfoModel shopInfoModel3 = this.o0;
                if (shopInfoModel3 == null) {
                    Intrinsics.throwNpe();
                }
                ShopInfoModel.ShopInfoBean shop_info2 = shopInfoModel3.getShop_info();
                Intrinsics.checkExpressionValueIsNotNull(shop_info2, "data!!.shop_info");
                int id = shop_info2.getId();
                ShopInfoModel shopInfoModel4 = this.o0;
                if (shopInfoModel4 != null) {
                    int comment_count = shopInfoModel4.getComment_count();
                    DiscussZoneActivity.a aVar = DiscussZoneActivity.s0;
                    Activity activity2 = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                    aVar.a(activity2, String.valueOf(id), comment_count);
                    return;
                }
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivHeart /* 2131296734 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.viewHeartBg /* 2131297563 */:
                ShopInfoModel shopInfoModel5 = this.o0;
                if (shopInfoModel5 != null && (shop_info = shopInfoModel5.getShop_info()) != null) {
                    c(shop_info.getId());
                    return;
                }
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.signInHistory /* 2131297063 */:
            default:
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.tvAddress /* 2131297181 */:
                ChooseLouFenAddressActivity.a aVar2 = ChooseLouFenAddressActivity.x0;
                Activity activity3 = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                ChooseLouFenAddressActivity.a.a(aVar2, activity3, this.w0, false, false, 12, null);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.tvContactDetail /* 2131297214 */:
                VipDetailActivity4.a aVar3 = VipDetailActivity4.t0;
                Activity activity4 = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity4, "activity");
                aVar3.a(activity4);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.tvContactTa /* 2131297218 */:
                UserInfo2 userInfo2 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                String code = userInfo2.getCode();
                ShopInfoModel shopInfoModel6 = this.o0;
                String str2 = null;
                if (Intrinsics.areEqual(code, (shopInfoModel6 == null || (user_info4 = shopInfoModel6.getUser_info()) == null) ? null : user_info4.getCode())) {
                    ToastUtils.c("不能私信自己呢", new Object[0]);
                    return;
                }
                UserInfo2 userInfo22 = getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
                if (Intrinsics.areEqual(userInfo22.getIs_vip(), "y")) {
                    ChatMessageActivity.a aVar4 = ChatMessageActivity.x0;
                    Activity activity5 = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity5, "activity");
                    ShopInfoModel shopInfoModel7 = this.o0;
                    String code2 = (shopInfoModel7 == null || (user_info3 = shopInfoModel7.getUser_info()) == null) ? null : user_info3.getCode();
                    ShopInfoModel shopInfoModel8 = this.o0;
                    String nick = (shopInfoModel8 == null || (user_info2 = shopInfoModel8.getUser_info()) == null) ? null : user_info2.getNick();
                    ShopInfoModel shopInfoModel9 = this.o0;
                    if (!(shopInfoModel9 == null || (user_info = shopInfoModel9.getUser_info()) == null)) {
                        str2 = user_info.getAvatar();
                    }
                    aVar4.a(activity5, code2, nick, str2);
                    return;
                }
                v vVar = v.f9338a;
                Activity activity6 = this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity6, "activity");
                androidx.fragment.app.g supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
                vVar.a("会员用户才能发私信呢", activity6, supportFragmentManager);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.tvDouyinGuide /* 2131297249 */:
                com.niming.weipa.utils.b.f9284a.c(this.activity);
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.viewEarnMoneyBg /* 2131297559 */:
                q();
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        d(LouFengVideoView.u0.a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        d(LouFengVideoView.u0.b());
    }

    private final void g(String str) {
        com.niming.weipa.e.c b2 = com.niming.weipa.e.c.b();
        UserInfo2 userInfo2 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        String channel = userInfo2.getChannel();
        UserInfo2 userInfo22 = getUserInfo2();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        b2.d(channel, userInfo22.getIs_vip(), str, new h(str));
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.u0 = str;
    }

    public final void d(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.w0 = str;
    }

    private final void c(ShopInfoModel shopInfoModel) {
        RecyclerView rvDiscuss = (RecyclerView) a(R.id.rvDiscuss);
        Intrinsics.checkExpressionValueIsNotNull(rvDiscuss, "rvDiscuss");
        rvDiscuss.setAdapter(this.q0);
        RecyclerView rvDiscuss2 = (RecyclerView) a(R.id.rvDiscuss);
        Intrinsics.checkExpressionValueIsNotNull(rvDiscuss2, "rvDiscuss");
        rvDiscuss2.setLayoutManager(new LinearLayoutManager(this.activity));
        this.q0.a(CommentsDataBean.class, new com.niming.weipa.ui.focus_on.widget.g(), (i.f) null);
        if (shopInfoModel.getComments_data().isEmpty()) {
            RecyclerView rvDiscuss3 = (RecyclerView) a(R.id.rvDiscuss);
            Intrinsics.checkExpressionValueIsNotNull(rvDiscuss3, "rvDiscuss");
            rvDiscuss3.setVisibility(8);
            TextView tvNoDiscuss = (TextView) a(R.id.tvNoDiscuss);
            Intrinsics.checkExpressionValueIsNotNull(tvNoDiscuss, "tvNoDiscuss");
            tvNoDiscuss.setVisibility(0);
        } else {
            com.chad.library.adapter.base.a aVar = this.q0;
            List<CommentsDataBean> comments_data = shopInfoModel.getComments_data();
            Intrinsics.checkExpressionValueIsNotNull(comments_data, "data.comments_data");
            aVar.a((Collection) comments_data);
        }
        if (shopInfoModel.getComment_count() == 0) {
            TextView tvCommentZone = (TextView) a(R.id.tvCommentZone);
            Intrinsics.checkExpressionValueIsNotNull(tvCommentZone, "tvCommentZone");
            tvCommentZone.setText("评论区");
            return;
        }
        TextView tvCommentZone2 = (TextView) a(R.id.tvCommentZone);
        Intrinsics.checkExpressionValueIsNotNull(tvCommentZone2, "tvCommentZone");
        tvCommentZone2.setText("评论区(" + shopInfoModel.getComment_count() + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(int i2) {
        int i3;
        ShopInfoModel.TopMmInfoBean top_mm_info;
        ShopInfoModel shopInfoModel = this.o0;
        if (!TextUtils.isEmpty((shopInfoModel == null || (top_mm_info = shopInfoModel.getTop_mm_info()) == null) ? null : top_mm_info.getVideo())) {
            if (this.p0 == 0 && i2 == LouFengVideoView.u0.b()) {
                i3 = LouFengVideoView.u0.b();
            } else if (i2 == LouFengVideoView.u0.a()) {
                i3 = LouFengVideoView.u0.a();
            } else if (i2 == LouFengVideoView.u0.c()) {
                i3 = LouFengVideoView.u0.c();
            } else {
                i3 = LouFengVideoView.u0.a();
            }
            LogUtils.b("state = " + i3);
            com.niming.framework.b.d.b(new RefreshEvent(29, Integer.valueOf(i3)));
        }
    }

    public final void b(int i2) {
        this.p0 = i2;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.t0 = str;
    }

    private final void b(ShopInfoModel shopInfoModel) {
        TextView tvHeartNum = (TextView) a(R.id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        ShopInfoModel.ShopInfoBean shop_info = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info, "data.shop_info");
        tvHeartNum.setText(NumericFormatUtils.a(String.valueOf(shop_info.getLike_count())));
        boolean z = true;
        if (shopInfoModel.getIs_like() != 1) {
            z = false;
        }
        b(z);
        ((ImageView) a(R.id.ivHeart)).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        ImageView imageView = (ImageView) a(R.id.ivHeart);
        if (imageView == null) {
            Intrinsics.throwNpe();
        }
        imageView.setImageResource(z ? com.wechat.zeroone_twenty_five_0125.R.drawable.red_heart : com.wechat.zeroone_twenty_five_0125.R.drawable.icon_video_detail_heart);
    }

    public final void a(@Nullable ShopInfoModel shopInfoModel) {
        this.o0 = shopInfoModel;
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.q0 = aVar;
    }

    public final void a(@Nullable f0 f0Var) {
        this.r0 = f0Var;
    }

    public final void a(@Nullable com.niming.weipa.ui.publish.c.a aVar) {
        this.s0 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ShopInfoModel.TopMmInfoBean topMmInfoBean) {
        List<String> images = topMmInfoBean.getImages();
        if (!TextUtils.isEmpty(topMmInfoBean.getVideo())) {
            images.add(0, topMmInfoBean.getVideo());
        }
        ViewPager vpPhotoContainer = (ViewPager) a(R.id.vpPhotoContainer);
        Intrinsics.checkExpressionValueIsNotNull(vpPhotoContainer, "vpPhotoContainer");
        vpPhotoContainer.setOffscreenPageLimit(images.size());
        if (images != null) {
            r rVar = new r((ArrayList) images);
            rVar.a(false);
            ViewPager vpPhotoContainer2 = (ViewPager) a(R.id.vpPhotoContainer);
            Intrinsics.checkExpressionValueIsNotNull(vpPhotoContainer2, "vpPhotoContainer");
            vpPhotoContainer2.setAdapter(rVar);
            ((ViewPager) a(R.id.vpPhotoContainer)).a(new c(images));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<kotlin.String> /* = java.util.ArrayList<kotlin.String> */");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(ShopInfoModel shopInfoModel) {
        Activity activity = this.activity;
        ShopInfoModel.UserInfoBean user_info = shopInfoModel.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info, "data.user_info");
        com.niming.weipa.c.a.a(activity, user_info.getAvatar(), (ImageView) a(R.id.ivAvatar));
        TextView tvNickname = (TextView) a(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
        ShopInfoModel.UserInfoBean user_info2 = shopInfoModel.getUser_info();
        Intrinsics.checkExpressionValueIsNotNull(user_info2, "data.user_info");
        tvNickname.setText(user_info2.getNick());
        TextView tvDescribe = (TextView) a(R.id.tvDescribe);
        Intrinsics.checkExpressionValueIsNotNull(tvDescribe, "tvDescribe");
        ShopInfoModel.TopMmInfoBean top_mm_info = shopInfoModel.getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info, "data.top_mm_info");
        tvDescribe.setText(top_mm_info.getTitle());
        TextView tvPagerIndicator = (TextView) a(R.id.tvPagerIndicator);
        Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
        StringBuilder sb = new StringBuilder();
        sb.append("1/");
        ShopInfoModel.TopMmInfoBean top_mm_info2 = shopInfoModel.getTop_mm_info();
        Intrinsics.checkExpressionValueIsNotNull(top_mm_info2, "data.top_mm_info");
        sb.append(top_mm_info2.getImages().size());
        tvPagerIndicator.setText(sb.toString());
        b(shopInfoModel);
        c(shopInfoModel);
        ((FrameLayout) a(R.id.backContainer)).setOnClickListener(this);
        ShopInfoModel.ShopInfoBean shop_info = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info, "data.shop_info");
        String str = shop_info.getType() == 1 ? "官方认证经济人" : "官方认证女神";
        TextView tvPosition = (TextView) a(R.id.tvPosition);
        Intrinsics.checkExpressionValueIsNotNull(tvPosition, "tvPosition");
        tvPosition.setText(str);
        TextView tvDepositMoney = (TextView) a(R.id.tvDepositMoney);
        Intrinsics.checkExpressionValueIsNotNull(tvDepositMoney, "tvDepositMoney");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("已缴纳");
        ShopInfoModel.ShopInfoBean shop_info2 = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info2, "data.shop_info");
        sb2.append(shop_info2.getDeposit_money());
        sb2.append("保证金");
        tvDepositMoney.setText(sb2.toString());
        if (shopInfoModel.getIs_look_contact() == 0) {
            TextView tvContactDetail = (TextView) a(R.id.tvContactDetail);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetail, "tvContactDetail");
            tvContactDetail.setVisibility(0);
            ((TextView) a(R.id.tvContactDetail)).setOnClickListener(this);
            TextView tvContactDetailShow = (TextView) a(R.id.tvContactDetailShow);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetailShow, "tvContactDetailShow");
            tvContactDetailShow.setVisibility(8);
        } else {
            TextView tvContactDetail2 = (TextView) a(R.id.tvContactDetail);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetail2, "tvContactDetail");
            tvContactDetail2.setVisibility(8);
            TextView tvContactDetailShow2 = (TextView) a(R.id.tvContactDetailShow);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetailShow2, "tvContactDetailShow");
            tvContactDetailShow2.setVisibility(0);
            TextView tvContactDetailShow3 = (TextView) a(R.id.tvContactDetailShow);
            Intrinsics.checkExpressionValueIsNotNull(tvContactDetailShow3, "tvContactDetailShow");
            ShopInfoModel.ShopInfoBean shop_info3 = shopInfoModel.getShop_info();
            Intrinsics.checkExpressionValueIsNotNull(shop_info3, "data.shop_info");
            tvContactDetailShow3.setText(shop_info3.getContact());
        }
        TextView tvServiceDetail = (TextView) a(R.id.tvServiceDetail);
        Intrinsics.checkExpressionValueIsNotNull(tvServiceDetail, "tvServiceDetail");
        ShopInfoModel.ShopInfoBean shop_info4 = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info4, "data.shop_info");
        tvServiceDetail.setText(shop_info4.getServing_intro());
        if (shopInfoModel.getAd() == null || shopInfoModel.getAd().size() == 0) {
            ImageView ivAdOne = (ImageView) a(R.id.ivAdOne);
            Intrinsics.checkExpressionValueIsNotNull(ivAdOne, "ivAdOne");
            ivAdOne.setVisibility(8);
        } else {
            ImageView ivAdOne2 = (ImageView) a(R.id.ivAdOne);
            Intrinsics.checkExpressionValueIsNotNull(ivAdOne2, "ivAdOne");
            ivAdOne2.setVisibility(0);
            Activity activity2 = this.activity;
            Ad2 ad2 = shopInfoModel.getAd().get(0);
            Intrinsics.checkExpressionValueIsNotNull(ad2, "data.ad[0]");
            com.niming.weipa.c.a.e(activity2, ad2.getCover(), (ImageView) a(R.id.ivAdOne));
        }
        TextView tvTips = (TextView) a(R.id.tvTips);
        Intrinsics.checkExpressionValueIsNotNull(tvTips, "tvTips");
        tvTips.setText(v.f9338a.b());
        TextView tvMMNumAndLocation = (TextView) a(R.id.tvMMNumAndLocation);
        Intrinsics.checkExpressionValueIsNotNull(tvMMNumAndLocation, "tvMMNumAndLocation");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("MM");
        ShopInfoModel.ShopInfoBean shop_info5 = shopInfoModel.getShop_info();
        Intrinsics.checkExpressionValueIsNotNull(shop_info5, "data.shop_info");
        sb3.append(shop_info5.getMm_count());
        sb3.append("人·可提供以下地区的服务");
        tvMMNumAndLocation.setText(sb3.toString());
        ((TipView) a(R.id.tvAddress)).setTip("全国");
        o();
    }

    private final void c(int i2) {
        com.niming.weipa.e.c.b().O(i2, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3) {
        com.niming.weipa.e.c.b().a(str, str2, str3, ((BaseActivity) this).currentPage, new i());
    }
}
