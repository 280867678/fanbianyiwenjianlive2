package com.limit.cache.p343ui.page.mine;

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
import com.basics.frame.widget.DialogC3324g;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.HistoryMvListAdapter;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p336c.C5328a;
import com.limit.cache.p336c.C5329b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.main.MoviesDetailActivity;
import com.limit.cache.p343ui.widget.CommonFooterView;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6174e;
import com.scwang.smart.refresh.layout.p355d.AbstractC6176g;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p426c0.C7096q;
import p423f.p427s.C7143l;
import p423f.p427s.C7151t;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity */
/* loaded from: classes.dex */
public final class BrowseHistoryActivity extends BaseActivity implements Callback.OnReloadListener {

    /* renamed from: u */
    private HistoryMvListAdapter f21918u;

    /* renamed from: v */
    private DialogC3324g f21919v;

    /* renamed from: w */
    private LoadService<Object> f21920w;

    /* renamed from: x */
    private int f21921x = 1;

    /* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity$a */
    /* loaded from: classes.dex */
    public static final class C5896a extends AbstractC5445c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f21923e;

        /* renamed from: f */
        final /* synthetic */ List<CacheMovie> f21924f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C5896a(String str, List<? extends CacheMovie> list) {
            super(r1, false);
            BrowseHistoryActivity.this = r1;
            this.f21923e = str;
            this.f21924f = list;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            List<CacheMovie> data;
            C7234l.m30617e(obj, C6448am.f23979aH);
            BrowseHistoryActivity.this.m25898N0(this.f21923e);
            DialogC3324g dialogC3324g = BrowseHistoryActivity.this.f21919v;
            if (dialogC3324g != null) {
                dialogC3324g.dismiss();
            }
            List<CacheMovie> list = this.f21924f;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((CacheMovie) obj2).isSelected()) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            HistoryMvListAdapter historyMvListAdapter = BrowseHistoryActivity.this.f21918u;
            boolean z = true;
            int i = 0;
            if (historyMvListAdapter != null && size == historyMvListAdapter.getItemCount()) {
                BrowseHistoryActivity.this.f21921x = 1;
                BrowseHistoryActivity.this.m25916f1();
            }
            TextView mo12191z0 = BrowseHistoryActivity.this.mo12191z0();
            HistoryMvListAdapter historyMvListAdapter2 = BrowseHistoryActivity.this.f21918u;
            if (historyMvListAdapter2 == null || (data = historyMvListAdapter2.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (z) {
                i = 4;
            }
            mo12191z0.setVisibility(i);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity$b */
    /* loaded from: classes.dex */
    public static final class C5897b extends AbstractC7236m implements AbstractC7209l<CacheMovie, CharSequence> {

        /* renamed from: b */
        public static final C5897b f21925b = new C5897b();

        C5897b() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: d */
        public final CharSequence mo21298a(CacheMovie cacheMovie) {
            String id = cacheMovie.getId();
            C7234l.m30616d(id, "it.id");
            return id;
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity$c */
    /* loaded from: classes.dex */
    public static final class C5898c extends AbstractC5445c<ListEntity<CacheMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5898c() {
            super(r2, false);
            BrowseHistoryActivity.this = r2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            LoadService loadService;
            List<CacheMovie> data;
            super.mo19353f(str);
            if (BrowseHistoryActivity.this.f21921x == 1) {
                HistoryMvListAdapter historyMvListAdapter = BrowseHistoryActivity.this.f21918u;
                Boolean bool = null;
                if (historyMvListAdapter != null && (data = historyMvListAdapter.getData()) != null) {
                    bool = Boolean.valueOf(data.isEmpty());
                }
                C7234l.m30615c(bool);
                if (!bool.booleanValue() || (loadService = BrowseHistoryActivity.this.f21920w) == null) {
                    return;
                }
                loadService.showCallback(C5329b.class);
            }
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<CacheMovie> listEntity) {
            List<CacheMovie> data;
            List<CacheMovie> data2;
            C7234l.m30617e(listEntity, C6448am.f23979aH);
            LoadService loadService = BrowseHistoryActivity.this.f21920w;
            if (loadService != null) {
                loadService.showSuccess();
            }
            boolean z = true;
            if (BrowseHistoryActivity.this.f21921x == 1) {
                BrowseHistoryActivity browseHistoryActivity = BrowseHistoryActivity.this;
                int i = R$id.refreshLayout;
                ((SmartRefreshLayout) browseHistoryActivity.findViewById(i)).mo22393w();
                ((SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(i)).mo22350I(true);
                HistoryMvListAdapter historyMvListAdapter = BrowseHistoryActivity.this.f21918u;
                if (historyMvListAdapter != null) {
                    historyMvListAdapter.removeAllFooterView();
                }
                HistoryMvListAdapter historyMvListAdapter2 = BrowseHistoryActivity.this.f21918u;
                if (historyMvListAdapter2 != null) {
                    historyMvListAdapter2.setNewData(listEntity.getList());
                }
            } else {
                ((SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(R$id.refreshLayout)).mo22382r();
                HistoryMvListAdapter historyMvListAdapter3 = BrowseHistoryActivity.this.f21918u;
                if (historyMvListAdapter3 != null) {
                    historyMvListAdapter3.addData((Collection) listEntity.getList());
                }
            }
            Boolean bool = null;
            int i2 = 0;
            if (listEntity.getList() == null || listEntity.getList().size() <= 0) {
                BrowseHistoryActivity browseHistoryActivity2 = BrowseHistoryActivity.this;
                int i3 = R$id.refreshLayout;
                ((SmartRefreshLayout) browseHistoryActivity2.findViewById(i3)).mo22350I(false);
                ((SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(i3)).mo22392v();
            } else {
                if (listEntity.getList().size() < 10) {
                    BrowseHistoryActivity browseHistoryActivity3 = BrowseHistoryActivity.this;
                    int i4 = R$id.refreshLayout;
                    ((SmartRefreshLayout) browseHistoryActivity3.findViewById(i4)).mo22350I(false);
                    BrowseHistoryActivity browseHistoryActivity4 = BrowseHistoryActivity.this;
                    CommonFooterView commonFooterView = new CommonFooterView(browseHistoryActivity4, (RecyclerView) browseHistoryActivity4.findViewById(R$id.recyclerView), (SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(i4), null);
                    HistoryMvListAdapter historyMvListAdapter4 = BrowseHistoryActivity.this.f21918u;
                    if (historyMvListAdapter4 != null) {
                        historyMvListAdapter4.addFooterView(commonFooterView);
                    }
                }
                TextView mo12191z0 = BrowseHistoryActivity.this.mo12191z0();
                HistoryMvListAdapter historyMvListAdapter5 = BrowseHistoryActivity.this.f21918u;
                if (historyMvListAdapter5 == null || (data2 = historyMvListAdapter5.getData()) == null || !data2.isEmpty()) {
                    z = false;
                }
                if (z) {
                    i2 = 4;
                }
                mo12191z0.setVisibility(i2);
            }
            HistoryMvListAdapter historyMvListAdapter6 = BrowseHistoryActivity.this.f21918u;
            if (historyMvListAdapter6 != null && (data = historyMvListAdapter6.getData()) != null) {
                bool = Boolean.valueOf(data.isEmpty());
            }
            C7234l.m30615c(bool);
            if (bool.booleanValue()) {
                LoadService loadService2 = BrowseHistoryActivity.this.f21920w;
                C7234l.m30615c(loadService2);
                loadService2.showCallback(C5328a.class);
            }
        }
    }

    /* renamed from: N0 */
    public final void m25898N0(String str) {
        boolean m30333E;
        HistoryMvListAdapter historyMvListAdapter = this.f21918u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = new ArrayList<>();
        }
        Iterator<CacheMovie> it = data.iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            C7234l.m30616d(id, "cm.id");
            m30333E = C7096q.m30333E(str, id, false, 2, null);
            if (m30333E) {
                it.remove();
            }
        }
        if (data.size() == 0) {
            ((LinearLayout) findViewById(R$id.lltBottom)).setVisibility(8);
            mo12191z0().setText(getResources().getString(R.string.edit));
            HistoryMvListAdapter historyMvListAdapter2 = this.f21918u;
            if (historyMvListAdapter2 != null) {
                historyMvListAdapter2.mo19247b();
            }
        }
        HistoryMvListAdapter historyMvListAdapter3 = this.f21918u;
        if (historyMvListAdapter3 == null) {
            return;
        }
        historyMvListAdapter3.notifyDataSetChanged();
    }

    /* renamed from: O0 */
    private final void m25899O0() {
        String m30499A;
        HistoryMvListAdapter historyMvListAdapter = this.f21918u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = C7143l.m30485f();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((CacheMovie) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        m30499A = C7151t.m30499A(arrayList, ",", null, null, 0, null, C5897b.f21925b, 30, null);
        if (TextUtils.isEmpty(m30499A)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, getResources().getString(R.string.please_choose_mv));
        } else {
            C5456i.m24297b().mo21055p0(m30499A).mo24599k(C1459v.m7424f(this)).mo24598d(new C5896a(m30499A, data));
        }
    }

    /* renamed from: P0 */
    private final void m25900P0() {
        mo12191z0().setText(getResources().getString(R.string.edit));
        mo12191z0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.g
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowseHistoryActivity.m25901Q0(BrowseHistoryActivity.this, view);
            }
        });
        ((CheckBox) findViewById(R$id.favor_all_t)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.f
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowseHistoryActivity.m25902R0(BrowseHistoryActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.favor_clear_t)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.a
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowseHistoryActivity.m25903S0(BrowseHistoryActivity.this, view);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        final HistoryMvListAdapter historyMvListAdapter = new HistoryMvListAdapter(R.layout.item_history);
        historyMvListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                BrowseHistoryActivity.m25904T0(historyMvListAdapter, this, baseQuickAdapter, view, i2);
            }
        });
        historyMvListAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        C7118r c7118r = C7118r.f26294a;
        this.f21918u = historyMvListAdapter;
        int i2 = R$id.refreshLayout;
        ((SmartRefreshLayout) findViewById(i2)).mo22355N(new AbstractC6176g() { // from class: com.limit.cache.ui.page.mine.h
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
            /* renamed from: g */
            public final void mo20900g(AbstractC6163f abstractC6163f) {
                BrowseHistoryActivity.m25905U0(BrowseHistoryActivity.this, abstractC6163f);
            }
        });
        ((SmartRefreshLayout) findViewById(i2)).mo22354M(new AbstractC6174e() { // from class: com.limit.cache.ui.page.mine.e
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
            /* renamed from: p */
            public final void mo20881p(AbstractC6163f abstractC6163f) {
                BrowseHistoryActivity.m25906V0(BrowseHistoryActivity.this, abstractC6163f);
            }
        });
        if (Build.VERSION.SDK_INT >= 23) {
            ((RecyclerView) findViewById(i)).setOnScrollChangeListener(View$OnScrollChangeListenerC5923d.f21995a);
        }
    }

