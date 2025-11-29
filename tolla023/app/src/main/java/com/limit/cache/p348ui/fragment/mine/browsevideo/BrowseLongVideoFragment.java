package com.limit.cache.p348ui.fragment.mine.browsevideo;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.LazyFragment;
import com.basics.frame.widget.DialogC3413j;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.HistoryMvListAdapter;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p340c.C5446a;
import com.limit.cache.p340c.C5447b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.widget.CommonFooterView;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6543e;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p429c0.C7465q;
import p426f.p430s.C7512l;
import p426f.p430s.C7520t;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseLongVideoFragment */
/* loaded from: classes.dex */
public final class BrowseLongVideoFragment extends LazyFragment {

    /* renamed from: f */
    public static final C5917a f24151f = new C5917a(null);

    /* renamed from: g */
    private LoadService<?> f24152g;

    /* renamed from: h */
    private HistoryMvListAdapter f24153h;

    /* renamed from: i */
    private DialogC3413j f24154i;

    /* renamed from: j */
    private int f24155j = 1;

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseLongVideoFragment$a */
    /* loaded from: classes.dex */
    public static final class C5917a {
        private C5917a() {
        }

        public /* synthetic */ C5917a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseLongVideoFragment$b */
    /* loaded from: classes.dex */
    public static final class C5918b extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f24157e;

