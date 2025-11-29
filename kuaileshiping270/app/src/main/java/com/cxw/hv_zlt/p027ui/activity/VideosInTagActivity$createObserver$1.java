package com.cxw.hv_zlt.p027ui.activity;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.hv_zlt.bean.SelectTagNavEntity;
import com.cxw.hv_zlt.databinding.ZltActivityVideosInTagBinding;
import com.cxw.hv_zlt.p027ui.fragment.VideosInTagFragment;
import com.google.android.exoplayer2.util.AbstractC1294cp;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1330dp;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_zlt.ui.activity.VideosInTagActivity$createObserver$1 */
/* loaded from: classes6.dex */
public final class VideosInTagActivity$createObserver$1<T> implements Observer<AbstractC1948v0<? extends SelectTagNavEntity>> {
    public final /* synthetic */ VideosInTagActivity OooO00o;

    /* renamed from: com.cxw.hv_zlt.ui.activity.VideosInTagActivity$createObserver$1$1 */
    /* loaded from: classes6.dex */
    public static final class C10391 extends AbstractC1943uw implements AbstractC2015wv<SelectTagNavEntity, C2122zs> {

        /* renamed from: com.cxw.hv_zlt.ui.activity.VideosInTagActivity$createObserver$1$1$OooO00o */
        /* loaded from: classes6.dex */
        public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
            public final /* synthetic */ SelectTagNavEntity OooO00o;

            public OooO00o(C10391 r1, SelectTagNavEntity selectTagNavEntity) {
                this.OooO00o = selectTagNavEntity;
            }

            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                C1907tw.OooO0o0(tab, "tab");
                tab.setText(this.OooO00o.getTag().get(i).getTag_name());
            }
        }

        public C10391() {
            super(1);
        }

        public final void OooO0O0(final SelectTagNavEntity selectTagNavEntity) {
            ZltActivityVideosInTagBinding OooO0Oo;
            C1907tw.OooO0o0(selectTagNavEntity, GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION);
            OooO0Oo = VideosInTagActivity$createObserver$1.this.OooO00o.OooO0Oo();
            TabLayout tabLayout = OooO0Oo.OooO0Oo;
            C1907tw.OooO0Oo(tabLayout, "tabLayout");
            Object newInstance = C1330dp.class.newInstance();
            C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
            AbstractC1294cp cpVar = (AbstractC1294cp) newInstance;
            cpVar.OooO0OO(tabLayout);
            C1330dp dpVar = (C1330dp) cpVar;
            dpVar.OooO0oO(C1257bp.OooO0O0(36));
            dpVar.OooO(C1257bp.OooO0O0(76));
            dpVar.OooO0O0();
            TabLayout tabLayout2 = OooO0Oo.OooO0Oo;
            C1907tw.OooO0Oo(tabLayout2, "tabLayout");
            Object newInstance2 = C1367ep.class.newInstance();
            C1907tw.OooO0O0(newInstance2, "T::class.java.newInstance()");
            C1367ep epVar = (C1367ep) newInstance2;
            epVar.OooO0O0(tabLayout2);
            epVar.OooO(20.0f);
            epVar.OooOO0O(20.0f);
            ViewPager2 viewPager2 = OooO0Oo.OooO0o0;
            C1907tw.OooO0Oo(viewPager2, "vp2");
            final VideosInTagActivity videosInTagActivity = VideosInTagActivity$createObserver$1.this.OooO00o;
            viewPager2.setAdapter(new FragmentStateAdapter(videosInTagActivity) { // from class: com.cxw.hv_zlt.ui.activity.VideosInTagActivity$createObserver$1$1$$special$$inlined$with$lambda$1
                @Override // androidx.viewpager2.adapter.FragmentStateAdapter
                public Fragment createFragment(int i) {
                    String OooOOOO;
                    int OooOOO;
                    VideosInTagFragment.OooO00o oooO00o = VideosInTagFragment.OooOOOo;
                    String str = (String) C2048xr.OooO0O0(VideosInTagActivity$createObserver$1.this.OooO00o.getIntent(), "CategoryName", null, 2, null);
                    if (str == null) {
                        str = "";
                    }
                    String tag_name = selectTagNavEntity.getTag().get(i).getTag_name();
                    OooOOOO = VideosInTagActivity$createObserver$1.this.OooO00o.OooOOOO();
                    OooOOO = VideosInTagActivity$createObserver$1.this.OooO00o.OooOOO();
                    return oooO00o.OooO00o(str, tag_name, OooOOOO, OooOOO);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public int getItemCount() {
                    return selectTagNavEntity.getTag().size();
                }
            });
            new TabLayoutMediator(OooO0Oo.OooO0Oo, OooO0Oo.OooO0o0, new OooO00o(this, selectTagNavEntity)).attach();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(SelectTagNavEntity selectTagNavEntity) {
            OooO0O0(selectTagNavEntity);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.VideosInTagActivity$createObserver$1$OooO00o */
    /* loaded from: classes6.dex */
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

    public VideosInTagActivity$createObserver$1(VideosInTagActivity videosInTagActivity) {
        this.OooO00o = videosInTagActivity;
    }

    /* renamed from: OooO00o */
    public final void onChanged(AbstractC1948v0<SelectTagNavEntity> v0Var) {
        VideosInTagActivity videosInTagActivity = this.OooO00o;
        C1907tw.OooO0Oo(v0Var, "resultState");
        C1268c.OooO0OO(videosInTagActivity, v0Var, new C10391(), OooO00o.OooO0Oo, null, 8, null);
    }
}
