package com.niming.weipa.p298ui.focus_on.activity;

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
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.EventUtils;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.LouFengDetailModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.LouFengDetailEnvironmentFragment;
import com.niming.weipa.p298ui.focus_on.LouFengDetailServiceFragment;
import com.niming.weipa.p298ui.focus_on.adapter.LouFengDetailAdapter;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.OnLazyClickListener;
import com.niming.weipa.widget.VideoTipsDialogFragment;
import com.wechat.gogogo_0423.R;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0016J(\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00162\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0018j\b\u0012\u0004\u0012\u00020\u0016`\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u001b\u001a\u00020\u000fH\u0002J\u0012\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u000fH\u0002J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010$\u001a\u00020\u000fH\u0002J\u0016\u0010%\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0011J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000bH\u0002J\u0010\u0010)\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000bH\u0002J\u0010\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u0011H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/LouFengDetailActivity;", "Lcom/niming/weipa/base/BaseActivity;", "Lcom/niming/weipa/utils/OnLazyClickListener;", "()V", "data", "Lcom/niming/weipa/model/LouFengDetailModel;", "getData", "()Lcom/niming/weipa/model/LouFengDetailModel;", "setData", "(Lcom/niming/weipa/model/LouFengDetailModel;)V", "isBuyedVideo", "", "lastShowFragment", "Landroidx/fragment/app/Fragment;", "floorInfo", "", "id", "", "floorLike", "videoId", "getViewRes", "initPhotoViewPager", "", "dataList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "initServiceViewPager", "initTab", "initView", "savedInstanceState", "Landroid/os/Bundle;", "onLazyClick", "v", "Landroid/view/View;", "redenUnlockUI", "renderUI", FirebaseAnalytics.C4374a.f24905s, "showServiceContent", FirebaseAnalytics.C4375b.f24937Y, "showUnLockUI", "lock", "updateLikeUI", "isLike", "videoBuy", "video_id", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity */
/* loaded from: classes2.dex */
public final class LouFengDetailActivity extends BaseActivity implements OnLazyClickListener {

    /* renamed from: a */
    public static final C5519a f29955a = new C5519a(null);
    @Nullable

    /* renamed from: b */
    private LouFengDetailModel f29956b;

    /* renamed from: c */
    private Fragment f29957c;

    /* renamed from: d */
    private boolean f29958d;

    /* renamed from: e */
    private HashMap f29959e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m10344b(LouFengDetailModel louFengDetailModel) {
    }

    /* renamed from: a */
    public View m10356a(int i) {
        if (this.f29959e == null) {
            this.f29959e = new HashMap();
        }
        View view = (View) this.f29959e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29959e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m10346b() {
        HashMap hashMap = this.f29959e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activty_loufeng_detail;
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        OnLazyClickListener.C6567a.m6403a(this, view);
    }

    @Nullable
    /* renamed from: a */
    public final LouFengDetailModel m10357a() {
        return this.f29956b;
    }

    /* renamed from: a */
    public final void m10355a(@Nullable LouFengDetailModel louFengDetailModel) {
        this.f29956b = louFengDetailModel;
    }

    /* compiled from: LouFengDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/LouFengDetailActivity$Companion;", "", "()V", "startIntent", "", "context", "Landroid/content/Context;", "id", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5519a {
        private C5519a() {
        }

        public /* synthetic */ C5519a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10334a(@NotNull Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent(context, LouFengDetailActivity.class);
            intent.putExtra("loufengId", i);
            context.startActivity(intent);
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        setTranslucentBar();
        BarUtils.m29529b(this.activity, false);
        int intExtra = getIntent().getIntExtra("loufengId", -1);
        m10340c();
        m10345b(intExtra);
    }

    /* compiled from: LouFengDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity$initPhotoViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5522d implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C5522d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            List<String> images;
            TextView tvPagerIndicator = (TextView) LouFengDetailActivity.this.m10356a(C5205R.C5207id.tvPagerIndicator);
            Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
            StringBuilder sb = new StringBuilder();
            sb.append(i + 1);
            sb.append('/');
            LouFengDetailModel a = LouFengDetailActivity.this.m10357a();
            sb.append((a == null || (images = a.getImages()) == null) ? null : Integer.valueOf(images.size()));
            tvPagerIndicator.setText(sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10348a(String str, ArrayList<String> arrayList) {
        ViewPager vpPhotoContainer = (ViewPager) m10356a(C5205R.C5207id.vpPhotoContainer);
        Intrinsics.checkExpressionValueIsNotNull(vpPhotoContainer, "vpPhotoContainer");
        vpPhotoContainer.setAdapter(new LouFengDetailAdapter(arrayList));
        ((ViewPager) m10356a(C5205R.C5207id.vpPhotoContainer)).m35130a(new C5522d());
    }

    /* renamed from: c */
    private final void m10340c() {
        View textBottom1 = m10356a(C5205R.C5207id.textBottom1);
        Intrinsics.checkExpressionValueIsNotNull(textBottom1, "textBottom1");
        textBottom1.setVisibility(0);
        View textBottom2 = m10356a(C5205R.C5207id.textBottom2);
        Intrinsics.checkExpressionValueIsNotNull(textBottom2, "textBottom2");
        textBottom2.setVisibility(4);
        TextView tvService = (TextView) m10356a(C5205R.C5207id.tvService);
        Intrinsics.checkExpressionValueIsNotNull(tvService, "tvService");
        tvService.setEnabled(false);
        TextView tvEnvironment = (TextView) m10356a(C5205R.C5207id.tvEnvironment);
        Intrinsics.checkExpressionValueIsNotNull(tvEnvironment, "tvEnvironment");
        tvEnvironment.setEnabled(true);
        ((TextView) m10356a(C5205R.C5207id.tvService)).setOnClickListener(new View$OnClickListenerC5523e());
        ((TextView) m10356a(C5205R.C5207id.tvEnvironment)).setOnClickListener(new View$OnClickListenerC5524f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity$e */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5523e implements View.OnClickListener {
        View$OnClickListenerC5523e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LouFengDetailModel a = LouFengDetailActivity.this.m10357a();
            if (a != null) {
                LouFengDetailActivity.this.m10354a(a, 0);
                View textBottom1 = LouFengDetailActivity.this.m10356a(C5205R.C5207id.textBottom1);
                Intrinsics.checkExpressionValueIsNotNull(textBottom1, "textBottom1");
                textBottom1.setVisibility(0);
                View textBottom2 = LouFengDetailActivity.this.m10356a(C5205R.C5207id.textBottom2);
                Intrinsics.checkExpressionValueIsNotNull(textBottom2, "textBottom2");
                textBottom2.setVisibility(4);
                TextView tvService = (TextView) LouFengDetailActivity.this.m10356a(C5205R.C5207id.tvService);
                Intrinsics.checkExpressionValueIsNotNull(tvService, "tvService");
                tvService.setEnabled(false);
                TextView tvEnvironment = (TextView) LouFengDetailActivity.this.m10356a(C5205R.C5207id.tvEnvironment);
                Intrinsics.checkExpressionValueIsNotNull(tvEnvironment, "tvEnvironment");
                tvEnvironment.setEnabled(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity$f */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5524f implements View.OnClickListener {
        View$OnClickListenerC5524f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LouFengDetailModel a = LouFengDetailActivity.this.m10357a();
            if (a != null) {
                LouFengDetailActivity.this.m10354a(a, 1);
                View textBottom1 = LouFengDetailActivity.this.m10356a(C5205R.C5207id.textBottom1);
                Intrinsics.checkExpressionValueIsNotNull(textBottom1, "textBottom1");
                textBottom1.setVisibility(4);
                View textBottom2 = LouFengDetailActivity.this.m10356a(C5205R.C5207id.textBottom2);
                Intrinsics.checkExpressionValueIsNotNull(textBottom2, "textBottom2");
                textBottom2.setVisibility(0);
                TextView tvService = (TextView) LouFengDetailActivity.this.m10356a(C5205R.C5207id.tvService);
                Intrinsics.checkExpressionValueIsNotNull(tvService, "tvService");
                tvService.setEnabled(true);
                TextView tvEnvironment = (TextView) LouFengDetailActivity.this.m10356a(C5205R.C5207id.tvEnvironment);
                Intrinsics.checkExpressionValueIsNotNull(tvEnvironment, "tvEnvironment");
                tvEnvironment.setEnabled(false);
            }
        }
    }

    /* renamed from: a */
    public final void m10354a(@NotNull LouFengDetailModel data, int i) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        FragmentTransaction a = supportFragmentManager.mo37677a();
        Intrinsics.checkExpressionValueIsNotNull(a, "fm.beginTransaction()");
        LouFengDetailServiceFragment sVar = null;
        switch (i) {
            case 0:
                sVar = supportFragmentManager.mo37644a("LouFengDetailServiceFragment");
                if (sVar != null) {
                    a.mo37513c(sVar);
                    break;
                } else {
                    sVar = LouFengDetailServiceFragment.f30264l.m9768a(data);
                    a.m37528a(R.id.contentContainer, sVar, "LouFengDetailServiceFragment");
                    break;
                }
            case 1:
                sVar = supportFragmentManager.mo37644a("LouFengDetailEnvironmentFragment");
                if (sVar != null) {
                    a.mo37513c(sVar);
                    break;
                } else {
                    sVar = LouFengDetailEnvironmentFragment.f30259l.m9779a(data);
                    a.m37528a(R.id.contentContainer, sVar, "LouFengDetailEnvironmentFragment");
                    break;
                }
        }
        Fragment fragment = this.f29957c;
        if (fragment != null) {
            if (fragment == null) {
                Intrinsics.throwNpe();
            }
            a.mo37516b(fragment);
        }
        this.f29957c = sVar;
        a.mo37503h();
    }

    /* compiled from: LouFengDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity$floorInfo$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5520b extends AbsHttpCallback {
        C5520b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                LouFengDetailModel parseObject = (LouFengDetailModel) JSONUtil.m12169a(result.getData(), LouFengDetailModel.class);
                LouFengDetailActivity.this.m10355a(parseObject);
                LouFengDetailActivity louFengDetailActivity = LouFengDetailActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(parseObject, "parseObject");
                String valueOf = String.valueOf(parseObject.getId());
                List<String> images = parseObject.getImages();
                if (images != null) {
                    louFengDetailActivity.m10348a(valueOf, (ArrayList) images);
                    LouFengDetailActivity.this.m10338c(parseObject);
                    LouFengDetailActivity.this.m10344b(parseObject);
                    LouFengDetailActivity.this.m10354a(parseObject, 0);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<kotlin.String> /* = java.util.ArrayList<kotlin.String> */");
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: b */
    private final void m10345b(int i) {
        HttpHelper2.m11293a().m11145z(i, new C5520b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final void m10338c(LouFengDetailModel louFengDetailModel) {
        Iterator<T> it;
        TextView tvDescribe = (TextView) m10356a(C5205R.C5207id.tvDescribe);
        Intrinsics.checkExpressionValueIsNotNull(tvDescribe, "tvDescribe");
        tvDescribe.setText(louFengDetailModel.getTitle());
        TextView tvPagerIndicator = (TextView) m10356a(C5205R.C5207id.tvPagerIndicator);
        Intrinsics.checkExpressionValueIsNotNull(tvPagerIndicator, "tvPagerIndicator");
        tvPagerIndicator.setText("1/" + louFengDetailModel.getImages().size());
        String str = "";
        List<String> serving_money = louFengDetailModel.getServing_money();
        Intrinsics.checkExpressionValueIsNotNull(serving_money, "data.serving_money");
        while (serving_money.iterator().hasNext()) {
            str = str + ((String) it.next()) + " ";
        }
        TextView tvAddress = (TextView) m10356a(C5205R.C5207id.tvAddress);
        Intrinsics.checkExpressionValueIsNotNull(tvAddress, "tvAddress");
        StringBuilder sb = new StringBuilder();
        sb.append("价格: ");
        if (louFengDetailModel.getServing_money().isEmpty()) {
            str = "暂无";
        }
        sb.append(str);
        tvAddress.setText(sb.toString());
        TextView tvHeartNum = (TextView) m10356a(C5205R.C5207id.tvHeartNum);
        Intrinsics.checkExpressionValueIsNotNull(tvHeartNum, "tvHeartNum");
        tvHeartNum.setText(String.valueOf(louFengDetailModel.getLike_count()));
        boolean z = false;
        m10341b(louFengDetailModel.getIs_look_contact() == 1);
        if (louFengDetailModel.getIs_like() == 1) {
            z = true;
        }
        m10347a(z);
        LouFengDetailActivity louFengDetailActivity = this;
        ((ImageView) m10356a(C5205R.C5207id.ivHeart)).setOnClickListener(louFengDetailActivity);
        ((TextView) m10356a(C5205R.C5207id.tvZhuanHuiYuan)).setOnClickListener(louFengDetailActivity);
        ((ImageView) m10356a(C5205R.C5207id.ivIconZhuan)).setOnClickListener(louFengDetailActivity);
        ((LinearLayout) m10356a(C5205R.C5207id.llUnlockContainer)).setOnClickListener(louFengDetailActivity);
        ((FrameLayout) m10356a(C5205R.C5207id.backContainer)).setOnClickListener(louFengDetailActivity);
    }

    /* renamed from: d */
    private final void m10337d() {
        ShareActivity.newInstance(this, new ShareViewModel.ShareText(getShareText()));
    }

    /* compiled from: LouFengDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity$floorLike$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5521c extends AbsHttpCallback {
        C5521c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            int i = 0;
            if (result.isOk()) {
                Integer like = Integer.valueOf(result.getDataStr("is_like"));
                boolean z = like != null && like.intValue() == 1;
                LouFengDetailModel a = LouFengDetailActivity.this.m10357a();
                if (a != null) {
                    Intrinsics.checkExpressionValueIsNotNull(like, "like");
                    a.setIs_like(like.intValue());
                }
                if (like != null && like.intValue() == 1) {
                    LouFengDetailModel a2 = LouFengDetailActivity.this.m10357a();
                    if (a2 == null) {
                        Intrinsics.throwNpe();
                    }
                    LouFengDetailModel a3 = LouFengDetailActivity.this.m10357a();
                    if (a3 == null) {
                        Intrinsics.throwNpe();
                    }
                    a2.setLike_count(a3.getLike_count() + 1);
                } else {
                    LouFengDetailModel a4 = LouFengDetailActivity.this.m10357a();
                    if (a4 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (a4.getLike_count() - 1 >= 0) {
                        LouFengDetailModel a5 = LouFengDetailActivity.this.m10357a();
                        if (a5 == null) {
                            Intrinsics.throwNpe();
                        }
                        i = a5.getLike_count() - 1;
                    }
                    LouFengDetailModel a6 = LouFengDetailActivity.this.m10357a();
                    if (a6 == null) {
                        Intrinsics.throwNpe();
                    }
                    a6.setLike_count(i);
                }
                TextView textView = (TextView) LouFengDetailActivity.this.m10356a(C5205R.C5207id.tvHeartNum);
                if (textView == null) {
                    Intrinsics.throwNpe();
                }
                StringBuilder sb = new StringBuilder();
                LouFengDetailModel a7 = LouFengDetailActivity.this.m10357a();
                sb.append(String.valueOf(a7 != null ? Integer.valueOf(a7.getLike_count()) : null));
                sb.append("");
                textView.setText(sb.toString());
                LouFengDetailActivity.this.m10347a(z);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: c */
    private final void m10339c(int i) {
        HttpHelper2.m11293a().m11314A(i, new C5521c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m10347a(boolean z) {
        ImageView imageView = (ImageView) m10356a(C5205R.C5207id.ivHeart);
        if (imageView == null) {
            Intrinsics.throwNpe();
        }
        imageView.setImageResource(z ? R.drawable.home_praise_icon : R.drawable.icon_video_detail_heart);
    }

    @Override // com.niming.weipa.utils.OnLazyClickListener
    public void onLazyClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        switch (v.getId()) {
            case R.id.backContainer /* 2131296378 */:
                finish();
                return;
            case R.id.ivHeart /* 2131296731 */:
                LouFengDetailModel louFengDetailModel = this.f29956b;
                if (louFengDetailModel != null) {
                    m10339c(louFengDetailModel.getId());
                    return;
                }
                return;
            case R.id.ivIconZhuan /* 2131296736 */:
            case R.id.tvZhuanHuiYuan /* 2131297439 */:
                m10337d();
                return;
            case R.id.llUnlockContainer /* 2131296872 */:
                m10335e();
                return;
            default:
                return;
        }
    }

    /* renamed from: e */
    private final void m10335e() {
        LouFengDetailModel louFengDetailModel = this.f29956b;
        if (louFengDetailModel == null || louFengDetailModel.getIs_look_contact() != 1) {
            LouFengDetailModel louFengDetailModel2 = this.f29956b;
            if (louFengDetailModel2 != null) {
                Integer valueOf = louFengDetailModel2 != null ? Integer.valueOf(louFengDetailModel2.getPaytype()) : null;
                String str = "";
                String str2 = "";
                if (valueOf != null && valueOf.intValue() == 1) {
                    VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
                    Activity activity = this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    aVar.m6939a(activity);
                    return;
                }
                if (valueOf != null && valueOf.intValue() == 2) {
                    UserInfo2 userInfo2 = getUserInfo2();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                    int coins = userInfo2.getCoins();
                    LouFengDetailModel louFengDetailModel3 = this.f29956b;
                    if (louFengDetailModel3 == null) {
                        Intrinsics.throwNpe();
                    }
                    if (coins >= louFengDetailModel3.getCoins()) {
                        LouFengDetailModel louFengDetailModel4 = this.f29956b;
                        if (louFengDetailModel4 == null) {
                            Intrinsics.throwNpe();
                        }
                        m10336d(louFengDetailModel4.getId());
                        return;
                    }
                    str = "鑽石不足，前去充值";
                    str2 = "充值鉆石";
                }
                VideoTipsDialogFragment a = VideoTipsDialogFragment.f32941g.m6207a(str, str2);
                a.show(getSupportFragmentManager(), "VideoTipsDialogFragment");
                a.m6215b(new C5525g(valueOf));
                return;
            }
            return;
        }
        ToastUtils.m30052a("心动不如行动", new Object[0]);
    }

    /* compiled from: LouFengDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity$redenUnlockUI$1", "Lcom/niming/weipa/widget/VideoTipsDialogFragment$OnClickMakeSure;", "clickMakeSure", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity$g */
    /* loaded from: classes2.dex */
    public static final class C5525g implements VideoTipsDialogFragment.AbstractC6604b {

        /* renamed from: b */
        final /* synthetic */ Integer f29966b;

        C5525g(Integer num) {
            this.f29966b = num;
        }

        @Override // com.niming.weipa.widget.VideoTipsDialogFragment.AbstractC6604b
        /* renamed from: a */
        public void mo6206a() {
            Integer num = this.f29966b;
            if (num != null && num.intValue() == 1) {
                VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
                Activity activity = LouFengDetailActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                aVar.m6939a(activity);
            } else if (num != null && num.intValue() == 2) {
                DiamondDetailActivity.C6420a aVar2 = DiamondDetailActivity.f32216b;
                Activity activity2 = LouFengDetailActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                aVar2.m7016a(activity2);
            }
        }
    }

    /* compiled from: LouFengDetailActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/LouFengDetailActivity$videoBuy$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.LouFengDetailActivity$h */
    /* loaded from: classes2.dex */
    public static final class C5526h extends AbsHttpCallback {
        C5526h() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                String dataStr = result.getDataStr("u");
                LouFengDetailModel a = LouFengDetailActivity.this.m10357a();
                if (a != null) {
                    a.setContact(dataStr);
                }
                UserInfo2 userInfo2 = LouFengDetailActivity.this.getUserInfo2();
                Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
                int coins = userInfo2.getCoins();
                LouFengDetailModel a2 = LouFengDetailActivity.this.m10357a();
                Integer valueOf = a2 != null ? Integer.valueOf(a2.getCoins()) : null;
                if (valueOf == null) {
                    Intrinsics.throwNpe();
                }
                userInfo2.setCoins(coins - valueOf.intValue());
                ConfigUtil.m12047a().m12044a(AbstractC5211a.f29087e, userInfo2);
                EventUtils.m12180c(new RefreshEvent(26));
                LouFengDetailActivity.this.m10341b(true);
                ToastUtils.m30052a("心动不如行动", new Object[0]);
            }
            LouFengDetailActivity.this.hideLoading();
        }
    }

    /* renamed from: d */
    private final void m10336d(int i) {
        showLoading();
        HttpHelper2.m11293a().m11310C(i, new C5526h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m10341b(boolean z) {
        this.f29958d = z;
        Object obj = null;
        if (z) {
            TextView textView = (TextView) m10356a(C5205R.C5207id.tvUnlock);
            if (textView == null) {
                Intrinsics.throwNpe();
            }
            LouFengDetailModel louFengDetailModel = this.f29956b;
            if (louFengDetailModel != null) {
                obj = louFengDetailModel.getContact();
            }
            textView.setText((CharSequence) obj);
            TextView textView2 = (TextView) m10356a(C5205R.C5207id.tvDiamondNum);
            if (textView2 == null) {
                Intrinsics.throwNpe();
            }
            textView2.setVisibility(8);
            ImageView imageView = (ImageView) m10356a(C5205R.C5207id.ivDiamondIcon);
            if (imageView == null) {
                Intrinsics.throwNpe();
            }
            imageView.setVisibility(8);
            return;
        }
        LouFengDetailModel louFengDetailModel2 = this.f29956b;
        if (louFengDetailModel2 == null || louFengDetailModel2.getPaytype() != 1) {
            LouFengDetailModel louFengDetailModel3 = this.f29956b;
            if (louFengDetailModel3 != null && louFengDetailModel3.getPaytype() == 2) {
                TextView textView3 = (TextView) m10356a(C5205R.C5207id.tvUnlock);
                if (textView3 == null) {
                    Intrinsics.throwNpe();
                }
                textView3.setText("解鎖,获取联系方式");
                TextView tvDiamondNum = (TextView) m10356a(C5205R.C5207id.tvDiamondNum);
                Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
                LouFengDetailModel louFengDetailModel4 = this.f29956b;
                if (louFengDetailModel4 != null) {
                    obj = Integer.valueOf(louFengDetailModel4.getCoins());
                }
                tvDiamondNum.setText(String.valueOf(obj));
                TextView textView4 = (TextView) m10356a(C5205R.C5207id.tvDiamondNum);
                if (textView4 == null) {
                    Intrinsics.throwNpe();
                }
                textView4.setVisibility(0);
                ImageView imageView2 = (ImageView) m10356a(C5205R.C5207id.ivDiamondIcon);
                if (imageView2 == null) {
                    Intrinsics.throwNpe();
                }
                imageView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView5 = (TextView) m10356a(C5205R.C5207id.tvUnlock);
        if (textView5 == null) {
            Intrinsics.throwNpe();
        }
        textView5.setText("開通會員，获取联系方式");
        TextView textView6 = (TextView) m10356a(C5205R.C5207id.tvDiamondNum);
        if (textView6 == null) {
            Intrinsics.throwNpe();
        }
        textView6.setVisibility(8);
        ImageView imageView3 = (ImageView) m10356a(C5205R.C5207id.ivDiamondIcon);
        if (imageView3 == null) {
            Intrinsics.throwNpe();
        }
        imageView3.setVisibility(8);
    }
}
