package com.niming.weipa.p298ui.search.fragment;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.lzy.okgo.cache.CacheEntity;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.p298ui.search.adapter.FindPagerAdapter2;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FindFragment2.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\u0012\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0016J\u0016\u0010\u001b\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u001d"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/FindFragment2;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "isByInput", "", "()Z", "setByInput", "(Z)V", CacheEntity.KEY, "", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "getCurrentFragment", "Lcom/niming/weipa/ui/search/fragment/BaseSearchFragment;", "position", "", "getViewRes", "initTabLayout", "", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "searchKey", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.fragment.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class FindFragment2 extends AbstractC5212a {

    /* renamed from: j */
    public static final C6315a f31977j = new C6315a(null);
    @NotNull

    /* renamed from: k */
    private String f31978k = "";

    /* renamed from: l */
    private boolean f31979l;

    /* renamed from: m */
    private HashMap f31980m;

    /* renamed from: b */
    public View m7335b(int i) {
        if (this.f31980m == null) {
            this.f31980m = new HashMap();
        }
        View view = (View) this.f31980m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f31980m.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_find2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7330t();
    }

    /* renamed from: t */
    public void m7330t() {
        HashMap hashMap = this.f31980m;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public final void m7334b(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f31978k = str;
    }

    @NotNull
    /* renamed from: r */
    public final String m7332r() {
        return this.f31978k;
    }

    /* renamed from: c */
    public final void m7333c(boolean z) {
        this.f31979l = z;
    }

    /* renamed from: s */
    public final boolean m7331s() {
        return this.f31979l;
    }

    /* compiled from: FindFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/search/fragment/FindFragment2$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/search/fragment/FindFragment2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.e$a */
    /* loaded from: classes2.dex */
    public static final class C6315a {
        private C6315a() {
        }

        public /* synthetic */ C6315a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final FindFragment2 m7327a() {
            Bundle bundle = new Bundle();
            FindFragment2 eVar = new FindFragment2();
            eVar.setArguments(bundle);
            return eVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        m7329u();
        m7328v();
    }

    /* compiled from: FindFragment2.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3940d2 = {"com/niming/weipa/ui/search/fragment/FindFragment2$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.fragment.e$b */
    /* loaded from: classes2.dex */
    public static final class C6316b implements ViewPager.AbstractC1246d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
        }

        C6316b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            FindFragment2 eVar = FindFragment2.this;
            eVar.m7336a(eVar.m7332r(), FindFragment2.this.m7331s());
        }
    }

    /* renamed from: u */
    private final void m7329u() {
        ViewPager viewPager = (ViewPager) m7335b(C5205R.C5207id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager, "viewPager");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(childFragmentManager, "childFragmentManager");
        viewPager.setAdapter(new FindPagerAdapter2(childFragmentManager));
        ((ViewPager) m7335b(C5205R.C5207id.viewPager)).m35130a(new C6316b());
    }

    /* renamed from: v */
    private final void m7328v() {
        ((SmartTabLayout) m7335b(C5205R.C5207id.tabLayout)).setViewPager((ViewPager) m7335b(C5205R.C5207id.viewPager));
    }

    /* renamed from: a */
    public final void m7336a(@NotNull String key, boolean z) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.f31978k = key;
        this.f31979l = z;
        ViewPager viewPager = (ViewPager) m7335b(C5205R.C5207id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager, "viewPager");
        BaseSearchFragment a = m7337a(viewPager.getCurrentItem());
        if (a != null) {
            a.mo7316a(key, z);
        }
    }

    @Nullable
    /* renamed from: a */
    public final BaseSearchFragment m7337a(int i) {
        ViewPager viewPager = (ViewPager) m7335b(C5205R.C5207id.viewPager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager, "viewPager");
        PagerAdapter adapter = viewPager.getAdapter();
        Object a = adapter != null ? adapter.mo6277a((ViewGroup) ((ViewPager) m7335b(C5205R.C5207id.viewPager)), i) : null;
        if (a instanceof BaseSearchFragment) {
            return (BaseSearchFragment) a;
        }
        return null;
    }
}