        /* renamed from: f */
        final /* synthetic */ List<CacheMovie> f24158f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C5918b(String str, List<? extends CacheMovie> list, Context context) {
            super((Activity) context, false);
            BrowseLongVideoFragment.this = r1;
            this.f24157e = str;
            this.f24158f = list;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            List<CacheMovie> data;
            C7603l.m1980e(obj, C6817am.f26898aH);
            BrowseLongVideoFragment.this.m6886Y(this.f24157e);
            DialogC3413j dialogC3413j = BrowseLongVideoFragment.this.f24154i;
            if (dialogC3413j != null) {
                dialogC3413j.dismiss();
            }
            List<CacheMovie> list = this.f24158f;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((CacheMovie) obj2).isSelected()) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            HistoryMvListAdapter historyMvListAdapter = BrowseLongVideoFragment.this.f24153h;
            boolean z = true;
            int i = 0;
            if (historyMvListAdapter != null && size == historyMvListAdapter.getItemCount()) {
                BrowseLongVideoFragment.this.f24155j = 1;
                BrowseLongVideoFragment.this.m6868q0();
            }
            View view = BrowseLongVideoFragment.this.getView();
            TextView textView = (TextView) (view == null ? null : view.findViewById(R$id.rightText));
            HistoryMvListAdapter historyMvListAdapter2 = BrowseLongVideoFragment.this.f24153h;
            if (historyMvListAdapter2 == null || (data = historyMvListAdapter2.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (z) {
                i = 4;
            }
            textView.setVisibility(i);
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseLongVideoFragment$c */
    /* loaded from: classes.dex */
    public static final class C5919c extends AbstractC7605m implements AbstractC7578l<CacheMovie, CharSequence> {

        /* renamed from: b */
        public static final C5919c f24159b = new C5919c();

        C5919c() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: d */
        public final CharSequence mo368a(CacheMovie cacheMovie) {
            String id = cacheMovie.getId();
            C7603l.m1981d(id, "it.id");
            return id;
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseLongVideoFragment$d */
    /* loaded from: classes.dex */
    static final class C5920d implements Callback.OnReloadListener {
        C5920d() {
            BrowseLongVideoFragment.this = r1;
        }

        @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
        public final void onReload(View view) {
            BrowseLongVideoFragment.this.m6868q0();
        }
    }

    /* renamed from: com.limit.cache.ui.fragment.mine.browsevideo.BrowseLongVideoFragment$e */
    /* loaded from: classes.dex */
    public static final class C5921e extends AbstractC5583c<ListEntity<CacheMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5921e(Context context) {
            super((Activity) context, false);
            BrowseLongVideoFragment.this = r1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            LoadService loadService;
            List<CacheMovie> data;
            super.mo5536f(str);
            if (BrowseLongVideoFragment.this.f24155j == 1) {
                HistoryMvListAdapter historyMvListAdapter = BrowseLongVideoFragment.this.f24153h;
                Boolean bool = null;
                if (historyMvListAdapter != null && (data = historyMvListAdapter.getData()) != null) {
                    bool = Boolean.valueOf(data.isEmpty());
                }
                C7603l.m1982c(bool);
                if (!bool.booleanValue() || (loadService = BrowseLongVideoFragment.this.f24152g) == null) {
                    return;
                }
                loadService.showCallback(C5447b.class);
            }
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<CacheMovie> listEntity) {
            List<CacheMovie> data;
            List<CacheMovie> data2;
            C7603l.m1980e(listEntity, C6817am.f26898aH);
            LoadService loadService = BrowseLongVideoFragment.this.f24152g;
            if (loadService != null) {
                loadService.showSuccess();
            }
            boolean z = true;
            Boolean bool = null;
            if (BrowseLongVideoFragment.this.f24155j == 1) {
                View view = BrowseLongVideoFragment.this.getView();
                ((SmartRefreshLayout) (view == null ? null : view.findViewById(R$id.refreshLayout))).m5242w();
                View view2 = BrowseLongVideoFragment.this.getView();
                ((SmartRefreshLayout) (view2 == null ? null : view2.findViewById(R$id.refreshLayout))).m5269I(true);
                HistoryMvListAdapter historyMvListAdapter = BrowseLongVideoFragment.this.f24153h;
                if (historyMvListAdapter != null) {
                    historyMvListAdapter.removeAllFooterView();
                }
                HistoryMvListAdapter historyMvListAdapter2 = BrowseLongVideoFragment.this.f24153h;
                if (historyMvListAdapter2 != null) {
                    historyMvListAdapter2.setNewData(listEntity.getList());
                }
            } else {
                View view3 = BrowseLongVideoFragment.this.getView();
                ((SmartRefreshLayout) (view3 == null ? null : view3.findViewById(R$id.refreshLayout))).m5247r();
                HistoryMvListAdapter historyMvListAdapter3 = BrowseLongVideoFragment.this.f24153h;
                if (historyMvListAdapter3 != null) {
                    historyMvListAdapter3.addData((Collection) listEntity.getList());
                }
            }
            int i = 0;
            if (listEntity.getList() == null || listEntity.getList().size() <= 0) {
                View view4 = BrowseLongVideoFragment.this.getView();
                ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.refreshLayout))).m5269I(false);
                View view5 = BrowseLongVideoFragment.this.getView();
                ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.refreshLayout))).m5243v();
            } else {
                if (listEntity.getList().size() < 10) {
                    View view6 = BrowseLongVideoFragment.this.getView();
                    ((SmartRefreshLayout) (view6 == null ? null : view6.findViewById(R$id.refreshLayout))).m5269I(false);
                    Context context = BrowseLongVideoFragment.this.getContext();
                    View view7 = BrowseLongVideoFragment.this.getView();
                    RecyclerView recyclerView = (RecyclerView) (view7 == null ? null : view7.findViewById(R$id.recyclerView));
                    View view8 = BrowseLongVideoFragment.this.getView();
                    CommonFooterView commonFooterView = new CommonFooterView(context, recyclerView, (SmartRefreshLayout) (view8 == null ? null : view8.findViewById(R$id.refreshLayout)), null);
                    HistoryMvListAdapter historyMvListAdapter4 = BrowseLongVideoFragment.this.f24153h;
                    if (historyMvListAdapter4 != null) {
                        historyMvListAdapter4.addFooterView(commonFooterView);
                    }
                }
                View view9 = BrowseLongVideoFragment.this.getView();
                TextView textView = (TextView) (view9 == null ? null : view9.findViewById(R$id.rightText));
                HistoryMvListAdapter historyMvListAdapter5 = BrowseLongVideoFragment.this.f24153h;
                if (historyMvListAdapter5 == null || (data2 = historyMvListAdapter5.getData()) == null || !data2.isEmpty()) {
                    z = false;
                }
                if (z) {
                    i = 4;
                }
                textView.setVisibility(i);
            }
            HistoryMvListAdapter historyMvListAdapter6 = BrowseLongVideoFragment.this.f24153h;
            if (historyMvListAdapter6 != null && (data = historyMvListAdapter6.getData()) != null) {
                bool = Boolean.valueOf(data.isEmpty());
            }
            C7603l.m1982c(bool);
            if (bool.booleanValue()) {
                LoadService loadService2 = BrowseLongVideoFragment.this.f24152g;
                C7603l.m1982c(loadService2);
                loadService2.showCallback(C5446a.class);
            }
        }
    }

    /* renamed from: Y */
    public final void m6886Y(String str) {
        boolean m2253F;
        HistoryMvListAdapter historyMvListAdapter = this.f24153h;
        View view = null;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = new ArrayList<>();
        }
        Iterator<CacheMovie> it = data.iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            C7603l.m1981d(id, "cm.id");
            m2253F = C7465q.m2253F(str, id, false, 2, null);
            if (m2253F) {
                it.remove();
            }
        }
        if (data.size() == 0) {
            View view2 = getView();
            ((LinearLayout) (view2 == null ? null : view2.findViewById(R$id.lltBottom))).setVisibility(8);
            View view3 = getView();
            if (view3 != null) {
                view = view3.findViewById(R$id.rightText);
            }
            ((TextView) view).setText(getResources().getString(R.string.edit));
            HistoryMvListAdapter historyMvListAdapter2 = this.f24153h;
            if (historyMvListAdapter2 != null) {
                historyMvListAdapter2.m8718b();
            }
        }
        HistoryMvListAdapter historyMvListAdapter3 = this.f24153h;
        if (historyMvListAdapter3 == null) {
            return;
        }
        historyMvListAdapter3.notifyDataSetChanged();
    }

    /* renamed from: Z */
    private final void m6885Z() {
        String m2083C;
        HistoryMvListAdapter historyMvListAdapter = this.f24153h;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = C7512l.m2100g();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((CacheMovie) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        m2083C = C7520t.m2083C(arrayList, ",", null, null, 0, null, C5919c.f24159b, 30, null);
        if (TextUtils.isEmpty(m2083C)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.please_choose_mv));
        } else {
            C5594i.m7839b().m7957I0(m2083C).m2583k(C1493w.m21633g(this)).mo2505d(new C5918b(m2083C, data, getContext()));
        }
    }

    /* renamed from: a0 */
    private final void m6884a0() {
        View view = getView();
        View view2 = null;
        ((TextView) (view == null ? null : view.findViewById(R$id.rightText))).setText(getResources().getString(R.string.edit));
        View view3 = getView();
        ((TextView) (view3 == null ? null : view3.findViewById(R$id.rightText))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.d
            {
                BrowseLongVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                BrowseLongVideoFragment.m6883b0(BrowseLongVideoFragment.this, view4);
            }
        });
        View view4 = getView();
        ((CheckBox) (view4 == null ? null : view4.findViewById(R$id.favor_all_t))).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.h
            {
                BrowseLongVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                BrowseLongVideoFragment.m6882c0(BrowseLongVideoFragment.this, view5);
            }
        });
        View view5 = getView();
        if (view5 != null) {
            view2 = view5.findViewById(R$id.favor_clear_t);
        }
        ((TextView) view2).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.c
            {
                BrowseLongVideoFragment.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view6) {
                BrowseLongVideoFragment.m6881d0(BrowseLongVideoFragment.this, view6);
            }
        });
    }

    /* renamed from: b0 */
    public static final void m6883b0(BrowseLongVideoFragment browseLongVideoFragment, View view) {
        C7603l.m1980e(browseLongVideoFragment, "this$0");
        View view2 = browseLongVideoFragment.getView();
        View view3 = null;
        if (C7603l.m1984a(((TextView) (view2 == null ? null : view2.findViewById(R$id.rightText))).getText(), browseLongVideoFragment.getString(R.string.edit))) {
            View view4 = browseLongVideoFragment.getView();
            ((LinearLayout) (view4 == null ? null : view4.findViewById(R$id.lltBottom))).setVisibility(0);
            View view5 = browseLongVideoFragment.getView();
            if (view5 != null) {
                view3 = view5.findViewById(R$id.rightText);
            }
            ((TextView) view3).setText(browseLongVideoFragment.getResources().getString(R.string.complete));
            HistoryMvListAdapter historyMvListAdapter = browseLongVideoFragment.f24153h;
            if (historyMvListAdapter == null) {
                return;
            }
            historyMvListAdapter.m8714f();
            return;
        }
        View view6 = browseLongVideoFragment.getView();
        ((LinearLayout) (view6 == null ? null : view6.findViewById(R$id.lltBottom))).setVisibility(8);
        View view7 = browseLongVideoFragment.getView();
        if (view7 != null) {
            view3 = view7.findViewById(R$id.rightText);
        }
        ((TextView) view3).setText(browseLongVideoFragment.getResources().getString(R.string.edit));
        HistoryMvListAdapter historyMvListAdapter2 = browseLongVideoFragment.f24153h;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.m8718b();
    }

    /* renamed from: c0 */
    public static final void m6882c0(BrowseLongVideoFragment browseLongVideoFragment, View view) {
        C7603l.m1980e(browseLongVideoFragment, "this$0");
        View view2 = browseLongVideoFragment.getView();
        if (((CheckBox) (view2 == null ? null : view2.findViewById(R$id.favor_all_t))).isChecked()) {
            browseLongVideoFragment.m6867r0();
        } else {
            browseLongVideoFragment.m6864u0();
        }
    }

    /* renamed from: d0 */
    public static final void m6881d0(BrowseLongVideoFragment browseLongVideoFragment, View view) {
        C7603l.m1980e(browseLongVideoFragment, "this$0");
        HistoryMvListAdapter historyMvListAdapter = browseLongVideoFragment.f24153h;
        boolean z = false;
        if (historyMvListAdapter != null && historyMvListAdapter.m8716d()) {
            z = true;
        }
        if (z) {
            C1467b0.m21713e(browseLongVideoFragment.getContext(), browseLongVideoFragment.getResources().getString(R.string.please_choose_mv));
        } else {
            browseLongVideoFragment.m6866s0();
        }
    }

    /* renamed from: e0 */
    public static final void m6880e0(HistoryMvListAdapter historyMvListAdapter, BrowseLongVideoFragment browseLongVideoFragment, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CheckBox checkBox;
        String str;
        C7603l.m1980e(historyMvListAdapter, "$this_apply");
        C7603l.m1980e(browseLongVideoFragment, "this$0");
        CacheMovie cacheMovie = historyMvListAdapter.getData().get(i);
        if (!historyMvListAdapter.m8715e()) {
            MoviesDetailActivity.f24428A.m6491a(browseLongVideoFragment.getContext(), cacheMovie.getMid());
            return;
        }
        HistoryMvListAdapter historyMvListAdapter2 = browseLongVideoFragment.f24153h;
        View view2 = null;
        CacheMovie item = historyMvListAdapter2 == null ? null : historyMvListAdapter2.getItem(i);
        C7603l.m1982c(item);
        C7603l.m1981d(item, "historyAdapter?.getItem(position)!!");
        item.setSelected(!item.isSelected());
        HistoryMvListAdapter historyMvListAdapter3 = browseLongVideoFragment.f24153h;
        if (historyMvListAdapter3 != null) {
            historyMvListAdapter3.notifyItemChanged(i);
        }
        HistoryMvListAdapter historyMvListAdapter4 = browseLongVideoFragment.f24153h;
        if (historyMvListAdapter4 != null && historyMvListAdapter4.m8717c()) {
            View view3 = browseLongVideoFragment.getView();
            ((CheckBox) (view3 == null ? null : view3.findViewById(R$id.favor_all_t))).setChecked(true);
            View view4 = browseLongVideoFragment.getView();
            if (view4 != null) {
                view2 = view4.findViewById(R$id.favor_all_t);
            }
            checkBox = (CheckBox) view2;
            str = "取消全选";
        } else {
            View view5 = browseLongVideoFragment.getView();
            ((CheckBox) (view5 == null ? null : view5.findViewById(R$id.favor_all_t))).setChecked(false);
            View view6 = browseLongVideoFragment.getView();
            if (view6 != null) {
                view2 = view6.findViewById(R$id.favor_all_t);
            }
            checkBox = (CheckBox) view2;
            str = "全选";
        }
        checkBox.setText(str);
    }

    /* renamed from: f0 */
    public static final void m6879f0(BrowseLongVideoFragment browseLongVideoFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(browseLongVideoFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        browseLongVideoFragment.f24155j = 1;
        browseLongVideoFragment.m6868q0();
    }

    /* renamed from: g0 */
    public static final void m6878g0(BrowseLongVideoFragment browseLongVideoFragment, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(browseLongVideoFragment, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        browseLongVideoFragment.f24155j++;
        browseLongVideoFragment.m6868q0();
    }

    /* renamed from: h0 */
    public static final void m6877h0(View view, int i, int i2, int i3, int i4) {
    }

    /* renamed from: q0 */
    public final void m6868q0() {
        C5594i.m7839b().m7968D(String.valueOf(this.f24155j)).m2583k(C1493w.m21633g(this)).mo2505d(new C5921e(getContext()));
    }

    /* renamed from: r0 */
    private final void m6867r0() {
        View view = getView();
        List<CacheMovie> list = null;
        ((CheckBox) (view == null ? null : view.findViewById(R$id.favor_all_t))).setText("取消全选");
        HistoryMvListAdapter historyMvListAdapter = this.f24153h;
        if (historyMvListAdapter != null) {
            list = historyMvListAdapter.getData();
        }
        if (list == null) {
            list = C7512l.m2100g();
        }
        for (CacheMovie cacheMovie : list) {
            cacheMovie.setSelected(true);
        }
        HistoryMvListAdapter historyMvListAdapter2 = this.f24153h;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.notifyDataSetChanged();
    }

    /* renamed from: s0 */
    private final void m6866s0() {
        if (this.f24154i == null) {
            Context context = getContext();
            DialogC3413j dialogC3413j = context == null ? null : new DialogC3413j(context, getString(R.string.sure_delete_video));
            this.f24154i = dialogC3413j;
            if (dialogC3413j != null) {
                dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.a
                    {
                        BrowseLongVideoFragment.this = this;
                    }

                    @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                    /* renamed from: a */
                    public final void mo5478a() {
                        BrowseLongVideoFragment.m6865t0(BrowseLongVideoFragment.this);
                    }
                });
            }
        }
        DialogC3413j dialogC3413j2 = this.f24154i;
        if (dialogC3413j2 == null) {
            return;
        }
        dialogC3413j2.show();
    }

    /* renamed from: t0 */
    public static final void m6865t0(BrowseLongVideoFragment browseLongVideoFragment) {
        C7603l.m1980e(browseLongVideoFragment, "this$0");
        browseLongVideoFragment.m6885Z();
    }

    /* renamed from: u0 */
    private final void m6864u0() {
        View view = getView();
        List<CacheMovie> list = null;
        ((CheckBox) (view == null ? null : view.findViewById(R$id.favor_all_t))).setText("全选");
        HistoryMvListAdapter historyMvListAdapter = this.f24153h;
        if (historyMvListAdapter != null) {
            list = historyMvListAdapter.getData();
        }
        if (list == null) {
            list = C7512l.m2100g();
        }
        for (CacheMovie cacheMovie : list) {
            cacheMovie.setSelected(false);
        }
        HistoryMvListAdapter historyMvListAdapter2 = this.f24153h;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.notifyDataSetChanged();
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: O */
    public void mo5822O() {
        m6884a0();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        View view = getView();
        View view2 = null;
        ((RecyclerView) (view == null ? null : view.findViewById(R$id.recyclerView))).setLayoutManager(linearLayoutManager);
        final HistoryMvListAdapter historyMvListAdapter = new HistoryMvListAdapter(R.layout.item_history);
        historyMvListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.f
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view3, int i) {
                BrowseLongVideoFragment.m6880e0(historyMvListAdapter, this, baseQuickAdapter, view3, i);
            }
        });
        View view3 = getView();
        historyMvListAdapter.bindToRecyclerView((RecyclerView) (view3 == null ? null : view3.findViewById(R$id.recyclerView)));
        C7487r c7487r = C7487r.f29901a;
        this.f24153h = historyMvListAdapter;
        View view4 = getView();
        ((SmartRefreshLayout) (view4 == null ? null : view4.findViewById(R$id.refreshLayout))).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.b
            {
                BrowseLongVideoFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                BrowseLongVideoFragment.m6879f0(BrowseLongVideoFragment.this, abstractC6532f);
            }
        });
        View view5 = getView();
        ((SmartRefreshLayout) (view5 == null ? null : view5.findViewById(R$id.refreshLayout))).m5265M(new AbstractC6543e() { // from class: com.limit.cache.ui.fragment.mine.browsevideo.g
            {
                BrowseLongVideoFragment.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
            /* renamed from: l */
            public final void mo5225l(AbstractC6532f abstractC6532f) {
                BrowseLongVideoFragment.m6878g0(BrowseLongVideoFragment.this, abstractC6532f);
            }
        });
        if (Build.VERSION.SDK_INT >= 23) {
            View view6 = getView();
            if (view6 != null) {
                view2 = view6.findViewById(R$id.recyclerView);
            }
            ((RecyclerView) view2).setOnScrollChangeListener(View$OnScrollChangeListenerC5928e.f24173a);
        }
    }

    @Override // com.basics.frame.base.LazyFragment
    /* renamed from: P */
    public void mo5821P() {
        super.mo5821P();
        m6868q0();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        LoadService<?> register = LoadSir.getDefault().register(layoutInflater.inflate(R.layout.fragment_browse_history_long, viewGroup, false), new C5920d());
        this.f24152g = register;
        if (register == null) {
            return null;
        }
        return register.getLoadLayout();
    }
}
