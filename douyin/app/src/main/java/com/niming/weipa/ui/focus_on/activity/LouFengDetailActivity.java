package com.niming.weipa.ui.focus_on.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.m;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LouFengDetailModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.ui.focus_on.adapter.r;
import com.niming.weipa.ui.focus_on.s;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.utils.x;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0016J(\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00162\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0018j\b\u0012\u0004\u0012\u00020\u0016`\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\u0012\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u000fH\u0002J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010$\u001a\u00020\u000fH\u0002J\u0016\u0010%\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0011J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000bH\u0002J\u0010\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u0011H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/niming/weipa/ui/focus_on/activity/LouFengDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "data", "Lcom/niming/weipa/model/LouFengDetailModel;", "getData", "()Lcom/niming/weipa/model/LouFengDetailModel;", "setData", "(Lcom/niming/weipa/model/LouFengDetailModel;)V", "isBuyedVideo", "", "lastShowFragment", "Landroidx/fragment/app/Fragment;", "floorInfo", "", "id", "", "floorLike", "videoId", "getViewRes", "initPhotoViewPager", "", "dataList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "initServiceViewPager", "initTab", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onLazyClick", "v", "Landroid/view/View;", "redenUnlockUI", "renderUI", FirebaseAnalytics.a.s, "showServiceContent", FirebaseAnalytics.b.Y, "showUnLockUI", "lock", "updateLikeUI", "isLike", "videoBuy", "video_id", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class LouFengDetailActivity extends BaseActivity implements x {
    public static final a s0 = new a(null);
    @Nullable
    private LouFengDetailModel o0;
    private Fragment p0;
    private boolean q0;
    private HashMap r0;

    /* compiled from: LouFengDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, LouFengDetailActivity.class);
            intent.putExtra("loufengId", i);
            context.startActivity(intent);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: LouFengDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                LouFengDetailModel parseObject = (LouFengDetailModel) com.niming.framework.b.g.b(result.getData(), LouFengDetailModel.class);
                LouFengDetailActivity.this.a(parseObject);
                LouFengDetailActivity louFengDetailActivity = LouFengDetailActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                String valueOf = String.valueOf(parseObject.getId());
                List<String> images = parseObject.getImages();
                if (images != null) {
                    louFengDetailActivity.a(valueOf, (ArrayList) images);
                    LouFengDetailActivity.this.c(parseObject);
                    LouFengDetailActivity.this.b(parseObject);
                    LouFengDetailActivity.this.a(parseObject, 0);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<kotlin.String> /* = java.util.ArrayList<kotlin.String> */");
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: LouFengDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            int i = 0;
            if (result.isOk()) {
                Integer like = Integer.valueOf(result.getDataStr("is_like"));
                boolean z = like != null && like.intValue() == 1;
                LouFengDetailModel c2 = LouFengDetailActivity.this.c();
                if (c2 != null) {
                    Intrinsics.checkExpressionValueIsNotNull(like, "like");
                    c2.setIs_like(like.intValue());
                }
                if (like != null && like.intValue() == 1) {
                    LouFengDetailModel c3 = LouFengDetailActivity.this.c();
                    if (c3 == null) {
                        Intrinsics.throwNpe();
                    }
                    LouFengDetailModel c4 = LouFengDetailActivity.this.c();
                    if (c4 == null) {
                        Intrinsics.throwNpe();
                    }
                    c3.setLike_count(c4.getLike_count() + 1);
                } else {
                    LouFengDetailModel c5 = LouFengDetailActivity.this.c();
                    if (c5 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (c5.getLike_count() - 1 >= 0) {
                        LouFengDetailModel c6 = LouFengDetailActivity.this.c();
                        if (c6 == null) {
                            Intrinsics.throwNpe();
                        }
                        i = c6.getLike_count() - 1;
                    }
                    LouFengDetailModel c7 = LouFengDetailActivity.this.c();
                    if (c7 == null) {
                        Intrinsics.throwNpe();
                    }
                    c7.setLike_count(i);
                }
                TextView textView = (TextView) LouFengDetailActivity.this.a(R.id.tvHeartNum);
                if (textView == null) {
                    Intrinsics.throwNpe();
                }
                StringBuilder sb = new StringBuilder();
                LouFengDetailModel c8 = LouFengDetailActivity.this.c();
                sb.append(String.valueOf(c8 != null ? Integer.valueOf(c8.getLike_count()) : null));
                sb.append("");
                textView.setText(sb.toString());
                LouFengDetailActivity.this.c(z);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: LouFengDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements ViewPager.h {
        d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            List<String> images;
            TextView tvPagerIndicator = (TextView) LouFengDetailActivity.this.a(R.id.tvPagerIndicator);
            Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
            StringBuilder sb = new StringBuilder();
            sb.append(i + 1);
            sb.append('/');
            LouFengDetailModel c2 = LouFengDetailActivity.this.c();
            sb.append((c2 == null || (images = c2.getImages()) == null) ? null : Integer.valueOf(images.size()));
            tvPagerIndicator.setText(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LouFengDetailModel c2 = LouFengDetailActivity.this.c();
            if (c2 != null) {
                LouFengDetailActivity.this.a(c2, 0);
                View textBottom1 = LouFengDetailActivity.this.a(R.id.textBottom1);
                Intrinsics.checkExpressionValueIsNotNull(textBottom1, "textBottom1");
                textBottom1.setVisibility(0);
                View textBottom2 = LouFengDetailActivity.this.a(R.id.textBottom2);
                Intrinsics.checkExpressionValueIsNotNull(textBottom2, "textBottom2");
                textBottom2.setVisibility(4);
                TextView tvService = (TextView) LouFengDetailActivity.this.a(R.id.tvService);
                Intrinsics.checkExpressionValueIsNotNull(tvService, "tvService");
                tvService.setEnabled(false);
                TextView tvEnvironment = (TextView) LouFengDetailActivity.this.a(R.id.tvEnvironment);
                Intrinsics.checkExpressionValueIsNotNull(tvEnvironment, "tvEnvironment");
                tvEnvironment.setEnabled(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LouFengDetailModel c2 = LouFengDetailActivity.this.c();
            if (c2 != null) {
                LouFengDetailActivity.this.a(c2, 1);
                View textBottom1 = LouFengDetailActivity.this.a(R.id.textBottom1);
                Intrinsics.checkExpressionValueIsNotNull(textBottom1, "textBottom1");
                textBottom1.setVisibility(4);
                View textBottom2 = LouFengDetailActivity.this.a(R.id.textBottom2);
                Intrinsics.checkExpressionValueIsNotNull(textBottom2, "textBottom2");
                textBottom2.setVisibility(0);
                TextView tvService = (TextView) LouFengDetailActivity.this.a(R.id.tvService);
                Intrinsics.checkExpressionValueIsNotNull(tvService, "tvService");
                tvService.setEnabled(true);
                TextView tvEnvironment = (TextView) LouFengDetailActivity.this.a(R.id.tvEnvironment);
                Intrinsics.checkExpressionValueIsNotNull(tvEnvironment, "tvEnvironment");
                tvEnvironment.setEnabled(false);
            }
        }
    }

    /* compiled from: LouFengDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g implements VideoTipsDialogFragment.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Integer f8588b;

        g(Integer num) {
            this.f8588b = num;
        }

        @Override // com.niming.weipa.widget.VideoTipsDialogFragment.b
        public void a() {
            Integer num = this.f8588b;
            if (num != null && num.intValue() == 1) {
                VipDetailActivity4.a aVar = VipDetailActivity4.t0;
                Activity activity = ((com.niming.framework.base.BaseActivity) LouFengDetailActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.a(activity);
            } else if (num != null && num.intValue() == 2) {
                DiamondDetailActivity.a aVar2 = DiamondDetailActivity.r0;
                Activity activity2 = ((com.niming.framework.base.BaseActivity) LouFengDetailActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                aVar2.a(activity2);
            }
        }
    }

    /* compiled from: LouFengDetailActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends com.niming.weipa.e.a {
        h() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String dataStr = result.getDataStr("u");
                LouFengDetailModel c2 = LouFengDetailActivity.this.c();
                if (c2 != null) {
                    c2.setContact(dataStr);
                }
                UserInfo2 userInfo2 = LouFengDetailActivity.this.getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                int coins = userInfo2.getCoins();
                LouFengDetailModel c3 = LouFengDetailActivity.this.c();
                Integer valueOf = c3 != null ? Integer.valueOf(c3.getCoins()) : null;
                if (valueOf == null) {
                    Intrinsics.throwNpe();
                }
                userInfo2.setCoins(coins - valueOf.intValue());
                com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.e, userInfo2);
                com.niming.framework.b.d.b(new RefreshEvent(26));
                LouFengDetailActivity.this.b(true);
                ToastUtils.c("心动不如行动", new Object[0]);
            }
            LouFengDetailActivity.this.hideLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(LouFengDetailModel louFengDetailModel) {
    }

    private final void d() {
        View textBottom1 = a(R.id.textBottom1);
        Intrinsics.checkExpressionValueIsNotNull(textBottom1, "textBottom1");
        textBottom1.setVisibility(0);
        View textBottom2 = a(R.id.textBottom2);
        Intrinsics.checkExpressionValueIsNotNull(textBottom2, "textBottom2");
        textBottom2.setVisibility(4);
        TextView tvService = (TextView) a(R.id.tvService);
        Intrinsics.checkExpressionValueIsNotNull(tvService, "tvService");
        tvService.setEnabled(false);
        TextView tvEnvironment = (TextView) a(R.id.tvEnvironment);
        Intrinsics.checkExpressionValueIsNotNull(tvEnvironment, "tvEnvironment");
        tvEnvironment.setEnabled(true);
        ((TextView) a(R.id.tvService)).setOnClickListener(new e());
        ((TextView) a(R.id.tvEnvironment)).setOnClickListener(new f());
    }

    private final void g() {
        String str;
        LouFengDetailModel louFengDetailModel = this.o0;
        if (louFengDetailModel == null || louFengDetailModel.getIs_look_contact() != 1) {
            LouFengDetailModel louFengDetailModel2 = this.o0;
            if (louFengDetailModel2 != null) {
                Integer valueOf = louFengDetailModel2 != null ? Integer.valueOf(louFengDetailModel2.getPaytype()) : null;
                if (valueOf != null && valueOf.intValue() == 1) {
                    VipDetailActivity4.a aVar = VipDetailActivity4.t0;
                    Activity activity = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.a(activity);
                    return;
                }
                String str2 = "";
                if (valueOf != null && valueOf.intValue() == 2) {
                    UserInfo2 userInfo2 = getUserInfo2();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                    int coins = userInfo2.getCoins();
                    LouFengDetailModel louFengDetailModel3 = this.o0;
                    if (louFengDetailModel3 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (coins >= louFengDetailModel3.getCoins()) {
                        LouFengDetailModel louFengDetailModel4 = this.o0;
                        if (louFengDetailModel4 == null) {
                            Intrinsics.throwNpe();
                        }
                        d(louFengDetailModel4.getId());
                        return;
                    }
                    str2 = "鑽石不足，前去充值";
                    str = "充值鉆石";
                } else {
                    str = str2;
                }
                VideoTipsDialogFragment a2 = VideoTipsDialogFragment.w0.a(str2, str);
                a2.show(getSupportFragmentManager(), "VideoTipsDialogFragment");
                a2.b(new g(valueOf));
                return;
            }
            return;
        }
        ToastUtils.c("心动不如行动", new Object[0]);
    }

    private final void h() {
        ShareActivity.newInstance(this, new ShareViewModel.ShareText(getShareText()));
    }

    public View a(int i) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.r0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final LouFengDetailModel c() {
        return this.o0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activty_loufeng_detail;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        com.blankj.utilcode.util.e.c(this.activity, false);
        int intExtra = getIntent().getIntExtra("loufengId", -1);
        d();
        b(intExtra);
    }

    @Override // com.niming.weipa.utils.x, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        x.a.a(this, view);
    }

    @Override // com.niming.weipa.utils.x
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case com.wechat.zeroone_twenty_five_0125.R.id.backContainer /* 2131296378 */:
                finish();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivHeart /* 2131296734 */:
                LouFengDetailModel louFengDetailModel = this.o0;
                if (louFengDetailModel != null) {
                    c(louFengDetailModel.getId());
                    return;
                }
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.ivIconZhuan /* 2131296739 */:
            case com.wechat.zeroone_twenty_five_0125.R.id.tvZhuanHuiYuan /* 2131297448 */:
                h();
                return;
            case com.wechat.zeroone_twenty_five_0125.R.id.llUnlockContainer /* 2131296877 */:
                g();
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(LouFengDetailModel louFengDetailModel) {
        Iterator<T> it;
        TextView tvDescribe = (TextView) a(R.id.tvDescribe);
        Intrinsics.checkExpressionValueIsNotNull(tvDescribe, "tvDescribe");
        tvDescribe.setText(louFengDetailModel.getTitle());
        TextView tvPagerIndicator = (TextView) a(R.id.tvPagerIndicator);
        Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
        tvPagerIndicator.setText("1/" + louFengDetailModel.getImages().size());
        List<String> serving_money = louFengDetailModel.getServing_money();
        Intrinsics.checkExpressionValueIsNotNull(serving_money, "data.serving_money");
        String str = "";
        while (serving_money.iterator().hasNext()) {
            str = str + ((String) it.next()) + " ";
        }
        TextView tvAddress = (TextView) a(R.id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        StringBuilder sb = new StringBuilder();
        sb.append("价格: ");
        if (louFengDetailModel.getServing_money().isEmpty()) {
            str = "暂无";
        }
        sb.append(str);
        tvAddress.setText(sb.toString());
        TextView tvHeartNum = (TextView) a(R.id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        tvHeartNum.setText(String.valueOf(louFengDetailModel.getLike_count()));
        boolean z = false;
        b(louFengDetailModel.getIs_look_contact() == 1);
        if (louFengDetailModel.getIs_like() == 1) {
            z = true;
        }
        c(z);
        ((ImageView) a(R.id.ivHeart)).setOnClickListener(this);
        ((TextView) a(R.id.tvZhuanHuiYuan)).setOnClickListener(this);
        ((ImageView) a(R.id.ivIconZhuan)).setOnClickListener(this);
        ((LinearLayout) a(R.id.llUnlockContainer)).setOnClickListener(this);
        ((FrameLayout) a(R.id.backContainer)).setOnClickListener(this);
    }

    private final void b(int i) {
        com.niming.weipa.e.c.b().d(i, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        this.q0 = z;
        Integer num = null;
        String str = null;
        if (z) {
            TextView textView = (TextView) a(R.id.tvUnlock);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            LouFengDetailModel louFengDetailModel = this.o0;
            if (louFengDetailModel != null) {
                str = louFengDetailModel.getContact();
            }
            textView.setText(str);
            TextView textView2 = (TextView) a(R.id.tvDiamondNum);
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setVisibility(8);
            ImageView imageView = (ImageView) a(R.id.ivDiamondIcon);
            if (imageView == null) {
                Intrinsics.throwNpe();
            }
            imageView.setVisibility(8);
            return;
        }
        LouFengDetailModel louFengDetailModel2 = this.o0;
        if (louFengDetailModel2 == null || louFengDetailModel2.getPaytype() != 1) {
            LouFengDetailModel louFengDetailModel3 = this.o0;
            if (louFengDetailModel3 != null && louFengDetailModel3.getPaytype() == 2) {
                TextView textView3 = (TextView) a(R.id.tvUnlock);
                if (textView3 == null) {
                    Intrinsics.throwNpe();
                }
                textView3.setText("解鎖,获取联系方式");
                TextView tvDiamondNum = (TextView) a(R.id.tvDiamondNum);
                Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
                LouFengDetailModel louFengDetailModel4 = this.o0;
                if (louFengDetailModel4 != null) {
                    num = Integer.valueOf(louFengDetailModel4.getCoins());
                }
                tvDiamondNum.setText(String.valueOf(num));
                TextView textView4 = (TextView) a(R.id.tvDiamondNum);
                if (textView4 == null) {
                    Intrinsics.throwNpe();
                }
                textView4.setVisibility(0);
                ImageView imageView2 = (ImageView) a(R.id.ivDiamondIcon);
                if (imageView2 == null) {
                    Intrinsics.throwNpe();
                }
                imageView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView5 = (TextView) a(R.id.tvUnlock);
        if (textView5 == null) {
            Intrinsics.throwNpe();
        }
        textView5.setText("開通會員，获取联系方式");
        TextView textView6 = (TextView) a(R.id.tvDiamondNum);
        if (textView6 == null) {
            Intrinsics.throwNpe();
        }
        textView6.setVisibility(8);
        ImageView imageView3 = (ImageView) a(R.id.ivDiamondIcon);
        if (imageView3 == null) {
            Intrinsics.throwNpe();
        }
        imageView3.setVisibility(8);
    }

    public final void a(@Nullable LouFengDetailModel louFengDetailModel) {
        this.o0 = louFengDetailModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, ArrayList<String> arrayList) {
        ViewPager vpPhotoContainer = (ViewPager) a(R.id.vpPhotoContainer);
        Intrinsics.checkExpressionValueIsNotNull(vpPhotoContainer, "vpPhotoContainer");
        vpPhotoContainer.setAdapter(new r(arrayList));
        ((ViewPager) a(R.id.vpPhotoContainer)).a(new d());
    }

    private final void d(int i) {
        showLoading();
        com.niming.weipa.e.c.b().c(i, new h());
    }

    public final void a(@NotNull LouFengDetailModel data, int i) {
        Fragment fragment;
        Intrinsics.checkParameterIsNotNull(data, "data");
        androidx.fragment.app.g supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        m a2 = supportFragmentManager.a();
        Intrinsics.checkExpressionValueIsNotNull(a2, "fm.beginTransaction()");
        if (i == 0) {
            fragment = supportFragmentManager.a("LouFengDetailServiceFragment");
            if (fragment == null) {
                fragment = s.F0.a(data);
                a2.a(com.wechat.zeroone_twenty_five_0125.R.id.contentContainer, fragment, "LouFengDetailServiceFragment");
            } else {
                a2.f(fragment);
            }
        } else if (i != 1) {
            fragment = null;
        } else {
            fragment = supportFragmentManager.a("LouFengDetailEnvironmentFragment");
            if (fragment == null) {
                fragment = com.niming.weipa.ui.focus_on.r.F0.a(data);
                a2.a(com.wechat.zeroone_twenty_five_0125.R.id.contentContainer, fragment, "LouFengDetailEnvironmentFragment");
            } else {
                a2.f(fragment);
            }
        }
        Fragment fragment2 = this.p0;
        if (fragment2 != null) {
            if (fragment2 == null) {
                Intrinsics.throwNpe();
            }
            a2.c(fragment2);
        }
        this.p0 = fragment;
        a2.g();
    }

    private final void c(int i) {
        com.niming.weipa.e.c.b().e(i, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(boolean z) {
        ImageView imageView = (ImageView) a(R.id.ivHeart);
        if (imageView == null) {
            Intrinsics.throwNpe();
        }
        imageView.setImageResource(z ? com.wechat.zeroone_twenty_five_0125.R.drawable.home_praise_icon : com.wechat.zeroone_twenty_five_0125.R.drawable.icon_video_detail_heart);
    }
}
