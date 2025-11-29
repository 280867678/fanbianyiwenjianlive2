package com.niming.weipa.p274ui.focus_on;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.LogUtils;
import com.lili.dwalulu.R;
import com.niming.framework.image.GlideApp;
import com.niming.framework.p267a.EventUtils;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.NoticeEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p274ui.focus_on.adapter.FocusOnAdapter;
import com.niming.weipa.p274ui.vip.DiamondDetailActivity;
import com.niming.weipa.utils.C5502h;
import com.niming.weipa.utils.CommonExt;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.util.ArrayList;
import java.util.HashMap;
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

/* compiled from: FocusOnFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 92\u00020\u0001:\u00019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0016J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020$J\b\u0010(\u001a\u00020&H\u0002J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020&H\u0002J\u0012\u0010-\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010+H\u0016J\b\u0010/\u001a\u00020&H\u0016J\u0010\u00100\u001a\u00020&2\u0006\u00101\u001a\u000202H\u0007J\u0018\u00103\u001a\u00020&2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000205H\u0016J\b\u00107\u001a\u00020&H\u0002J\u0012\u00108\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010+H\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006:"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "ivDiamond", "Landroid/widget/ImageView;", "getIvDiamond", "()Landroid/widget/ImageView;", "setIvDiamond", "(Landroid/widget/ImageView;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tabTitle", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "tvDiamondNum", "Landroid/widget/TextView;", "getTvDiamondNum", "()Landroid/widget/TextView;", "setTvDiamondNum", "(Landroid/widget/TextView;)V", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "getViewRes", "", "handleTab", "", "position", "initTabLayout", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "onDestroyView", "onMessageEvent", "refreshEvent", "Lcom/niming/weipa/model/RefreshEvent;", "onVisibleToUserChanged", "isVisibleToUser", "", "invokeInResumeOrPause", "renderDiamondNumUI", "viewListener", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FocusOnFragment extends AbstractC4808a {

    /* renamed from: j */
    public static final C5018a f27534j = new C5018a(null);
    @Nullable

    /* renamed from: k */
    private ViewPager f27535k;
    @Nullable

    /* renamed from: l */
    private SmartTabLayout f27536l;
    @Nullable

    /* renamed from: m */
    private TextView f27537m;
    @Nullable

    /* renamed from: n */
    private ImageView f27538n;
    @NotNull

    /* renamed from: o */
    private ArrayList<String> f27539o = CommonExt.m6454a("關注", "推薦", "約炮", "私照");

    /* renamed from: p */
    private HashMap f27540p;

    /* renamed from: b */
    public View m8319b(int i) {
        if (this.f27540p == null) {
            this.f27540p = new HashMap();
        }
        View view = (View) this.f27540p.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f27540p.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_focus_on;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    /* renamed from: x */
    public void m8312x() {
        HashMap hashMap = this.f27540p;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* compiled from: FocusOnFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.d$b */
    /* loaded from: classes2.dex */
    static final class C5019b extends Lambda implements Function1<TextView, Unit> {
        C5019b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8308a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8308a(@NotNull TextView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiamondDetailActivity.C5405a aVar = DiamondDetailActivity.f28780b;
            Activity activity = FocusOnFragment.this.f26512c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6755a(activity);
        }
    }

    /* compiled from: FocusOnFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.d$c */
    /* loaded from: classes2.dex */
    static final class C5020c extends Lambda implements Function1<ImageView, Unit> {
        C5020c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m8307a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8307a(@NotNull ImageView it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiamondDetailActivity.C5405a aVar = DiamondDetailActivity.f28780b;
            Activity activity = FocusOnFragment.this.f26512c;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6755a(activity);
        }
    }

    /* renamed from: a */
    public final void m8325a(@Nullable ViewPager viewPager) {
        this.f27535k = viewPager;
    }

    @Nullable
    /* renamed from: s */
    public final ViewPager m8317s() {
        return this.f27535k;
    }

    /* renamed from: a */
    public final void m8321a(@Nullable SmartTabLayout smartTabLayout) {
        this.f27536l = smartTabLayout;
    }

    @Nullable
    /* renamed from: t */
    public final SmartTabLayout m8316t() {
        return this.f27536l;
    }

    /* renamed from: a */
    public final void m8326a(@Nullable TextView textView) {
        this.f27537m = textView;
    }

    @Nullable
    /* renamed from: u */
    public final TextView m8315u() {
        return this.f27537m;
    }

    /* renamed from: a */
    public final void m8327a(@Nullable ImageView imageView) {
        this.f27538n = imageView;
    }

    @Nullable
    /* renamed from: v */
    public final ImageView m8314v() {
        return this.f27538n;
    }

    /* renamed from: a */
    public final void m8320a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f27539o = arrayList;
    }

    @NotNull
    /* renamed from: w */
    public final ArrayList<String> m8313w() {
        return this.f27539o;
    }

    /* compiled from: FocusOnFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/FocusOnFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/FocusOnFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.d$a */
    /* loaded from: classes2.dex */
    public static final class C5018a {
        private C5018a() {
        }

        public /* synthetic */ C5018a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FocusOnFragment m8309a() {
            Bundle bundle = new Bundle();
            FocusOnFragment dVar = new FocusOnFragment();
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    @Override // com.niming.framework.base.BaseFragment, com.niming.framework.base.FragmentUserVisibleController.AbstractC4747b
    /* renamed from: a */
    public void mo7586a(boolean z, boolean z2) {
        super.mo7586a(z, z2);
        LogUtils.m27671b("===isVisibleToUser:" + z + "  invokeInResumeOrPause:" + z2 + "  isHidden():" + isHidden());
        StringBuilder sb = new StringBuilder();
        sb.append("===isVisible():");
        sb.append(isVisible());
        LogUtils.m27671b(sb.toString());
        if (!z || !isVisible()) {
            EventUtils.m9790c(new NoticeEvent(3));
            GlideApp.m9645b(this.f26512c).m25497g();
            LogUtils.m27671b("===暂停播放");
            return;
        }
        EventUtils.m9790c(new NoticeEvent(2));
        LogUtils.m27671b("===开始可见 可以播放");
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        this.f27535k = (ViewPager) view.findViewById(R.id.viewpager);
        this.f27536l = (SmartTabLayout) view.findViewById(R.id.tabLayout);
        this.f27537m = (TextView) view.findViewById(R.id.tvDiamondNum);
        this.f27538n = (ImageView) view.findViewById(R.id.ivDiamond);
        TextView textView = this.f27537m;
        if (textView != null) {
            C5502h.m6472a(textView, 0L, new C5019b(), 1, null);
        }
        ImageView imageView = this.f27538n;
        if (imageView != null) {
            C5502h.m6472a(imageView, 0L, new C5020c(), 1, null);
        }
        m8329A();
        m8311y();
        m8310z();
    }

    /* renamed from: y */
    private final void m8311y() {
        ViewPager viewPager = this.f27535k;
        if (viewPager != null) {
            viewPager.setAdapter(new FocusOnAdapter(this.f27539o, getChildFragmentManager()));
        }
        ViewPager viewPager2 = this.f27535k;
        if (viewPager2 != null) {
            viewPager2.m31144a(new C5021d());
        }
        m8318b(this.f27535k);
    }

    /* compiled from: FocusOnFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3936d2 = {"com/niming/weipa/ui/focus_on/FocusOnFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.d$d */
    /* loaded from: classes2.dex */
    public static final class C5021d implements ViewPager.AbstractC1085d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
        }

        C5021d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            FocusOnFragment.this.m8328a(i);
        }
    }

    /* compiled from: FocusOnFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3936d2 = {"com/niming/weipa/ui/focus_on/FocusOnFragment$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.d$e */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5022e implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f27543b;

        ViewTreeObserver$OnGlobalLayoutListenerC5022e(View view) {
            this.f27543b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f27543b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f27543b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            ViewPager s = FocusOnFragment.this.m8317s();
            if (s != null) {
                s.setCurrentItem(1);
            }
        }
    }

    /* renamed from: b */
    private final void m8318b(View view) {
        ViewTreeObserver viewTreeObserver;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5022e(view));
        }
    }

    /* renamed from: a */
    public final void m8328a(int i) {
        View a;
        int size = this.f27539o.size();
        for (int i2 = 0; i2 < size; i2++) {
            SmartTabLayout smartTabLayout = this.f27536l;
            TextView textView = (smartTabLayout == null || (a = smartTabLayout.m6115a(i2)) == null) ? null : (TextView) a.findViewById(R.id.custom_text);
            if (i2 == i) {
                if (textView != null) {
                    textView.setTextSize(24.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(R.color.white));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
            } else {
                if (textView != null) {
                    textView.setTextSize(15.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(R.color.color_text_warm_grey));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
        }
    }

    /* renamed from: z */
    private final void m8310z() {
        SmartTabLayout smartTabLayout = this.f27536l;
        if (smartTabLayout != null) {
            smartTabLayout.setViewPager(this.f27535k);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m8324a(@NotNull RefreshEvent refreshEvent) {
        Intrinsics.checkParameterIsNotNull(refreshEvent, "refreshEvent");
        if (refreshEvent.getCode() == 26) {
            m8329A();
        } else if (refreshEvent.getCode() == 27) {
            m8329A();
        }
    }

    /* renamed from: A */
    private final void m8329A() {
        TextView textView = this.f27537m;
        if (textView != null) {
            UserInfo2 userInfo2 = m9134n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            textView.setText(String.valueOf(userInfo2.getCoins()));
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f27535k = null;
        this.f27536l = null;
        this.f27537m = null;
        this.f27538n = null;
        LogUtils.m27671b("onDestroyView focusOnFragment");
        m8312x();
    }
}
