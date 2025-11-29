package com.cxw.hv_mhsp.p017ui.fragment;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_mhsp.bean.NavEntity;
import com.cxw.hv_mhsp.databinding.MhspFragmentHomeBinding;
import com.cxw.hv_mhsp.p017ui.activity.NavTypeMoreActivity;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.Arrays;

/* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeFragment$createObserver$1 */
/* loaded from: classes5.dex */
public final class HomeFragment$createObserver$1<T> implements Observer<AbstractC1948v0<? extends NavEntity>> {
    public final /* synthetic */ HomeFragment OooO00o;

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeFragment$createObserver$1$1 */
    /* loaded from: classes5.dex */
    public static final class C10181 extends AbstractC1943uw implements AbstractC2015wv<NavEntity, C2122zs> {

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeFragment$createObserver$1$1$OooO00o */
        /* loaded from: classes5.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
            public final /* synthetic */ NavEntity OooO0o0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(NavEntity navEntity) {
                super(1);
                this.OooO0o0 = navEntity;
            }

            public final void OooO0O0(View view) {
                C1907tw.OooO0o0(view, "it");
                HomeFragment homeFragment = HomeFragment$createObserver$1.this.OooO00o;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("Nav", this.OooO0o0)};
                FragmentActivity activity = homeFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, NavTypeMoreActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
                OooO0O0(view);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeFragment$createObserver$1$1$OooO0O0 */
        /* loaded from: classes5.dex */
        public static final class OooO0O0 implements TabLayoutMediator.TabConfigurationStrategy {
            public final /* synthetic */ NavEntity OooO00o;

            public OooO0O0(C10181 r1, NavEntity navEntity) {
                this.OooO00o = navEntity;
            }

            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                C1907tw.OooO0o0(tab, "tab");
                tab.setText(this.OooO00o.getNav().get(i).getNav_title());
            }
        }

        public C10181() {
            super(1);
        }

        public final void OooO0O0(final NavEntity navEntity) {
            MhspFragmentHomeBinding OooO0oO;
            C1907tw.OooO0o0(navEntity, "T");
            OooO0oO = HomeFragment$createObserver$1.this.OooO00o.OooO0oO();
            ImageView imageView = OooO0oO.OooO0OO;
            C1907tw.OooO0Oo(imageView, "navMore");
            C1768q.OooO0O0(imageView, 0L, new OooO00o(navEntity), 1, null);
            ViewPager2 viewPager2 = OooO0oO.OooO0o;
            C1907tw.OooO0Oo(viewPager2, "vp2");
            final HomeFragment homeFragment = HomeFragment$createObserver$1.this.OooO00o;
            viewPager2.setAdapter(new FragmentStateAdapter(homeFragment, this, navEntity) { // from class: com.cxw.hv_mhsp.ui.fragment.HomeFragment$createObserver$1$1$$special$$inlined$with$lambda$2
                public final /* synthetic */ NavEntity OooO00o;

                {
                    this.OooO00o = navEntity;
                }

                @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                public Fragment createFragment(int i) {
                    if (i == 1) {
                        return NavInRecFragment.OooOO0o.OooO00o();
                    }
                    if (this.OooO00o.getNav().get(i).getNav_state() == 1) {
                        return HomeNavStateOneFragment.OooOOO.OooO00o(i, this.OooO00o.getNav().get(i));
                    }
                    return HomeNavStateTwoFragment.OooOOO0.OooO00o(i, this.OooO00o.getNav().get(i));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public int getItemCount() {
                    return this.OooO00o.getNav().size();
                }
            });
            TabLayout tabLayout = OooO0oO.OooO0o0;
            C1907tw.OooO0Oo(tabLayout, "tabLayout");
            Object newInstance = C1367ep.class.newInstance();
            C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
            C1367ep epVar = (C1367ep) newInstance;
            epVar.OooO0O0(tabLayout);
            epVar.OooO0oo(false);
            epVar.OooOO0(true);
            epVar.OooO(14.0f);
            epVar.OooOO0O(16.0f);
            epVar.OooO00o();
            new TabLayoutMediator(OooO0oO.OooO0o0, OooO0oO.OooO0o, new OooO0O0(this, navEntity)).attach();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(NavEntity navEntity) {
            OooO0O0(navEntity);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.fragment.HomeFragment$createObserver$1$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(C2057y yVar) {
            C1907tw.OooO0o0(yVar, "it");
            C1387f8.OooO0o(yVar.OooO00o(), new Object[0]);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(C2057y yVar) {
            OooO0O0(yVar);
            return C2122zs.OooO00o;
        }
    }

    public HomeFragment$createObserver$1(HomeFragment homeFragment) {
        this.OooO00o = homeFragment;
    }

    /* renamed from: OooO00o */
    public final void onChanged(AbstractC1948v0<NavEntity> v0Var) {
        HomeFragment homeFragment = this.OooO00o;
        C1907tw.OooO0Oo(v0Var, "resultState");
        C1268c.OooO0Oo(homeFragment, v0Var, new C10181(), OooO00o.OooO0Oo, null, 8, null);
    }
}
