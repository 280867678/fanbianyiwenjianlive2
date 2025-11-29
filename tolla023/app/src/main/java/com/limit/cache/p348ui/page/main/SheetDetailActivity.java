package com.limit.cache.p348ui.page.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.appbar.AppBarLayout;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.SheetDetailAdapter;
import com.limit.cache.bean.MovieBuyEvent;
import com.limit.cache.bean.SheetDetail;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.main.MoviesDetailActivity;
import com.limit.cache.p348ui.widget.ReadMoreTextView;
import com.p490wr.p491xf0493707.R;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.p356a.AbstractC6532f;
import com.scwang.smart.refresh.layout.p359d.AbstractC6545g;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.main.SheetDetailActivity */
/* loaded from: classes.dex */
public final class SheetDetailActivity extends BaseActivity implements AbstractC6545g {

    /* renamed from: A */
    private int f24497A;

    /* renamed from: u */
    private String f24498u;

    /* renamed from: v */
    private ImageView f24499v;

    /* renamed from: w */
    private ReadMoreTextView f24500w;

    /* renamed from: x */
    private SheetDetailAdapter f24501x;

    /* renamed from: y */
    private String f24502y;

    /* renamed from: z */
    private String f24503z;

    /* renamed from: com.limit.cache.ui.page.main.SheetDetailActivity$a */
    /* loaded from: classes.dex */
    public static final class C6090a extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6090a() {
            super(r2, false);
            SheetDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            SheetDetailActivity sheetDetailActivity = SheetDetailActivity.this;
            C1467b0.m21713e(sheetDetailActivity, sheetDetailActivity.getString(R.string.collect_success));
            SheetDetailActivity sheetDetailActivity2 = SheetDetailActivity.this;
            int i = R$id.bt_collect_sheet;
            TextView textView = (TextView) sheetDetailActivity2.findViewById(i);
            C7603l.m1982c(textView);
            SheetDetailActivity sheetDetailActivity3 = SheetDetailActivity.this;
            textView.setText(sheetDetailActivity3.getString(R.string.collected, new Object[]{Integer.valueOf(sheetDetailActivity3.f24497A)}));
            TextView textView2 = (TextView) SheetDetailActivity.this.findViewById(i);
            C7603l.m1982c(textView2);
            textView2.setBackgroundResource(R.drawable.normal_btn_gray);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.SheetDetailActivity$b */
    /* loaded from: classes.dex */
    public static final class C6091b extends AbstractC5583c<SheetDetail> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6091b() {
            super(r2, false);
            SheetDetailActivity.this = r2;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            super.mo5536f(str);
            SheetDetailActivity.this.m6391g1();
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(SheetDetail sheetDetail) {
            TextView textView;
            int i;
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) SheetDetailActivity.this.findViewById(R$id.refreshLayout);
            C7603l.m1982c(smartRefreshLayout);
            smartRefreshLayout.m5242w();
            SheetDetailActivity sheetDetailActivity = SheetDetailActivity.this;
            int i2 = R$id.bt_collect_sheet;
            TextView textView2 = (TextView) sheetDetailActivity.findViewById(i2);
            C7603l.m1982c(textView2);
            textView2.setVisibility(0);
            SheetDetailActivity sheetDetailActivity2 = SheetDetailActivity.this;
            C7603l.m1982c(sheetDetail);
            sheetDetailActivity2.f24497A = sheetDetail.getVideo_num();
            C1457d.f6844a.m21747d(SheetDetailActivity.this.f24499v, sheetDetail.getCover(), new C3852i());
            ReadMoreTextView readMoreTextView = SheetDetailActivity.this.f24500w;
            C7603l.m1982c(readMoreTextView);
            readMoreTextView.setText(sheetDetail.getDetail());
            if (sheetDetail.isIs_like() == 1) {
                TextView textView3 = (TextView) SheetDetailActivity.this.findViewById(i2);
                C7603l.m1982c(textView3);
                textView3.setText(SheetDetailActivity.this.getString(R.string.collected, new Object[]{Integer.valueOf(sheetDetail.getVideo_num())}));
                textView = (TextView) SheetDetailActivity.this.findViewById(i2);
                C7603l.m1982c(textView);
                i = R.drawable.normal_btn_gray;
            } else {
                TextView textView4 = (TextView) SheetDetailActivity.this.findViewById(i2);
                C7603l.m1982c(textView4);
                textView4.setText(SheetDetailActivity.this.getString(R.string.add_collect, new Object[]{Integer.valueOf(sheetDetail.getVideo_num())}));
                textView = (TextView) SheetDetailActivity.this.findViewById(i2);
                C7603l.m1982c(textView);
                i = R.drawable.normal_btn_selector;
            }
            textView.setBackgroundResource(i);
            if (sheetDetail.getVideos() == null || sheetDetail.getVideos().isEmpty()) {
                SheetDetailActivity.this.m6391g1();
                return;
            }
            SheetDetailAdapter sheetDetailAdapter = SheetDetailActivity.this.f24501x;
            C7603l.m1982c(sheetDetailAdapter);
            sheetDetailAdapter.setNewData(sheetDetail.getVideos());
        }
    }

