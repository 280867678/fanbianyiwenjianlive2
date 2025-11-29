package com.cxw.hv_m91.p016ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.hv_m91.databinding.M91TabAndVp2LayoutBinding;
import com.cxw.hv_m91.net.M91ViewModel;
import com.cxw.hv_m91.p016ui.activity.LabelsActivity;
import com.cxw.hv_m91.p016ui.activity.SearchActivity;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1201a5;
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
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.noober.background.view.BLTextView;
import java.util.Arrays;

/* renamed from: com.cxw.hv_m91.ui.fragment.ShortVideoFragment */
/* loaded from: classes4.dex */
public final class ShortVideoFragment extends BaseFragment<M91ViewModel, M91TabAndVp2LayoutBinding> {

    /* renamed from: com.cxw.hv_m91.ui.fragment.ShortVideoFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = ShortVideoFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, LabelsActivity.class);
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

    /* renamed from: com.cxw.hv_m91.ui.fragment.ShortVideoFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = ShortVideoFragment.this.getActivity();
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
        OooO().OoooO00().observe(this, new Observer<AbstractC1948v0<? extends C1201a5>>() { // from class: com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1

            /* renamed from: com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1 */
            /* loaded from: classes4.dex */
            public static final class C10151 extends AbstractC1943uw implements AbstractC2015wv<C1201a5, C2122zs> {

                /* renamed from: com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1$OooO00o */
                /* loaded from: classes4.dex */
                public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
                    public final /* synthetic */ C1201a5 OooO00o;

                    public OooO00o(C10151 r1, C1201a5 a5Var) {
                        this.OooO00o = a5Var;
                    }

                    @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                    public final void onConfigureTab(TabLayout.Tab tab, int i) {
                        C1907tw.OooO0o0(tab, "tab");
                        tab.setText(this.OooO00o.OooO0O0().get(i).OooO00o());
                    }
                }

                public C10151() {
                    super(1);
                }

