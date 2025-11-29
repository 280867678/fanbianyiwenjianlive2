package com.cxw.hv_lsj.p014ui.fragment;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.databinding.BaseRefreshRvLayoutBinding;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lsj.adapter.ActorVodListAdapter;
import com.cxw.hv_lsj.bean.C1005T;
import com.cxw.hv_lsj.bean.GoldBean;
import com.cxw.hv_lsj.bean.VodListBean;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.cxw.hv_lsj.p014ui.activity.PlayVideoLongActivity;
import com.google.android.exoplayer2.offline.DefaultDownloadIndex;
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
import com.google.android.exoplayer2.util.C1448h;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1832rt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.a60;
import com.google.android.exoplayer2.util.oOO;
import com.google.android.exoplayer2.util.u50;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment */
/* loaded from: classes4.dex */
public final class TagClassifyFragment extends BaseFragment<LsjViewModel, BaseRefreshRvLayoutBinding> {
    public static final OooO00o OooOOo0 = new OooO00o(null);
    public int OooO;
    public int OooOO0o;
    public int OooOOOO;
    public String OooOO0 = "";
    public boolean OooOO0O = true;
    public final Map<String, Object> OooOOO0 = new LinkedHashMap();
    public ArrayList<Integer> OooOOO = new ArrayList<>();
    public final AbstractC1615ls OooOOOo = C1687ns.OooO0O0(OooOO0.OooO0Oo);

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO implements AbstractC1332dr {
        public OooO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            TagClassifyFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final TagClassifyFragment OooO00o(int i, String str, boolean z, int i2) {
            C1907tw.OooO0o0(str, "tagName");
            TagClassifyFragment tagClassifyFragment = new TagClassifyFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("PageIndex", i);
            bundle.putInt("ChoiceId", i2);
            bundle.putBoolean("HasPost", z);
            bundle.putString("TagName", str);
            C2122zs zsVar = C2122zs.OooO00o;
            tagClassifyFragment.setArguments(bundle);
            return tagClassifyFragment;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0<T> implements Observer<AbstractC1948v0<? extends VodListBean>> {

        /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooO0O0$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<VodListBean, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(VodListBean vodListBean) {
                C1907tw.OooO0o0(vodListBean, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                SmartRefreshLayout smartRefreshLayout = TagClassifyFragment.OooOOo0(TagClassifyFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    TagClassifyFragment.this.OooOo0O().OoooOoo(vodListBean.getList());
                } else if (vodListBean.getList().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    TagClassifyFragment.this.OooOo0O().OooO0Oo(vodListBean.getList());
                } else {
                    TagClassifyFragment.this.OooOo0O().OoooOoo(vodListBean.getList());
                }
                for (C1005T t : vodListBean.getList()) {
                    TagClassifyFragment.this.OooOOO.add(Integer.valueOf(t.getVideoId()));
                }
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(VodListBean vodListBean) {
                OooO0O0(vodListBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2868OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<C2057y, C2122zs> {
            public static final C2868OooO0O0 OooO0Oo = new C2868OooO0O0();

            public C2868OooO0O0() {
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
        public final void onChanged(AbstractC1948v0<VodListBean> v0Var) {
            TagClassifyFragment tagClassifyFragment = TagClassifyFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(tagClassifyFragment, v0Var, new OooO00o(), C2868OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO<T> implements Observer<AbstractC1948v0<? extends GoldBean>> {

        /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooO0OO$OooO00o */
        /* loaded from: classes4.dex */
        public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<GoldBean, C2122zs> {
            public OooO00o() {
                super(1);
            }

            public final void OooO0O0(GoldBean goldBean) {
                C1907tw.OooO0o0(goldBean, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);
                SmartRefreshLayout smartRefreshLayout = TagClassifyFragment.OooOOo0(TagClassifyFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                    TagClassifyFragment.this.OooOo0O().OoooOoo(goldBean.getData());
                } else if (goldBean.getData().isEmpty()) {
                    smartRefreshLayout.OooOOOo();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                    TagClassifyFragment.this.OooOo0O().OooO0Oo(goldBean.getData());
                } else {
                    TagClassifyFragment.this.OooOo0O().OooO0Oo(goldBean.getData());
                }
                TagClassifyFragment.this.OooOOOO = ((C1005T) C1832rt.OooOOo0(goldBean.getData())).getVideoId();
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(GoldBean goldBean) {
                OooO0O0(goldBean);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooO0OO$OooO0O0 */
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

        public OooO0OO() {
        }

        /* renamed from: OooO00o */
        public final void onChanged(AbstractC1948v0<GoldBean> v0Var) {
            TagClassifyFragment tagClassifyFragment = TagClassifyFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(tagClassifyFragment, v0Var, new OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements AbstractC1404fr {
        public OooO0o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            TagClassifyFragment.this.OooOOO.clear();
            TagClassifyFragment.this.OooOo0o();
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooOO0 */
    /* loaded from: classes4.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<ActorVodListAdapter> {
        public static final OooOO0 OooO0Oo = new OooOO0();

        public OooOO0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final ActorVodListAdapter invoke() {
            return new ActorVodListAdapter(0, 1, null);
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$OooOO0O */
    /* loaded from: classes4.dex */
    public static final class OooOO0O implements oOO {
        public OooOO0O() {
        }

        @Override // com.google.android.exoplayer2.util.oOO
        public final void OooO00o(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
            C1907tw.OooO0o0(baseQuickAdapter, "adapter");
            C1907tw.OooO0o0(view, "<anonymous parameter 1>");
            Object item = baseQuickAdapter.getItem(i);
            if (item != null) {
                TagClassifyFragment tagClassifyFragment = TagClassifyFragment.this;
                C1795qs[] qsVarArr = {C1976vs.OooO00o("VodId", Integer.valueOf(((C1005T) item).getVideoId()))};
                FragmentActivity activity = tagClassifyFragment.getActivity();
                if (activity != null) {
                    Intent intent = new Intent(activity, PlayVideoLongActivity.class);
                    C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 1));
                    activity.startActivity(intent);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_lsj.bean.T");
        }
    }

    public static final /* synthetic */ BaseRefreshRvLayoutBinding OooOOo0(TagClassifyFragment tagClassifyFragment) {
        return tagClassifyFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooO0O0().observe(this, new OooO0O0());
        OooO().OooO0o0().observe(this, new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        BaseRefreshRvLayoutBinding OooO0oO = OooO0oO();
        final RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0O(), false, 4, null);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.cxw.hv_lsj.ui.fragment.TagClassifyFragment$initView$1$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                C1907tw.OooO0o0(rect, "outRect");
                C1907tw.OooO0o0(view, "view");
                C1907tw.OooO0o0(recyclerView2, "parent");
                C1907tw.OooO0o0(state, DefaultDownloadIndex.COLUMN_STATE);
                if (recyclerView2.getChildAdapterPosition(view) % 3 == 1) {
                    rect.left = C1448h.OooO0O0(RecyclerView.this, 1);
                    rect.right = C1448h.OooO0O0(RecyclerView.this, 1);
                }
            }
        });
        OooO0oO.OooO0OO.Oooo0(new OooO0o());
        OooO0oO.OooO0OO.Oooo00o(new OooO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0O().OooooOo(new OooOO0O());
    }

    public final ActorVodListAdapter OooOo0O() {
        return (ActorVodListAdapter) this.OooOOOo.getValue();
    }

    public final void OooOo0o() {
        if (this.OooOO0O) {
            this.OooOOO0.clear();
            this.OooOOO0.put("choiceId", Integer.valueOf(this.OooOO0o));
            this.OooOOO0.put("choiceSort", Integer.valueOf(this.OooO + 1));
            this.OooOOO0.put("hotspotId", 0);
            this.OooOOO0.put("hotspotSort", 0);
            this.OooOOO0.put("pageSize", 30);
            this.OooOOO0.put("tagTitle", this.OooOO0);
            this.OooOOO0.put("videoIds", this.OooOOO);
            if (this.OooOO0o == 0) {
                a60 OooO0OO2 = a60.OooO0OO(u50.OooO0Oo("application/json; charset=utf-8"), C1623m.OooO00o(this.OooOOO0));
                C1907tw.OooO0Oo(OooO0OO2, "RequestBody.create(\n    …n()\n                    )");
                OooO().OooOo(OooO0OO2);
                return;
            }
            a60 OooO0OO3 = a60.OooO0OO(u50.OooO0Oo("application/json; charset=utf-8"), C1623m.OooO00o(this.OooOOO0));
            C1907tw.OooO0Oo(OooO0OO3, "RequestBody.create(\n    …n()\n                    )");
            OooO().OooOo0o(OooO0OO3);
            return;
        }
        OooO().OooOOOO(this.OooOOOO, this.OooO + 1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        int i = 0;
        this.OooO = arguments != null ? arguments.getInt("PageIndex") : 0;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (str = arguments2.getString("TagName")) == null) {
            str = "";
        }
        this.OooOO0 = str;
        Bundle arguments3 = getArguments();
        this.OooOO0O = arguments3 != null ? arguments3.getBoolean("HasPost") : true;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            i = arguments4.getInt("ChoiceId");
        }
        this.OooOO0o = i;
    }
}
