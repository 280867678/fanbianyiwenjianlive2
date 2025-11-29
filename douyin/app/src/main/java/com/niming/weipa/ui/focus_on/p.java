package com.niming.weipa.ui.focus_on;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.ui.focus_on.activity.AllCategoriesActivity;
import com.niming.weipa.ui.focus_on.activity.FindActivity;
import com.niming.weipa.ui.profile.activity.CreationCenterActivity;
import com.niming.weipa.ui.profile.activity.HistoryActivity;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: IndexFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0002J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0016J\u0006\u0010$\u001a\u00020\u0011J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u000eH\u0002J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u0011H\u0002J\u0012\u0010)\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006+"}, d2 = {"Lcom/niming/weipa/ui/focus_on/IndexFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "tabTitle", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/TabListModel;", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "getCurrentFragment", "Lcom/niming/weipa/ui/focus_on/RecommendedFragment;", "position", "", "getViewRes", "handleTab", "", "initListener", "initSearchNum", "initTabLayout", "initTopColor", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "onMessageEvent", "refreshEvent", "Lcom/niming/weipa/model/RefreshEvent;", "onResume", "onVisibleToUserChanged", "isVisibleToUser", "", "invokeInResumeOrPause", "renderDiamondNumUI", "setTopBg", com.google.android.exoplayer2.text.ttml.b.K, "", "tabList", "viewListener", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class p extends com.niming.weipa.base.a {
    public static final a D0 = new a(null);
    @NotNull
    private ArrayList<TabListModel> B0 = com.niming.weipa.utils.j.a(new TabListModel[0]);
    private HashMap C0;

    /* compiled from: IndexFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final p a() {
            Bundle bundle = new Bundle();
            p pVar = new p();
            pVar.setArguments(bundle);
            return pVar;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<LinearLayout, Unit> {
        b() {
            super(1);
        }

        public final void a(LinearLayout linearLayout) {
            AllCategoriesActivity.a aVar = AllCategoriesActivity.p0;
            Activity activity = ((com.niming.framework.base.a) p.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearLayout linearLayout) {
            a(linearLayout);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends Lambda implements Function1<TextView, Unit> {
        c() {
            super(1);
        }

        public final void a(TextView textView) {
            FindActivity.a aVar = FindActivity.r0;
            Activity activity = ((com.niming.framework.base.a) p.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends Lambda implements Function1<TextView, Unit> {
        d() {
            super(1);
        }

        public final void a(TextView textView) {
            DiamondDetailActivity.a aVar = DiamondDetailActivity.r0;
            Activity activity = ((com.niming.framework.base.a) p.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends Lambda implements Function1<ImageView, Unit> {
        e() {
            super(1);
        }

        public final void a(ImageView imageView) {
            DiamondDetailActivity.a aVar = DiamondDetailActivity.r0;
            Activity activity = ((com.niming.framework.base.a) p.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends Lambda implements Function1<ImageView, Unit> {
        f() {
            super(1);
        }

        public final void a(ImageView imageView) {
            UserInfo2 userInfo2 = p.this.n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (TextUtils.isEmpty(userInfo2.getUpload_auth())) {
                com.niming.weipa.utils.b.f9284a.a(((com.niming.framework.base.a) p.this).q0);
                return;
            }
            CreationCenterActivity.a aVar = CreationCenterActivity.t0;
            Activity activity = ((com.niming.framework.base.a) p.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IndexFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends Lambda implements Function1<ImageView, Unit> {
        g() {
            super(1);
        }

        public final void a(ImageView imageView) {
            HistoryActivity.a aVar = HistoryActivity.s0;
            Activity activity = ((com.niming.framework.base.a) p.this).q0;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImageView imageView) {
            a(imageView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: IndexFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/niming/weipa/ui/focus_on/IndexFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class h implements ViewPager.h {

        /* compiled from: IndexFragment.kt */
        /* loaded from: classes2.dex */
        public static final class a implements com.niming.weipa.ui.focus_on.h0.b {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f8648b;

            a(int i) {
                this.f8648b = i;
            }

            @Override // com.niming.weipa.ui.focus_on.h0.b
            public void a(@NotNull com.niming.weipa.ui.focus_on.widget.d<RecommendBinderModel> holder, @NotNull TabListModel tabModel) {
                Intrinsics.checkParameterIsNotNull(holder, "holder");
                Intrinsics.checkParameterIsNotNull(tabModel, "tabModel");
                if (holder instanceof com.niming.weipa.ui.focus_on.widget.a) {
                    TabListModel tabListModel = p.this.u().get(this.f8648b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
                    tabListModel.setBackup_background(null);
                    TabListModel tabListModel2 = p.this.u().get(this.f8648b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel2, "tabTitle[position]");
                    tabListModel2.setBackup_highlight_font(null);
                    TabListModel tabListModel3 = p.this.u().get(this.f8648b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel3, "tabTitle[position]");
                    tabListModel3.setBackup_small_font(null);
                    p pVar = p.this;
                    TabListModel tabListModel4 = pVar.u().get(this.f8648b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel4, "tabTitle[position]");
                    String background = tabListModel4.getBackground();
                    Intrinsics.checkExpressionValueIsNotNull(background, "tabTitle[position].background");
                    pVar.b(background);
                    p.this.c(this.f8648b);
                }
            }

            @Override // com.niming.weipa.ui.focus_on.h0.b
            @SuppressLint({"ResourceType"})
            public void b(@NotNull com.niming.weipa.ui.focus_on.widget.d<RecommendBinderModel> holder, @NotNull TabListModel tabModel) {
                Intrinsics.checkParameterIsNotNull(holder, "holder");
                Intrinsics.checkParameterIsNotNull(tabModel, "tabModel");
                if (holder instanceof com.niming.weipa.ui.focus_on.widget.a) {
                    TabListModel tabListModel = p.this.u().get(this.f8648b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
                    Activity activity = ((com.niming.framework.base.a) p.this).q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    tabListModel.setBackup_background(activity.getResources().getString(R.color.main_color));
                    TabListModel tabListModel2 = p.this.u().get(this.f8648b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel2, "tabTitle[position]");
                    Activity activity2 = ((com.niming.framework.base.a) p.this).q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                    tabListModel2.setBackup_highlight_font(activity2.getResources().getString(R.color.color_text_white));
                    TabListModel tabListModel3 = p.this.u().get(this.f8648b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel3, "tabTitle[position]");
                    Activity activity3 = ((com.niming.framework.base.a) p.this).q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity3, "activity");
                    tabListModel3.setBackup_small_font(activity3.getResources().getString(R.color.color_text_warm_grey));
                    p pVar = p.this;
                    TabListModel tabListModel4 = pVar.u().get(this.f8648b);
                    Intrinsics.checkExpressionValueIsNotNull(tabListModel4, "tabTitle[position]");
                    String backup_background = tabListModel4.getBackup_background();
                    Intrinsics.checkExpressionValueIsNotNull(backup_background, "tabTitle[position].backup_background");
                    pVar.b(backup_background);
                    p.this.c(this.f8648b);
                }
            }
        }

        h() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            p.this.c(i);
            if (i == 0) {
                p pVar = p.this;
                Activity activity = ((com.niming.framework.base.a) pVar).q0;
                Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                pVar.e(activity.getResources().getColor(R.color.main_color));
                return;
            }
            p.this.d(i);
            c0 b2 = p.this.b(i);
            if (b2 != null) {
                b2.b(new a(i));
            }
        }
    }

    /* compiled from: IndexFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {
        i() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List<TabListModel> parseArray = com.niming.framework.b.g.a(result.getData(), TabListModel.class);
                TabListModel tabListModel = new TabListModel();
                tabListModel.setTitle("关注");
                tabListModel.setId(-1);
                p.this.u().add(tabListModel);
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                for (TabListModel tabListModel2 : parseArray) {
                    p.this.u().add(tabListModel2);
                }
                p.this.z();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: IndexFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View p0;

        j(View view) {
            this.p0 = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.p0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.p0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            ViewPager viewPager = (ViewPager) p.this.a(com.niming.weipa.R.id.viewpager);
            if (viewPager != null) {
                viewPager.setCurrentItem(1);
            }
        }
    }

    private final void A() {
        com.niming.weipa.e.c.b().v(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(int i2) {
        TabListModel tabListModel = this.B0.get(i2);
        Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
        if (TextUtils.isEmpty(tabListModel.getBackup_background())) {
            TabListModel tabListModel2 = this.B0.get(i2);
            Intrinsics.checkExpressionValueIsNotNull(tabListModel2, "tabTitle[position]");
            String background = tabListModel2.getBackground();
            Intrinsics.checkExpressionValueIsNotNull(background, "tabTitle[position].background");
            b(background);
            return;
        }
        TabListModel tabListModel3 = this.B0.get(i2);
        Intrinsics.checkExpressionValueIsNotNull(tabListModel3, "tabTitle[position]");
        String backup_background = tabListModel3.getBackup_background();
        Intrinsics.checkExpressionValueIsNotNull(backup_background, "tabTitle[position].backup_background");
        b(backup_background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(int i2) {
        try {
            a(com.niming.weipa.R.id.topBg).setBackgroundColor(i2);
        } catch (Exception unused) {
        }
    }

    private final void w() {
        com.niming.weipa.utils.i.a((LinearLayout) a(com.niming.weipa.R.id.llScreen), 0L, new b(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(com.niming.weipa.R.id.tv_search), 0L, new c(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(com.niming.weipa.R.id.tvDiamondNum), 0L, new d(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(com.niming.weipa.R.id.ivDiamond), 0L, new e(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(com.niming.weipa.R.id.ivCamera), 0L, new f(), 1, null);
        com.niming.weipa.utils.i.a((ImageView) a(com.niming.weipa.R.id.ivHistory), 0L, new g(), 1, null);
    }

    private final void x() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null) {
            AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "config");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule, "config.rule");
            if (rule.getVideo_all() == null) {
                TextView tv_search = (TextView) a(com.niming.weipa.R.id.tv_search);
                Intrinsics.checkExpressionValueIsNotNull(tv_search, "tv_search");
                tv_search.setHint("搜索10万个视频");
                return;
            }
            TextView tv_search2 = (TextView) a(com.niming.weipa.R.id.tv_search);
            Intrinsics.checkExpressionValueIsNotNull(tv_search2, "tv_search");
            StringBuilder sb = new StringBuilder();
            sb.append("搜索");
            AuthLoginDeviceModel.ConfigBean.RuleBean rule2 = config.getRule();
            Intrinsics.checkExpressionValueIsNotNull(rule2, "config.rule");
            sb.append(rule2.getVideo_all());
            sb.append("个视频");
            tv_search2.setHint(sb.toString());
        }
    }

    private final void y() {
        SmartTabLayout smartTabLayout = (SmartTabLayout) a(com.niming.weipa.R.id.tabLayout);
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager((ViewPager) a(com.niming.weipa.R.id.viewpager));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        ViewPager viewPager = (ViewPager) a(com.niming.weipa.R.id.viewpager);
        if (viewPager != null) {
            viewPager.setAdapter(new com.niming.weipa.ui.focus_on.adapter.j(this.B0, getChildFragmentManager()));
        }
        ViewPager viewpager = (ViewPager) a(com.niming.weipa.R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        viewpager.setOffscreenPageLimit(this.B0.size());
        ViewPager viewPager2 = (ViewPager) a(com.niming.weipa.R.id.viewpager);
        if (viewPager2 != null) {
            viewPager2.a(new h());
        }
        b((ViewPager) a(com.niming.weipa.R.id.viewpager));
        y();
    }

    public View a(int i2) {
        if (this.C0 == null) {
            this.C0 = new HashMap();
        }
        View view = (View) this.C0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.C0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public final void c(int i2) {
        View a2;
        int size = this.B0.size();
        for (int i3 = 0; i3 < size; i3++) {
            SmartTabLayout smartTabLayout = (SmartTabLayout) a(com.niming.weipa.R.id.tabLayout);
            TextView textView = (smartTabLayout == null || (a2 = smartTabLayout.a(i3)) == null) ? null : (TextView) a2.findViewById(R.id.custom_text);
            TabListModel tabListModel = this.B0.get(i2);
            Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
            TabListModel tabListModel2 = tabListModel;
            if (i3 == i2) {
                if (textView != null) {
                    textView.setTextSize(18.0f);
                }
                if (TextUtils.isEmpty(tabListModel2.getBackup_highlight_font())) {
                    if (textView != null) {
                        textView.setTextColor(Color.parseColor(tabListModel2.getHighlight_font()));
                    }
                } else if (textView != null) {
                    textView.setTextColor(Color.parseColor(tabListModel2.getBackup_highlight_font()));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
            } else {
                if (textView != null) {
                    textView.setTextSize(18.0f);
                }
                if (TextUtils.isEmpty(tabListModel2.getBackup_small_font())) {
                    if (textView != null) {
                        textView.setTextColor(Color.parseColor(tabListModel2.getSmall_font()));
                    }
                } else if (textView != null) {
                    textView.setTextColor(Color.parseColor(tabListModel2.getBackup_small_font()));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
            if (textView != null) {
                TabListModel tabListModel3 = this.B0.get(i3);
                Intrinsics.checkExpressionValueIsNotNull(tabListModel3, "tabTitle[index]");
                textView.setText(tabListModel3.getTitle());
            }
        }
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_index;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        v.getId();
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.a, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    public void t() {
        HashMap hashMap = this.C0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final ArrayList<TabListModel> u() {
        return this.B0;
    }

    public final void v() {
        TextView tvDiamondNum = (TextView) a(com.niming.weipa.R.id.tvDiamondNum);
        Intrinsics.checkExpressionValueIsNotNull(tvDiamondNum, "tvDiamondNum");
        UserInfo2 userInfo2 = n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        tvDiamondNum.setText(String.valueOf(userInfo2.getCoins()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        try {
            a(com.niming.weipa.R.id.topBg).setBackgroundColor(Color.parseColor(str));
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final c0 b(int i2) {
        ViewPager viewpager = (ViewPager) a(com.niming.weipa.R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        androidx.viewpager.widget.a adapter = viewpager.getAdapter();
        Object a2 = adapter != null ? adapter.a((ViewGroup) ((ViewPager) a(com.niming.weipa.R.id.viewpager)), i2) : null;
        if (a2 instanceof c0) {
            return (c0) a2;
        }
        return null;
    }

    public final void a(@NotNull ArrayList<TabListModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.B0 = arrayList;
    }

    @Override // com.niming.framework.base.a, com.niming.framework.base.d.b
    public void a(boolean z, boolean z2) {
        super.a(z, z2);
        LogUtils.b("===isVisibleToUser:" + z + "  invokeInResumeOrPause:" + z2 + "  isHidden():" + isHidden());
        StringBuilder sb = new StringBuilder();
        sb.append("===isVisible():");
        sb.append(isVisible());
        LogUtils.b(sb.toString());
        if (!z || !isVisible()) {
            com.niming.framework.b.d.b(new NoticeEvent(3));
            LogUtils.b("===暂停播放");
            return;
        }
        com.niming.framework.b.d.b(new NoticeEvent(2));
        LogUtils.b("===开始可见 可以播放");
    }

    private final void b(View view) {
        ViewTreeObserver viewTreeObserver;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new j(view));
        }
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.a(view);
        x();
        A();
        w();
        v();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void a(@NotNull RefreshEvent refreshEvent) {
        Intrinsics.checkParameterIsNotNull(refreshEvent, "refreshEvent");
        if (refreshEvent.getCode() == 26 || refreshEvent.getCode() == 27) {
            v();
        }
    }
}
