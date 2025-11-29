package com.cxw.hv_hhlz.p011ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.comment.ext.view.GridSectionAverageGapItemDecoration;
import com.cxw.hv_hhlz.R$layout;
import com.cxw.hv_hhlz.adapter.BaseAdapter;
import com.cxw.hv_hhlz.bean.C1001T;
import com.cxw.hv_hhlz.bean.NovelEntity;
import com.cxw.hv_hhlz.databinding.HhlzFragmentNovelBinding;
import com.cxw.hv_hhlz.net.HhLzViewModel;
import com.cxw.hv_hhlz.p011ui.activity.BaseDetailActivity;
import com.cxw.hv_hhlz.p011ui.activity.BaseMoreActivity;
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
import com.google.android.exoplayer2.util.C1387f8;
import com.google.android.exoplayer2.util.C1623m;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1976vs;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2057y;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.exoplayer2.util.oOO;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.cxw.hv_hhlz.ui.fragment.NovelFragment */
/* loaded from: classes4.dex */
public final class NovelFragment extends BaseFragment<HhLzViewModel, HhlzFragmentNovelBinding> {
    public final Map<String, Object> OooO = new LinkedHashMap();
    public int OooOO0 = 1;
    public ArrayList<C1001T> OooOO0O = new ArrayList<>();
    public final AbstractC1615ls OooOO0o = C1687ns.OooO0O0(new OooO0o());

