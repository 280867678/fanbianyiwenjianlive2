package com.cxw.hv_hjt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_hjt.adapter.ActorAdapter;
import com.cxw.hv_hjt.bean.ActorEntity;
import com.cxw.hv_hjt.net.HjtViewModel;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.AbstractC1332dr;
import com.google.android.exoplayer2.util.AbstractC1404fr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class ActorFragment extends BaseFragment<HjtViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOO0 = new OooO00o(null);
    public String OooO = "";
    public final Map<String, Object> OooOO0 = new LinkedHashMap();
    public int OooOO0O = 1;
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(OooO.OooO0Oo);

    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<ActorAdapter> {
        public static final OooO OooO0Oo = new OooO();

        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActorAdapter invoke() {
            return new ActorAdapter(0, 1, null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final ActorFragment OooO00o(String str) {
            C1907tw.OooO0o0(str, "navName");
            ActorFragment actorFragment = new ActorFragment();
            Bundle bundle = new Bundle();
            bundle.putString("NavName", str);
            C2122zs zsVar = C2122zs.OooO00o;
            actorFragment.setArguments(bundle);
            return actorFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends ActorEntity>> {

        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<ActorEntity, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(ActorEntity actorEntity) {
                C1907tw.OooO0o0(actorEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                SmartRefreshLayout smartRefreshLayout = ActorFragment.OooOOo0(ActorFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    ActorFragment.this.OooOo0O().OoooOoo(actorEntity.getData());
                } else if (actorEntity.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    ActorFragment.this.OooOo0O().OooO0Oo(actorEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(ActorEntity actorEntity) {
                OooO0O0(actorEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_hjt.ActorFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2830OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2830OooO0O0 OooO0Oo = new C2830OooO0O0();

            public C2830OooO0O0() {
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

        public OooO0O0() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<ActorEntity> v0Var) {
            ActorFragment actorFragment = ActorFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(actorFragment, v0Var, new OooO00o(), C2830OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1404fr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActorFragment.this.OooOO0O = 1;
            ActorFragment.this.OooOo0o();
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1332dr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            ActorFragment.this.OooOO0O++;
            ActorFragment.this.OooOo0o();
        }
    }

    /* loaded from: classes4.dex */
    public static final class OooOO0 implements oOO {
        public OooOO0() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                ActorFragment actorFragment = ActorFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("ActorId", Integer.valueOf(((ActorEntity.Info) item).getMeetUserId()))};
                FragmentActivity activity = actorFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, ActorDetailActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_hjt.bean.ActorEntity.Info");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(ActorFragment actorFragment) {
        return actorFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0O0().observe(this, new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0O(), false, 4, null);
        OooO0oO.OooO0OO.Oooo0(new OooO0OO());
        OooO0oO.OooO0OO.Oooo00o(new OooO0o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0());
    }

    public final ActorAdapter OooOo0O() {
        return (ActorAdapter) this.OooOO0o.getValue();
    }

    public final void OooOo0o() {
        this.OooOO0.clear();
        this.OooOO0.put("page", Integer.valueOf(this.OooOO0O));
        this.OooOO0.put("pageSize", 30);
        this.OooOO0.put("sortType", 1);
        this.OooOO0.put("cityName", this.OooO);
        this.OooOO0.put("endPrice", 200000);
        this.OooOO0.put("startPrice", 0);
        this.OooOO0.put("meetType", 1);
        OooO().OooO0Oo(this.OooOO0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("NavName")) == null) {
            str = "";
        }
        this.OooO = str;
    }
}
