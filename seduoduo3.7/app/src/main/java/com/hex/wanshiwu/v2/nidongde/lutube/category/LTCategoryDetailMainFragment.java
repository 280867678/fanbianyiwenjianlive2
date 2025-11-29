package com.hex.wanshiwu.v2.nidongde.lutube.category;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.aiyouni.sdd67.R;
import com.hex.wanshiwu.ui.ViewPagerIndicatorExt;
import com.hex.wanshiwu.v2.core.component.BaseNiDongDeFragment;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import org.jetbrains.annotations.NotNull;
import us.ljj.vip01.C5413R;

/* compiled from: LTCategoryDetailMainFragment.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTCategoryDetailMainFragment */
/* loaded from: classes2.dex */
public final class LTCategoryDetailMainFragment extends BaseNiDongDeFragment {
    @NotNull

    /* renamed from: ea */
    public static final Companion f30647ea = new Companion(null);

    /* renamed from: fa */
    public FragmentStateAdapter f30648fa;

    /* renamed from: ia */
    public String f30651ia;

    /* renamed from: ka */
    public int f30653ka;
    @NotNull

    /* renamed from: ga */
    public final ArrayList<String> f30649ga = CollectionsKt__CollectionsKt.m4210a((Object[]) new String[]{"最新", "热门"});
    @NotNull

    /* renamed from: ha */
    public String f30650ha = "";

    /* renamed from: ja */
    public boolean f30652ja = true;

