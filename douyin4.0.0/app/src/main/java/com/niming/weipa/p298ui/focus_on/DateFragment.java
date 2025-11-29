package com.niming.weipa.p298ui.focus_on;

import android.content.Intent;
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
import com.niming.weipa.model.TabListModel;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.DateAdapter;
import com.niming.weipa.utils.CommonExt;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DateFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\rH\u0016J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0002J\"\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u0010H\u0002J\u0012\u0010\u001f\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0002R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006!"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/DateFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "tabTitle", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/TabListModel;", "Lkotlin/collections/ArrayList;", "getTabTitle", "()Ljava/util/ArrayList;", "setTabTitle", "(Ljava/util/ArrayList;)V", "getCurrentFragment", "position", "", "getViewRes", "handleTab", "", "initTab", "initTabModel", "initView", "view", "Landroid/view/View;", "initViewPager", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onClick", "v", "tabH5Lit", "viewListener", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.d  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DateFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5607a f30187j = new C5607a(null);
    @NotNull

    /* renamed from: k */
    private ArrayList<TabListModel> f30188k = CommonExt.m6539a(new TabListModel[0]);

    /* renamed from: l */
    private HashMap f30189l;

    /* renamed from: c */
    public View m9950c(int i) {
        if (this.f30189l == null) {
            this.f30189l = new HashMap();
        }
        View view = (View) this.f30189l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f30189l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_date;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m9948s();
    }

    /* renamed from: s */
    public void m9948s() {
        HashMap hashMap = this.f30189l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m9954a(@NotNull ArrayList<TabListModel> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f30188k = arrayList;
    }

    @NotNull
    /* renamed from: r */
    public final ArrayList<TabListModel> m9949r() {
        return this.f30188k;
    }

    /* compiled from: DateFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/DateFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/focus_on/DateFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.d$a */
    /* loaded from: classes2.dex */
    public static final class C5607a {
        private C5607a() {
        }

        public /* synthetic */ C5607a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final DateFragment m9943a() {
            Bundle bundle = new Bundle();
            DateFragment dVar = new DateFragment();
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        m9946u();
        m9944w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public final void m9947t() {
        ViewPager viewpager = (ViewPager) m9950c(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
        viewpager.setAdapter(new DateAdapter(childFragmentManager, this.f30188k));
        ViewPager viewpager2 = (ViewPager) m9950c(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager2, "viewpager");
        viewpager2.setOffscreenPageLimit(this.f30188k.size());
        ((ViewPager) m9950c(C5205R.C5207id.viewpager)).m35130a(new C5608b());
        m9952b((ViewPager) m9950c(C5205R.C5207id.viewpager));
    }

    /* compiled from: DateFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/focus_on/DateFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.d$b */
    /* loaded from: classes2.dex */
    public static final class C5608b implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C5608b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            DateFragment.this.m9956a(i);
        }
    }

    /* compiled from: DateFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, m3940d2 = {"com/niming/weipa/ui/focus_on/DateFragment$viewListener$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.d$d */
    /* loaded from: classes2.dex */
    public static final class ViewTreeObserver$OnGlobalLayoutListenerC5610d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b */
        final /* synthetic */ View f30193b;

        ViewTreeObserver$OnGlobalLayoutListenerC5610d(View view) {
            this.f30193b = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f30193b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            } else {
                this.f30193b.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
            ViewPager viewPager = (ViewPager) DateFragment.this.m9950c(C5205R.C5207id.viewpager);
            if (viewPager != null) {
                viewPager.setCurrentItem(1);
            }
        }
    }

    /* renamed from: b */
    private final void m9952b(View view) {
        ViewTreeObserver viewTreeObserver;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver$OnGlobalLayoutListenerC5610d(view));
        }
    }

    /* renamed from: a */
    public final void m9956a(int i) {
        View a;
        int size = this.f30188k.size();
        for (int i2 = 0; i2 < size; i2++) {
            SmartTabLayout smartTabLayout = (SmartTabLayout) m9950c(C5205R.C5207id.tabLayout);
            TextView textView = (smartTabLayout == null || (a = smartTabLayout.m6039a(i2)) == null) ? null : (TextView) a.findViewById(R.id.custom_text);
            if (i2 == i) {
                if (textView != null) {
                    textView.setTextSize(18.0f);
                }
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(R.color.white));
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

    /* renamed from: u */
    private final void m9946u() {
        TabListModel tabListModel = new TabListModel();
        tabListModel.setTitle("想约");
        this.f30188k.add(tabListModel);
        TabListModel tabListModel2 = new TabListModel();
        tabListModel2.setTitle("经纪人");
        this.f30188k.add(tabListModel2);
        TabListModel tabListModel3 = new TabListModel();
        tabListModel3.setTitle("认证女神");
        this.f30188k.add(tabListModel3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public final void m9945v() {
        ((SmartTabLayout) m9950c(C5205R.C5207id.tabLayout)).setViewPager((ViewPager) m9950c(C5205R.C5207id.viewpager));
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC5212a m9953b(int i) {
        PagerAdapter adapter = ((ViewPager) m9950c(C5205R.C5207id.viewpager)).getAdapter();
        Object a = adapter != null ? adapter.mo6277a((ViewGroup) ((ViewPager) m9950c(C5205R.C5207id.viewpager)), i) : null;
        if (a != null) {
            return (AbstractC5212a) a;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.niming.weipa.base.BaseFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        ViewPager viewpager = (ViewPager) m9950c(C5205R.C5207id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewpager, "viewpager");
        m9953b(viewpager.getCurrentItem()).onActivityResult(i, i2, intent);
    }

    /* compiled from: DateFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/DateFragment$tabH5Lit$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.d$c */
    /* loaded from: classes2.dex */
    public static final class C5609c extends AbsHttpCallback {
        C5609c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List b = JSONUtil.m12168b(result.getData(), TabListModel.class);
                if (b.size() != 0) {
                    DateFragment.this.m9949r().addAll(b);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            DateFragment.this.m9947t();
            DateFragment.this.m9945v();
        }
    }

    /* renamed from: w */
    private final void m9944w() {
        HttpHelper2.m11293a().m11147y(2, new C5609c());
    }
}
