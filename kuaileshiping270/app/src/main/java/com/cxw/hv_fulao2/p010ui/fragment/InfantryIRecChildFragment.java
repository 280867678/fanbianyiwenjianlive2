package com.cxw.hv_fulao2.p010ui.fragment;

import android.os.Bundle;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_fulao2.adapter.RecItem1Binder;
import com.cxw.hv_fulao2.adapter.RecItem2Binder;
import com.cxw.hv_fulao2.adapter.RecItem7Binder;
import com.cxw.hv_fulao2.bean.Item1;
import com.cxw.hv_fulao2.bean.Item2;
import com.cxw.hv_fulao2.bean.Item3;
import com.cxw.hv_fulao2.bean.Item4;
import com.cxw.hv_fulao2.bean.Item5;
import com.cxw.hv_fulao2.bean.Item6;
import com.cxw.hv_fulao2.bean.Item7;
import com.cxw.hv_fulao2.bean.Item8;
import com.cxw.hv_fulao2.bean.Title;
import com.cxw.hv_fulao2.net.Fl2ViewModel;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1807r3;
import com.google.android.exoplayer2.util.C1843s3;
import com.google.android.exoplayer2.util.C1880t3;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1915u3;
import com.google.android.exoplayer2.util.C2024x3;
import com.google.android.exoplayer2.util.C2122zs;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment */
/* loaded from: classes4.dex */
public final class InfantryIRecChildFragment extends BaseFragment<Fl2ViewModel, BaseRefreshRvLayoutBinding> {
    public final String OooO = "uncensored";
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooOOOO.OooO0Oo);
    public final List<Object> OooOO0O = new ArrayList();
    public final Map<String, Object> OooOO0o = new LinkedHashMap();

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO<T> implements Observer<AbstractC1948v0<? extends Item5>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Item5, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(Item5 item5) {
                C1907tw.OooO0o0(item5, WebvttCueParser.TAG_ITALIC);
                InfantryIRecChildFragment.this.OooOO0O.add(new Title(2, "专属推荐", false));
                InfantryIRecChildFragment.this.OooOO0O.add(new Item2(item5.getVideos()));
                InfantryIRecChildFragment.this.Oooo00O();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Item5 item5) {
                OooO0O0(item5);
                return C2122zs.OooO00o;
            }
        }

        public OooO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<Item5> v0Var) {
            InfantryIRecChildFragment infantryIRecChildFragment = InfantryIRecChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(infantryIRecChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends Item1>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2818OooO00o extends AbstractC1943uw implements AbstractC2015wv<Item1, C2122zs> {
            public C2818OooO00o() {
                super(1);
            }

            public final void OooO0O0(Item1 item1) {
                C1907tw.OooO0o0(item1, WebvttCueParser.TAG_ITALIC);
                InfantryIRecChildFragment.this.OooOO0O.add(new Item1(item1.getVideos()));
                InfantryIRecChildFragment.this.OooOoo();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Item1 item1) {
                OooO0O0(item1);
                return C2122zs.OooO00o;
            }
        }

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<Item1> v0Var) {
            InfantryIRecChildFragment infantryIRecChildFragment = InfantryIRecChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(infantryIRecChildFragment, v0Var, new C2818OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends Item2>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Item2, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(Item2 item2) {
                C1907tw.OooO0o0(item2, WebvttCueParser.TAG_ITALIC);
                InfantryIRecChildFragment.this.OooOO0O.add(new Title(0, "火速推荐", false));
                InfantryIRecChildFragment.this.OooOO0O.add(new Item2(item2.getVideos()));
                InfantryIRecChildFragment.this.OooOooO();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Item2 item2) {
                OooO0O0(item2);
                return C2122zs.OooO00o;
            }
        }

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<Item2> v0Var) {
            InfantryIRecChildFragment infantryIRecChildFragment = InfantryIRecChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(infantryIRecChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO<T> implements Observer<AbstractC1948v0<? extends Item3>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO0OO$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Item3, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(Item3 item3) {
                C1907tw.OooO0o0(item3, WebvttCueParser.TAG_ITALIC);
                InfantryIRecChildFragment.this.OooOO0O.add(new Item3(item3.getVideos()));
                InfantryIRecChildFragment.this.OooOooo();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Item3 item3) {
                OooO0O0(item3);
                return C2122zs.OooO00o;
            }
        }

        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<Item3> v0Var) {
            InfantryIRecChildFragment infantryIRecChildFragment = InfantryIRecChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(infantryIRecChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o<T> implements Observer<AbstractC1948v0<? extends Item4>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooO0o$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Item4, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(Item4 item4) {
                C1907tw.OooO0o0(item4, WebvttCueParser.TAG_ITALIC);
                InfantryIRecChildFragment.this.OooOO0O.add(new Title(1, "频道推荐", true));
                InfantryIRecChildFragment.this.OooOO0O.add(new Item4(item4.getVideos()));
                InfantryIRecChildFragment.this.Oooo000();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Item4 item4) {
                OooO0O0(item4);
                return C2122zs.OooO00o;
            }
        }

        public OooO0o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<Item4> v0Var) {
            InfantryIRecChildFragment infantryIRecChildFragment = InfantryIRecChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(infantryIRecChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0<T> implements Observer<AbstractC1948v0<? extends Item6>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooOO0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Item6, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(Item6 item6) {
                C1907tw.OooO0o0(item6, WebvttCueParser.TAG_ITALIC);
                InfantryIRecChildFragment.this.OooOO0O.add(new Item6(item6.getVideos()));
                InfantryIRecChildFragment.this.Oooo00o();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Item6 item6) {
                OooO0O0(item6);
                return C2122zs.OooO00o;
            }
        }

        public OooOO0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<Item6> v0Var) {
            InfantryIRecChildFragment infantryIRecChildFragment = InfantryIRecChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(infantryIRecChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O<T> implements Observer<AbstractC1948v0<? extends Item7>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooOO0O$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Item7, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(Item7 item7) {
                C1907tw.OooO0o0(item7, WebvttCueParser.TAG_ITALIC);
                InfantryIRecChildFragment.this.OooOO0O.add(new Title(3, "国产素人皮肤白皙系列", true));
                InfantryIRecChildFragment.this.OooOO0O.add(new Item7(item7.getVideos()));
                InfantryIRecChildFragment.this.Oooo0();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Item7 item7) {
                OooO0O0(item7);
                return C2122zs.OooO00o;
            }
        }

        public OooOO0O() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<Item7> v0Var) {
            InfantryIRecChildFragment infantryIRecChildFragment = InfantryIRecChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(infantryIRecChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOO implements AbstractC1404fr {
        public OooOOO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            InfantryIRecChildFragment.this.OooOoo0();
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooOOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOOO0<T> implements Observer<AbstractC1948v0<? extends Item8>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooOOO0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<Item8, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(Item8 item8) {
                C1907tw.OooO0o0(item8, WebvttCueParser.TAG_ITALIC);
                InfantryIRecChildFragment.this.OooOO0O.add(new Title(4, "后背式系列", true));
                InfantryIRecChildFragment.this.OooOO0O.add(new Item7(item8.getVideos()));
                InfantryIRecChildFragment.OooOOo0(InfantryIRecChildFragment.this).OooO0OO.OooOOo0();
                InfantryIRecChildFragment.this.Oooo0O0().OoooOoo(InfantryIRecChildFragment.this.OooOO0O);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(Item8 item8) {
                OooO0O0(item8);
                return C2122zs.OooO00o;
            }
        }

        public OooOOO0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<Item8> v0Var) {
            InfantryIRecChildFragment infantryIRecChildFragment = InfantryIRecChildFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(infantryIRecChildFragment, v0Var, new OooO00o(), null, null, 12, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.InfantryIRecChildFragment$OooOOOO */
    /* loaded from: classes4.dex */
    public static final class OooOOOO extends AbstractC1943uw implements AbstractC1618lv<BaseBinderAdapter> {
        public static final OooOOOO OooO0Oo = new OooOOOO();

        public OooOOOO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseBinderAdapter invoke() {
            return new BaseBinderAdapter(null, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(InfantryIRecChildFragment infantryIRecChildFragment) {
        return infantryIRecChildFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        Fl2ViewModel OooO2 = OooO();
        OooO2.OooOo0().observe(this, new OooO00o());
        OooO2.OooOo0O().observe(this, new OooO0O0());
        OooO2.OooOo0o().observe(this, new OooO0OO());
        OooO2.OooOo().observe(this, new OooO0o());
        OooO2.OooOoO0().observe(this, new OooO());
        OooO2.OooOoO().observe(this, new OooOO0());
        OooO2.OooOoOO().observe(this, new OooOO0O());
        OooO2.OooOoo0().observe(this, new OooOOO0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        BaseBinderAdapter Oooo0O0 = Oooo0O0();
        Oooo0O0.Ooooooo(Title.class, new C1915u3(), null);
        Oooo0O0.Ooooooo(Item1.class, new RecItem1Binder(), null);
        Oooo0O0.Ooooooo(Item2.class, new RecItem2Binder(), null);
        Oooo0O0.Ooooooo(Item3.class, new C1807r3(), null);
        Oooo0O0.Ooooooo(Item4.class, new C1843s3(), null);
        Oooo0O0.Ooooooo(Item6.class, new C1880t3(), null);
        Oooo0O0.Ooooooo(Item7.class, new RecItem7Binder(), null);
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), Oooo0O0(), false, 4, null);
        OooO0oO.OooO0OO.OooOooO(false);
        OooO0oO.OooO0OO.Oooo0(new OooOOO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }

    public final void OooOoo() {
        this.OooOO0o.clear();
        this.OooOO0o.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Map<String, Object> map = this.OooOO0o;
        map.put("path", "v1/" + this.OooO + "/videos/2");
        this.OooOO0o.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooOO0O(this.OooO, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooOO0o)));
    }

    public final void OooOoo0() {
        this.OooOO0o.clear();
        this.OooOO0o.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Map<String, Object> map = this.OooOO0o;
        map.put("path", "v1/" + this.OooO + "/videos/1");
        this.OooOO0o.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooOO0(this.OooO, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooOO0o)));
    }

    public final void OooOooO() {
        this.OooOO0o.clear();
        this.OooOO0o.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Map<String, Object> map = this.OooOO0o;
        map.put("path", "v1/" + this.OooO + "/videos/3");
        this.OooOO0o.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooOO0o(this.OooO, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooOO0o)));
    }

    public final void OooOooo() {
        this.OooOO0o.clear();
        this.OooOO0o.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Map<String, Object> map = this.OooOO0o;
        map.put("path", "v1/" + this.OooO + "/videos/4");
        this.OooOO0o.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooOOO0(this.OooO, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooOO0o)));
    }

    public final void Oooo0() {
        this.OooOO0o.clear();
        this.OooOO0o.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Map<String, Object> map = this.OooOO0o;
        map.put("path", "v1/" + this.OooO + "/videos/8");
        this.OooOO0o.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooOOo0(this.OooO, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooOO0o)));
    }

    public final void Oooo000() {
        this.OooOO0o.clear();
        this.OooOO0o.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Map<String, Object> map = this.OooOO0o;
        map.put("path", "v1/" + this.OooO + "/videos/5");
        this.OooOO0o.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooOOO(this.OooO, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooOO0o)));
    }

    public final void Oooo00O() {
        this.OooOO0o.clear();
        this.OooOO0o.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Map<String, Object> map = this.OooOO0o;
        map.put("path", "v1/" + this.OooO + "/videos/6");
        this.OooOO0o.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooOOOO(this.OooO, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooOO0o)));
    }

    public final void Oooo00o() {
        this.OooOO0o.clear();
        this.OooOO0o.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        Map<String, Object> map = this.OooOO0o;
        map.put("path", "v1/" + this.OooO + "/videos/7");
        this.OooOO0o.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooOOOo(this.OooO, C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooOO0o)));
    }

    public final BaseBinderAdapter Oooo0O0() {
        return (BaseBinderAdapter) this.OooOO0.getValue();
    }
}
