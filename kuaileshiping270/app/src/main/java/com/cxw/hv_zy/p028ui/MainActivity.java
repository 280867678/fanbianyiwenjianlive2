package com.cxw.hv_zy.p028ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_zy.bean.HomeNavEntity;
import com.cxw.hv_zy.bean.UserEntity;
import com.cxw.hv_zy.databinding.ZyTabVp2LayoutBinding;
import com.cxw.hv_zy.net.ZYViewModel;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.u50;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

@Router(path = "/ZY/MainActivity")
/* renamed from: com.cxw.hv_zy.ui.MainActivity */
/* loaded from: classes6.dex */
public final class MainActivity extends BaseActivity<ZYViewModel, ZyTabVp2LayoutBinding> {
    public final Map<String, Object> OooO0oO = new LinkedHashMap();

    /* renamed from: com.cxw.hv_zy.ui.MainActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends UserEntity>> {

        /* renamed from: com.cxw.hv_zy.ui.MainActivity$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C3001OooO00o extends AbstractC1943uw implements AbstractC2015wv<UserEntity, C2122zs> {
            public C3001OooO00o() {
                super(1);
            }

            public final void OooO0O0(UserEntity userEntity) {
                C1907tw.OooO0o0(userEntity, WebvttCueParser.TAG_UNDERLINE);
                C1450h1.OooO0O0.OooO0o0("LLMToken", userEntity.getToken());
                C1450h1.OooO0O0.OooO0o0("ZYImgUrl", userEntity.getImgDomain());
                C1450h1.OooO0O0.OooO0o0("M3U8", 1);
                MainActivity.this.OooO0o0().OooOO0o();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(UserEntity userEntity) {
                OooO0O0(userEntity);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<UserEntity> v0Var) {
            MainActivity mainActivity = MainActivity.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0OO(mainActivity, v0Var, new C3001OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_zy.ui.MainActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            MainActivity mainActivity = MainActivity.this;
            Intent intent = new Intent(mainActivity, SearchActivity.class);
            C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(new C1795qs[0], 0));
            mainActivity.startActivity(intent);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
        OooO0o0().OooO0oO().observe(this, new OooO00o());
        OooO0o0().OooO0o0().observe(this, new Observer<AbstractC1948v0<? extends HomeNavEntity>>() { // from class: com.cxw.hv_zy.ui.MainActivity$createObserver$2

            /* renamed from: com.cxw.hv_zy.ui.MainActivity$createObserver$2$1 */
            /* loaded from: classes6.dex */
            public static final class C10411 extends AbstractC1943uw implements AbstractC2015wv<HomeNavEntity, C2122zs> {

                /* renamed from: com.cxw.hv_zy.ui.MainActivity$createObserver$2$1$OooO00o */
                /* loaded from: classes6.dex */
                public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
                    public final /* synthetic */ HomeNavEntity OooO00o;

                    public OooO00o(C10411 r1, HomeNavEntity homeNavEntity) {
                        this.OooO00o = homeNavEntity;
                    }

                    @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
                    public final void onConfigureTab(TabLayout.Tab tab, int i) {
                        C1907tw.OooO0o0(tab, "tab");
                        tab.setText(this.OooO00o.get(i).getClassifyTitle());
                    }
                }

                public C10411() {
                    super(1);
                }

