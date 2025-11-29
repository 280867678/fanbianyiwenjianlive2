package com.cxw.hv_fulao2.p010ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.versionedparcelable.ParcelUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_fulao2.adapter.ChannelAdapter;
import com.cxw.hv_fulao2.bean.ActorEntity;
import com.cxw.hv_fulao2.databinding.Fl2FragmentAllChannelBinding;
import com.cxw.hv_fulao2.net.Fl2ViewModel;
import com.cxw.hv_fulao2.p010ui.activity.ActorVideosActivity;
import com.google.android.exoplayer2.util.AbstractC1294cp;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1330dp;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1450h1;
import com.google.android.exoplayer2.util.C1519j1;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2024x3;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.material.tabs.TabLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_fulao2.ui.fragment.AllChannelFragment */
/* loaded from: classes4.dex */
public final class AllChannelFragment extends BaseFragment<Fl2ViewModel, Fl2FragmentAllChannelBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();
    public final String[] OooOO0 = {"AV女优", "原创系列", "成人节目"};
    public int OooOO0O = 1;
    public int OooOO0o = 1;
    public final AbstractC1615ls OooOOO0 = C1687ns.OooO0O0(OooO0o.OooO0Oo);

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.AllChannelFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements oOO {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ActorEntity.Actor actor = (ActorEntity.Actor) item;
                AllChannelFragment allChannelFragment = AllChannelFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ActorId", Integer.valueOf(actor.getActor_id())), C1976vs.OooO00o("ActorName", actor.getActor_name())};
                FragmentActivity activity = allChannelFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ActorVideosActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_fulao2.bean.ActorEntity.Actor");
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.AllChannelFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends ActorEntity>> {

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.AllChannelFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2815OooO00o extends AbstractC1943uw implements AbstractC2015wv<ActorEntity, C2122zs> {
            public C2815OooO00o() {
                super(1);
            }

            public final void OooO0O0(ActorEntity actorEntity) {
                C1907tw.OooO0o0(actorEntity, ParcelUtils.INNER_BUNDLE_KEY);
                SmartRefreshLayout smartRefreshLayout = AllChannelFragment.OooOOo0(AllChannelFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    AllChannelFragment.this.OooOo0o().OoooOoo(actorEntity.getActors());
                } else if (actorEntity.getActors().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    AllChannelFragment.this.OooOo0o().OooO0Oo(actorEntity.getActors());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ActorEntity actorEntity) {
                OooO0O0(actorEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_fulao2.ui.fragment.AllChannelFragment$OooO00o$OooO0O0 */
        /* loaded from: classes4.dex */
        public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final OooO0O0 OooO0Oo = new OooO0O0();

            public OooO0O0() {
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

        public OooO00o() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<ActorEntity> v0Var) {
            AllChannelFragment allChannelFragment = AllChannelFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(allChannelFragment, v0Var, new C2815OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.AllChannelFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AllChannelFragment.this.OooOO0o = 1;
            AllChannelFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.AllChannelFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1332dr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            AllChannelFragment.this.OooOO0o++;
            AllChannelFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.AllChannelFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<ChannelAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ChannelAdapter invoke() {
            return new ChannelAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.AllChannelFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC2015wv<Integer, C2122zs> {
        public OooOO0() {
            super(1);
        }

        public final void OooO0O0(int i) {
            AllChannelFragment.this.OooOO0O = i + 1;
            AllChannelFragment.OooOOo0(AllChannelFragment.this).OooO0OO.OooOO0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(Integer num) {
            OooO0O0(num.intValue());
            return C2122zs.OooO00o;
        }
    }

    public static final /* synthetic */ Fl2FragmentAllChannelBinding OooOOo0(AllChannelFragment allChannelFragment) {
        return allChannelFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0O0().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        String[] strArr;
        Fl2FragmentAllChannelBinding OooO0oO = OooO0oO();
        int i = 0;
        for (String str : this.OooOO0) {
            i++;
            TabLayout tabLayout = OooO0oO.OooO0Oo;
            tabLayout.addTab(tabLayout.newTab().setText(str), i);
        }
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0o(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
        OooO0oO.OooO0OO.Oooo00o(new OooO0OO());
        TabLayout tabLayout2 = OooO0oO.OooO0Oo;
        C1907tw.OooO0Oo(tabLayout2, "tabLayout");
        Object newInstance = C1330dp.class.newInstance();
        C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
        AbstractC1294cp cpVar = (AbstractC1294cp) newInstance;
        cpVar.OooO0OO(tabLayout2);
        C1330dp dpVar = (C1330dp) cpVar;
        dpVar.OooO0oO(C1257bp.OooO0O0(36));
        dpVar.OooO(C1257bp.OooO0O0(76));
        dpVar.OooO0O0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0o().OooooOo(new OooO());
        TabLayout tabLayout = OooO0oO().OooO0Oo;
        C1907tw.OooO0Oo(tabLayout, "binding.tabLayout");
        CustomViewExtKt.OooO00o(tabLayout, new OooOO0());
    }

    public final void OooOo() {
        this.OooO.clear();
        this.OooO.put("timestamp", Long.valueOf(System.currentTimeMillis()));
        this.OooO.put("order", "views");
        this.OooO.put("type", Integer.valueOf(this.OooOO0O));
        this.OooO.put("page", Integer.valueOf(this.OooOO0o));
        this.OooO.put("path", "v1/actors");
        this.OooO.put("token", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏓᏠᏙᏴ\u13faᎧ", null, 2, null)));
        OooO().OooO0o0(C2024x3.OooO00o.OooO00o(C1623m.OooO00o(this.OooO)));
    }

    public final ChannelAdapter OooOo0o() {
        return (ChannelAdapter) this.OooOOO0.getValue();
    }
}
