package com.cxw.hv_mt.p020ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.hv_mt.bean.NavEntity;
import com.cxw.hv_mt.databinding.MtFragmentHomeBinding;
import com.cxw.hv_mt.net.MtViewModel;
import com.cxw.hv_mt.p020ui.activity.SearchActivity;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.Arrays;

/* renamed from: com.cxw.hv_mt.ui.fragment.HomeFragment */
/* loaded from: classes5.dex */
public final class HomeFragment extends BaseFragment<MtViewModel, MtFragmentHomeBinding> {

    /* renamed from: com.cxw.hv_mt.ui.fragment.HomeFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, SearchActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOo0().observe(this, new Observer<AbstractC1948v0<? extends NavEntity>>() { // from class: com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1

            /* renamed from: com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1 */
            /* loaded from: classes5.dex */
            public static final class C10201 extends AbstractC1943uw implements AbstractC2015wv<NavEntity, C2122zs> {

                /* renamed from: com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1$OooO00o */
                /* loaded from: classes5.dex */
                public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
                    public final /* synthetic */ NavEntity OooO00o;

                    public OooO00o(C10201 r1, NavEntity navEntity) {
                        this.OooO00o = navEntity;
                    }

                    @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                    public final void onConfigureTab(TabLayout.Tab tab, int i) {
                        C1907tw.OooO0o0(tab, "tab");
                        tab.setText(this.OooO00o.get(i).getClassifyTitle());
                    }
                }

                public C10201() {
                    super(1);
                }

