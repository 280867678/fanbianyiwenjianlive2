package com.limit.cache.p343ui.page.main;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.C0453b;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.bean.Movies;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.adapter.MovieGridAdapter;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ThemeDetail;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p352a.AbstractC6163f;
import com.scwang.smart.refresh.layout.p355d.AbstractC6177h;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1459v;

/* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity */
/* loaded from: classes.dex */
public class SpecialDetailActivity extends PlayerBaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private MovieGridAdapter f21726A;

    /* renamed from: B */
    private SmartRefreshLayout f21727B;

    /* renamed from: C */
    private int f21728C = 1;

    /* renamed from: D */
    private boolean f21729D;

    /* renamed from: G */
    private AppBarLayout f21730G;

    /* renamed from: H */
    private String f21731H;

    /* renamed from: I */
    private CollapsingToolbarLayout f21732I;

    /* renamed from: u */
    private ImageView f21733u;

    /* renamed from: v */
    private ImageView f21734v;

    /* renamed from: w */
    private TextView f21735w;

    /* renamed from: x */
    private TextView f21736x;

    /* renamed from: y */
    private RecyclerView f21737y;

    /* renamed from: z */
    private TextView f21738z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$a */
    /* loaded from: classes.dex */
    public class C5786a implements AbstractC6177h {
        C5786a() {
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6176g
        /* renamed from: g */
        public void mo20900g(AbstractC6163f abstractC6163f) {
            SpecialDetailActivity.this.f21729D = true;
            SpecialDetailActivity.this.m25639U0();
        }

        @Override // com.scwang.smart.refresh.layout.p355d.AbstractC6174e
        /* renamed from: p */
        public void mo20881p(AbstractC6163f abstractC6163f) {
            SpecialDetailActivity.this.f21729D = false;
            SpecialDetailActivity.this.m25639U0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$b */
    /* loaded from: classes.dex */
    public class C5787b implements AppBarLayout.AbstractC4643e {
        C5787b() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4641c
        /* renamed from: a */
        public void mo16199a(AppBarLayout appBarLayout, int i) {
            if (i == 0) {
                SpecialDetailActivity.this.f21738z.setText("");
            } else if (Math.abs(i) < appBarLayout.getTotalScrollRange()) {
            } else {
                SpecialDetailActivity.this.f21738z.setText(SpecialDetailActivity.this.f21731H);
                SpecialDetailActivity.this.f21727B.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$c */
    /* loaded from: classes.dex */
    public class C5788c extends AbstractC5445c<ListEntity<Movies>> {
        C5788c(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            if (SpecialDetailActivity.this.f21729D) {
                SpecialDetailActivity.this.f21727B.mo22393w();
            } else {
                SpecialDetailActivity.this.f21727B.mo22382r();
            }
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                SpecialDetailActivity.this.f21727B.mo22350I(false);
            } else {
                SpecialDetailActivity.this.m25640V0(listEntity.getList());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$d */
    /* loaded from: classes.dex */
    public class C5789d extends AbstractC5445c<ThemeDetail> {
        C5789d(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ThemeDetail themeDetail) {
            SpecialDetailActivity.this.m25641W0(themeDetail);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$e */
    /* loaded from: classes.dex */
    public class C5790e extends AbstractC5445c<ListEntity<Movies>> {
        C5790e(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            if (listEntity.getList() != null && listEntity.getList().size() != 0) {
                SpecialDetailActivity.this.m25640V0(listEntity.getList());
            }
            SpecialDetailActivity.this.f21737y.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$f */
    /* loaded from: classes.dex */
    public class C5791f extends GridLayoutManager {
        C5791f(Context context, int i) {
            super(context, i);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: w */
        public boolean mo3722w() {
            return false;
        }
    }

    /* renamed from: P0 */
    private void m25635P0() {
        String stringExtra = getIntent().getStringExtra("theme_id");
        C5456i.m24297b().mo21001L0(stringExtra).mo24599k(C1459v.m7424f(this)).mo24598d(new C5789d(this, false));
        C5456i.m24297b().mo20978A(stringExtra, SdkVersion.MINI_VERSION).mo24599k(C1459v.m7424f(this)).mo24598d(new C5790e(this, true));
        if (this.f21726A == null) {
            this.f21726A = new MovieGridAdapter(R.layout.item_mv_pro2);
        }
        this.f21737y.setLayoutManager(new C5791f(this, 3));
        this.f21737y.setNestedScrollingEnabled(false);
        this.f21737y.setHasFixedSize(true);
        this.f21737y.setAdapter(this.f21726A);
        this.f21726A.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.b0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SpecialDetailActivity.this.mo21496T0(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Q0 */
    private void m25636Q0() {
        this.f21734v.setOnClickListener(this);
        this.f21732I.setContentScrim(C0453b.m2468d(this, R.drawable.bg_toolbar));
        this.f21727B.mo22356O(new C5786a());
        this.f21730G.mo16119b(new C5787b());
    }

    /* renamed from: R0 */
    private void m25637R0() {
        this.f21738z = (TextView) findViewById(R.id.title);
        this.f21733u = (ImageView) findViewById(R.id.iv_top);
        this.f21734v = (ImageView) findViewById(R.id.iv_back);
        this.f21735w = (TextView) findViewById(R.id.tv_title);
        this.f21736x = (TextView) findViewById(R.id.tv_des);
        this.f21737y = (RecyclerView) findViewById(R.id.rv_movies);
        this.f21732I = (CollapsingToolbarLayout) findViewById(R.id.toolbar_layout);
        this.f21727B = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.f21730G = (AppBarLayout) findViewById(R.id.app_bar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public /* synthetic */ void mo21496T0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item = this.f21726A.getItem(i);
        if (item != null) {
            MoviesDetailActivity.m25474N1(this, item.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public void m25639U0() {
        if (this.f21729D) {
            this.f21728C = 1;
        } else {
            this.f21728C++;
        }
        C5456i.m24297b().mo20978A(getIntent().getStringExtra("theme_id"), String.valueOf(this.f21728C)).mo24599k(C1459v.m7424f(this)).mo24598d(new C5788c(this, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public void m25640V0(List<Movies> list) {
        if (this.f21728C == 1) {
            this.f21726A.getData().clear();
            this.f21726A.addData((Collection) list);
            return;
        }
        this.f21726A.addData((Collection) list);
        this.f21726A.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public void m25641W0(ThemeDetail themeDetail) {
        if (themeDetail != null) {
            if (!TextUtils.isEmpty(themeDetail.getPic())) {
                ComponentCallbacks2C3418c.m15647u(ApplicationC5319b.f20658h).mo12933x(themeDetail.getPic()).mo13626g().mo12907z0(this.f21733u);
            }
            this.f21731H = themeDetail.getTitle();
            C1444i.m7378k(themeDetail.getTitle(), this.f21735w);
            C1444i.m7378k(themeDetail.getTitle(), this.f21738z);
            C1444i.m7378k(themeDetail.getDescribe(), this.f21736x);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.iv_back) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_special_detail);
        mo12187B0(findViewById(R.id.toolbar));
        m25637R0();
        m25636Q0();
        m25635P0();
    }
}
