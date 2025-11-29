package com.limit.cache.p348ui.page.mine;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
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
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity */
/* loaded from: classes.dex */
public final class BrowseHistoryActivity extends BaseActivity implements Callback.OnReloadListener {

    /* renamed from: u */
    private HistoryMvListAdapter f24710u;

    /* renamed from: v */
    private DialogC3413j f24711v;

    /* renamed from: w */
    private LoadService<Object> f24712w;

    /* renamed from: x */
    private int f24713x = 1;

    /* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity$a */
    /* loaded from: classes.dex */
    public static final class C6213a extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f24715e;

        /* renamed from: f */
        final /* synthetic */ List<CacheMovie> f24716f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C6213a(String str, List<? extends CacheMovie> list) {
            super(r1, false);
            BrowseHistoryActivity.this = r1;
            this.f24715e = str;
            this.f24716f = list;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            List<CacheMovie> data;
            C7603l.m1980e(obj, C6817am.f26898aH);
            BrowseHistoryActivity.this.m6158X0(this.f24715e);
            DialogC3413j dialogC3413j = BrowseHistoryActivity.this.f24711v;
            if (dialogC3413j != null) {
                dialogC3413j.dismiss();
            }
            List<CacheMovie> list = this.f24716f;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((CacheMovie) obj2).isSelected()) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            HistoryMvListAdapter historyMvListAdapter = BrowseHistoryActivity.this.f24710u;
            boolean z = true;
            int i = 0;
            if (historyMvListAdapter != null && size == historyMvListAdapter.getItemCount()) {
                BrowseHistoryActivity.this.f24713x = 1;
                BrowseHistoryActivity.this.m6140p1();
            }
            TextView m15554J0 = BrowseHistoryActivity.this.m15554J0();
            HistoryMvListAdapter historyMvListAdapter2 = BrowseHistoryActivity.this.f24710u;
            if (historyMvListAdapter2 == null || (data = historyMvListAdapter2.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (z) {
                i = 4;
            }
            m15554J0.setVisibility(i);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity$b */
    /* loaded from: classes.dex */
    public static final class C6214b extends AbstractC7605m implements AbstractC7578l<CacheMovie, CharSequence> {

        /* renamed from: b */
        public static final C6214b f24717b = new C6214b();

        C6214b() {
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

    /* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity$c */
    /* loaded from: classes.dex */
    public static final class C6215c extends AbstractC5583c<ListEntity<CacheMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6215c() {
            super(r2, false);
            BrowseHistoryActivity.this = r2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            LoadService loadService;
            List<CacheMovie> data;
            super.mo5536f(str);
            if (BrowseHistoryActivity.this.f24713x == 1) {
                HistoryMvListAdapter historyMvListAdapter = BrowseHistoryActivity.this.f24710u;
                Boolean bool = null;
                if (historyMvListAdapter != null && (data = historyMvListAdapter.getData()) != null) {
                    bool = Boolean.valueOf(data.isEmpty());
                }
                C7603l.m1982c(bool);
                if (!bool.booleanValue() || (loadService = BrowseHistoryActivity.this.f24712w) == null) {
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
            LoadService loadService = BrowseHistoryActivity.this.f24712w;
            if (loadService != null) {
                loadService.showSuccess();
            }
            boolean z = true;
            if (BrowseHistoryActivity.this.f24713x == 1) {
                BrowseHistoryActivity browseHistoryActivity = BrowseHistoryActivity.this;
                int i = R$id.refreshLayout;
                ((SmartRefreshLayout) browseHistoryActivity.findViewById(i)).m5242w();
                ((SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(i)).m5269I(true);
                HistoryMvListAdapter historyMvListAdapter = BrowseHistoryActivity.this.f24710u;
                if (historyMvListAdapter != null) {
                    historyMvListAdapter.removeAllFooterView();
                }
                HistoryMvListAdapter historyMvListAdapter2 = BrowseHistoryActivity.this.f24710u;
                if (historyMvListAdapter2 != null) {
                    historyMvListAdapter2.setNewData(listEntity.getList());
                }
            } else {
                ((SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(R$id.refreshLayout)).m5247r();
                HistoryMvListAdapter historyMvListAdapter3 = BrowseHistoryActivity.this.f24710u;
                if (historyMvListAdapter3 != null) {
                    historyMvListAdapter3.addData((Collection) listEntity.getList());
                }
            }
            Boolean bool = null;
            int i2 = 0;
            if (listEntity.getList() == null || listEntity.getList().size() <= 0) {
                BrowseHistoryActivity browseHistoryActivity2 = BrowseHistoryActivity.this;
                int i3 = R$id.refreshLayout;
                ((SmartRefreshLayout) browseHistoryActivity2.findViewById(i3)).m5269I(false);
                ((SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(i3)).m5243v();
            } else {
                if (listEntity.getList().size() < 10) {
                    BrowseHistoryActivity browseHistoryActivity3 = BrowseHistoryActivity.this;
                    int i4 = R$id.refreshLayout;
                    ((SmartRefreshLayout) browseHistoryActivity3.findViewById(i4)).m5269I(false);
                    BrowseHistoryActivity browseHistoryActivity4 = BrowseHistoryActivity.this;
                    CommonFooterView commonFooterView = new CommonFooterView(browseHistoryActivity4, (RecyclerView) browseHistoryActivity4.findViewById(R$id.recyclerView), (SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(i4), null);
                    HistoryMvListAdapter historyMvListAdapter4 = BrowseHistoryActivity.this.f24710u;
                    if (historyMvListAdapter4 != null) {
                        historyMvListAdapter4.addFooterView(commonFooterView);
                    }
                }
                TextView m15554J0 = BrowseHistoryActivity.this.m15554J0();
                HistoryMvListAdapter historyMvListAdapter5 = BrowseHistoryActivity.this.f24710u;
                if (historyMvListAdapter5 == null || (data2 = historyMvListAdapter5.getData()) == null || !data2.isEmpty()) {
                    z = false;
                }
                if (z) {
                    i2 = 4;
                }
                m15554J0.setVisibility(i2);
            }
            HistoryMvListAdapter historyMvListAdapter6 = BrowseHistoryActivity.this.f24710u;
            if (historyMvListAdapter6 != null && (data = historyMvListAdapter6.getData()) != null) {
                bool = Boolean.valueOf(data.isEmpty());
            }
            C7603l.m1982c(bool);
            if (bool.booleanValue()) {
                LoadService loadService2 = BrowseHistoryActivity.this.f24712w;
                C7603l.m1982c(loadService2);
                loadService2.showCallback(C5446a.class);
            }
        }
    }

    /* renamed from: X0 */
    public final void m6158X0(String str) {
        boolean m2253F;
        HistoryMvListAdapter historyMvListAdapter = this.f24710u;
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
            ((LinearLayout) findViewById(R$id.lltBottom)).setVisibility(8);
            m15554J0().setText(getResources().getString(R.string.edit));
            HistoryMvListAdapter historyMvListAdapter2 = this.f24710u;
            if (historyMvListAdapter2 != null) {
                historyMvListAdapter2.m8718b();
            }
        }
        HistoryMvListAdapter historyMvListAdapter3 = this.f24710u;
        if (historyMvListAdapter3 == null) {
            return;
        }
        historyMvListAdapter3.notifyDataSetChanged();
    }

    /* renamed from: Y0 */
    private final void m6157Y0() {
        String m2083C;
        HistoryMvListAdapter historyMvListAdapter = this.f24710u;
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
        m2083C = C7520t.m2083C(arrayList, ",", null, null, 0, null, C6214b.f24717b, 30, null);
        if (TextUtils.isEmpty(m2083C)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, getResources().getString(R.string.please_choose_mv));
        } else {
            C5594i.m7839b().m7957I0(m2083C).m2583k(C1493w.m21634f(this)).mo2505d(new C6213a(m2083C, data));
        }
    }

    /* renamed from: Z0 */
    private final void m6156Z0() {
        m15554J0().setText(getResources().getString(R.string.edit));
        m15554J0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.g
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowseHistoryActivity.m6155a1(BrowseHistoryActivity.this, view);
            }
        });
        ((CheckBox) findViewById(R$id.favor_all_t)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.f
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowseHistoryActivity.m6154b1(BrowseHistoryActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.favor_clear_t)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.a
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowseHistoryActivity.m6153c1(BrowseHistoryActivity.this, view);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        final HistoryMvListAdapter historyMvListAdapter = new HistoryMvListAdapter(R.layout.item_history);
        historyMvListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                BrowseHistoryActivity.m6152d1(historyMvListAdapter, this, baseQuickAdapter, view, i2);
            }
        });
        historyMvListAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        C7487r c7487r = C7487r.f29901a;
        this.f24710u = historyMvListAdapter;
        int i2 = R$id.refreshLayout;
        ((SmartRefreshLayout) findViewById(i2)).m5264N(new AbstractC6545g() { // from class: com.limit.cache.ui.page.mine.h
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
            /* renamed from: p */
            public final void mo5216p(AbstractC6532f abstractC6532f) {
                BrowseHistoryActivity.m6151e1(BrowseHistoryActivity.this, abstractC6532f);
            }
        });
        ((SmartRefreshLayout) findViewById(i2)).m5265M(new AbstractC6543e() { // from class: com.limit.cache.ui.page.mine.e
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
            /* renamed from: l */
            public final void mo5225l(AbstractC6532f abstractC6532f) {
                BrowseHistoryActivity.m6150f1(BrowseHistoryActivity.this, abstractC6532f);
            }
        });
        if (Build.VERSION.SDK_INT >= 23) {
            ((RecyclerView) findViewById(i)).setOnScrollChangeListener(View$OnScrollChangeListenerC6243d.f24795a);
        }
    }

    /* renamed from: a1 */
    public static final void m6155a1(BrowseHistoryActivity browseHistoryActivity, View view) {
        C7603l.m1980e(browseHistoryActivity, "this$0");
        if (C7603l.m1984a(browseHistoryActivity.m15554J0().getText(), browseHistoryActivity.getString(R.string.edit))) {
            ((LinearLayout) browseHistoryActivity.findViewById(R$id.lltBottom)).setVisibility(0);
            browseHistoryActivity.m15554J0().setText(browseHistoryActivity.getResources().getString(R.string.complete));
            HistoryMvListAdapter historyMvListAdapter = browseHistoryActivity.f24710u;
            if (historyMvListAdapter == null) {
                return;
            }
            historyMvListAdapter.m8714f();
            return;
        }
        ((LinearLayout) browseHistoryActivity.findViewById(R$id.lltBottom)).setVisibility(8);
        browseHistoryActivity.m15554J0().setText(browseHistoryActivity.getResources().getString(R.string.edit));
        HistoryMvListAdapter historyMvListAdapter2 = browseHistoryActivity.f24710u;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.m8718b();
    }

    /* renamed from: b1 */
    public static final void m6154b1(BrowseHistoryActivity browseHistoryActivity, View view) {
        C7603l.m1980e(browseHistoryActivity, "this$0");
        if (((CheckBox) browseHistoryActivity.findViewById(R$id.favor_all_t)).isChecked()) {
            browseHistoryActivity.m6139q1();
        } else {
            browseHistoryActivity.m6136t1();
        }
    }

    /* renamed from: c1 */
    public static final void m6153c1(BrowseHistoryActivity browseHistoryActivity, View view) {
        C7603l.m1980e(browseHistoryActivity, "this$0");
        HistoryMvListAdapter historyMvListAdapter = browseHistoryActivity.f24710u;
        boolean z = false;
        if (historyMvListAdapter != null && historyMvListAdapter.m8716d()) {
            z = true;
        }
        if (z) {
            C1467b0.m21713e(browseHistoryActivity, browseHistoryActivity.getResources().getString(R.string.please_choose_mv));
        } else {
            browseHistoryActivity.m6138r1();
        }
    }

    /* renamed from: d1 */
    public static final void m6152d1(HistoryMvListAdapter historyMvListAdapter, BrowseHistoryActivity browseHistoryActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CheckBox checkBox;
        String str;
        C7603l.m1980e(historyMvListAdapter, "$this_apply");
        C7603l.m1980e(browseHistoryActivity, "this$0");
        CacheMovie cacheMovie = historyMvListAdapter.getData().get(i);
        if (!historyMvListAdapter.m8715e()) {
            MoviesDetailActivity.f24428A.m6491a(browseHistoryActivity, cacheMovie.getMid());
            return;
        }
        HistoryMvListAdapter historyMvListAdapter2 = browseHistoryActivity.f24710u;
        CacheMovie item = historyMvListAdapter2 == null ? null : historyMvListAdapter2.getItem(i);
        C7603l.m1982c(item);
        C7603l.m1981d(item, "historyAdapter?.getItem(position)!!");
        item.setSelected(!item.isSelected());
        HistoryMvListAdapter historyMvListAdapter3 = browseHistoryActivity.f24710u;
        if (historyMvListAdapter3 != null) {
            historyMvListAdapter3.notifyItemChanged(i);
        }
        HistoryMvListAdapter historyMvListAdapter4 = browseHistoryActivity.f24710u;
        if (historyMvListAdapter4 != null && historyMvListAdapter4.m8717c()) {
            int i2 = R$id.favor_all_t;
            ((CheckBox) browseHistoryActivity.findViewById(i2)).setChecked(true);
            checkBox = (CheckBox) browseHistoryActivity.findViewById(i2);
            str = "取消全选";
        } else {
            int i3 = R$id.favor_all_t;
            ((CheckBox) browseHistoryActivity.findViewById(i3)).setChecked(false);
            checkBox = (CheckBox) browseHistoryActivity.findViewById(i3);
            str = "全选";
        }
        checkBox.setText(str);
    }

    /* renamed from: e1 */
    public static final void m6151e1(BrowseHistoryActivity browseHistoryActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(browseHistoryActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        browseHistoryActivity.f24713x = 1;
        browseHistoryActivity.m6140p1();
    }

    /* renamed from: f1 */
    public static final void m6150f1(BrowseHistoryActivity browseHistoryActivity, AbstractC6532f abstractC6532f) {
        C7603l.m1980e(browseHistoryActivity, "this$0");
        C7603l.m1980e(abstractC6532f, "it");
        browseHistoryActivity.f24713x++;
        browseHistoryActivity.m6140p1();
    }

    /* renamed from: g1 */
    public static final void m6149g1(View view, int i, int i2, int i3, int i4) {
    }

    /* renamed from: p1 */
    public final void m6140p1() {
        C5594i.m7839b().m7968D(String.valueOf(this.f24713x)).m2583k(C1493w.m21634f(this)).mo2505d(new C6215c());
    }

    /* renamed from: q1 */
    private final void m6139q1() {
        ((CheckBox) findViewById(R$id.favor_all_t)).setText("取消全选");
        HistoryMvListAdapter historyMvListAdapter = this.f24710u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = C7512l.m2100g();
        }
        for (CacheMovie cacheMovie : data) {
            cacheMovie.setSelected(true);
        }
        HistoryMvListAdapter historyMvListAdapter2 = this.f24710u;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.notifyDataSetChanged();
    }

    /* renamed from: r1 */
    private final void m6138r1() {
        if (this.f24711v == null) {
            DialogC3413j dialogC3413j = new DialogC3413j(this, getString(R.string.sure_delete_video));
            this.f24711v = dialogC3413j;
            if (dialogC3413j != null) {
                dialogC3413j.m15475g(new DialogC3413j.AbstractC3414a() { // from class: com.limit.cache.ui.page.mine.b
                    {
                        BrowseHistoryActivity.this = this;
                    }

                    @Override // com.basics.frame.widget.DialogC3413j.AbstractC3414a
                    /* renamed from: a */
                    public final void mo5478a() {
                        BrowseHistoryActivity.m6137s1(BrowseHistoryActivity.this);
                    }
                });
            }
        }
        DialogC3413j dialogC3413j2 = this.f24711v;
        if (dialogC3413j2 == null) {
            return;
        }
        dialogC3413j2.show();
    }

    /* renamed from: s1 */
    public static final void m6137s1(BrowseHistoryActivity browseHistoryActivity) {
        C7603l.m1980e(browseHistoryActivity, "this$0");
        browseHistoryActivity.m6157Y0();
    }

    /* renamed from: t1 */
    private final void m6136t1() {
        ((CheckBox) findViewById(R$id.favor_all_t)).setText("全选");
        HistoryMvListAdapter historyMvListAdapter = this.f24710u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = C7512l.m2100g();
        }
        for (CacheMovie cacheMovie : data) {
            cacheMovie.setSelected(false);
        }
        HistoryMvListAdapter historyMvListAdapter2 = this.f24710u;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.notifyDataSetChanged();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_browse_history);
        this.f24712w = LoadSir.getDefault().register((SmartRefreshLayout) findViewById(R$id.refreshLayout), this);
        m15551M0();
        m15548P0(getString(R.string.my_brose));
        m6156Z0();
        m6140p1();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m6140p1();
    }
}