    /* renamed from: com.cxw.hv_hhlz.ui.fragment.NovelFragment$OooO */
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
                C1001T t = (C1001T) item;
                if (t.isHeader()) {
                    NovelFragment novelFragment = NovelFragment.this;
                    C1795qs[] qsVarArr = {C1976vs.OooO00o("NovelOrComic", 0), C1976vs.OooO00o("MoreId", t.getRecommend_id())};
                    FragmentActivity activity = novelFragment.getActivity();
                    if (activity != null) {
                        Intent intent = new Intent(activity, BaseMoreActivity.class);
                        C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 2));
                        activity.startActivity(intent);
                        return;
                    }
                    return;
                }
                NovelFragment novelFragment2 = NovelFragment.this;
                C1795qs[] qsVarArr2 = {C1976vs.OooO00o("title", t.getName()), C1976vs.OooO00o("cover", t.getCover()), C1976vs.OooO00o("description", t.getDescription()), C1976vs.OooO00o("BookId", Integer.valueOf(t.getId())), C1976vs.OooO00o(NotificationCompat.CATEGORY_STATUS, t.getTag())};
                FragmentActivity activity2 = novelFragment2.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent(activity2, BaseDetailActivity.class);
                    C2048xr.OooO0OO(intent2, (C1795qs[]) Arrays.copyOf(qsVarArr2, 5));
                    activity2.startActivity(intent2);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.cxw.hv_hhlz.bean.T");
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.fragment.NovelFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o<T> implements Observer<AbstractC1948v0<? extends NovelEntity>> {

        /* renamed from: com.cxw.hv_hhlz.ui.fragment.NovelFragment$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2828OooO00o extends AbstractC1943uw implements AbstractC2015wv<NovelEntity, C2122zs> {
            public C2828OooO00o() {
                super(1);
            }

            public final void OooO0O0(NovelEntity novelEntity) {
                C1907tw.OooO0o0(novelEntity, "novel");
                SmartRefreshLayout smartRefreshLayout = NovelFragment.OooOOo0(NovelFragment.this).OooO0OO;
                if (smartRefreshLayout.OooOoO()) {
                    smartRefreshLayout.OooOOo0();
                } else if (smartRefreshLayout.OooOoO0()) {
                    smartRefreshLayout.OooOO0o();
                } else if (C1623m.OooO00o(novelEntity).length() < 200) {
                    smartRefreshLayout.OooOOOo();
                }
                if (C1623m.OooO00o(novelEntity).length() > 200) {
                    Iterator<T> it = novelEntity.getLabel().iterator();
                    while (it.hasNext()) {
                        NovelEntity.Label label = (NovelEntity.Label) it.next();
                        NovelFragment.this.OooOO0O.add(new C1001T(label.getLabel(), label.getRecommend_id(), null, 0, null, null, null, null, 252, null));
                        for (NovelEntity.Label.Data data : label.getList()) {
                            ArrayList arrayList = NovelFragment.this.OooOO0O;
                            String name = data.getName();
                            String author = data.getAuthor();
                            it = it;
                            arrayList.add(new C1001T(null, null, name, Integer.parseInt(data.getBook_id()), data.getCover(), author, data.getTag().get(0).getTab(), data.getDescription(), 3, null));
                        }
                    }
                }
                NovelFragment.this.OooOo0o().OoooOoo(NovelFragment.this.OooOO0O);
            }

            @Override // com.google.android.exoplayer2.util.AbstractC2015wv
            public /* bridge */ /* synthetic */ C2122zs invoke(NovelEntity novelEntity) {
                OooO0O0(novelEntity);
                return C2122zs.OooO00o;
            }
        }

        /* renamed from: com.cxw.hv_hhlz.ui.fragment.NovelFragment$OooO00o$OooO0O0 */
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
        public final void onChanged(AbstractC1948v0<NovelEntity> v0Var) {
            NovelFragment novelFragment = NovelFragment.this;
            C1907tw.OooO0Oo(v0Var, "resultState");
            C1268c.OooO0Oo(novelFragment, v0Var, new C2828OooO00o(), OooO0O0.OooO0Oo, null, 8, null);
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.fragment.NovelFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 implements AbstractC1404fr {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1404fr
        public final void OooO00o(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            NovelFragment.this.OooOO0 = 1;
            NovelFragment.this.OooOO0O.clear();
            NovelFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.fragment.NovelFragment$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO implements AbstractC1332dr {
        public OooO0OO() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1332dr
        public final void OooO0OO(AbstractC1974vq vqVar) {
            C1907tw.OooO0o0(vqVar, "it");
            NovelFragment.this.OooOO0++;
            NovelFragment.this.OooOo();
        }
    }

    /* renamed from: com.cxw.hv_hhlz.ui.fragment.NovelFragment$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<BaseAdapter> {
        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final BaseAdapter invoke() {
            return new BaseAdapter(R$layout.hhlz_item_base_title_layout, R$layout.hhlz_item_base_content_layout, NovelFragment.this.OooOO0O);
        }
    }

    public static final /* synthetic */ HhlzFragmentNovelBinding OooOOo0(NovelFragment novelFragment) {
        return novelFragment.OooO0oO();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
        OooO().OooOOO().observe(this, new OooO00o());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        HhlzFragmentNovelBinding OooO0oO = OooO0oO();
        RecyclerView recyclerView = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(recyclerView, "rv");
        CustomViewExtKt.OooO0Oo(recyclerView, new GridLayoutManager(getContext(), 3), OooOo0o(), false, 4, null);
        recyclerView.addItemDecoration(new GridSectionAverageGapItemDecoration(C1257bp.OooO0O0(4), C1257bp.OooO0O0(4), 0.0f, 0.0f));
        OooO0oO.OooO0OO.Oooo0(new OooO0O0());
        OooO0oO.OooO0OO.Oooo00o(new OooO0OO());
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
        OooO0oO().OooO0OO.OooOO0();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        OooOo0o().OooooOo(new OooO());
    }

    public final void OooOo() {
        this.OooO.clear();
        this.OooO.put("page", Integer.valueOf(this.OooOO0));
        this.OooO.put("limit", 4);
        this.OooO.put("channel_id", 1);
        OooO().OooOO0O(this.OooO);
    }

    public final BaseAdapter OooOo0o() {
        return (BaseAdapter) this.OooOO0o.getValue();
    }
}
