package com.limit.cache.p342ui.page.main;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.C0464b;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.bean.Movies;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.adapter.MovieGridAdapter;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ThemeDetail;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p351a.AbstractC6190f;
import com.scwang.smart.refresh.layout.p354d.AbstractC6204h;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1477v;

/* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity */
/* loaded from: classes.dex */
public class SpecialDetailActivity extends PlayerBaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private MovieGridAdapter f23878A;

    /* renamed from: B */
    private SmartRefreshLayout f23879B;

    /* renamed from: C */
    private int f23880C = 1;

    /* renamed from: D */
    private boolean f23881D;

    /* renamed from: G */
    private AppBarLayout f23882G;

    /* renamed from: H */
    private String f23883H;

    /* renamed from: I */
    private CollapsingToolbarLayout f23884I;

    /* renamed from: u */
    private ImageView f23885u;

    /* renamed from: v */
    private ImageView f23886v;

    /* renamed from: w */
    private TextView f23887w;

    /* renamed from: x */
    private TextView f23888x;

    /* renamed from: y */
    private RecyclerView f23889y;

    /* renamed from: z */
    private TextView f23890z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$a */
    /* loaded from: classes.dex */
    public class C5812a implements AbstractC6204h {
        C5812a() {
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6203g
        /* renamed from: g */
        public void mo5089g(AbstractC6190f abstractC6190f) {
            SpecialDetailActivity.this.f23881D = true;
            SpecialDetailActivity.this.m6095U0();
        }

        @Override // com.scwang.smart.refresh.layout.p354d.AbstractC6201e
        /* renamed from: p */
        public void mo5098p(AbstractC6190f abstractC6190f) {
            SpecialDetailActivity.this.f23881D = false;
            SpecialDetailActivity.this.m6095U0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$b */
    /* loaded from: classes.dex */
    public class C5813b implements AppBarLayout.AbstractC4665e {
        C5813b() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4663c
        /* renamed from: a */
        public void mo5087a(AppBarLayout appBarLayout, int i) {
            if (i == 0) {
                SpecialDetailActivity.this.f23890z.setText("");
            } else if (Math.abs(i) < appBarLayout.getTotalScrollRange()) {
            } else {
                SpecialDetailActivity.this.f23890z.setText(SpecialDetailActivity.this.f23883H);
                SpecialDetailActivity.this.f23879B.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$c */
    /* loaded from: classes.dex */
    public class C5814c extends AbstractC5471c<ListEntity<Movies>> {
        C5814c(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            if (SpecialDetailActivity.this.f23881D) {
                SpecialDetailActivity.this.f23879B.m5115w();
            } else {
                SpecialDetailActivity.this.f23879B.m5120r();
            }
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                SpecialDetailActivity.this.f23879B.m5142I(false);
            } else {
                SpecialDetailActivity.this.m6094V0(listEntity.getList());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$d */
    /* loaded from: classes.dex */
    public class C5815d extends AbstractC5471c<ThemeDetail> {
        C5815d(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ThemeDetail themeDetail) {
            SpecialDetailActivity.this.m6093W0(themeDetail);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$e */
    /* loaded from: classes.dex */
    public class C5816e extends AbstractC5471c<ListEntity<Movies>> {
        C5816e(Activity activity, boolean z) {
            super(activity, z);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            if (listEntity.getList() != null && listEntity.getList().size() != 0) {
                SpecialDetailActivity.this.m6094V0(listEntity.getList());
            }
            SpecialDetailActivity.this.f23889y.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$f */
    /* loaded from: classes.dex */
    public class C5817f extends GridLayoutManager {
        C5817f(Context context, int i) {
            super(context, i);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: w */
        public boolean mo5270w() {
            return false;
        }
    }

    /* renamed from: P0 */
    private void m6100P0() {
        String stringExtra = getIntent().getStringExtra("theme_id");
        C5482i.m7101b().m7190L0(stringExtra).m2454k(C1477v.m20621f(this)).mo2376d(new C5815d(this, false));
        C5482i.m7101b().m7213A(stringExtra, SdkVersion.MINI_VERSION).m2454k(C1477v.m20621f(this)).mo2376d(new C5816e(this, true));
        if (this.f23878A == null) {
            this.f23878A = new MovieGridAdapter(R.layout.item_mv_pro2);
        }
        this.f23889y.setLayoutManager(new C5817f(this, 3));
        this.f23889y.setNestedScrollingEnabled(false);
        this.f23889y.setHasFixedSize(true);
        this.f23889y.setAdapter(this.f23878A);
        this.f23878A.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.b0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SpecialDetailActivity.this.m6096T0(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: Q0 */
    private void m6099Q0() {
        this.f23886v.setOnClickListener(this);
        this.f23884I.setContentScrim(C0464b.m24645d(this, R.drawable.bg_toolbar));
        this.f23879B.m5136O(new C5812a());
        this.f23882G.m10527b(new C5813b());
    }

    /* renamed from: R0 */
    private void m6098R0() {
        this.f23890z = (TextView) findViewById(R.id.title);
        this.f23885u = (ImageView) findViewById(R.id.iv_top);
        this.f23886v = (ImageView) findViewById(R.id.iv_back);
        this.f23887w = (TextView) findViewById(R.id.tv_title);
        this.f23888x = (TextView) findViewById(R.id.tv_des);
        this.f23889y = (RecyclerView) findViewById(R.id.rv_movies);
        this.f23884I = (CollapsingToolbarLayout) findViewById(R.id.toolbar_layout);
        this.f23879B = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.f23882G = (AppBarLayout) findViewById(R.id.app_bar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S0 */
    public /* synthetic */ void m6096T0(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item = this.f23878A.getItem(i);
        if (item != null) {
            MoviesDetailActivity.m6221N1(this, item.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public void m6095U0() {
        if (this.f23881D) {
            this.f23880C = 1;
        } else {
            this.f23880C++;
        }
        C5482i.m7101b().m7213A(getIntent().getStringExtra("theme_id"), String.valueOf(this.f23880C)).m2454k(C1477v.m20621f(this)).mo2376d(new C5814c(this, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public void m6094V0(List<Movies> list) {
        if (this.f23880C == 1) {
            this.f23878A.getData().clear();
            this.f23878A.addData((Collection) list);
            return;
        }
        this.f23878A.addData((Collection) list);
        this.f23878A.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W0 */
    public void m6093W0(ThemeDetail themeDetail) {
        if (themeDetail != null) {
            if (!TextUtils.isEmpty(themeDetail.getPic())) {
                ComponentCallbacks2C3436c.m14172u(ApplicationC5344b.f22811h).mo7548x(themeDetail.getPic()).mo7583g().m14006z0(this.f23885u);
            }
            this.f23883H = themeDetail.getTitle();
            C1462i.m20662k(themeDetail.getTitle(), this.f23887w);
            C1462i.m20662k(themeDetail.getTitle(), this.f23890z);
            C1462i.m20662k(themeDetail.getDescribe(), this.f23888x);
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
        m14616B0(findViewById(R.id.toolbar));
        m6098R0();
        m6099Q0();
        m6100P0();
    }
}
