package com.limit.cache.p342ui.page.mine;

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
import com.basics.frame.widget.DialogC3342g;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadService;
import com.kingja.loadsir.core.LoadSir;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.HistoryMvListAdapter;
import com.limit.cache.bean.CacheMovie;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p335c.C5353a;
import com.limit.cache.p335c.C5354b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.main.MoviesDetailActivity;
import com.limit.cache.p342ui.widget.CommonFooterView;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6201e;
import com.scwang.smart.refresh.layout.p354d.AbstractC6203g;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p424c0.C7123q;
import p421f.p425s.C7170l;
import p421f.p425s.C7178t;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity */
/* loaded from: classes.dex */
public final class BrowseHistoryActivity extends BaseActivity implements Callback.OnReloadListener {

    /* renamed from: u */
    private HistoryMvListAdapter f24070u;

    /* renamed from: v */
    private DialogC3342g f24071v;

    /* renamed from: w */
    private LoadService<Object> f24072w;

    /* renamed from: x */
    private int f24073x = 1;

    /* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity$a */
    /* loaded from: classes.dex */
    public static final class C5922a extends AbstractC5471c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f24075e;

        /* renamed from: f */
        final /* synthetic */ List<CacheMovie> f24076f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C5922a(String str, List<? extends CacheMovie> list) {
            super(r1, false);
            BrowseHistoryActivity.this = r1;
            this.f24075e = str;
            this.f24076f = list;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            List<CacheMovie> data;
            C7261l.m1863e(obj, C6475am.f26140aH);
            BrowseHistoryActivity.this.m5883N0(this.f24075e);
            DialogC3342g dialogC3342g = BrowseHistoryActivity.this.f24071v;
            if (dialogC3342g != null) {
                dialogC3342g.dismiss();
            }
            List<CacheMovie> list = this.f24076f;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((CacheMovie) obj2).isSelected()) {
                    arrayList.add(obj2);
                }
            }
            int size = arrayList.size();
            HistoryMvListAdapter historyMvListAdapter = BrowseHistoryActivity.this.f24070u;
            boolean z = true;
            int i = 0;
            if (historyMvListAdapter != null && size == historyMvListAdapter.getItemCount()) {
                BrowseHistoryActivity.this.f24073x = 1;
                BrowseHistoryActivity.this.m5865f1();
            }
            TextView m14611z0 = BrowseHistoryActivity.this.m14611z0();
            HistoryMvListAdapter historyMvListAdapter2 = BrowseHistoryActivity.this.f24070u;
            if (historyMvListAdapter2 == null || (data = historyMvListAdapter2.getData()) == null || !data.isEmpty()) {
                z = false;
            }
            if (z) {
                i = 4;
            }
            m14611z0.setVisibility(i);
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity$b */
    /* loaded from: classes.dex */
    public static final class C5923b extends AbstractC7263m implements AbstractC7236l<CacheMovie, CharSequence> {

        /* renamed from: b */
        public static final C5923b f24077b = new C5923b();

        C5923b() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: d */
        public final CharSequence mo336a(CacheMovie cacheMovie) {
            String id = cacheMovie.getId();
            C7261l.m1864d(id, "it.id");
            return id;
        }
    }

    /* renamed from: com.limit.cache.ui.page.mine.BrowseHistoryActivity$c */
    /* loaded from: classes.dex */
    public static final class C5924c extends AbstractC5471c<ListEntity<CacheMovie>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5924c() {
            super(r2, false);
            BrowseHistoryActivity.this = r2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            LoadService loadService;
            List<CacheMovie> data;
            super.mo5405f(str);
            if (BrowseHistoryActivity.this.f24073x == 1) {
                HistoryMvListAdapter historyMvListAdapter = BrowseHistoryActivity.this.f24070u;
                Boolean bool = null;
                if (historyMvListAdapter != null && (data = historyMvListAdapter.getData()) != null) {
                    bool = Boolean.valueOf(data.isEmpty());
                }
                C7261l.m1865c(bool);
                if (!bool.booleanValue() || (loadService = BrowseHistoryActivity.this.f24072w) == null) {
                    return;
                }
                loadService.showCallback(C5354b.class);
            }
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<CacheMovie> listEntity) {
            List<CacheMovie> data;
            List<CacheMovie> data2;
            C7261l.m1863e(listEntity, C6475am.f26140aH);
            LoadService loadService = BrowseHistoryActivity.this.f24072w;
            if (loadService != null) {
                loadService.showSuccess();
            }
            boolean z = true;
            if (BrowseHistoryActivity.this.f24073x == 1) {
                BrowseHistoryActivity browseHistoryActivity = BrowseHistoryActivity.this;
                int i = R$id.refreshLayout;
                ((SmartRefreshLayout) browseHistoryActivity.findViewById(i)).m5115w();
                ((SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(i)).m5142I(true);
                HistoryMvListAdapter historyMvListAdapter = BrowseHistoryActivity.this.f24070u;
                if (historyMvListAdapter != null) {
                    historyMvListAdapter.removeAllFooterView();
                }
                HistoryMvListAdapter historyMvListAdapter2 = BrowseHistoryActivity.this.f24070u;
                if (historyMvListAdapter2 != null) {
                    historyMvListAdapter2.setNewData(listEntity.getList());
                }
            } else {
                ((SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(R$id.refreshLayout)).m5120r();
                HistoryMvListAdapter historyMvListAdapter3 = BrowseHistoryActivity.this.f24070u;
                if (historyMvListAdapter3 != null) {
                    historyMvListAdapter3.addData((Collection) listEntity.getList());
                }
            }
            Boolean bool = null;
            int i2 = 0;
            if (listEntity.getList() == null || listEntity.getList().size() <= 0) {
                BrowseHistoryActivity browseHistoryActivity2 = BrowseHistoryActivity.this;
                int i3 = R$id.refreshLayout;
                ((SmartRefreshLayout) browseHistoryActivity2.findViewById(i3)).m5142I(false);
                ((SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(i3)).m5116v();
            } else {
                if (listEntity.getList().size() < 10) {
                    BrowseHistoryActivity browseHistoryActivity3 = BrowseHistoryActivity.this;
                    int i4 = R$id.refreshLayout;
                    ((SmartRefreshLayout) browseHistoryActivity3.findViewById(i4)).m5142I(false);
                    BrowseHistoryActivity browseHistoryActivity4 = BrowseHistoryActivity.this;
                    CommonFooterView commonFooterView = new CommonFooterView(browseHistoryActivity4, (RecyclerView) browseHistoryActivity4.findViewById(R$id.recyclerView), (SmartRefreshLayout) BrowseHistoryActivity.this.findViewById(i4), null);
                    HistoryMvListAdapter historyMvListAdapter4 = BrowseHistoryActivity.this.f24070u;
                    if (historyMvListAdapter4 != null) {
                        historyMvListAdapter4.addFooterView(commonFooterView);
                    }
                }
                TextView m14611z0 = BrowseHistoryActivity.this.m14611z0();
                HistoryMvListAdapter historyMvListAdapter5 = BrowseHistoryActivity.this.f24070u;
                if (historyMvListAdapter5 == null || (data2 = historyMvListAdapter5.getData()) == null || !data2.isEmpty()) {
                    z = false;
                }
                if (z) {
                    i2 = 4;
                }
                m14611z0.setVisibility(i2);
            }
            HistoryMvListAdapter historyMvListAdapter6 = BrowseHistoryActivity.this.f24070u;
            if (historyMvListAdapter6 != null && (data = historyMvListAdapter6.getData()) != null) {
                bool = Boolean.valueOf(data.isEmpty());
            }
            C7261l.m1865c(bool);
            if (bool.booleanValue()) {
                LoadService loadService2 = BrowseHistoryActivity.this.f24072w;
                C7261l.m1865c(loadService2);
                loadService2.showCallback(C5353a.class);
            }
        }
    }

    /* renamed from: N0 */
    public final void m5883N0(String str) {
        boolean m2127E;
        HistoryMvListAdapter historyMvListAdapter = this.f24070u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = new ArrayList<>();
        }
        Iterator<CacheMovie> it = data.iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            C7261l.m1864d(id, "cm.id");
            m2127E = C7123q.m2127E(str, id, false, 2, null);
            if (m2127E) {
                it.remove();
            }
        }
        if (data.size() == 0) {
            ((LinearLayout) findViewById(R$id.lltBottom)).setVisibility(8);
            m14611z0().setText(getResources().getString(R.string.edit));
            HistoryMvListAdapter historyMvListAdapter2 = this.f24070u;
            if (historyMvListAdapter2 != null) {
                historyMvListAdapter2.m7824b();
            }
        }
        HistoryMvListAdapter historyMvListAdapter3 = this.f24070u;
        if (historyMvListAdapter3 == null) {
            return;
        }
        historyMvListAdapter3.notifyDataSetChanged();
    }

    /* renamed from: O0 */
    private final void m5882O0() {
        String m1967A;
        HistoryMvListAdapter historyMvListAdapter = this.f24070u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = C7170l.m1981f();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            if (((CacheMovie) obj).isSelected()) {
                arrayList.add(obj);
            }
        }
        m1967A = C7178t.m1967A(arrayList, ",", null, null, 0, null, C5923b.f24077b, 30, null);
        if (TextUtils.isEmpty(m1967A)) {
            C1483z.m20581e(ApplicationC5344b.f22811h, getResources().getString(R.string.please_choose_mv));
        } else {
            C5482i.m7101b().m7136p0(m1967A).m2454k(C1477v.m20621f(this)).mo2376d(new C5922a(m1967A, data));
        }
    }

    /* renamed from: P0 */
    private final void m5881P0() {
        m14611z0().setText(getResources().getString(R.string.edit));
        m14611z0().setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.g
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowseHistoryActivity.m5880Q0(BrowseHistoryActivity.this, view);
            }
        });
        ((CheckBox) findViewById(R$id.favor_all_t)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.f
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowseHistoryActivity.m5879R0(BrowseHistoryActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.favor_clear_t)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.mine.a
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowseHistoryActivity.m5878S0(BrowseHistoryActivity.this, view);
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        final HistoryMvListAdapter historyMvListAdapter = new HistoryMvListAdapter(R.layout.item_history);
        historyMvListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.mine.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                BrowseHistoryActivity.m5877T0(historyMvListAdapter, this, baseQuickAdapter, view, i2);
            }
        });
        historyMvListAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        C7145r c7145r = C7145r.f29143a;
        this.f24070u = historyMvListAdapter;
        int i2 = R$id.refreshLayout;
        ((SmartRefreshLayout) findViewById(i2)).m5137N(new AbstractC6203g() { // from class: com.limit.cache.ui.page.mine.h
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
            /* renamed from: g */
            public final void mo5089g(AbstractC6190f abstractC6190f) {
                BrowseHistoryActivity.m5876U0(BrowseHistoryActivity.this, abstractC6190f);
            }
        });
        ((SmartRefreshLayout) findViewById(i2)).m5138M(new AbstractC6201e() { // from class: com.limit.cache.ui.page.mine.e
            {
                BrowseHistoryActivity.this = this;
            }

            @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
            /* renamed from: p */
            public final void mo5098p(AbstractC6190f abstractC6190f) {
                BrowseHistoryActivity.m5875V0(BrowseHistoryActivity.this, abstractC6190f);
            }
        });
        if (Build.VERSION.SDK_INT >= 23) {
            ((RecyclerView) findViewById(i)).setOnScrollChangeListener(View$OnScrollChangeListenerC5950d.f24147a);
        }
    }

    /* renamed from: Q0 */
    public static final void m5880Q0(BrowseHistoryActivity browseHistoryActivity, View view) {
        C7261l.m1863e(browseHistoryActivity, "this$0");
        if (C7261l.m1867a(browseHistoryActivity.m14611z0().getText(), browseHistoryActivity.getString(R.string.edit))) {
            ((LinearLayout) browseHistoryActivity.findViewById(R$id.lltBottom)).setVisibility(0);
            browseHistoryActivity.m14611z0().setText(browseHistoryActivity.getResources().getString(R.string.complete));
            HistoryMvListAdapter historyMvListAdapter = browseHistoryActivity.f24070u;
            if (historyMvListAdapter == null) {
                return;
            }
            historyMvListAdapter.m7820f();
            return;
        }
        ((LinearLayout) browseHistoryActivity.findViewById(R$id.lltBottom)).setVisibility(8);
        browseHistoryActivity.m14611z0().setText(browseHistoryActivity.getResources().getString(R.string.edit));
        HistoryMvListAdapter historyMvListAdapter2 = browseHistoryActivity.f24070u;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.m7824b();
    }

    /* renamed from: R0 */
    public static final void m5879R0(BrowseHistoryActivity browseHistoryActivity, View view) {
        C7261l.m1863e(browseHistoryActivity, "this$0");
        if (((CheckBox) browseHistoryActivity.findViewById(R$id.favor_all_t)).isChecked()) {
            browseHistoryActivity.m5864g1();
        } else {
            browseHistoryActivity.m5861j1();
        }
    }

    /* renamed from: S0 */
    public static final void m5878S0(BrowseHistoryActivity browseHistoryActivity, View view) {
        C7261l.m1863e(browseHistoryActivity, "this$0");
        HistoryMvListAdapter historyMvListAdapter = browseHistoryActivity.f24070u;
        boolean z = false;
        if (historyMvListAdapter != null && historyMvListAdapter.m7822d()) {
            z = true;
        }
        if (z) {
            C1483z.m20581e(browseHistoryActivity, browseHistoryActivity.getResources().getString(R.string.please_choose_mv));
        } else {
            browseHistoryActivity.m5863h1();
        }
    }

    /* renamed from: T0 */
    public static final void m5877T0(HistoryMvListAdapter historyMvListAdapter, BrowseHistoryActivity browseHistoryActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CheckBox checkBox;
        String str;
        C7261l.m1863e(historyMvListAdapter, "$this_apply");
        C7261l.m1863e(browseHistoryActivity, "this$0");
        CacheMovie cacheMovie = historyMvListAdapter.getData().get(i);
        if (!historyMvListAdapter.m7821e()) {
            MoviesDetailActivity.f23811A.m6184a(browseHistoryActivity, cacheMovie.getMid());
            return;
        }
        HistoryMvListAdapter historyMvListAdapter2 = browseHistoryActivity.f24070u;
        CacheMovie item = historyMvListAdapter2 == null ? null : historyMvListAdapter2.getItem(i);
        C7261l.m1865c(item);
        C7261l.m1864d(item, "historyAdapter?.getItem(position)!!");
        item.setSelected(!item.isSelected());
        HistoryMvListAdapter historyMvListAdapter3 = browseHistoryActivity.f24070u;
        if (historyMvListAdapter3 != null) {
            historyMvListAdapter3.notifyItemChanged(i);
        }
        HistoryMvListAdapter historyMvListAdapter4 = browseHistoryActivity.f24070u;
        if (historyMvListAdapter4 != null && historyMvListAdapter4.m7823c()) {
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
    public static final void m5876U0(BrowseHistoryActivity browseHistoryActivity, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(browseHistoryActivity, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        browseHistoryActivity.f24073x = 1;
        browseHistoryActivity.m5865f1();
    }

    /* renamed from: V0 */
    public static final void m5875V0(BrowseHistoryActivity browseHistoryActivity, AbstractC6190f abstractC6190f) {
        C7261l.m1863e(browseHistoryActivity, "this$0");
        C7261l.m1863e(abstractC6190f, "it");
        browseHistoryActivity.f24073x++;
        browseHistoryActivity.m5865f1();
    }

    /* renamed from: W0 */
    public static final void m5874W0(View view, int i, int i2, int i3, int i4) {
    }

    /* renamed from: f1 */
    public final void m5865f1() {
        C5482i.m7101b().m7119y(String.valueOf(this.f24073x)).m2454k(C1477v.m20621f(this)).mo2376d(new C5924c());
    }

    /* renamed from: g1 */
    private final void m5864g1() {
        ((CheckBox) findViewById(R$id.favor_all_t)).setText("取消全选");
        HistoryMvListAdapter historyMvListAdapter = this.f24070u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = C7170l.m1981f();
        }
        for (CacheMovie cacheMovie : data) {
            cacheMovie.setSelected(true);
        }
        HistoryMvListAdapter historyMvListAdapter2 = this.f24070u;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.notifyDataSetChanged();
    }

    /* renamed from: h1 */
    private final void m5863h1() {
        if (this.f24071v == null) {
            DialogC3342g dialogC3342g = new DialogC3342g(this, getString(R.string.sure_delete_video));
            this.f24071v = dialogC3342g;
            if (dialogC3342g != null) {
                dialogC3342g.m14551g(new DialogC3342g.AbstractC3343a() { // from class: com.limit.cache.ui.page.mine.b
                    {
                        BrowseHistoryActivity.this = this;
                    }

                    @Override // com.basics.frame.widget.DialogC3342g.AbstractC3343a
                    /* renamed from: a */
                    public final void mo5347a() {
                        BrowseHistoryActivity.m5862i1(BrowseHistoryActivity.this);
                    }
                });
            }
        }
        DialogC3342g dialogC3342g2 = this.f24071v;
        if (dialogC3342g2 == null) {
            return;
        }
        dialogC3342g2.show();
    }

    /* renamed from: i1 */
    public static final void m5862i1(BrowseHistoryActivity browseHistoryActivity) {
        C7261l.m1863e(browseHistoryActivity, "this$0");
        browseHistoryActivity.m5882O0();
    }

    /* renamed from: j1 */
    private final void m5861j1() {
        ((CheckBox) findViewById(R$id.favor_all_t)).setText("全选");
        HistoryMvListAdapter historyMvListAdapter = this.f24070u;
        List<CacheMovie> data = historyMvListAdapter == null ? null : historyMvListAdapter.getData();
        if (data == null) {
            data = C7170l.m1981f();
        }
        for (CacheMovie cacheMovie : data) {
            cacheMovie.setSelected(false);
        }
        HistoryMvListAdapter historyMvListAdapter2 = this.f24070u;
        if (historyMvListAdapter2 == null) {
            return;
        }
        historyMvListAdapter2.notifyDataSetChanged();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_browse_history);
        this.f24072w = LoadSir.getDefault().register((SmartRefreshLayout) findViewById(R$id.refreshLayout), this);
        m14615C0();
        m14612F0(getString(R.string.my_brose));
        m5881P0();
        m5865f1();
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public void onReload(View view) {
        m5865f1();
    }
}