                public final void OooO0O0(final NavEntity navEntity) {
                    MtFragmentHomeBinding OooO0oO;
                    C1907tw.OooO0o0(navEntity, "nav");
                    OooO0oO = HomeFragment.this.OooO0oO();
                    TabLayout tabLayout = OooO0oO.OooO0Oo;
                    C1907tw.OooO0Oo(tabLayout, "tabLayout");
                    Object newInstance = C1367ep.class.newInstance();
                    C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
                    C1367ep epVar = (C1367ep) newInstance;
                    epVar.OooO0O0(tabLayout);
                    epVar.OooO0oo(false);
                    epVar.OooOO0(true);
                    epVar.OooO(18.0f);
                    epVar.OooOO0O(20.0f);
                    epVar.OooO00o();
                    ViewPager2 viewPager2 = OooO0oO.OooO0o0;
                    C1907tw.OooO0Oo(viewPager2, "vp2");
                    final HomeFragment homeFragment = HomeFragment.this;
                    viewPager2.setAdapter(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0049: INVOKE  
                          (r1v5 'viewPager2' androidx.viewpager2.widget.ViewPager2)
                          (wrap: androidx.viewpager2.adapter.FragmentStateAdapter : 0x0046: CONSTRUCTOR  (r2v5 androidx.viewpager2.adapter.FragmentStateAdapter A[REMOVE]) = 
                          (r3v2 'homeFragment' com.cxw.hv_mt.ui.fragment.HomeFragment A[DONT_INLINE])
                          (r4v0 'this' com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                          (r5v0 'navEntity' com.cxw.hv_mt.bean.NavEntity A[DONT_INLINE])
                         call: com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1$$special$$inlined$with$lambda$1.<init>(androidx.fragment.app.Fragment, com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1, com.cxw.hv_mt.bean.NavEntity):void type: CONSTRUCTOR)
                         type: VIRTUAL call: androidx.viewpager2.widget.ViewPager2.setAdapter(androidx.recyclerview.widget.RecyclerView$Adapter):void in method: com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1.1.OooO0O0(com.cxw.hv_mt.bean.NavEntity):void, file: classes5.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:280)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:243)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:90)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:62)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:286)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:265)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:369)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:304)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:270)
                        	at java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.util.ArrayList.forEach(ArrayList.java:1257)
                        	at java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:390)
                        	at java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1$$special$$inlined$with$lambda$1, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:302)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:689)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:388)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:142)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:118)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:105)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1017)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:828)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:392)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	... 15 more
                        */
                    /*
                        this = this;
                        java.lang.String r0 = "nav"
                        com.google.android.exoplayer2.util.C1907tw.OooO0o0(r5, r0)
                        com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1 r0 = com.cxw.hv_mt.p020ui.fragment.HomeFragment$createObserver$1.this
                        com.cxw.hv_mt.ui.fragment.HomeFragment r0 = com.cxw.hv_mt.p020ui.fragment.HomeFragment.this
                        com.cxw.hv_mt.databinding.MtFragmentHomeBinding r0 = com.cxw.hv_mt.p020ui.fragment.HomeFragment.OooOOo0(r0)
                        com.google.android.material.tabs.TabLayout r1 = r0.OooO0Oo
                        java.lang.String r2 = "tabLayout"
                        com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r1, r2)
                        java.lang.Class<com.google.android.exoplayer2.util.ep> r2 = com.google.android.exoplayer2.util.C1367ep.class
                        java.lang.Object r2 = r2.newInstance()
                        java.lang.String r3 = "T::class.java.newInstance()"
                        com.google.android.exoplayer2.util.C1907tw.OooO0O0(r2, r3)
                        com.google.android.exoplayer2.util.ep r2 = (com.google.android.exoplayer2.util.C1367ep) r2
                        r2.OooO0O0(r1)
                        r1 = 0
                        r2.OooO0oo(r1)
                        r1 = 1
                        r2.OooOO0(r1)
                        r1 = 1099956224(0x41900000, float:18.0)
                        r2.OooO(r1)
                        r1 = 1101004800(0x41a00000, float:20.0)
                        r2.OooOO0O(r1)
                        r2.OooO00o()
                        androidx.viewpager2.widget.ViewPager2 r1 = r0.OooO0o0
                        java.lang.String r2 = "vp2"
                        com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r1, r2)
                        com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1$$special$$inlined$with$lambda$1 r2 = new com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1$$special$$inlined$with$lambda$1
                        com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1 r3 = com.cxw.hv_mt.p020ui.fragment.HomeFragment$createObserver$1.this
                        com.cxw.hv_mt.ui.fragment.HomeFragment r3 = com.cxw.hv_mt.p020ui.fragment.HomeFragment.this
                        r2.<init>(r3, r4, r5)
                        r1.setAdapter(r2)
                        com.google.android.material.tabs.TabLayoutMediator r1 = new com.google.android.material.tabs.TabLayoutMediator
                        com.google.android.material.tabs.TabLayout r2 = r0.OooO0Oo
                        androidx.viewpager2.widget.ViewPager2 r0 = r0.OooO0o0
                        com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1$OooO00o r3 = new com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$1$OooO00o
                        r3.<init>(r4, r5)
                        r1.<init>(r2, r0, r3)
                        r1.attach()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_mt.p020ui.fragment.HomeFragment$createObserver$1.C10201.OooO0O0(com.cxw.hv_mt.bean.NavEntity):void");
                }

                @Override // com.google.android.exoplayer2.util.AbstractC2015wv
                public /* bridge */ /* synthetic */ C2122zs invoke(NavEntity navEntity) {
                    OooO0O0(navEntity);
                    return C2122zs.OooO00o;
                }
            }

            /* renamed from: com.cxw.hv_mt.ui.fragment.HomeFragment$createObserver$1$OooO00o */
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

            /* renamed from: OooO00o */
            public final void onChanged(AbstractC1948v0<NavEntity> v0Var) {
                HomeFragment homeFragment = HomeFragment.this;
                C1907tw.OooO0Oo(v0Var, "resultState");
                C1268c.OooO0Oo(homeFragment, v0Var, new C10201(), OooO00o.OooO0Oo, null, 8, null);
            }
        });
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO().OooO0O0);
        o00oO0o.Oooo00o();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO().OooO0o();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        ImageView imageView = OooO0oO().OooO0OO;
        C1907tw.OooO0Oo(imageView, "binding.search");
        C1768q.OooO0O0(imageView, 0L, new OooO00o(), 1, null);
    }
}