    /* renamed from: Q0 */
    public static final void m25901Q0(BrowseHistoryActivity browseHistoryActivity, View view) {
        C7234l.m30617e(browseHistoryActivity, "this$0");
        if (C7234l.m30613a(browseHistoryActivity.mo12191z0().getText(), browseHistoryActivity.getString(R.string.edit))) {
            ((LinearLayout) browseHistoryActivity.findViewById(R$id.lltBottom)).setVisibility(0);
            browseHistoryActivity.mo12191z0().setText(browseHistoryActivity.getResources().getString(R.string.complete));
            HistoryMvListAdapter historyMvListAdapter = browseHistoryActivity.f21918u;
            if (historyMvListAdapter == null) {
                return;
            }
            historyMvListAdapter.mo19251f();
            return;
        }
        ((LinearLayout) browseHistoryActivity.findViewById(R$id.lltBottom)).setVisibility(8);
        browseHistoryActivity.mo12191z0().setText(browseHistoryActivity.getResources().getString(R.string.edit));
        HistoryMvListAdapter historyMvListAdapter2 = browseHistoryActivity.f21918u;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.mo19247b();
    }

    /* renamed from: R0 */
    public static final void m25902R0(BrowseHistoryActivity browseHistoryActivity, View view) {
        C7234l.m30617e(browseHistoryActivity, "this$0");
        if (((CheckBox) browseHistoryActivity.findViewById(R$id.favor_all_t)).isChecked()) {
            browseHistoryActivity.m25917g1();
        } else {
            browseHistoryActivity.m25920j1();
        }
    }

