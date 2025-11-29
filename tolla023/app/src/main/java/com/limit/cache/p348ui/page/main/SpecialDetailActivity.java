package com.limit.cache.p348ui.page.main;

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
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.adapter.MovieGridAdapter;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.ThemeDetail;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6546h;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Collection;
import java.util.List;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity */
/* loaded from: classes.dex */
public class SpecialDetailActivity extends PlayerBaseActivity implements View.OnClickListener {

    /* renamed from: A */
    private MovieGridAdapter f24506A;

    /* renamed from: B */
    private SmartRefreshLayout f24507B;

    /* renamed from: C */
    private int f24508C = 1;

    /* renamed from: D */
    private boolean f24509D;

    /* renamed from: G */
    private AppBarLayout f24510G;

    /* renamed from: H */
    private String f24511H;

    /* renamed from: I */
    private CollapsingToolbarLayout f24512I;

    /* renamed from: u */
    private ImageView f24513u;

    /* renamed from: v */
    private ImageView f24514v;

    /* renamed from: w */
    private TextView f24515w;

    /* renamed from: x */
    private TextView f24516x;

    /* renamed from: y */
    private RecyclerView f24517y;

    /* renamed from: z */
    private TextView f24518z;

    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$a */
    /* loaded from: classes.dex */
    public class C6092a implements AbstractC6546h {
        C6092a() {
            SpecialDetailActivity.this = r1;
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6543e
        /* renamed from: l */
        public void mo5225l(AbstractC6532f abstractC6532f) {
            SpecialDetailActivity.this.f24509D = false;
            SpecialDetailActivity.this.m6374f1();
        }

        @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
        /* renamed from: p */
        public void mo5216p(AbstractC6532f abstractC6532f) {
            SpecialDetailActivity.this.f24509D = true;
            SpecialDetailActivity.this.m6374f1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$b */
    /* loaded from: classes.dex */
    public class C6093b implements AppBarLayout.AbstractC4738e {
        C6093b() {
            SpecialDetailActivity.this = r1;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4736c
        /* renamed from: a */
        public void mo5214a(AppBarLayout appBarLayout, int i) {
            if (i == 0) {
                SpecialDetailActivity.this.f24518z.setText("");
            } else if (Math.abs(i) < appBarLayout.getTotalScrollRange()) {
            } else {
                SpecialDetailActivity.this.f24518z.setText(SpecialDetailActivity.this.f24511H);
                SpecialDetailActivity.this.f24507B.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$c */
    /* loaded from: classes.dex */
    public class C6094c extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6094c(Activity activity, boolean z) {
            super(activity, z);
            SpecialDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            if (SpecialDetailActivity.this.f24509D) {
                SpecialDetailActivity.this.f24507B.m5242w();
            } else {
                SpecialDetailActivity.this.f24507B.m5247r();
            }
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                SpecialDetailActivity.this.f24507B.m5269I(false);
            } else {
                SpecialDetailActivity.this.m6373g1(listEntity.getList());
            }
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$d */
    /* loaded from: classes.dex */
    public class C6095d extends AbstractC5583c<ThemeDetail> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6095d(Activity activity, boolean z) {
            super(activity, z);
            SpecialDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ThemeDetail themeDetail) {
            SpecialDetailActivity.this.m6372h1(themeDetail);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$e */
    /* loaded from: classes.dex */
    public class C6096e extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6096e(Activity activity, boolean z) {
            super(activity, z);
            SpecialDetailActivity.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            if (listEntity.getList() != null && listEntity.getList().size() != 0) {
                SpecialDetailActivity.this.m6373g1(listEntity.getList());
            }
            SpecialDetailActivity.this.f24517y.requestLayout();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.SpecialDetailActivity$f */
    /* loaded from: classes.dex */
    public class C6097f extends GridLayoutManager {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6097f(Context context, int i) {
            super(context, i);
            SpecialDetailActivity.this = r1;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: w */
        public boolean mo5400w() {
            return false;
        }
    }

    /* renamed from: Z0 */
    public static void m6380Z0(Activity activity, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("theme_id", str);
        C5477j.m8321V(activity, SpecialDetailActivity.class, bundle);
    }

    /* renamed from: a1 */
    private void m6379a1() {
        String stringExtra = getIntent().getStringExtra("theme_id");
        C5594i.m7839b().m7899h1(stringExtra).m2583k(C1493w.m21634f(this)).mo2505d(new C6095d(this, false));
        C5594i.m7839b().m7964F(stringExtra, SdkVersion.MINI_VERSION).m2583k(C1493w.m21634f(this)).mo2505d(new C6096e(this, true));
        if (this.f24506A == null) {
            this.f24506A = new MovieGridAdapter(R.layout.item_mv_pro2);
        }
        this.f24517y.setLayoutManager(new C6097f(this, 3));
        this.f24517y.setNestedScrollingEnabled(false);
        this.f24517y.setHasFixedSize(true);
        this.f24517y.setAdapter(this.f24506A);
        this.f24506A.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.l0
            {
                SpecialDetailActivity.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SpecialDetailActivity.this.m6375e1(baseQuickAdapter, view, i);
            }
        });
    }

    /* renamed from: b1 */
    private void m6378b1() {
        this.f24514v.setOnClickListener(this);
        this.f24512I.setContentScrim(C0464b.m25680d(this, R.drawable.bg_toolbar));
        this.f24507B.m5263O(new C6092a());
        this.f24510G.m11437b(new C6093b());
    }

    /* renamed from: c1 */
    private void m6377c1() {
        this.f24518z = (TextView) findViewById(R.id.title);
        this.f24513u = (ImageView) findViewById(R.id.iv_top);
        this.f24514v = (ImageView) findViewById(R.id.iv_back);
        this.f24515w = (TextView) findViewById(R.id.tv_title);
        this.f24516x = (TextView) findViewById(R.id.tv_des);
        this.f24517y = (RecyclerView) findViewById(R.id.rv_movies);
        this.f24512I = (CollapsingToolbarLayout) findViewById(R.id.toolbar_layout);
        this.f24507B = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.f24510G = (AppBarLayout) findViewById(R.id.app_bar);
    }

    /* renamed from: d1 */
    public /* synthetic */ void m6375e1(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Movies item = this.f24506A.getItem(i);
        if (item != null) {
            MoviesDetailActivity.m6517X1(this, item.getId());
        }
    }

    /* renamed from: f1 */
    public void m6374f1() {
        if (this.f24509D) {
            this.f24508C = 1;
        } else {
            this.f24508C++;
        }
        C5594i.m7839b().m7964F(getIntent().getStringExtra("theme_id"), String.valueOf(this.f24508C)).m2583k(C1493w.m21634f(this)).mo2505d(new C6094c(this, false));
    }

    /* renamed from: g1 */
    public void m6373g1(List<Movies> list) {
        if (this.f24508C == 1) {
            this.f24506A.getData().clear();
            this.f24506A.addData((Collection) list);
            return;
        }
        this.f24506A.addData((Collection) list);
        this.f24506A.notifyDataSetChanged();
    }

    /* renamed from: h1 */
    public void m6372h1(ThemeDetail themeDetail) {
        if (themeDetail != null) {
            if (!TextUtils.isEmpty(themeDetail.getPic())) {
                ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8357x(themeDetail.getPic()).mo8397h().m14929B0(this.f24513u);
            }
            this.f24511H = themeDetail.getTitle();
            C1478j.m21679o(themeDetail.getTitle(), this.f24515w);
            C1478j.m21679o(themeDetail.getTitle(), this.f24518z);
            C1478j.m21679o(themeDetail.getDescribe(), this.f24516x);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.iv_back) {
            finish();
        }
    }

    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_special_detail);
        m15552L0(findViewById(R.id.toolbar));
        m6377c1();
        m6378b1();
        m6379a1();
    }
}
