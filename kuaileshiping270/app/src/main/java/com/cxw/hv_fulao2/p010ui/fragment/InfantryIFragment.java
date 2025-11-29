package com.cxw.hv_fulao2.p010ui.fragment;

import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.hv_fulao2.bean.NavEntity;
import com.cxw.hv_fulao2.databinding.Fl2NavVp2LayoutBinding;
import com.cxw.hv_fulao2.net.Fl2ViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2024x3;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIFragment */
/* loaded from: classes4.dex */
public final class InfantryIFragment extends BaseFragment<Fl2ViewModel, Fl2NavVp2LayoutBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOoo().observe(this, new Observer<AbstractC1948v0<? extends NavEntity>>() { // from class: com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1

            /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1 */
            /* loaded from: classes4.dex */
            public static final class C09961 extends AbstractC1943uw implements AbstractC2015wv<NavEntity, C2122zs> {

                /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1$OooO00o */
                /* loaded from: classes4.dex */
                public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
                    public final /* synthetic */ NavEntity OooO00o;

                    public OooO00o(C09961 r1, NavEntity navEntity) {
                        this.OooO00o = navEntity;
                    }

                    @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                    public final void onConfigureTab(TabLayout.Tab tab, int i) {
                        C1907tw.OooO0o0(tab, "tab");
                        tab.setText(this.OooO00o.getMenus().getUncover().get(i).getMenu_name());
                    }
                }

                public C09961() {
                    super(1);
                }

                public final void OooO0O0(final NavEntity navEntity) {
                    Fl2NavVp2LayoutBinding OooO0oO;
                    C1907tw.OooO0o0(navEntity, WebvttCueParser.TAG_VOICE);
                    OooO0oO = InfantryIFragment.this.OooO0oO();
                    ViewPager2 viewPager2 = OooO0oO.OooO0o;
                    C1907tw.OooO0Oo(viewPager2, "vp2");
                    final InfantryIFragment infantryIFragment = InfantryIFragment.this;
                    viewPager2.setAdapter(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001d: INVOKE  
                          (r1v0 'viewPager2' androidx.viewpager2.widget.ViewPager2)
                          (wrap: androidx.viewpager2.adapter.FragmentStateAdapter : 0x001a: CONSTRUCTOR  (r2v1 androidx.viewpager2.adapter.FragmentStateAdapter A[REMOVE]) = 
                          (r3v1 'infantryIFragment' com.cxw.hv_fulao2.ui.fragment.InfantryIFragment A[DONT_INLINE])
                          (r4v0 'this' com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                          (r5v0 'navEntity' com.cxw.hv_fulao2.bean.NavEntity A[DONT_INLINE])
                         call: com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1$$special$$inlined$with$lambda$1.<init>(androidx.fragment.app.Fragment, com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1, com.cxw.hv_fulao2.bean.NavEntity):void type: CONSTRUCTOR)
                         type: VIRTUAL call: androidx.viewpager2.widget.ViewPager2.setAdapter(androidx.recyclerview.widget.RecyclerView$Adapter):void in method: com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1.1.OooO0O0(com.cxw.hv_fulao2.bean.NavEntity):void, file: classes4.dex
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1$$special$$inlined$with$lambda$1, state: NOT_LOADED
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
                        java.lang.String r0 = "v"
                        com.google.android.exoplayer2.util.C1907tw.OooO0o0(r5, r0)
                        com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1 r0 = com.cxw.hv_fulao2.p010ui.fragment.InfantryIFragment$createObserver$1.this
                        com.cxw.hv_fulao2.ui.fragment.InfantryIFragment r0 = com.cxw.hv_fulao2.p010ui.fragment.InfantryIFragment.this
                        com.cxw.hv_fulao2.databinding.Fl2NavVp2LayoutBinding r0 = com.cxw.hv_fulao2.p010ui.fragment.InfantryIFragment.OooOOo0(r0)
                        androidx.viewpager2.widget.ViewPager2 r1 = r0.OooO0o
                        java.lang.String r2 = "vp2"
                        com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r1, r2)
                        com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1$$special$$inlined$with$lambda$1 r2 = new com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1$$special$$inlined$with$lambda$1
                        com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1 r3 = com.cxw.hv_fulao2.p010ui.fragment.InfantryIFragment$createObserver$1.this
                        com.cxw.hv_fulao2.ui.fragment.InfantryIFragment r3 = com.cxw.hv_fulao2.p010ui.fragment.InfantryIFragment.this
                        r2.<init>(r3, r4, r5)
                        r1.setAdapter(r2)
                        com.google.android.material.tabs.TabLayoutMediator r1 = new com.google.android.material.tabs.TabLayoutMediator
                        com.google.android.material.tabs.TabLayout r2 = r0.OooO0Oo
                        androidx.viewpager2.widget.ViewPager2 r0 = r0.OooO0o
                        com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1$OooO00o r3 = new com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$1$OooO00o
                        r3.<init>(r4, r5)
                        r1.<init>(r2, r0, r3)
                        r1.attach()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_fulao2.p010ui.fragment.InfantryIFragment$createObserver$1.C09961.OooO0O0(com.cxw.hv_fulao2.bean.NavEntity):void");
                }

                @Override // com.google.android.exoplayer2.util.AbstractC2015wv
                public /* bridge */ /* synthetic */ C2122zs invoke(NavEntity navEntity) {
                    OooO0O0(navEntity);
                    return C2122zs.OooO00o;
                }
            }

            /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIFragment$createObserver$1$OooO00o */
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
            public final void onChanged(AbstractC1948v0<NavEntity> v0Var) {
                InfantryIFragment infantryIFragment = InfantryIFragment.this;
                C1907tw.OooO0Oo(v0Var, "resultState");
                C1268c.OooO0Oo(infantryIFragment, v0Var, new C09961(), OooO00o.OooO0Oo, null, 8, null);
            }
        });
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        this.OooO.clear();
        this.OooO.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        this.OooO.put("path", "v1/menu/type");
        this.OooO.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooO0oo(C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooO)));
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }
}
