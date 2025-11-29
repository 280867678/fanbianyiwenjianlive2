package com.limit.cache.p348ui.fragment.found;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseFragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.adapter.SheetAdapter;
import com.limit.cache.adapter.SheetHeaderAdapter;
import com.limit.cache.bean.SheetData;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p345g.C5610f;
import com.limit.cache.p347i.AbstractC5692b;
import com.limit.cache.p348ui.page.main.SheetDetailActivity;
import com.limit.cache.p348ui.widget.RecyclerCoverFlow;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.umeng.analytics.pro.C6817am;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1478j;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.found.SheetFragment */
/* loaded from: classes.dex */
public final class SheetFragment extends BaseFragment implements AbstractC5692b, Callback.OnReloadListener {

    /* renamed from: c */
    private View f23952c;

    /* renamed from: d */
    private C5610f f23953d;

    /* renamed from: e */
    private SheetAdapter f23954e;

    /* renamed from: f */
    private SmartRefreshLayout f23955f;

    /* renamed from: g */
    private int f23956g = 1;

    /* renamed from: h */
    private RecyclerView f23957h;

    /* renamed from: i */
    private RecyclerCoverFlow f23958i;

    /* renamed from: j */
    private SheetHeaderAdapter f23959j;

    /* renamed from: k */
    private LoadService<?> f23960k;