                public final void OooO0O0(final C1201a5 a5Var) {
                    M91TabAndVp2LayoutBinding OooO0oO;
                    C1907tw.OooO0o0(a5Var, GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION);
                    OooO0oO = ShortVideoFragment.this.OooO0oO();
                    TabLayout tabLayout = OooO0oO.OooO0o0;
                    C1907tw.OooO0Oo(tabLayout, "tabLayout");
                    Object newInstance = C1367ep.class.newInstance();
                    C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
                    C1367ep epVar = (C1367ep) newInstance;
                    epVar.OooO0O0(tabLayout);
                    epVar.OooO00o();
                    ViewPager2 viewPager2 = OooO0oO.OooO0o;
                    C1907tw.OooO0Oo(viewPager2, "vp2");
                    final ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
                    viewPager2.setAdapter(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0037: INVOKE  
                          (r1v1 'viewPager2' androidx.viewpager2.widget.ViewPager2)
                          (wrap: androidx.viewpager2.adapter.FragmentStateAdapter : 0x0034: CONSTRUCTOR  (r2v5 androidx.viewpager2.adapter.FragmentStateAdapter A[REMOVE]) = 
                          (r3v2 'shortVideoFragment' com.cxw.hv_m91.ui.fragment.ShortVideoFragment A[DONT_INLINE])
                          (r4v0 'this' com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                          (r5v0 'a5Var' com.google.android.exoplayer2.util.a5 A[DONT_INLINE])
                         call: com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1$$special$$inlined$with$lambda$1.<init>(androidx.fragment.app.Fragment, com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1, com.google.android.exoplayer2.util.a5):void type: CONSTRUCTOR)
                         type: VIRTUAL call: androidx.viewpager2.widget.ViewPager2.setAdapter(androidx.recyclerview.widget.RecyclerView$Adapter):void in method: com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1.1.OooO0O0(com.google.android.exoplayer2.util.a5):void, file: classes4.dex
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1$$special$$inlined$with$lambda$1, state: NOT_LOADED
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
                        java.lang.String r0 = "n"
                        com.google.android.exoplayer2.util.C1907tw.OooO0o0(r5, r0)
                        com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1 r0 = com.cxw.hv_m91.p016ui.fragment.ShortVideoFragment$createObserver$1.this
                        com.cxw.hv_m91.ui.fragment.ShortVideoFragment r0 = com.cxw.hv_m91.p016ui.fragment.ShortVideoFragment.this
                        com.cxw.hv_m91.databinding.M91TabAndVp2LayoutBinding r0 = com.cxw.hv_m91.p016ui.fragment.ShortVideoFragment.OooOOo0(r0)
                        com.google.android.material.tabs.TabLayout r1 = r0.OooO0o0
                        java.lang.String r2 = "tabLayout"
                        com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r1, r2)
                        java.lang.Class<com.google.android.exoplayer2.util.ep> r2 = com.google.android.exoplayer2.util.C1367ep.class
                        java.lang.Object r2 = r2.newInstance()
                        java.lang.String r3 = "T::class.java.newInstance()"
                        com.google.android.exoplayer2.util.C1907tw.OooO0O0(r2, r3)
                        com.google.android.exoplayer2.util.ep r2 = (com.google.android.exoplayer2.util.C1367ep) r2
                        r2.OooO0O0(r1)
                        r2.OooO00o()
                        androidx.viewpager2.widget.ViewPager2 r1 = r0.OooO0o
                        java.lang.String r2 = "vp2"
                        com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r1, r2)
                        com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1$$special$$inlined$with$lambda$1 r2 = new com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1$$special$$inlined$with$lambda$1
                        com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1 r3 = com.cxw.hv_m91.p016ui.fragment.ShortVideoFragment$createObserver$1.this
                        com.cxw.hv_m91.ui.fragment.ShortVideoFragment r3 = com.cxw.hv_m91.p016ui.fragment.ShortVideoFragment.this
                        r2.<init>(r3, r4, r5)
                        r1.setAdapter(r2)
                        com.google.android.material.tabs.TabLayoutMediator r1 = new com.google.android.material.tabs.TabLayoutMediator
                        com.google.android.material.tabs.TabLayout r2 = r0.OooO0o0
                        androidx.viewpager2.widget.ViewPager2 r0 = r0.OooO0o
                        com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1$OooO00o r3 = new com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$1$OooO00o
                        r3.<init>(r4, r5)
                        r1.<init>(r2, r0, r3)
                        r1.attach()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_m91.p016ui.fragment.ShortVideoFragment$createObserver$1.C10151.OooO0O0(com.google.android.exoplayer2.util.a5):void");
                }

                @Override // com.google.android.exoplayer2.util.AbstractC2015wv
                public /* bridge */ /* synthetic */ C2122zs invoke(C1201a5 a5Var) {
                    OooO0O0(a5Var);
                    return C2122zs.OooO00o;
                }
            }

            /* renamed from: com.cxw.hv_m91.ui.fragment.ShortVideoFragment$createObserver$1$OooO00o */
            /* loaded from: classes4.dex */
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
            public final void onChanged(AbstractC1948v0<C1201a5> v0Var) {
                ShortVideoFragment shortVideoFragment = ShortVideoFragment.this;
                C1907tw.OooO0Oo(v0Var, "resultState");
                C1268c.OooO0Oo(shortVideoFragment, v0Var, new C10151(), OooO00o.OooO0Oo, null, 8, null);
            }
        });
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO().OooO0Oo);
        o00oO0o.Oooooo(true);
        o00oO0o.Oooo00o();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO().OooOooo();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        ImageView imageView = OooO0oO().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.more");
        C1768q.OooO0O0(imageView, 0L, new OooO00o(), 1, null);
        BLTextView bLTextView = OooO0oO().OooO0OO;
        C1907tw.OooO0Oo(bLTextView, "binding.search");
        C1768q.OooO0O0(bLTextView, 0L, new OooO0O0(), 1, null);
    }
}
