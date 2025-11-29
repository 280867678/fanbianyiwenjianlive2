package com.cxw.hv_mt.p020ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_mt.R$id;
import com.cxw.hv_mt.adapter.FindsAdapter;
import com.cxw.hv_mt.bean.PageEntity;
import com.cxw.hv_mt.databinding.MtFragmentFindBinding;
import com.cxw.hv_mt.net.MtViewModel;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.AbstractC1439gr;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC1948v0;
import com.google.android.exoplayer2.util.AbstractC1974vq;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1268c;
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.o0000OO0;
import com.google.android.exoplayer2.util.o000O00;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* renamed from: com.cxw.hv_mt.ui.fragment.FindFragment */
/* loaded from: classes5.dex */
public final class FindFragment extends BaseFragment<MtViewModel, MtFragmentFindBinding> {
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(OooO0OO.OooO0Oo);

    /* renamed from: com.cxw.hv_mt.ui.fragment.FindFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends PageEntity>> {

        /* renamed from: com.cxw.hv_mt.ui.fragment.FindFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C2937OooO00o extends AbstractC1943uw implements AbstractC2015wv<PageEntity, C2122zs> {
            public C2937OooO00o() {
                super(1);
            }

            public final void OooO0O0(PageEntity pageEntity) {
                C1907tw.OooO0o0(pageEntity, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                SmartRefreshLayout smartRefreshLayout = FindFragment.OooOOo0(FindFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    FindFragment.this.OooOOoo().OoooOoo(pageEntity.getData());
                } else if (pageEntity.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    FindFragment.this.OooOOoo().OooO0Oo(pageEntity.getData());
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(PageEntity pageEntity) {
                OooO0O0(pageEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_mt.ui.fragment.FindFragment$OooO00o$OooO0O0 */
        /* loaded from: classes5.dex */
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
        public final void onChanged(AbstractC1948v0<PageEntity> v0Var) {
            FindFragment findFragment = FindFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(findFragment, v0Var, new C2937OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.FindFragment$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements AbstractC1439gr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            FindFragment.this.OooO().OooO0o0();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "refreshLayout");
            FindFragment.this.OooO().OooO0o0();
        }
    }

    /* renamed from: com.cxw.hv_mt.ui.fragment.FindFragment$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<FindsAdapter> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final FindsAdapter invoke() {
            return new FindsAdapter(0, 1, null);
        }
    }

    public static final /* synthetic */ MtFragmentFindBinding OooOOo0(FindFragment findFragment) {
        return findFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOoo().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        MtFragmentFindBinding OooO0oO = OooO0oO();
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO.OooO0Oo);
        o00oO0o.Oooo00o();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new LinearLayoutManager(getContext()), OooOOoo(), false, 4, null);
        recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.cxw.hv_mt.ui.fragment.FindFragment$initView$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewAttachedToWindow(View view) {
                C1907tw.OooO0o0(view, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public void onChildViewDetachedFromWindow(View view) {
                C1907tw.OooO0o0(view, "view");
                View findViewById = view.findViewById(R$id.player);
                C1907tw.OooO0Oo(findViewById, "view.findViewById(R.id.player)");
                o000O00 o000o00 = (o000O00) findViewById;
                o000O00 o000o002 = o000O00.CURRENT_JZVD;
                if (o000o002 != null) {
                    o0000OO0 o0000oo0 = o000o00.jzDataSource;
                    o0000OO0 o0000oo02 = o000o002.jzDataSource;
                    C1907tw.OooO0Oo(o0000oo02, "Jzvd.CURRENT_JZVD.jzDataSource");
                    if (o0000oo0.OooO0O0(o0000oo02.OooO0Oo())) {
                        o000O00.releaseAllVideos();
                    }
                }
            }
        });
        OooO0oO.OooO0OO.Oooo0O0(new OooO0O0());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }

    public final FindsAdapter OooOOoo() {
        return (FindsAdapter) this.OooO.getValue();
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
