package com.niming.weipa.p298ui.vip;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.RecommendedFragment;
import com.niming.weipa.p298ui.focus_on.manager.OnViewStateFromWindow;
import com.niming.weipa.p298ui.focus_on.widget.BaseViewHolderViewHolder;
import com.niming.weipa.p298ui.focus_on.widget.VipTypeTopAd1View;
import com.niming.weipa.p298ui.vip.adapter.VipPagerAdapter;
import com.niming.weipa.utils.CommonExt;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0003J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0002J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0016H\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/VipFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "tabTitle", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/TabListModel;", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "getCurrentFragment", "Lcom/niming/weipa/ui/focus_on/RecommendedFragment;", "position", "", "getViewRes", "handleTab", "", "initTab", "initTabTitleData", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "tabH5Lit", "viewListener", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.vip.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class VipFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C6450a f32273j = new C6450a(null);
    @NotNull

    /* renamed from: k */
    private ArrayList<TabListModel> f32274k = CommonExt.m6539a(new TabListModel[0]);

    /* renamed from: l */
    private HashMap f32275l;

    /* renamed from: c */
    public View m6928c(int i) {
        if (this.f32275l == null) {
            this.f32275l = new HashMap();
        }
        View view = (View) this.f32275l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f32275l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_vip;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m6925s();
    }

    /* renamed from: s */
    public void m6925s() {
        HashMap hashMap = this.f32275l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m6932a(@NotNull ArrayList<TabListModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f32274k = arrayList;
    }

    @NotNull
    /* renamed from: r */
    public final ArrayList<TabListModel> m6926r() {
        return this.f32274k;
    }

    /* compiled from: VipFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/vip/VipFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/vip/VipFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.a$a */
    /* loaded from: classes2.dex */
    public static final class C6450a {
        private C6450a() {
        }

        public /* synthetic */ C6450a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final VipFragment m6920a() {
            Bundle bundle = new Bundle();
            VipFragment aVar = new VipFragment();
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        m6924t();
        m6921w();
    }

    @SuppressLint({"ResourceType"})
    /* renamed from: t */
    private final void m6924t() {
        TabListModel tabListModel = new TabListModel();
        tabListModel.setTitle("VIP会员");
        tabListModel.setHighlight_font(getResources().getString(R.color.color_240_200_140));
        tabListModel.setSmall_font(getResources().getString(R.color.color_white_a60));
        tabListModel.setId(1);
        tabListModel.setType(3);
        TabListModel tabListModel2 = new TabListModel();
        tabListModel2.setTitle("钻石");
        tabListModel2.setHighlight_font(getResources().getString(R.color.color_240_200_140));
        tabListModel2.setSmall_font(getResources().getString(R.color.color_white_a60));
        tabListModel2.setId(2);
        tabListModel2.setType(3);
        TabListModel tabListModel3 = new TabListModel();
        tabListModel3.setTitle("视频");
        tabListModel3.setHighlight_font(getResources().getString(R.color.color_240_200_140));
        tabListModel3.setSmall_font(getResources().getString(R.color.color_white_a60));
        this.f32274k.add(tabListModel);
        this.f32274k.add(tabListModel2);
        this.f32274k.add(tabListModel3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public final void m6923u() {
        ((SmartTabLayout) m6928c(C5205R.C5207id.tabLayout)).setViewPager((ViewPager) m6928c(C5205R.C5207id.viewpager));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public final void m6922v() {
        ViewPager viewPager = (ViewPager) m6928c(C5205R.C5207id.viewpager);
        if (viewPager != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
            viewPager.setAdapter(new VipPagerAdapter(this.f32274k, childFragmentManager));
        }
        ViewPager viewpager = (ViewPager) m6928c(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        viewpager.setOffscreenPageLimit(this.f32274k.size());
        ViewPager viewPager2 = (ViewPager) m6928c(C5205R.C5207id.viewpager);
        if (viewPager2 != null) {
            viewPager2.m35130a(new C6451b());
        }
        if (((ViewPager) m6928c(C5205R.C5207id.viewpager)) != null) {
            ViewPager viewpager2 = (ViewPager) m6928c(C5205R.C5207id.viewpager);
            Intrinsics.checkExpressionValueIsNotNull(viewpager2, "viewpager");
            m6930b(viewpager2);
        }
    }

    /* compiled from: VipFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/vip/VipFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.a$b */
    /* loaded from: classes2.dex */
    public static final class C6451b implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C6451b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            VipFragment.this.m6931b(i);
            TabListModel tabListModel = VipFragment.this.m6926r().get(i);
            Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
            if (tabListModel.getType() == 3 || i == 2) {
                View viewTopBg = VipFragment.this.m6928c(C5205R.C5207id.viewTopBg);
                Intrinsics.checkExpressionValueIsNotNull(viewTopBg, "viewTopBg");
                viewTopBg.setVisibility(8);
            } else {
                View viewTopBg2 = VipFragment.this.m6928c(C5205R.C5207id.viewTopBg);
                Intrinsics.checkExpressionValueIsNotNull(viewTopBg2, "viewTopBg");
                viewTopBg2.setVisibility(0);
            }
            RecommendedFragment a = VipFragment.this.m6935a(i);
            if (a != null) {
                a.m10470b(new C6452a());
            }
        }

        /* compiled from: VipFragment.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\t\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/ui/vip/VipFragment$initViewPager$1$onPageSelected$1", "Lcom/niming/weipa/ui/focus_on/manager/OnViewStateFromWindow;", "onViewAttachedToWindow", "", "holder", "Lcom/niming/weipa/ui/focus_on/widget/BaseViewHolderViewHolder;", "Lcom/niming/weipa/model/RecommendBinderModel;", "tabModel", "Lcom/niming/weipa/model/TabListModel;", "onViewDetachedFromWindow", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
        /* renamed from: com.niming.weipa.ui.vip.a$b$a */
        /* loaded from: classes2.dex */
        public static final class C6452a implements OnViewStateFromWindow {
            C6452a() {
            }

            @Override // com.niming.weipa.p298ui.focus_on.manager.OnViewStateFromWindow
            /* renamed from: a */
            public void mo6913a(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> holder, @NotNull TabListModel tabModel) {
                Intrinsics.checkParameterIsNotNull(holder, "holder");
                Intrinsics.checkParameterIsNotNull(tabModel, "tabModel");
                if (holder.itemView instanceof VipTypeTopAd1View) {
                    View viewTopBg2 = VipFragment.this.m6928c(C5205R.C5207id.viewTopBg2);
                    Intrinsics.checkExpressionValueIsNotNull(viewTopBg2, "viewTopBg2");
                    viewTopBg2.setVisibility(0);
                }
            }

            @Override // com.niming.weipa.p298ui.focus_on.manager.OnViewStateFromWindow
            /* renamed from: b */
            public void mo6912b(@NotNull BaseViewHolderViewHolder<RecommendBinderModel> holder, @NotNull TabListModel tabModel) {
                Intrinsics.checkParameterIsNotNull(holder, "holder");
                Intrinsics.checkParameterIsNotNull(tabModel, "tabModel");
                if (holder.itemView instanceof VipTypeTopAd1View) {
                    View viewTopBg2 = VipFragment.this.m6928c(C5205R.C5207id.viewTopBg2);
                    Intrinsics.checkExpressionValueIsNotNull(viewTopBg2, "viewTopBg2");
                    viewTopBg2.setVisibility(4);
                }
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public final RecommendedFragment m6935a(int i) {
        ViewPager viewpager = (ViewPager) m6928c(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        PagerAdapter adapter = viewpager.getAdapter();
        Object a = adapter != null ? adapter.mo6277a((ViewGroup) ((ViewPager) m6928c(C5205R.C5207id.viewpager)), i) : null;
        if (a instanceof RecommendedFragment) {
            return (RecommendedFragment) a;
        }
        return null;
    }

    /* compiled from: VipFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/vip/VipFragment$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.a$d */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC6454d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f32280b;

        ViewTreeObserver$OnGlobalLayoutListenerC6454d(View view) {
            this.f32280b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f32280b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f32280b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            VipFragment.this.m6931b(0);
        }
    }

    /* renamed from: b */
    private final void m6930b(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC6454d(view));
    }

    /* renamed from: b */
    public final void m6931b(int i) {
        View a;
        int size = this.f32274k.size();
        for (int i2 = 0; i2 < size; i2++) {
            SmartTabLayout smartTabLayout = (SmartTabLayout) m6928c(C5205R.C5207id.tabLayout);
            TextView textView = (smartTabLayout == null || (a = smartTabLayout.m6039a(i2)) == null) ? null : (TextView) a.findViewById(R.id.custom_text);
            if (i2 == i) {
                if (textView != null) {
                    textView.setTextSize(18.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(R.color.color_240_200_140));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
            } else {
                if (textView != null) {
                    textView.setTextSize(18.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(R.color.color_white_a60));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
        }
    }

    /* compiled from: VipFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/vip/VipFragment$tabH5Lit$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.vip.a$c */
    /* loaded from: classes2.dex */
    public static final class C6453c extends AbsHttpCallback {
        C6453c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), TabListModel.class);
                if (b.size() != 0) {
                    VipFragment.this.m6926r().addAll(b);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            VipFragment.this.m6922v();
            VipFragment.this.m6923u();
        }
    }

    /* renamed from: w */
    private final void m6921w() {
        HttpHelper2.m11293a().m11147y(1, new C6453c());
    }
}
