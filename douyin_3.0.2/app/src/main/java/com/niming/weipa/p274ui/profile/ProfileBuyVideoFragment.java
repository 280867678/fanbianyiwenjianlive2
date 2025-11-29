package com.niming.weipa.p274ui.profile;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.lili.dwalulu.R;
import com.niming.framework.p267a.EventUtils;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.ProfileAdapterChangeEvent;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p274ui.profile.adapter.CommentViewpagerAdapter;
import com.niming.weipa.utils.CommonExt;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ProfileBuyVideoFragment.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 '2\u00020\u0001:\u0001'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u001dH\u0002J\u0012\u0010\"\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010 H\u0016J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0007R*\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0004j\b\u0012\u0004\u0012\u00020\u0001`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0004j\b\u0012\u0004\u0012\u00020\u0011`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\tR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006("}, m3936d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyVideoFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "dataFragment", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getDataFragment", "()Ljava/util/ArrayList;", "setDataFragment", "(Ljava/util/ArrayList;)V", "tabLayout", "Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "getTabLayout", "()Lcom/ogaclejapan/smarttablayout/SmartTabLayout;", "setTabLayout", "(Lcom/ogaclejapan/smarttablayout/SmartTabLayout;)V", "tabTitle", "", "getTabTitle", "setTabTitle", "viewpager", "Landroidx/viewpager/widget/ViewPager;", "getViewpager", "()Landroidx/viewpager/widget/ViewPager;", "setViewpager", "(Landroidx/viewpager/widget/ViewPager;)V", "getViewRes", "", "initTabLayout", "", "initView", "view", "Landroid/view/View;", "initViewPager", "onClick", "v", "onMessageEvent", "refreshEvent", "Lcom/niming/weipa/model/RefreshEvent;", "Companion", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.f  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class ProfileBuyVideoFragment extends AbstractC4808a {

    /* renamed from: l */
    public static final C5228a f28269l = new C5228a(null);
    @NotNull

    /* renamed from: j */
    public SmartTabLayout f28270j;
    @NotNull

    /* renamed from: k */
    public ViewPager f28271k;
    @NotNull

    /* renamed from: m */
    private ArrayList<String> f28272m;
    @NotNull

    /* renamed from: n */
    private ArrayList<AbstractC4808a> f28273n = CommonExt.m6454a(ProfileBuyShortVideoFragment.m7409t(), ProfileBuyLongVideoFragment.m7430v(), ProfileBuyPrivatePhotoFragment.f28265j.m7416a(), ProfileBuyLouFengFragment.f28262j.m7422a());

    /* renamed from: o */
    private HashMap f28274o;

    /* renamed from: a */
    public View m7408a(int i) {
        if (this.f28274o == null) {
            this.f28274o = new HashMap();
        }
        View view = (View) this.f28274o.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f28274o.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_tab_and_viewpager;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC4808a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m7398w();
    }

    /* renamed from: w */
    public void m7398w() {
        HashMap hashMap = this.f28274o;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public ProfileBuyVideoFragment() {
        StringBuilder sb = new StringBuilder();
        sb.append("短視頻(");
        UserInfo2 userInfo2 = m9134n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
        sb.append(userInfo2.getBuy_short_count());
        sb.append(')');
        StringBuilder sb2 = new StringBuilder();
        sb2.append("長視頻(");
        UserInfo2 userInfo22 = m9134n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
        sb2.append(userInfo22.getBuy_short_count());
        sb2.append(')');
        StringBuilder sb3 = new StringBuilder();
        sb3.append("私照(");
        UserInfo2 userInfo23 = m9134n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
        sb3.append(userInfo23.getBuy_image_count());
        sb3.append(')');
        StringBuilder sb4 = new StringBuilder();
        sb4.append("約炮(");
        UserInfo2 userInfo24 = m9134n();
        Intrinsics.checkExpressionValueIsNotNull(userInfo24, "userInfo2");
        sb4.append(userInfo24.getBuy_floor_count());
        sb4.append(')');
        this.f28272m = CommonExt.m6454a(sb.toString(), sb2.toString(), sb3.toString(), sb4.toString());
    }

    /* renamed from: a */
    public final void m7405a(@NotNull SmartTabLayout smartTabLayout) {
        Intrinsics.checkParameterIsNotNull(smartTabLayout, "<set-?>");
        this.f28270j = smartTabLayout;
    }

    @NotNull
    /* renamed from: s */
    public final SmartTabLayout m7402s() {
        SmartTabLayout smartTabLayout = this.f28270j;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        return smartTabLayout;
    }

    /* renamed from: a */
    public final void m7407a(@NotNull ViewPager viewPager) {
        Intrinsics.checkParameterIsNotNull(viewPager, "<set-?>");
        this.f28271k = viewPager;
    }

    @NotNull
    /* renamed from: t */
    public final ViewPager m7401t() {
        ViewPager viewPager = this.f28271k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        return viewPager;
    }

    /* renamed from: a */
    public final void m7404a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f28272m = arrayList;
    }

    @NotNull
    /* renamed from: u */
    public final ArrayList<String> m7400u() {
        return this.f28272m;
    }

    /* renamed from: b */
    public final void m7403b(@NotNull ArrayList<AbstractC4808a> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f28273n = arrayList;
    }

    @NotNull
    /* renamed from: v */
    public final ArrayList<AbstractC4808a> m7399v() {
        return this.f28273n;
    }

    /* compiled from: ProfileBuyVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/ProfileBuyVideoFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/profile/ProfileBuyVideoFragment;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.f$a */
    /* loaded from: classes2.dex */
    public static final class C5228a {
        private C5228a() {
        }

        public /* synthetic */ C5228a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ProfileBuyVideoFragment m7395a() {
            Bundle bundle = new Bundle();
            ProfileBuyVideoFragment fVar = new ProfileBuyVideoFragment();
            fVar.setArguments(bundle);
            return fVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        super.mo6868a(view);
        View findViewById = view.findViewById(R.id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "view.findViewById(R.id.viewpager)");
        this.f28271k = (ViewPager) findViewById;
        View findViewById2 = view.findViewById(R.id.tabLayout);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "view.findViewById(R.id.tabLayout)");
        this.f28270j = (SmartTabLayout) findViewById2;
        m7397x();
        m7396y();
    }

    /* renamed from: x */
    private final void m7397x() {
        ViewPager viewPager = this.f28271k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager.setAdapter(new CommentViewpagerAdapter(false, this.f28272m, getChildFragmentManager()));
        ViewPager viewPager2 = this.f28271k;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        viewPager2.m31144a(new C5229b());
    }

    /* compiled from: ProfileBuyVideoFragment.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, m3936d2 = {"com/niming/weipa/ui/profile/ProfileBuyVideoFragment$initViewPager$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "state", "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.f$b */
    /* loaded from: classes2.dex */
    public static final class C5229b implements ViewPager.AbstractC1085d {
        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
        }

        C5229b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            EventUtils.m9790c(new ProfileAdapterChangeEvent(false, i));
        }
    }

    /* renamed from: y */
    private final void m7396y() {
        SmartTabLayout smartTabLayout = this.f28270j;
        if (smartTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        }
        ViewPager viewPager = this.f28271k;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        }
        smartTabLayout.setViewPager(viewPager);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m7406a(@NotNull RefreshEvent refreshEvent) {
        Intrinsics.checkParameterIsNotNull(refreshEvent, "refreshEvent");
        if (refreshEvent.getCode() == 27) {
            SmartTabLayout smartTabLayout = this.f28270j;
            if (smartTabLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            }
            View findViewById = smartTabLayout.m6115a(0).findViewById(R.id.custom_text);
            Intrinsics.checkExpressionValueIsNotNull(findViewById, "tabLayout.getTabAt(0).fi…xtView>(R.id.custom_text)");
            StringBuilder sb = new StringBuilder();
            sb.append("短視頻(");
            UserInfo2 userInfo2 = m9134n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            sb.append(userInfo2.getBuy_short_count());
            sb.append(')');
            ((TextView) findViewById).setText(sb.toString());
            SmartTabLayout smartTabLayout2 = this.f28270j;
            if (smartTabLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            }
            View findViewById2 = smartTabLayout2.m6115a(1).findViewById(R.id.custom_text);
            Intrinsics.checkExpressionValueIsNotNull(findViewById2, "tabLayout.getTabAt(1).fi…xtView>(R.id.custom_text)");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("長視頻(");
            UserInfo2 userInfo22 = m9134n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo22, "userInfo2");
            sb2.append(userInfo22.getBuy_long_count());
            sb2.append(')');
            ((TextView) findViewById2).setText(sb2.toString());
            SmartTabLayout smartTabLayout3 = this.f28270j;
            if (smartTabLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            }
            View findViewById3 = smartTabLayout3.m6115a(2).findViewById(R.id.custom_text);
            Intrinsics.checkExpressionValueIsNotNull(findViewById3, "tabLayout.getTabAt(2).fi…xtView>(R.id.custom_text)");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("私照(");
            UserInfo2 userInfo23 = m9134n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo23, "userInfo2");
            sb3.append(userInfo23.getBuy_image_count());
            sb3.append(')');
            ((TextView) findViewById3).setText(sb3.toString());
            SmartTabLayout smartTabLayout4 = this.f28270j;
            if (smartTabLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            }
            View findViewById4 = smartTabLayout4.m6115a(3).findViewById(R.id.custom_text);
            Intrinsics.checkExpressionValueIsNotNull(findViewById4, "tabLayout.getTabAt(3).fi…xtView>(R.id.custom_text)");
            StringBuilder sb4 = new StringBuilder();
            sb4.append("約炮(");
            UserInfo2 userInfo24 = m9134n();
            Intrinsics.checkExpressionValueIsNotNull(userInfo24, "userInfo2");
            sb4.append(userInfo24.getBuy_floor_count());
            sb4.append(')');
            ((TextView) findViewById4).setText(sb4.toString());
        }
    }
}
