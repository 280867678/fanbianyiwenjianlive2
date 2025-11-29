package com.cxw.hv_mmsh.p019ui.fragment;

import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.hv_mmsh.bean.AvNavEntity;
import com.cxw.hv_mmsh.databinding.MmspFragmentAvBinding;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_mmsh.ui.fragment.AvFragment */
/* loaded from: classes5.dex */
public final class AvFragment extends BaseFragment<MmSpViewModel, MmspFragmentAvBinding> {
    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0O0().observe(this, new Observer<AbstractC1948v0<? extends AvNavEntity>>() { // from class: com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1

            /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1 */
            /* loaded from: classes5.dex */
            public static final class C10191 extends AbstractC1943uw implements AbstractC2015wv<AvNavEntity, C2122zs> {

                /* renamed from: com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1$OooO00o */
                /* loaded from: classes5.dex */
                public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
                    public final /* synthetic */ AvNavEntity OooO00o;

                    public OooO00o(C10191 r1, AvNavEntity avNavEntity) {
                        this.OooO00o = avNavEntity;
                    }

                    @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                    public final void onConfigureTab(TabLayout.Tab tab, int i) {
                        C1907tw.OooO0o0(tab, "tab");
                        tab.setText(this.OooO00o.get(i).getClassifyTitle());
                    }
                }

                public C10191() {
                    super(1);
                }

                public final void OooO0O0(final AvNavEntity avNavEntity) {
                    MmspFragmentAvBinding OooO0oO;
                    C1907tw.OooO0o0(avNavEntity, GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION);
                    OooO0oO = AvFragment.this.OooO0oO();
                    C1934un o00oO0o = C1934un.o00oO0o(AvFragment.this);
                    o00oO0o.Ooooooo(OooO0oO.OooO0O0);
                    o00oO0o.Oooooo(true);
                    o00oO0o.Oooo00o();
                    ViewPager2 viewPager2 = OooO0oO.OooO0Oo;
                    C1907tw.OooO0Oo(viewPager2, "vp2");
                    final AvFragment avFragment = AvFragment.this;
                    viewPager2.setAdapter(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0031: INVOKE  
                          (r1v3 'viewPager2' androidx.viewpager2.widget.ViewPager2)
                          (wrap: androidx.viewpager2.adapter.FragmentStateAdapter : 0x002e: CONSTRUCTOR  (r2v3 androidx.viewpager2.adapter.FragmentStateAdapter A[REMOVE]) = 
                          (r3v1 'avFragment' com.cxw.hv_mmsh.ui.fragment.AvFragment A[DONT_INLINE])
                          (r4v0 'this' com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                          (r5v0 'avNavEntity' com.cxw.hv_mmsh.bean.AvNavEntity A[DONT_INLINE])
                         call: com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1$$special$$inlined$with$lambda$1.<init>(androidx.fragment.app.Fragment, com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1, com.cxw.hv_mmsh.bean.AvNavEntity):void type: CONSTRUCTOR)
                         type: VIRTUAL call: androidx.viewpager2.widget.ViewPager2.setAdapter(androidx.recyclerview.widget.RecyclerView$Adapter):void in method: com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1.1.OooO0O0(com.cxw.hv_mmsh.bean.AvNavEntity):void, file: classes5.dex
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1$$special$$inlined$with$lambda$1, state: NOT_LOADED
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
                        com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1 r0 = com.cxw.hv_mmsh.p019ui.fragment.AvFragment$createObserver$1.this
                        com.cxw.hv_mmsh.ui.fragment.AvFragment r0 = com.cxw.hv_mmsh.p019ui.fragment.AvFragment.this
                        com.cxw.hv_mmsh.databinding.MmspFragmentAvBinding r0 = com.cxw.hv_mmsh.p019ui.fragment.AvFragment.OooOOo0(r0)
                        com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1 r1 = com.cxw.hv_mmsh.p019ui.fragment.AvFragment$createObserver$1.this
                        com.cxw.hv_mmsh.ui.fragment.AvFragment r1 = com.cxw.hv_mmsh.p019ui.fragment.AvFragment.this
                        com.google.android.exoplayer2.util.un r1 = com.google.android.exoplayer2.util.C1934un.o00oO0o(r1)
                        android.widget.LinearLayout r2 = r0.OooO0O0
                        r1.Ooooooo(r2)
                        r2 = 1
                        r1.Oooooo(r2)
                        r1.Oooo00o()
                        androidx.viewpager2.widget.ViewPager2 r1 = r0.OooO0Oo
                        java.lang.String r2 = "vp2"
                        com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r1, r2)
                        com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1$$special$$inlined$with$lambda$1 r2 = new com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1$$special$$inlined$with$lambda$1
                        com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1 r3 = com.cxw.hv_mmsh.p019ui.fragment.AvFragment$createObserver$1.this
                        com.cxw.hv_mmsh.ui.fragment.AvFragment r3 = com.cxw.hv_mmsh.p019ui.fragment.AvFragment.this
                        r2.<init>(r3, r4, r5)
                        r1.setAdapter(r2)
                        com.google.android.material.tabs.TabLayoutMediator r1 = new com.google.android.material.tabs.TabLayoutMediator
                        com.google.android.material.tabs.TabLayout r2 = r0.OooO0OO
                        androidx.viewpager2.widget.ViewPager2 r0 = r0.OooO0Oo
                        com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1$OooO00o r3 = new com.cxw.hv_mmsh.ui.fragment.AvFragment$createObserver$1$1$OooO00o
                        r3.<init>(r4, r5)
                        r1.<init>(r2, r0, r3)
                        r1.attach()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_mmsh.p019ui.fragment.AvFragment$createObserver$1.C10191.OooO0O0(com.cxw.hv_mmsh.bean.AvNavEntity):void");
                }

                @Override // com.google.android.exoplayer2.util.AbstractC2015wv
                public /* bridge */ /* synthetic */ C2122zs invoke(AvNavEntity avNavEntity) {
                    OooO0O0(avNavEntity);
                    return C2122zs.OooO00o;
                }
            }

            /* renamed from: OooO00o */
            public final void onChanged(AbstractC1948v0<AvNavEntity> v0Var) {
                AvFragment avFragment = AvFragment.this;
                C1907tw.OooO0Oo(v0Var, "resultState");
                C1268c.OooO0Oo(avFragment, v0Var, new C10191(), null, null, 12, null);
            }
        });
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO().OooO0o0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }
}
