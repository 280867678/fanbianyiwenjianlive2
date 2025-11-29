package com.niming.weipa.ui.vip;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.model.RecommendBinderModel;
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.ui.focus_on.c0;
import com.niming.weipa.ui.focus_on.widget.VipTypeTopAd1View;
import com.niming.weipa.ui.vip.b.i;
import com.niming.weipa.utils.j;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: VipFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0003J\u0012\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0002J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0016H\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/niming/weipa/ui/vip/VipFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "tabTitle", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/TabListModel;", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "getCurrentFragment", "Lcom/niming/weipa/ui/focus_on/RecommendedFragment;", "position", "", "getViewRes", "handleTab", "", "initTab", "initTabTitleData", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "tabH5Lit", "viewListener", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends com.niming.weipa.base.a {
    public static final C0343a D0 = new C0343a(null);
    @NotNull
    private ArrayList<TabListModel> B0 = j.a(new TabListModel[0]);
    private HashMap C0;

    /* compiled from: VipFragment.kt */
    /* renamed from: com.niming.weipa.ui.vip.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0343a {
        private C0343a() {
        }

        @NotNull
        public final a a() {
            Bundle bundle = new Bundle();
            a aVar = new a();
            aVar.setArguments(bundle);
            return aVar;
        }

        public /* synthetic */ C0343a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: VipFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/niming/weipa/ui/vip/VipFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class b implements ViewPager.h {

        /* compiled from: VipFragment.kt */
        /* renamed from: com.niming.weipa.ui.vip.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0344a implements com.niming.weipa.ui.focus_on.h0.b {
            C0344a() {
            }

            @Override // com.niming.weipa.ui.focus_on.h0.b
            public void a(@NotNull com.niming.weipa.ui.focus_on.widget.d<RecommendBinderModel> holder, @NotNull TabListModel tabModel) {
                Intrinsics.checkParameterIsNotNull(holder, "holder");
                Intrinsics.checkParameterIsNotNull(tabModel, "tabModel");
                if (holder.itemView instanceof VipTypeTopAd1View) {
                    View viewTopBg2 = a.this.a(R.id.viewTopBg2);
                    Intrinsics.checkExpressionValueIsNotNull(viewTopBg2, "viewTopBg2");
                    viewTopBg2.setVisibility(4);
                }
            }

            @Override // com.niming.weipa.ui.focus_on.h0.b
            public void b(@NotNull com.niming.weipa.ui.focus_on.widget.d<RecommendBinderModel> holder, @NotNull TabListModel tabModel) {
                Intrinsics.checkParameterIsNotNull(holder, "holder");
                Intrinsics.checkParameterIsNotNull(tabModel, "tabModel");
                if (holder.itemView instanceof VipTypeTopAd1View) {
                    View viewTopBg2 = a.this.a(R.id.viewTopBg2);
                    Intrinsics.checkExpressionValueIsNotNull(viewTopBg2, "viewTopBg2");
                    viewTopBg2.setVisibility(0);
                }
            }
        }

        b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            a.this.c(i);
            TabListModel tabListModel = a.this.u().get(i);
            Intrinsics.checkExpressionValueIsNotNull(tabListModel, "tabTitle[position]");
            if (tabListModel.getType() == 3 || i == 2) {
                View viewTopBg = a.this.a(R.id.viewTopBg);
                Intrinsics.checkExpressionValueIsNotNull(viewTopBg, "viewTopBg");
                viewTopBg.setVisibility(8);
            } else {
                View viewTopBg2 = a.this.a(R.id.viewTopBg);
                Intrinsics.checkExpressionValueIsNotNull(viewTopBg2, "viewTopBg");
                viewTopBg2.setVisibility(0);
            }
            c0 b2 = a.this.b(i);
            if (b2 != null) {
                b2.b(new C0344a());
            }
        }
    }

    /* compiled from: VipFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List a2 = g.a(result.getData(), TabListModel.class);
                if (a2.size() != 0) {
                    a.this.u().addAll(a2);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            a.this.x();
            a.this.v();
        }
    }

    /* compiled from: VipFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ View p0;

        d(View view) {
            this.p0 = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.p0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.p0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            a.this.c(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        ((SmartTabLayout) a(R.id.tabLayout)).setViewPager((ViewPager) a(R.id.viewpager));
    }

    @SuppressLint({"ResourceType"})
    private final void w() {
        TabListModel tabListModel = new TabListModel();
        tabListModel.setTitle("VIP会员");
        tabListModel.setHighlight_font(getResources().getString(com.wechat.zeroone_twenty_five_0125.R.color.color_240_200_140));
        tabListModel.setSmall_font(getResources().getString(com.wechat.zeroone_twenty_five_0125.R.color.color_white_a60));
        tabListModel.setId(1);
        tabListModel.setType(3);
        TabListModel tabListModel2 = new TabListModel();
        tabListModel2.setTitle("钻石");
        tabListModel2.setHighlight_font(getResources().getString(com.wechat.zeroone_twenty_five_0125.R.color.color_240_200_140));
        tabListModel2.setSmall_font(getResources().getString(com.wechat.zeroone_twenty_five_0125.R.color.color_white_a60));
        tabListModel2.setId(2);
        tabListModel2.setType(3);
        TabListModel tabListModel3 = new TabListModel();
        tabListModel3.setTitle("视频");
        tabListModel3.setHighlight_font(getResources().getString(com.wechat.zeroone_twenty_five_0125.R.color.color_240_200_140));
        tabListModel3.setSmall_font(getResources().getString(com.wechat.zeroone_twenty_five_0125.R.color.color_white_a60));
        this.B0.add(tabListModel);
        this.B0.add(tabListModel2);
        this.B0.add(tabListModel3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x() {
        ViewPager viewPager = (ViewPager) a(R.id.viewpager);
        if (viewPager != null) {
            ArrayList<TabListModel> arrayList = this.B0;
            androidx.fragment.app.g childFragmentManager = getChildFragmentManager();
            Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
            viewPager.setAdapter(new i(arrayList, childFragmentManager));
        }
        ViewPager viewpager = (ViewPager) a(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        viewpager.setOffscreenPageLimit(this.B0.size());
        ViewPager viewPager2 = (ViewPager) a(R.id.viewpager);
        if (viewPager2 != null) {
            viewPager2.a(new b());
        }
        if (((ViewPager) a(R.id.viewpager)) != null) {
            ViewPager viewpager2 = (ViewPager) a(R.id.viewpager);
            Intrinsics.checkExpressionValueIsNotNull(viewpager2, "viewpager");
            b(viewpager2);
        }
    }

    private final void y() {
        com.niming.weipa.e.c.b().z(1, new c());
    }

    public View a(int i) {
        if (this.C0 == null) {
            this.C0 = new HashMap();
        }
        View view = (View) this.C0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.C0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void c(int i) {
        View a2;
        int size = this.B0.size();
        for (int i2 = 0; i2 < size; i2++) {
            SmartTabLayout smartTabLayout = (SmartTabLayout) a(R.id.tabLayout);
            TextView textView = (smartTabLayout == null || (a2 = smartTabLayout.a(i2)) == null) ? null : (TextView) a2.findViewById(com.wechat.zeroone_twenty_five_0125.R.id.custom_text);
            if (i2 == i) {
                if (textView != null) {
                    textView.setTextSize(18.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_240_200_140));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(1));
                }
            } else {
                if (textView != null) {
                    textView.setTextSize(18.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_white_a60));
                }
                if (textView != null) {
                    textView.setTypeface(Typeface.defaultFromStyle(0));
                }
            }
        }
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_vip;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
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

    public final void a(@NotNull ArrayList<TabListModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.B0 = arrayList;
    }

    @Nullable
    public final c0 b(int i) {
        ViewPager viewpager = (ViewPager) a(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        androidx.viewpager.widget.a adapter = viewpager.getAdapter();
        Object a2 = adapter != null ? adapter.a((ViewGroup) ((ViewPager) a(R.id.viewpager)), i) : null;
        if (a2 instanceof c0) {
            return (c0) a2;
        }
        return null;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        w();
        y();
    }

    private final void b(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(new d(view));
    }
}