                public final void OooO0O0(final HomeNavEntity homeNavEntity) {
                    ZyTabVp2LayoutBinding OooO0Oo;
                    C1907tw.OooO0o0(homeNavEntity, "h");
                    OooO0Oo = MainActivity.this.OooO0Oo();
                    ViewPager2 viewPager2 = OooO0Oo.OooO0Oo;
                    C1907tw.OooO0Oo(viewPager2, "vp2");
                    final MainActivity mainActivity = MainActivity.this;
                    viewPager2.setAdapter(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001d: INVOKE  
                          (r1v0 'viewPager2' androidx.viewpager2.widget.ViewPager2)
                          (wrap: androidx.viewpager2.adapter.FragmentStateAdapter : 0x001a: CONSTRUCTOR  (r2v1 androidx.viewpager2.adapter.FragmentStateAdapter A[REMOVE]) = 
                          (r3v1 'mainActivity' com.cxw.hv_zy.ui.MainActivity A[DONT_INLINE])
                          (r4v0 'this' com.cxw.hv_zy.ui.MainActivity$createObserver$2$1 A[DONT_INLINE, IMMUTABLE_TYPE, THIS])
                          (r5v0 'homeNavEntity' com.cxw.hv_zy.bean.HomeNavEntity A[DONT_INLINE])
                         call: com.cxw.hv_zy.ui.MainActivity$createObserver$2$1$$special$$inlined$with$lambda$1.<init>(androidx.fragment.app.FragmentActivity, com.cxw.hv_zy.ui.MainActivity$createObserver$2$1, com.cxw.hv_zy.bean.HomeNavEntity):void type: CONSTRUCTOR)
                         type: VIRTUAL call: androidx.viewpager2.widget.ViewPager2.setAdapter(androidx.recyclerview.widget.RecyclerView$Adapter):void in method: com.cxw.hv_zy.ui.MainActivity$createObserver$2.1.OooO0O0(com.cxw.hv_zy.bean.HomeNavEntity):void, file: classes6.dex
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.cxw.hv_zy.ui.MainActivity$createObserver$2$1$$special$$inlined$with$lambda$1, state: NOT_LOADED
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
                        java.lang.String r0 = "h"
                        com.google.android.exoplayer2.util.C1907tw.OooO0o0(r5, r0)
                        com.cxw.hv_zy.ui.MainActivity$createObserver$2 r0 = com.cxw.hv_zy.p028ui.MainActivity$createObserver$2.this
                        com.cxw.hv_zy.ui.MainActivity r0 = com.cxw.hv_zy.p028ui.MainActivity.this
                        com.cxw.hv_zy.databinding.ZyTabVp2LayoutBinding r0 = com.cxw.hv_zy.p028ui.MainActivity.OooOO0O(r0)
                        androidx.viewpager2.widget.ViewPager2 r1 = r0.OooO0Oo
                        java.lang.String r2 = "vp2"
                        com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r1, r2)
                        com.cxw.hv_zy.ui.MainActivity$createObserver$2$1$$special$$inlined$with$lambda$1 r2 = new com.cxw.hv_zy.ui.MainActivity$createObserver$2$1$$special$$inlined$with$lambda$1
                        com.cxw.hv_zy.ui.MainActivity$createObserver$2 r3 = com.cxw.hv_zy.p028ui.MainActivity$createObserver$2.this
                        com.cxw.hv_zy.ui.MainActivity r3 = com.cxw.hv_zy.p028ui.MainActivity.this
                        r2.<init>(r3, r4, r5)
                        r1.setAdapter(r2)
                        com.google.android.material.tabs.TabLayoutMediator r1 = new com.google.android.material.tabs.TabLayoutMediator
                        com.google.android.material.tabs.TabLayout r2 = r0.OooO0OO
                        androidx.viewpager2.widget.ViewPager2 r0 = r0.OooO0Oo
                        com.cxw.hv_zy.ui.MainActivity$createObserver$2$1$OooO00o r3 = new com.cxw.hv_zy.ui.MainActivity$createObserver$2$1$OooO00o
                        r3.<init>(r4, r5)
                        r1.<init>(r2, r0, r3)
                        r1.attach()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_zy.p028ui.MainActivity$createObserver$2.C10411.OooO0O0(com.cxw.hv_zy.bean.HomeNavEntity):void");
                }

                @Override // com.google.android.exoplayer2.util.AbstractC2015wv
                public /* bridge */ /* synthetic */ C2122zs invoke(HomeNavEntity homeNavEntity) {
                    OooO0O0(homeNavEntity);
                    return C2122zs.OooO00o;
                }
            }

            /* renamed from: com.cxw.hv_zy.ui.MainActivity$createObserver$2$OooO00o */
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

            /* renamed from: OooO00o */
            public final void onChanged(AbstractC1948v0<HomeNavEntity> v0Var) {
                MainActivity mainActivity = MainActivity.this;
                C1907tw.OooO0Oo(v0Var, "resultState");
                C1268c.OooO0OO(mainActivity, v0Var, new C10411(), OooO00o.OooO0Oo, null, 8, null);
            }
        });
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        this.OooO0oO.clear();
        this.OooO0oO.put("deviceId", C1450h1.OooO0Oo(C1450h1.OooO0O0, "OAID", null, 2, null));
        this.OooO0oO.put("code", "{}");
        this.OooO0oO.put(TtmlNode.TAG_DIV, "zy");
        a60 OooO0OO = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooO0oO));
        C1907tw.OooO0Oo(OooO0OO, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO0o0().OooOOo0(OooO0OO);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        LinearLayout linearLayout = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(linearLayout, "binding.bar");
        C1768q.OooO0O0(linearLayout, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo().OooO0O0);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
    }
}
