package com.limit.cache.p348ui.page.main;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.KeywordsTagAdapter;
import com.limit.cache.adapter.SearchTagAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5478k;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.mine.MySheetFolderActivity;
import com.p490wr.p491xf0493707.R;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6817am;
import java.util.List;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.FunctionActivity */
/* loaded from: classes.dex */
public final class FunctionActivity extends BaseActivity {

    /* renamed from: u */
    private ListEntity<KeyWords> f24399u;

    /* renamed from: v */
    private ListEntity<VideoTag> f24400v;

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$a */
    /* loaded from: classes.dex */
    public static final class C6059a extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6059a() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            ((RelativeLayout) FunctionActivity.this.findViewById(R$id.rl_his_search)).setVisibility(8);
            ((RecyclerView) FunctionActivity.this.findViewById(R$id.tfl_history)).setVisibility(8);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$b */
    /* loaded from: classes.dex */
    public static final class C6060b extends AbstractC5583c<ListEntity<MoviesTag>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6060b() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<MoviesTag> listEntity) {
            LinearLayout linearLayout;
            int i;
            C7603l.m1980e(listEntity, C6817am.f26898aH);
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                linearLayout = (LinearLayout) FunctionActivity.this.findViewById(R$id.lltTags);
                i = 8;
            } else {
                linearLayout = (LinearLayout) FunctionActivity.this.findViewById(R$id.lltTags);
                i = 0;
            }
            linearLayout.setVisibility(i);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$c */
    /* loaded from: classes.dex */
    public static final class C6061c extends AbstractC5583c<ListEntity<KeyWords>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6061c() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<KeyWords> listEntity) {
            FunctionActivity.this.f24399u = listEntity;
            if ((listEntity == null ? null : listEntity.getList()) == null || listEntity.getList().size() == 0) {
                ((RelativeLayout) FunctionActivity.this.findViewById(R$id.rl_his_search)).setVisibility(8);
                ((RecyclerView) FunctionActivity.this.findViewById(R$id.tfl_history)).setVisibility(8);
                return;
            }
            ((RelativeLayout) FunctionActivity.this.findViewById(R$id.rl_his_search)).setVisibility(0);
            ((RecyclerView) FunctionActivity.this.findViewById(R$id.tfl_history)).setVisibility(0);
            FunctionActivity.this.m6594Y0(listEntity.getList());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$d */
    /* loaded from: classes.dex */
    public static final class C6062d extends AbstractC5583c<ListEntity<VideoTag>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6062d() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<VideoTag> listEntity) {
            FunctionActivity.this.f24400v = listEntity;
            if ((listEntity == null ? null : listEntity.getList()) == null || listEntity.getList().size() == 0) {
                return;
            }
            FunctionActivity functionActivity = FunctionActivity.this;
            List<VideoTag> list = listEntity.getList();
            C7603l.m1981d(list, "t.list");
            functionActivity.m6592a1(list);
        }
    }

    /* renamed from: U0 */
    private final void m6598U0() {
        C5594i.m7839b().m7949M0().m2583k(C1493w.m21634f(this)).mo2505d(new C6059a());
    }

    /* renamed from: V0 */
    private final void m6597V0() {
        C5594i.m7839b().m7916c().m2583k(C1493w.m21634f(this)).mo2505d(new C6060b());
    }

    /* renamed from: W0 */
    private final void m6596W0() {
        AdData m8261a = C5479l.m8261a();
        C5478k.m8280g((XBanner) findViewById(R.id.banner1), m8261a == null ? null : m8261a.getClass_top(), 0, 4, null);
        C5478k.m8280g((XBanner) findViewById(R.id.banner2), m8261a == null ? null : m8261a.getClass_under(), 0, 4, null);
    }

    /* renamed from: X0 */
    private final void m6595X0() {
        C5594i.m7839b().m7947N0().m2583k(C1493w.m21634f(this)).mo2505d(new C6061c());
        C5594i.m7839b().m7857y().m2583k(C1493w.m21634f(this)).mo2505d(new C6062d());
    }

    /* renamed from: Y0 */
    public final void m6594Y0(final List<KeyWords> list) {
        if ((list == null ? 0 : list.size()) > 30) {
            list = list == null ? null : list.subList(0, 30);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.tfl_history);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(this));
        KeywordsTagAdapter keywordsTagAdapter = new KeywordsTagAdapter(R.layout.item_tag_flow, list);
        keywordsTagAdapter.bindToRecyclerView(recyclerView);
        keywordsTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.g
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FunctionActivity.m6593Z0(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Z0 */
    public static final void m6593Z0(List list, FunctionActivity functionActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        KeyWords keyWords;
        CharSequence m2212u0;
        C7603l.m1980e(functionActivity, "this$0");
        String str = null;
        String keywords = (list == null || (keyWords = (KeyWords) list.get(i)) == null) ? null : keyWords.getKeywords();
        if (C1465a0.m21730a(keywords)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, functionActivity.getString(R.string.contain_emoji));
            return;
        }
        if (keywords != null) {
            m2212u0 = C7465q.m2212u0(keywords);
            str = m2212u0.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5477j.m8325R(functionActivity, keywords, functionActivity.f24399u, functionActivity.f24400v);
    }

    /* renamed from: a1 */
    public final void m6592a1(final List<VideoTag> list) {
        if (list.size() > 30) {
            list = list.subList(0, 30);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.tfl_hot);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(this));
        SearchTagAdapter searchTagAdapter = new SearchTagAdapter(R.layout.item_tag_flow, list);
        searchTagAdapter.bindToRecyclerView(recyclerView);
        searchTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.f
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FunctionActivity.m6591b1(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: b1 */
    public static final void m6591b1(List list, FunctionActivity functionActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CharSequence m2212u0;
        C7603l.m1980e(list, "$listData");
        C7603l.m1980e(functionActivity, "this$0");
        VideoTag videoTag = (VideoTag) list.get(i);
        String str = null;
        String title = videoTag == null ? null : videoTag.getTitle();
        if (C1465a0.m21730a(title)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, functionActivity.getString(R.string.contain_emoji));
            return;
        }
        if (title != null) {
            m2212u0 = C7465q.m2212u0(title);
            str = m2212u0.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5477j.m8325R(functionActivity, title, functionActivity.f24399u, functionActivity.f24400v);
    }

    /* renamed from: c1 */
    private final void m6590c1() {
        ((ImageView) findViewById(R$id.iv_del_key)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.j
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6588e1(FunctionActivity.this, view);
            }
        });
        ((RelativeLayout) findViewById(R$id.rltSearch)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.h
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6587f1(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltChannelSettings)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.k
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6586g1(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltStars)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.m
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6585h1(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltTags)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.i
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6584i1(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltProducer)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.n
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6583j1(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltMyCollections)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.o
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6582k1(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltMyDownloads)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.e
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6581l1(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltMyVisits)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.l
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m6589d1(FunctionActivity.this, view);
            }
        });
    }

    /* renamed from: d1 */
    public static final void m6589d1(FunctionActivity functionActivity, View view) {
        C7603l.m1980e(functionActivity, "this$0");
        C5477j.m8295r(functionActivity);
    }

    /* renamed from: e1 */
    public static final void m6588e1(FunctionActivity functionActivity, View view) {
        C7603l.m1980e(functionActivity, "this$0");
        functionActivity.m6598U0();
    }

    /* renamed from: f1 */
    public static final void m6587f1(FunctionActivity functionActivity, View view) {
        C7603l.m1980e(functionActivity, "this$0");
        C5477j.m8325R(functionActivity, "", functionActivity.f24399u, functionActivity.f24400v);
    }

    /* renamed from: g1 */
    public static final void m6586g1(FunctionActivity functionActivity, View view) {
        C7603l.m1980e(functionActivity, "this$0");
        functionActivity.startActivity(new Intent(functionActivity, ChannelActivity.class));
    }

    /* renamed from: h1 */
    public static final void m6585h1(FunctionActivity functionActivity, View view) {
        C7603l.m1980e(functionActivity, "this$0");
        functionActivity.startActivity(new Intent(functionActivity, StarsActivity.class));
    }

    /* renamed from: i1 */
    public static final void m6584i1(FunctionActivity functionActivity, View view) {
        C7603l.m1980e(functionActivity, "this$0");
        new TagFragmentDialog().show(functionActivity.m25370m0(), "tag");
    }

    /* renamed from: j1 */
    public static final void m6583j1(FunctionActivity functionActivity, View view) {
        C7603l.m1980e(functionActivity, "this$0");
        functionActivity.startActivity(new Intent(functionActivity, ProductListActivity.class));
    }

    /* renamed from: k1 */
    public static final void m6582k1(FunctionActivity functionActivity, View view) {
        C7603l.m1980e(functionActivity, "this$0");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(functionActivity);
        } else {
            functionActivity.startActivity(new Intent(functionActivity, MySheetFolderActivity.class));
        }
    }

    /* renamed from: l1 */
    public static final void m6581l1(FunctionActivity functionActivity, View view) {
        C7603l.m1980e(functionActivity, "this$0");
        C5477j.m8293t(functionActivity);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_function);
        m15551M0();
        m15553K0().setText(getString(R.string.app_name));
        m6596W0();
        m6597V0();
        m6590c1();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m6595X0();
    }
}
