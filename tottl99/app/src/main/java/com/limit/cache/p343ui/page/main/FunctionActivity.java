package com.limit.cache.p343ui.page.main;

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
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.KeywordsTagAdapter;
import com.limit.cache.adapter.SearchTagAdapter;
import com.limit.cache.bean.AdData;
import com.limit.cache.bean.KeyWords;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5353j;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.mine.MySheetFolderActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.stx.xhb.xbanner.XBanner;
import com.umeng.analytics.pro.C6448am;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.main.FunctionActivity */
/* loaded from: classes.dex */
public final class FunctionActivity extends BaseActivity {

    /* renamed from: u */
    private ListEntity<KeyWords> f21635u;

    /* renamed from: v */
    private ListEntity<VideoTag> f21636v;

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$a */
    /* loaded from: classes.dex */
    public static final class C5757a extends AbstractC5445c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5757a() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            ((RelativeLayout) FunctionActivity.this.findViewById(R$id.rl_his_search)).setVisibility(8);
            ((RecyclerView) FunctionActivity.this.findViewById(R$id.tfl_history)).setVisibility(8);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$b */
    /* loaded from: classes.dex */
    public static final class C5758b extends AbstractC5445c<ListEntity<MoviesTag>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5758b() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<MoviesTag> listEntity) {
            LinearLayout linearLayout;
            int i;
            C7234l.m30617e(listEntity, C6448am.f23979aH);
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
    public static final class C5759c extends AbstractC5445c<ListEntity<KeyWords>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5759c() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<KeyWords> listEntity) {
            FunctionActivity.this.f21635u = listEntity;
            if ((listEntity == null ? null : listEntity.getList()) == null || listEntity.getList().size() == 0) {
                ((RelativeLayout) FunctionActivity.this.findViewById(R$id.rl_his_search)).setVisibility(8);
                ((RecyclerView) FunctionActivity.this.findViewById(R$id.tfl_history)).setVisibility(8);
                return;
            }
            ((RelativeLayout) FunctionActivity.this.findViewById(R$id.rl_his_search)).setVisibility(0);
            ((RecyclerView) FunctionActivity.this.findViewById(R$id.tfl_history)).setVisibility(0);
            FunctionActivity.this.m25413O0(listEntity.getList());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.FunctionActivity$d */
    /* loaded from: classes.dex */
    public static final class C5760d extends AbstractC5445c<ListEntity<VideoTag>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5760d() {
            super(r2, false);
            FunctionActivity.this = r2;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<VideoTag> listEntity) {
            FunctionActivity.this.f21636v = listEntity;
            if ((listEntity == null ? null : listEntity.getList()) == null || listEntity.getList().size() == 0) {
                return;
            }
            FunctionActivity functionActivity = FunctionActivity.this;
            List<VideoTag> list = listEntity.getList();
            C7234l.m30616d(list, "t.list");
            functionActivity.m25415Q0(list);
        }
    }

    /* renamed from: K0 */
    private final void m25409K0() {
        C5456i.m24297b().mo21061s0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5757a());
    }

    /* renamed from: L0 */
    private final void m25410L0() {
        C5456i.m24297b().mo21028c().mo24599k(C1459v.m7424f(this)).mo24598d(new C5758b());
    }

    /* renamed from: M0 */
    private final void m25411M0() {
        AdData m23863a = C5354k.m23863a();
        C5353j.m23855g((XBanner) findViewById(R.id.banner1), m23863a == null ? null : m23863a.getClass_top(), 0, 4, null);
        C5353j.m23855g((XBanner) findViewById(R.id.banner2), m23863a == null ? null : m23863a.getClass_under(), 0, 4, null);
    }

    /* renamed from: N0 */
    private final void m25412N0() {
        C5456i.m24297b().mo21063t0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5759c());
        C5456i.m24297b().mo21066v().mo24599k(C1459v.m7424f(this)).mo24598d(new C5760d());
    }

    /* renamed from: O0 */
    public final void m25413O0(final List<KeyWords> list) {
        if ((list == null ? 0 : list.size()) > 30) {
            list = list == null ? null : list.subList(0, 30);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.tfl_history);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(this));
        KeywordsTagAdapter keywordsTagAdapter = new KeywordsTagAdapter(R.layout.item_tag_flow, list);
        keywordsTagAdapter.bindToRecyclerView(recyclerView);
        keywordsTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.d
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FunctionActivity.m25414P0(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: P0 */
    public static final void m25414P0(List list, FunctionActivity functionActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        KeyWords keyWords;
        CharSequence m30372r0;
        C7234l.m30617e(functionActivity, "this$0");
        String str = null;
        String keywords = (list == null || (keyWords = (KeyWords) list.get(i)) == null) ? null : keyWords.getKeywords();
        if (C1464y.m7448a(keywords)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, functionActivity.getString(R.string.contain_emoji));
            return;
        }
        if (keywords != null) {
            m30372r0 = C7096q.m30372r0(keywords);
            str = m30372r0.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5352i.m23810L(functionActivity, keywords, functionActivity.f21635u, functionActivity.f21636v);
    }

    /* renamed from: Q0 */
    public final void m25415Q0(final List<VideoTag> list) {
        if (list.size() > 30) {
            list = list.subList(0, 30);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.tfl_hot);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(this));
        SearchTagAdapter searchTagAdapter = new SearchTagAdapter(R.layout.item_tag_flow, list);
        searchTagAdapter.bindToRecyclerView(recyclerView);
        searchTagAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.c
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FunctionActivity.m25416R0(list, this, baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: R0 */
    public static final void m25416R0(List list, FunctionActivity functionActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        CharSequence m30372r0;
        C7234l.m30617e(list, "$listData");
        C7234l.m30617e(functionActivity, "this$0");
        VideoTag videoTag = (VideoTag) list.get(i);
        String str = null;
        String title = videoTag == null ? null : videoTag.getTitle();
        if (C1464y.m7448a(title)) {
            C1465z.m7463e(ApplicationC5319b.f20658h, functionActivity.getString(R.string.contain_emoji));
            return;
        }
        if (title != null) {
            m30372r0 = C7096q.m30372r0(title);
            str = m30372r0.toString();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5352i.m23810L(functionActivity, title, functionActivity.f21635u, functionActivity.f21636v);
    }

    /* renamed from: S0 */
    private final void m25417S0() {
        ((ImageView) findViewById(R$id.iv_del_key)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.g
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m25418T0(FunctionActivity.this, view);
            }
        });
        ((RelativeLayout) findViewById(R$id.rltSearch)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.e
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m25419U0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltStars)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.h
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m25420V0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltTags)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.i
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m25421W0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltProducer)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.f
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m25422X0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltMyCollections)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.j
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m25423Y0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltMyDownloads)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.k
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m25424Z0(FunctionActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.lltMyVisits)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.b
            {
                FunctionActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FunctionActivity.m25425a1(FunctionActivity.this, view);
            }
        });
    }

    /* renamed from: T0 */
    public static final void m25418T0(FunctionActivity functionActivity, View view) {
        C7234l.m30617e(functionActivity, "this$0");
        functionActivity.m25409K0();
    }

    /* renamed from: U0 */
    public static final void m25419U0(FunctionActivity functionActivity, View view) {
        C7234l.m30617e(functionActivity, "this$0");
        C5352i.m23810L(functionActivity, "", functionActivity.f21635u, functionActivity.f21636v);
    }

    /* renamed from: V0 */
    public static final void m25420V0(FunctionActivity functionActivity, View view) {
        C7234l.m30617e(functionActivity, "this$0");
        functionActivity.startActivity(new Intent(functionActivity, StarsActivity.class));
    }

    /* renamed from: W0 */
    public static final void m25421W0(FunctionActivity functionActivity, View view) {
        C7234l.m30617e(functionActivity, "this$0");
        new TagFragmentDialog().show(functionActivity.mo3155c0(), "tag");
    }

    /* renamed from: X0 */
    public static final void m25422X0(FunctionActivity functionActivity, View view) {
        C7234l.m30617e(functionActivity, "this$0");
        functionActivity.startActivity(new Intent(functionActivity, ProductListActivity.class));
    }

    /* renamed from: Y0 */
    public static final void m25423Y0(FunctionActivity functionActivity, View view) {
        C7234l.m30617e(functionActivity, "this$0");
        if (ApplicationC5319b.f20658h.mo12209l()) {
            C5352i.m23845w(functionActivity);
        } else {
            functionActivity.startActivity(new Intent(functionActivity, MySheetFolderActivity.class));
        }
    }

    /* renamed from: Z0 */
    public static final void m25424Z0(FunctionActivity functionActivity, View view) {
        C7234l.m30617e(functionActivity, "this$0");
        C5352i.m23838p(functionActivity);
    }

    /* renamed from: a1 */
    public static final void m25425a1(FunctionActivity functionActivity, View view) {
        C7234l.m30617e(functionActivity, "this$0");
        C5352i.m23836n(functionActivity);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_function);
        mo12188C0();
        mo12186A0().setText(getString(R.string.app_name));
        m25411M0();
        m25410L0();
        m25417S0();
    }

    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m25412N0();
    }
}
