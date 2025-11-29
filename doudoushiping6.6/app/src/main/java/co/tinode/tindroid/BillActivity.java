package co.tinode.tindroid;

import android.os.Bundle;
import android.os.Handler;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.view.View;
import android.widget.TextView;
import co.tinode.tindroid.presenter.RecordPresenterImpl;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.network.NetUtil;
import co.tinode.tinodesdk.basic.recycler.AutoSwipeRefreshLayout;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener;
import p477jc.mall.p487e.AbstractC18992i;
import p477jc.mall.p488f.AbstractC18994a;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes2.dex */
public class BillActivity extends JCCoreBasicActivity implements SwipeRefreshLayout.OnRefreshListener, RecyclerViewScrollListener.OnLoadListener, AbstractC18994a {

    /* renamed from: a */
    public LoadRecyclerView f3536a;

    /* renamed from: b */
    public BillAdapter f3537b;

    /* renamed from: c */
    public View f3538c;

    /* renamed from: d */
    public View f3539d;

    /* renamed from: e */
    public TextView f3540e;

    /* renamed from: f */
    public Toolbar f3541f;

    /* renamed from: g */
    public AutoSwipeRefreshLayout f3542g;

    /* renamed from: h */
    public FooterData f3543h;

    /* renamed from: i */
    public SkeletonScreen f3544i;

    /* renamed from: j */
    public AbstractC18992i f3545j;

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m68595a(int r4) {
        /*
            r3 = this;
            r0 = -1
            r1 = 1
            r2 = 0
            if (r4 == r0) goto L4d
            if (r4 == 0) goto L35
            if (r4 == r1) goto L1d
            r0 = 2
            if (r4 == r0) goto Ld
            goto L6b
        Ld:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f3536a
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            r4.setShowFooter(r1)
            goto L5c
        L1d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f3536a
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            r4.setShowProgressBar(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            android.content.res.Resources r0 = r3.getResources()
            int r2 = co.tinode.tindroid.C1528R.string.load_more
            goto L64
        L35:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f3536a
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            android.content.res.Resources r0 = r3.getResources()
            int r2 = co.tinode.tindroid.C1528R.string.load_more_before
            goto L64
        L4d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f3536a
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            r4.setShowFooter(r2)
        L5c:
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f3543h
            android.content.res.Resources r0 = r3.getResources()
            int r2 = co.tinode.tindroid.C1528R.string.load_more_complete
        L64:
            java.lang.String r0 = r0.getString(r2)
            r4.setTitle(r0)
        L6b:
            co.tinode.tindroid.BillAdapter r4 = r3.f3537b
            if (r4 == 0) goto L7b
            co.tinode.tinodesdk.basic.recycler.FooterData r0 = r3.f3543h
            r4.f3548c = r0
            int r0 = r4.getItemCount()
            int r0 = r0 - r1
            r4.notifyItemChanged(r0)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tindroid.BillActivity.m68595a(int):void");
    }

    /* renamed from: b */
    public void m68594b(final int i) {
        runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.BillActivity.3
            @Override // java.lang.Runnable
            public void run() {
                int i2 = i;
                if (i2 == 0) {
                    SkeletonScreen skeletonScreen = BillActivity.this.f3544i;
                    if (skeletonScreen != null) {
                        skeletonScreen.hide();
                    }
                } else if (i2 == 1) {
                    BillActivity billActivity = BillActivity.this;
                    SkeletonScreen skeletonScreen2 = billActivity.f3544i;
                    if (skeletonScreen2 == null) {
                        billActivity.f3544i = Skeleton.bind(billActivity.findViewById(C1528R.C1531id.rootView)).load(C1528R.C1532layout.ui_activity_view_skeleton_order).duration(1800).color(C1528R.color.jccore_shimmer_color).angle(0).show();
                    } else {
                        skeletonScreen2.show();
                    }
                } else if (i2 == 2) {
                    SkeletonScreen skeletonScreen3 = BillActivity.this.f3544i;
                    if (skeletonScreen3 != null) {
                        skeletonScreen3.hide();
                    }
                    BillActivity.this.f3538c.setVisibility(8);
                    BillActivity.this.f3539d.setVisibility(0);
                    return;
                } else if (i2 == 3) {
                    SkeletonScreen skeletonScreen4 = BillActivity.this.f3544i;
                    if (skeletonScreen4 != null) {
                        skeletonScreen4.hide();
                    }
                    BillActivity.this.f3538c.setVisibility(0);
                    BillActivity.this.f3539d.setVisibility(8);
                    return;
                } else {
                    return;
                }
                BillActivity.this.f3538c.setVisibility(8);
                BillActivity.this.f3539d.setVisibility(8);
            }
        });
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setTheme(JCUITemplateUtil.getInstance().getTheme());
        setContentView(C1528R.C1532layout.ui_activity_bill);
        Toolbar toolbar = (Toolbar) findViewById(C1528R.C1531id.toolbar);
        this.f3541f = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("提现/转换记录");
        long longExtra = getIntent().getLongExtra("sourceCurrencyId", -1L);
        if (longExtra < 0) {
            finish();
        }
        this.f3545j = new RecordPresenterImpl(longExtra, this);
        this.f3542g = (AutoSwipeRefreshLayout) findViewById(C1528R.C1531id.swipe_container);
        this.f3538c = findViewById(C1528R.C1531id.jccore_layout_empty);
        findViewById(C1528R.C1531id.jccore_layout_progressBar);
        this.f3539d = findViewById(C1528R.C1531id.jccore_layout_error);
        TextView textView = (TextView) findViewById(C1528R.C1531id.tv_retry);
        this.f3540e = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: co.tinode.tindroid.BillActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((RecordPresenterImpl) BillActivity.this.f3545j).m68480b();
            }
        });
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C1528R.C1531id.recycleVieworder);
        this.f3536a = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        BillAdapter billAdapter = new BillAdapter(this);
        this.f3537b = billAdapter;
        this.f3536a.setAdapter(billAdapter);
        this.f3536a.setOnLoadListener(this);
        this.f3542g.setOnRefreshListener(this);
        this.f3543h = new FooterData(false, false, getResources().getString(C1528R.string.load_more_before));
        ((RecordPresenterImpl) this.f3545j).m68480b();
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener.OnLoadListener
    public void onLoad() {
        if (!NetUtil.isNetConnect()) {
            m68595a(0);
            this.f3542g.setRefreshing(false);
            return;
        }
        RecordPresenterImpl recordPresenterImpl = (RecordPresenterImpl) this.f3545j;
        if (!recordPresenterImpl.f3929e || !recordPresenterImpl.f3928d) {
            m68595a(2);
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: co.tinode.tindroid.BillActivity.2
            @Override // java.lang.Runnable
            public void run() {
                RecordPresenterImpl recordPresenterImpl2 = (RecordPresenterImpl) BillActivity.this.f3545j;
                recordPresenterImpl2.f3926b++;
                recordPresenterImpl2.m68481a();
            }
        }, 1000L);
        m68595a(1);
        this.f3542g.setRefreshing(false);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        if (!NetUtil.isNetConnect()) {
            m68595a(0);
            this.f3542g.setRefreshing(false);
            return;
        }
        m68595a(-1);
        BillAdapter billAdapter = this.f3537b;
        billAdapter.f3547b.clear();
        billAdapter.notifyDataSetChanged();
        ((RecordPresenterImpl) this.f3545j).m68480b();
        this.f3542g.setRefreshing(false);
        m68595a(0);
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