    /* renamed from: V0 */
    private final void m6402V0() {
        C5594i.m7839b().m7897i0(this.f24498u).m2583k(C1493w.m21634f(this)).mo2505d(new C6090a());
    }

    /* renamed from: W0 */
    private final C7487r m6401W0() {
        C5594i.m7839b().m7912d0(this.f24498u).m2583k(C1493w.m21634f(this)).mo2505d(new C6091b());
        return C7487r.f29901a;
    }

    /* renamed from: X0 */
    private final void m6400X0() {
        this.f24499v = (ImageView) findViewById(R.id.iv_top);
        this.f24500w = (ReadMoreTextView) findViewById(R.id.tv_des);
        ((ImageView) findViewById(R$id.iv_back)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.j0
            {
                SheetDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SheetDetailActivity.m6399Y0(SheetDetailActivity.this, view);
            }
        });
        C1457d.f6844a.m21745f(this.f24499v, this.f24503z);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        int i = R$id.rv_movies;
        ((RecyclerView) findViewById(i)).setLayoutManager(linearLayoutManager);
        this.f24501x = new SheetDetailAdapter(R.layout.item_sheet_detail);
        ((RecyclerView) findViewById(i)).setAdapter(this.f24501x);
        ((RecyclerView) findViewById(i)).setNestedScrollingEnabled(false);
        int i2 = R$id.refreshLayout;
        ((SmartRefreshLayout) findViewById(i2)).m5269I(false);
        ((SmartRefreshLayout) findViewById(i2)).m5264N(this);
        ((TextView) findViewById(R.id.tv_title)).setText(this.f24502y);
        ((AppBarLayout) findViewById(R.id.app_bar)).m11437b(new AppBarLayout.AbstractC4738e() { // from class: com.limit.cache.ui.page.main.k0
            {
                SheetDetailActivity.this = this;
            }

            @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4736c
            /* renamed from: a */
            public final void mo5214a(AppBarLayout appBarLayout, int i3) {
                SheetDetailActivity.m6398Z0(SheetDetailActivity.this, appBarLayout, i3);
            }
        });
        SheetDetailAdapter sheetDetailAdapter = this.f24501x;
        C7603l.m1982c(sheetDetailAdapter);
        sheetDetailAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.main.h0
            {
                SheetDetailActivity.this = this;
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i3) {
                SheetDetailActivity.m6397a1(SheetDetailActivity.this, baseQuickAdapter, view, i3);
            }
        });
        ((TextView) findViewById(R$id.bt_collect_sheet)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.i0
            {
                SheetDetailActivity.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SheetDetailActivity.m6396b1(SheetDetailActivity.this, view);
            }
        });
    }

    /* renamed from: Y0 */
    public static final void m6399Y0(SheetDetailActivity sheetDetailActivity, View view) {
        C7603l.m1980e(sheetDetailActivity, "this$0");
        sheetDetailActivity.finish();
    }

    /* renamed from: Z0 */
    public static final void m6398Z0(SheetDetailActivity sheetDetailActivity, AppBarLayout appBarLayout, int i) {
        C7603l.m1980e(sheetDetailActivity, "this$0");
        C7603l.m1980e(appBarLayout, "appBarLayout");
        if (i == 0) {
            ((TextView) sheetDetailActivity.findViewById(R.id.title)).setText("");
        } else if (Math.abs(i) < appBarLayout.getTotalScrollRange()) {
        } else {
            ((TextView) sheetDetailActivity.findViewById(R.id.title)).setText(sheetDetailActivity.f24502y);
            ((SmartRefreshLayout) sheetDetailActivity.findViewById(R$id.refreshLayout)).requestDisallowInterceptTouchEvent(true);
        }
    }

    /* renamed from: a1 */
    public static final void m6397a1(SheetDetailActivity sheetDetailActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        C7603l.m1980e(sheetDetailActivity, "this$0");
        C7603l.m1980e(baseQuickAdapter, "adapter");
        SheetDetail.VideoSheet videoSheet = (SheetDetail.VideoSheet) baseQuickAdapter.getItem(i);
        MoviesDetailActivity.C6067a c6067a = MoviesDetailActivity.f24428A;
        C7603l.m1982c(videoSheet);
        c6067a.m6491a(sheetDetailActivity, videoSheet.getId());
    }

    /* renamed from: b1 */
    public static final void m6396b1(SheetDetailActivity sheetDetailActivity, View view) {
        C7603l.m1980e(sheetDetailActivity, "this$0");
        if (ApplicationC5437b.f23061h.m15534l()) {
            C5477j.m8341B(sheetDetailActivity);
        } else {
            sheetDetailActivity.m6402V0();
        }
    }

    @AbstractC8178m
    public final void OnMovieBuyEvent(MovieBuyEvent movieBuyEvent) {
        C7603l.m1980e(movieBuyEvent, "event");
        String id = movieBuyEvent.getId();
        SheetDetailAdapter sheetDetailAdapter = this.f24501x;
        C7603l.m1982c(sheetDetailAdapter);
        int size = sheetDetailAdapter.getData().size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                SheetDetailAdapter sheetDetailAdapter2 = this.f24501x;
                C7603l.m1982c(sheetDetailAdapter2);
                SheetDetail.VideoSheet videoSheet = sheetDetailAdapter2.getData().get(i);
                if (C7603l.m1984a(id, videoSheet.getId())) {
                    videoSheet.setIs_buy(1);
                    SheetDetailAdapter sheetDetailAdapter3 = this.f24501x;
                    C7603l.m1982c(sheetDetailAdapter3);
                    sheetDetailAdapter3.notifyItemChanged(i);
                }
                if (i2 > size) {
                    return;
                }
                i = i2;
            }
        }
    }

    /* renamed from: g1 */
    public final void m6391g1() {
        TextView textView = (TextView) findViewById(R$id.bt_collect_sheet);
        C7603l.m1982c(textView);
        textView.setVisibility(8);
        View inflate = LayoutInflater.from(this).inflate(R.layout.empty_activity_two, (ViewGroup) ((RecyclerView) findViewById(R$id.rv_movies)), false);
        SheetDetailAdapter sheetDetailAdapter = this.f24501x;
        C7603l.m1982c(sheetDetailAdapter);
        sheetDetailAdapter.setEmptyView(inflate);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_sheet_detail);
        Bundle extras = getIntent().getExtras();
        C7603l.m1982c(extras);
        this.f24498u = extras.getString("id");
        this.f24502y = extras.getString("title");
        this.f24503z = extras.getString("cover");
        m15552L0(findViewById(R.id.toolbar));
        m6400X0();
        m6401W0();
        C8162c.m177c().m164p(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.scwang.smart.refresh.layout.p359d.AbstractC6545g
    /* renamed from: p */
    public void mo5216p(AbstractC6532f abstractC6532f) {
        C7603l.m1980e(abstractC6532f, "refreshLayout");
        m6401W0();
    }
}