    /* compiled from: LTCategoryDetailMainFragment.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.category.LTCategoryDetailMainFragment$Companion */
    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final LTCategoryDetailMainFragment m12360a(@NotNull String categoryId, @NotNull String title, int i) {
            Intrinsics.m3923c(categoryId, "categoryId");
            Intrinsics.m3923c(title, "title");
            LTCategoryDetailMainFragment lTCategoryDetailMainFragment = new LTCategoryDetailMainFragment();
            Bundle bundle = new Bundle();
            bundle.putString("key_activity_param_1", categoryId);
            bundle.putString("key_activity_param_title", title);
            bundle.putInt("key_activity_param_platform", i);
            lTCategoryDetailMainFragment.m38703m(bundle);
            return lTCategoryDetailMainFragment;
        }
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ia */
    public int mo8968Ia() {
        return R.layout.fragment_lt_category_detail;
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseFragment
    /* renamed from: Ka */
    public void mo8967Ka() {
        super.mo8967Ka();
        m12373Na();
        m12372Oa();
        m12370Qa();
        m12371Pa();
        m12369Ra();
    }

    @Override // com.hex.wanshiwu.p345v2.core.component.BaseNiDongDeFragment
    /* renamed from: Ma */
    public void mo9177Ma() {
        String string = m38812Da().getString("key_activity_param_1");
        Intrinsics.m3934a((Object) string);
        Intrinsics.m3926b(string, "requireArguments().getString(AppConst.KEY_ACTIVITY_PARAM_1)!!");
        this.f30651ia = string;
        String string2 = m38812Da().getString("key_activity_param_title");
        Intrinsics.m3934a((Object) string2);
        Intrinsics.m3926b(string2, "requireArguments().getString(AppConst.KEY_ACTIVITY_PARAM_TITLE)!!");
        this.f30650ha = string2;
        this.f30653ka = m38812Da().getInt("key_activity_param_platform");
        this.f30652ja = LTPlatformUtil.m12243a(this.f30653ka);
    }

    /* renamed from: Na */
    public final void m12373Na() {
        if (!this.f30652ja) {
            View R = m38794R();
            ((ConstraintLayout) (R == null ? null : R.findViewById(C5413R.C5417id.root_container))).setBackgroundResource(R.color.nana_action_bar_bg);
        }
    }

    /* renamed from: Oa */
    public final void m12372Oa() {
        View R = m38794R();
        View view = null;
        ((TextView) (R == null ? null : R.findViewById(C5413R.C5417id.nav_title))).setText(this.f30650ha);
        View R2 = m38794R();
        TextView textView = (TextView) (R2 == null ? null : R2.findViewById(C5413R.C5417id.nav_title));
        Resources G = m38807G();
        boolean z = this.f30652ja;
        int i = R.color.black;
        textView.setTextColor(G.getColor(z ? R.color.black : R.color.nana_normal_text_color));
        View R3 = m38794R();
        ImageView imageView = (ImageView) (R3 == null ? null : R3.findViewById(C5413R.C5417id.nav_back));
        Resources G2 = m38807G();
        if (!this.f30652ja) {
            i = R.color.nana_normal_text_color;
        }
        imageView.setImageTintList(ColorStateList.valueOf(G2.getColor(i)));
        View R4 = m38794R();
        if (R4 != null) {
            view = R4.findViewById(C5413R.C5417id.nav_back);
        }
        ((ImageView) view).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.c.q.b.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LTCategoryDetailMainFragment.m12367a(LTCategoryDetailMainFragment.this, view2);
            }
        });
    }

    /* renamed from: Pa */
    public final void m12371Pa() {
        View R = m38794R();
        ViewPager2 viewPager2 = (ViewPager2) (R == null ? null : R.findViewById(C5413R.C5417id.view_pager));
        FragmentStateAdapter fragmentStateAdapter = this.f30648fa;
        if (fragmentStateAdapter != null) {
            viewPager2.setAdapter(fragmentStateAdapter);
            FragmentStateAdapter fragmentStateAdapter2 = this.f30648fa;
            if (fragmentStateAdapter2 != null) {
                viewPager2.setOffscreenPageLimit(fragmentStateAdapter2.mo8888b());
            } else {
                Intrinsics.m3918f("pagerAdapter");
                throw null;
            }
        } else {
            Intrinsics.m3918f("pagerAdapter");
            throw null;
        }
    }

    /* renamed from: Qa */
    public final void m12370Qa() {
        this.f30648fa = new FragmentStateAdapter() { // from class: com.hex.wanshiwu.v2.nidongde.lutube.category.LTCategoryDetailMainFragment$initViewPagerAdapter$1
            {
                super(LTCategoryDetailMainFragment.this);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /* renamed from: b */
            public int mo8888b() {
                ArrayList arrayList;
                arrayList = LTCategoryDetailMainFragment.this.f30649ga;
                return arrayList.size();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            @NotNull
            /* renamed from: f */
            public Fragment mo9246f(int i) {
                String str;
                String str2;
                int i2;
                String str3;
                String str4;
                int i3;
                if (i == 0) {
                    LTCategoryDetailVideosFragment.Companion companion = LTCategoryDetailVideosFragment.f30654fa;
                    str3 = LTCategoryDetailMainFragment.this.f30651ia;
                    if (str3 != null) {
                        str4 = LTCategoryDetailMainFragment.this.f30650ha;
                        i3 = LTCategoryDetailMainFragment.this.f30653ka;
                        return companion.m12352a(str3, str4, "time", i3);
                    }
                    Intrinsics.m3918f("categoryId");
                    throw null;
                }
                LTCategoryDetailVideosFragment.Companion companion2 = LTCategoryDetailVideosFragment.f30654fa;
                str = LTCategoryDetailMainFragment.this.f30651ia;
                if (str != null) {
                    str2 = LTCategoryDetailMainFragment.this.f30650ha;
                    i2 = LTCategoryDetailMainFragment.this.f30653ka;
                    return companion2.m12352a(str, str2, "views", i2);
                }
                Intrinsics.m3918f("categoryId");
                throw null;
            }
        };
    }

    /* renamed from: Ra */
    public final void m12369Ra() {
        View view_pager = null;
        if (!this.f30652ja) {
            View R = m38794R();
            ((MagicIndicator) (R == null ? null : R.findViewById(C5413R.C5417id.title_indicator))).setBackgroundResource(R.color.nana_action_bar_bg);
        }
        CommonNavigator commonNavigator = new CommonNavigator(m38810Ea());
        commonNavigator.setAdapter(new LTCategoryDetailMainFragment$initViewPagerIndicator$1(this));
        View R2 = m38794R();
        ((MagicIndicator) (R2 == null ? null : R2.findViewById(C5413R.C5417id.title_indicator))).setNavigator(commonNavigator);
        View R3 = m38794R();
        View title_indicator = R3 == null ? null : R3.findViewById(C5413R.C5417id.title_indicator);
        Intrinsics.m3926b(title_indicator, "title_indicator");
        MagicIndicator magicIndicator = (MagicIndicator) title_indicator;
        View R4 = m38794R();
        if (R4 != null) {
            view_pager = R4.findViewById(C5413R.C5417id.view_pager);
        }
        Intrinsics.m3926b(view_pager, "view_pager");
        ViewPagerIndicatorExt.m14721a(magicIndicator, (ViewPager2) view_pager);
    }

    /* renamed from: a */
    public static final void m12367a(LTCategoryDetailMainFragment this$0, View view) {
        Intrinsics.m3923c(this$0, "this$0");
        this$0.m38814Ca().finish();
    }
}