    /* renamed from: com.limit.cache.ui.fragment.found.SheetFragment$a */
    /* loaded from: classes.dex */
    public static final class C5829a implements AbstractC6546h {
        C5829a() {
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            C7603l.m1980e(abstractC6532f, "refreshLayout");
            SheetFragment.this.f23956g++;
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            C7603l.m1980e(abstractC6532f, "refreshLayout");
            SheetFragment.this.f23956g = 1;
            C5610f c5610f = SheetFragment.this.f23953d;
            if (c5610f == null) {
                return;
            }
            c5610f.m7795b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public static final void m7046T(SheetFragment sheetFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(sheetFragment, "this$0");
        SheetHeaderAdapter sheetHeaderAdapter = sheetFragment.f23959j;
        String str = null;
        SheetData.SheetHeader item = sheetHeaderAdapter == null ? null : sheetHeaderAdapter.getItem(i);
        RecyclerCoverFlow recyclerCoverFlow = sheetFragment.f23958i;
        if (recyclerCoverFlow != null) {
            recyclerCoverFlow.m24726u1(i);
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", item == null ? null : item.getId());
        bundle.putString("title", item == null ? null : item.getTitle());
        if (item != null) {
            str = item.getCover();
        }
        bundle.putString("cover", str);
        C5477j.m8321V(sheetFragment.f13691b, SheetDetailActivity.class, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public static final void m7044V(SheetFragment sheetFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(sheetFragment, "this$0");
        C7603l.m1980e(baseQuickAdapter, "adapter");
        SheetData.SheetBody.SheetList sheetList = (SheetData.SheetBody.SheetList) baseQuickAdapter.getItem(i);
        Bundle bundle = new Bundle();
        String str = null;
        bundle.putString("id", sheetList == null ? null : sheetList.getId());
        bundle.putString("title", sheetList == null ? null : sheetList.getTitle());
        if (sheetList != null) {
            str = sheetList.getCover();
        }
        bundle.putString("cover", str);
        C5477j.m8321V(sheetFragment.f13691b, SheetDetailActivity.class, bundle);
    }

    /* renamed from: S */
    public void m7047S() {
        View view = this.f23952c;
        SmartRefreshLayout smartRefreshLayout = null;
        this.f23958i = view == null ? null : (RecyclerCoverFlow) view.findViewById(R.id.headerRv);
        View view2 = this.f23952c;
        this.f23957h = view2 == null ? null : (RecyclerView) view2.findViewById(R.id.rv_move);
        this.f23959j = new SheetHeaderAdapter(R.layout.layout_sheet_header);
        RecyclerCoverFlow recyclerCoverFlow = this.f23958i;
        if (recyclerCoverFlow != null) {
            recyclerCoverFlow.m5355E1();
        }
        RecyclerCoverFlow recyclerCoverFlow2 = this.f23958i;
        if (recyclerCoverFlow2 != null) {
            recyclerCoverFlow2.setAdapter(this.f23959j);
        }
        RecyclerCoverFlow recyclerCoverFlow3 = this.f23958i;
        if (recyclerCoverFlow3 != null) {
            recyclerCoverFlow3.setIntervalRatio(-1.5f);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        RecyclerView recyclerView = this.f23957h;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        View view3 = this.f23952c;
        if (view3 != null) {
            smartRefreshLayout = (SmartRefreshLayout) view3.findViewById(R.id.refreshLayout);
        }
        this.f23955f = smartRefreshLayout;
        this.f23954e = new SheetAdapter();
        RecyclerView recyclerView2 = this.f23957h;
        if (recyclerView2 != null) {
            recyclerView2.setNestedScrollingEnabled(false);
        }
        SheetAdapter sheetAdapter = this.f23954e;
        if (sheetAdapter != null) {
            sheetAdapter.bindToRecyclerView(this.f23957h);
        }
        SheetHeaderAdapter sheetHeaderAdapter = this.f23959j;
        if (sheetHeaderAdapter == null) {
            return;
        }
        sheetHeaderAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.found.e
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view4, int i) {
                SheetFragment.m7046T(SheetFragment.this, baseQuickAdapter, view4, i);
            }
        });
    }

    /* renamed from: U */
    public void m7045U() {
        SmartRefreshLayout smartRefreshLayout = this.f23955f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5269I(false);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23955f;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5263O(new C5829a());
        }
        SheetAdapter sheetAdapter = this.f23954e;
        if (sheetAdapter == null) {
            return;
        }
        sheetAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.found.f
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SheetFragment.m7044V(SheetFragment.this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Y */
    public void m7041Y(C5610f c5610f) {
        C7603l.m1980e(c5610f, "presenter");
        this.f23953d = c5610f;
    }

    @Override // com.limit.cache.p347i.AbstractC5692b
    /* renamed from: a */
    public void mo7040a(String str) {
        List<SheetData.SheetBody.SheetList> data;
        LoadService<?> loadService;
        C7603l.m1980e(str, "msg");
        SmartRefreshLayout smartRefreshLayout = this.f23955f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5242w();
        }
        boolean z = true;
        if (this.f23956g == 1) {
            SheetAdapter sheetAdapter = this.f23954e;
            if (sheetAdapter == null || (data = sheetAdapter.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (!z || (loadService = this.f23960k) == null) {
                return;
            }
            loadService.showCallback(C5447b.class);
        }
    }

    @Override // com.limit.cache.p347i.AbstractC5692b
    /* renamed from: f */
    public void mo7039f(SheetData sheetData) {
        SheetAdapter sheetAdapter;
        C7603l.m1980e(sheetData, "data");
        SmartRefreshLayout smartRefreshLayout = this.f23955f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m5242w();
        }
        SmartRefreshLayout smartRefreshLayout2 = this.f23955f;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.m5247r();
        }
        LoadService<?> loadService = this.f23960k;
        if (loadService != null) {
            loadService.showSuccess();
        }
        List<SheetData.SheetHeader> header_data = sheetData.getHeader_data();
        SheetData.SheetBody body = sheetData.getBody();
        C7603l.m1981d(header_data, "headerList");
        if (!header_data.isEmpty()) {
            RecyclerCoverFlow recyclerCoverFlow = this.f23958i;
            if (recyclerCoverFlow != null) {
                recyclerCoverFlow.setVisibility(0);
            }
            SheetHeaderAdapter sheetHeaderAdapter = this.f23959j;
            if (sheetHeaderAdapter != null) {
                sheetHeaderAdapter.setNewData(header_data);
            }
            RecyclerCoverFlow recyclerCoverFlow2 = this.f23958i;
            if (recyclerCoverFlow2 != null) {
                recyclerCoverFlow2.m24750m1(header_data.size() / 2);
            }
        } else {
            RecyclerCoverFlow recyclerCoverFlow3 = this.f23958i;
            if (recyclerCoverFlow3 != null) {
                recyclerCoverFlow3.setVisibility(8);
            }
        }
        if (body != null) {
            List<SheetData.SheetBody.SheetList> data = body.getData();
            if (this.f23956g == 1) {
                SheetAdapter sheetAdapter2 = this.f23954e;
                if (sheetAdapter2 != null) {
                    sheetAdapter2.setNewData(data);
                }
            } else {
                SheetAdapter sheetAdapter3 = this.f23954e;
                if (sheetAdapter3 != null) {
                    sheetAdapter3.addData((Collection) data);
                }
            }
            if (!data.isEmpty() || (sheetAdapter = this.f23954e) == null) {
                return;
            }
        } else {
            sheetAdapter = this.f23954e;
            if (sheetAdapter == null) {
                return;
            }
        }
        sheetAdapter.setEmptyView(C1478j.m21690d(this.f13691b, this.f23957h));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        this.f23952c = layoutInflater.inflate(R.layout.fragment_sheet, viewGroup, false);
        LoadService<?> register = LoadSir.getDefault().register(this.f23952c, this);
        this.f23960k = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        C7603l.m1980e(view, C6817am.f26895aE);
        C5610f c5610f = this.f23953d;
        if (c5610f == null) {
            return;
        }
        c5610f.m7795b();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        m7047S();
        m7045U();
        m7041Y(new C5610f(this));
        C5610f c5610f = this.f23953d;
        if (c5610f == null) {
            return;
        }
        c5610f.m7795b();
    }
}