    /* renamed from: S0 */
    public static final void m25903S0(BrowseHistoryActivity browseHistoryActivity, View view) {
        C7234l.m30617e(browseHistoryActivity, "this$0");
        HistoryMvListAdapter historyMvListAdapter = browseHistoryActivity.f21918u;
        boolean z = false;
        if (historyMvListAdapter != null && historyMvListAdapter.mo19249d()) {
            z = true;
        }
        if (z) {
            C1465z.m7463e(browseHistoryActivity, browseHistoryActivity.getResources().getString(R.string.please_choose_mv));
        } else {
            browseHistoryActivity.m25918h1();
        }
    }

    /* renamed from: T0 */
    public static final void m25904T0(HistoryMvListAdapter historyMvListAdapter, BrowseHistoryActivity browseHistoryActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CheckBox checkBox;
        String str;
        C7234l.m30617e(historyMvListAdapter, "$this_apply");
        C7234l.m30617e(browseHistoryActivity, "this$0");
        CacheMovie cacheMovie = historyMvListAdapter.getData().get(i);
        if (!historyMvListAdapter.mo19250e()) {
            MoviesDetailActivity.f21659A.mo21475a(browseHistoryActivity, cacheMovie.getMid());
            return;
        }
        HistoryMvListAdapter historyMvListAdapter2 = browseHistoryActivity.f21918u;
        CacheMovie item = historyMvListAdapter2 == null ? null : historyMvListAdapter2.getItem(i);
        C7234l.m30615c(item);
        C7234l.m30616d(item, "historyAdapter?.getItem(position)!!");
        item.setSelected(!item.isSelected());
        HistoryMvListAdapter historyMvListAdapter3 = browseHistoryActivity.f21918u;
        if (historyMvListAdapter3 != null) {
            historyMvListAdapter3.notifyItemChanged(i);
        }
        HistoryMvListAdapter historyMvListAdapter4 = browseHistoryActivity.f21918u;
        if (historyMvListAdapter4 != null && historyMvListAdapter4.mo19248c()) {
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

    /* renamed from: U0 */
    public static final void m25905U0(BrowseHistoryActivity browseHistoryActivity, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(browseHistoryActivity, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        browseHistoryActivity.f21921x = 1;
        browseHistoryActivity.m25916f1();
    }

    /* renamed from: V0 */
    public static final void m25906V0(BrowseHistoryActivity browseHistoryActivity, AbstractC6163f abstractC6163f) {
        C7234l.m30617e(browseHistoryActivity, "this$0");
        C7234l.m30617e(abstractC6163f, "it");
        browseHistoryActivity.f21921x++;
        browseHistoryActivity.m25916f1();
    }

    /* renamed from: W0 */
    public static final void m25907W0(View view, int i, int i2, int i3, int i4) {
    }

    /* renamed from: f1 */
    public final void m25916f1() {
        C5456i.m24297b().mo21072y(String.valueOf(this.f21921x)).mo24599k(C1459v.m7424f(this)).mo24598d(new C5898c());
    }

    /* renamed from: g1 */
    private final void m25917g1() {
        ((CheckBox) findViewById(R$id.favor_all_t)).setText("取消全选");
        HistoryMvListAdapter historyMvListAdapter = this.f21918u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = C7143l.m30485f();
        }
        for (CacheMovie cacheMovie : data) {
            cacheMovie.setSelected(true);
        }
        HistoryMvListAdapter historyMvListAdapter2 = this.f21918u;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.notifyDataSetChanged();
    }

    /* renamed from: h1 */
    private final void m25918h1() {
        if (this.f21919v == null) {
            DialogC3324g dialogC3324g = new DialogC3324g(this, getString(R.string.sure_delete_video));
            this.f21919v = dialogC3324g;
            if (dialogC3324g != null) {
                dialogC3324g.mo12559g(new DialogC3324g.AbstractC3325a() { // from class: com.limit.cache.ui.page.mine.b
                    {
                        BrowseHistoryActivity.this = this;
                    }

                    @Override // com.basics.frame.widget.DialogC3324g.AbstractC3325a
                    /* renamed from: a */
                    public final void mo12564a() {
                        BrowseHistoryActivity.m25919i1(BrowseHistoryActivity.this);
                    }
                });
            }
        }
        DialogC3324g dialogC3324g2 = this.f21919v;
        if (dialogC3324g2 == null) {
            return;
        }
        dialogC3324g2.show();
    }

    /* renamed from: i1 */
    public static final void m25919i1(BrowseHistoryActivity browseHistoryActivity) {
        C7234l.m30617e(browseHistoryActivity, "this$0");
        browseHistoryActivity.m25899O0();
    }

    /* renamed from: j1 */
    private final void m25920j1() {
        ((CheckBox) findViewById(R$id.favor_all_t)).setText("全选");
        HistoryMvListAdapter historyMvListAdapter = this.f21918u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = C7143l.m30485f();
        }
        for (CacheMovie cacheMovie : data) {
            cacheMovie.setSelected(false);
        }
        HistoryMvListAdapter historyMvListAdapter2 = this.f21918u;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.notifyDataSetChanged();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_browse_history);
        this.f21920w = LoadSir.getDefault().register((SmartRefreshLayout) findViewById(R$id.refreshLayout), this);
        mo12188C0();
        mo12190F0(getString(R.string.my_brose));
        m25900P0();
        m25916f1();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m25916f1();
    }
}
