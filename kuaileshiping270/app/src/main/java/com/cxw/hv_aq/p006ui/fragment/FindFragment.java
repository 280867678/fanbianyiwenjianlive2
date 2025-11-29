package com.cxw.hv_aq.p006ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_aq.R$id;
import com.cxw.hv_aq.adapter.FindAdapter;
import com.cxw.hv_aq.bean.FindListEntity;
import com.cxw.hv_aq.net.AqViewModel;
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
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_aq.ui.fragment.FindFragment */
/* loaded from: classes3.dex */
public final class FindFragment extends BaseFragment<AqViewModel, BaseRefreshRvLayoutBinding> {
    public int OooO = 1;
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(OooO0o.OooO0Oo);
    public final Map<String, Object> OooOO0O = new LinkedHashMap();

    /* renamed from: com.cxw.hv_aq.ui.fragment.FindFragment$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends FindListEntity>> {

        /* renamed from: com.cxw.hv_aq.ui.fragment.FindFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C2791OooO00o extends AbstractC1943uw implements AbstractC2015wv<FindListEntity, C2122zs> {
            public C2791OooO00o() {
                super(1);
            }

            public final void OooO0O0(FindListEntity findListEntity) {
                C1907tw.OooO0o0(findListEntity, "d");
                SmartRefreshLayout smartRefreshLayout = FindFragment.OooOOo0(FindFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    FindFragment.this.OooOo0O().OoooOoo(findListEntity.getData());
                } else if (findListEntity.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    FindFragment.this.OooOo0O().OooO0Oo(findListEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(FindListEntity findListEntity) {
                OooO0O0(findListEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_aq.ui.fragment.FindFragment$OooO00o$OooO0O0 */
        /* loaded from: classes3.dex */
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
        public final void onChanged(AbstractC1948v0<FindListEntity> v0Var) {
            FindFragment findFragment = FindFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(findFragment, v0Var, new C2791OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.FindFragment$OooO0O0 */
    /* loaded from: classes3.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            FindFragment.this.OooO = 1;
            FindFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.FindFragment$OooO0OO */
    /* loaded from: classes3.dex */
    public static final class OooO0OO implements AbstractC1332dr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            FindFragment.this.OooO++;
            FindFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_aq.ui.fragment.FindFragment$OooO0o */
    /* loaded from: classes3.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<FindAdapter> {
        public static final OooO0o OooO0Oo = new OooO0o();

        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final FindAdapter invoke() {
            return new FindAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(FindFragment findFragment) {
        return findFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOO0O().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOo0O(), false, 4, null);
        recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.cxw.hv_aq.ui.fragment.FindFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(View view) {
                C1907tw.OooO0o0(view, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewDetachedFromWindow(View view) {
                o000O00 o000o00;
                C1907tw.OooO0o0(view, "view");
                View findViewById = view.findViewById(R$id.video);
                C1907tw.OooO0Oo(findViewById, "view.findViewById(R.id.video)");
                o000O00 o000o002 = (o000O00) findViewById;
                o000O00 o000o003 = o000O00.CURRENT_JZVD;
                if (o000o003 != null) {
                    o0000OO0 o0000oo0 = o000o002.jzDataSource;
                    o0000OO0 o0000oo02 = o000o003.jzDataSource;
                    C1907tw.OooO0Oo(o0000oo02, "Jzvd.CURRENT_JZVD.jzDataSource");
                    if (o0000oo0.OooO0O0(o0000oo02.OooO0Oo()) && (o000o00 = o000O00.CURRENT_JZVD) != null && o000o00.screen != 1) {
                        o000O00.releaseAllVideos();
                    }
                }
            }
        });
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
        OooO0oO.OooO0OO.Oooo00o(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }

    public final FindAdapter OooOo0O() {
        return (FindAdapter) this.OooOO0.getValue();
    }

    public final void OooOo0o() {
        this.OooOO0O.clear();
        this.OooOO0O.put("getAdv", 1);
        this.OooOO0O.put("pageNo", Integer.valueOf(this.OooO));
        this.OooOO0O.put("pageSize", 10);
        a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json"), C1623m.OooO00o(this.OooOO0O));
        C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …am.toJson()\n            )");
        OooO().OooO0OO(OooO0OO2);
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        o000O00.releaseAllVideos();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            o000O00.goOnPlayOnPause();
        } else {
            o000O00.goOnPlayOnResume();
        }
    }
}
