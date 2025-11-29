package com.toad.jccustomer.view;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.AutoSwipeRefreshLayout;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.ProblemBean;
import com.toad.jccustomer.presenter.ProblemPresenterImpl;
import com.toad.jccustomer.view.FAQAdapter;
import p477jc.customer.p481c.AbstractC18840k;
import p477jc.customer.p482d.AbstractC18850h;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes5.dex */
public class ProblemListActivity extends JCCoreBasicActivity implements SwipeRefreshLayout.OnRefreshListener, RecyclerViewScrollListener.OnLoadListener, AbstractC18850h {

    /* renamed from: a */
    public AbstractC18840k f48867a;

    /* renamed from: b */
    public AutoSwipeRefreshLayout f48868b;

    /* renamed from: c */
    public LoadRecyclerView f48869c;

    /* renamed from: d */
    public FooterData f48870d;

    /* renamed from: e */
    public FAQAdapter f48871e;

    /* renamed from: f */
    public String f48872f;

    /* renamed from: g */
    public String f48873g;

    /* renamed from: h */
    public Toolbar f48874h;

    /* renamed from: i */
    public LinearLayout f48875i;

    /* renamed from: j */
    public LinearLayout f48876j;

    /* renamed from: k */
    public TextView f48877k;

    /* renamed from: l */
    public SkeletonScreen f48878l;

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m25291a(int r4) {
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
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48869c
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            r4.setShowFooter(r1)
            goto L5c
        L1d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48869c
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            r4.setShowProgressBar(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more
            goto L64
        L35:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48869c
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_before
            goto L64
        L4d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48869c
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            r4.setShowFooter(r2)
        L5c:
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48870d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_complete
        L64:
            java.lang.String r0 = r0.getString(r2)
            r4.setTitle(r0)
        L6b:
            com.toad.jccustomer.view.FAQAdapter r4 = r3.f48871e
            if (r4 == 0) goto L7b
            co.tinode.tinodesdk.basic.recycler.FooterData r0 = r3.f48870d
            r4.f48722d = r0
            int r0 = r4.getItemCount()
            int r0 = r0 - r1
            r4.notifyItemChanged(r0)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.ProblemListActivity.m25291a(int):void");
    }

    /* renamed from: b */
    public void m25290b(final int i) {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.ProblemListActivity.4
            @Override // java.lang.Runnable
            public void run() {
                LinearLayout linearLayout;
                int i2 = i;
                if (i2 == 0) {
                    SkeletonScreen skeletonScreen = ProblemListActivity.this.f48878l;
                    if (skeletonScreen != null) {
                        skeletonScreen.hide();
                    }
                    LinearLayout linearLayout2 = ProblemListActivity.this.f48875i;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                    linearLayout = ProblemListActivity.this.f48876j;
                    if (linearLayout == null) {
                        return;
                    }
                } else if (i2 == 1) {
                    ProblemListActivity problemListActivity = ProblemListActivity.this;
                    SkeletonScreen skeletonScreen2 = problemListActivity.f48878l;
                    if (skeletonScreen2 == null) {
                        problemListActivity.f48878l = Skeleton.bind(problemListActivity.findViewById(C14030R.C14033id.rootView)).load(C14030R.C14034layout.jccustomer_activity_view_skeleton_faq).duration(1800).color(C14030R.color.jccore_shimmer_color).angle(0).show();
                    } else {
                        skeletonScreen2.show();
                    }
                    LinearLayout linearLayout3 = ProblemListActivity.this.f48875i;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                    }
                    linearLayout = ProblemListActivity.this.f48876j;
                    if (linearLayout == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    LinearLayout linearLayout4 = ProblemListActivity.this.f48875i;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(0);
                    }
                    SkeletonScreen skeletonScreen3 = ProblemListActivity.this.f48878l;
                    if (skeletonScreen3 != null) {
                        skeletonScreen3.hide();
                    }
                    linearLayout = ProblemListActivity.this.f48876j;
                    if (linearLayout == null) {
                        return;
                    }
                } else if (i2 == 3) {
                    ProblemListActivity.this.f48876j.setVisibility(0);
                    SkeletonScreen skeletonScreen4 = ProblemListActivity.this.f48878l;
                    if (skeletonScreen4 != null) {
                        skeletonScreen4.hide();
                    }
                    linearLayout = ProblemListActivity.this.f48875i;
                    if (linearLayout == null) {
                        return;
                    }
                } else {
                    return;
                }
                linearLayout.setVisibility(8);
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
        setContentView(C14030R.C14034layout.jccustomer_activity_problemlist);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48874h = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.f48872f = getIntent().getStringExtra("problemType");
        this.f48873g = getIntent().getStringExtra("titleName");
        Toolbar toolbar2 = this.f48874h;
        toolbar2.setTitle("" + this.f48873g);
        this.f48875i = (LinearLayout) findViewById(C14030R.C14033id.jccore_layout_error);
        this.f48876j = (LinearLayout) findViewById(C14030R.C14033id.jccore_layout_empty);
        TextView textView = (TextView) findViewById(C14030R.C14033id.tv_retry);
        this.f48877k = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.ProblemListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ProblemListActivity problemListActivity = ProblemListActivity.this;
                ((ProblemPresenterImpl) problemListActivity.f48867a).m25341a("", problemListActivity.f48872f);
            }
        });
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) findViewById(C14030R.C14033id.recycler_view_list);
        this.f48869c = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        FAQAdapter fAQAdapter = new FAQAdapter(this, new FAQAdapter.OnWidgetsClickListener() { // from class: com.toad.jccustomer.view.ProblemListActivity.2
            @Override // com.toad.jccustomer.view.FAQAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                Object obj = ProblemListActivity.this.f48871e.f48720b.get(i);
                if (obj instanceof ProblemBean) {
                    ProblemBean problemBean = (ProblemBean) obj;
                    ProblemListActivity problemListActivity = ProblemListActivity.this;
                    if (problemListActivity != null) {
                        Intent intent = new Intent(problemListActivity, ProblemDetailActivity.class);
                        intent.putExtra("id", problemBean.getId());
                        intent.putExtra("name", problemBean.getName());
                        problemListActivity.startActivity(intent);
                        return;
                    }
                    throw null;
                }
            }
        });
        this.f48871e = fAQAdapter;
        this.f48869c.setAdapter(fAQAdapter);
        this.f48868b = (AutoSwipeRefreshLayout) findViewById(C14030R.C14033id.swipe_container);
        this.f48870d = new FooterData(false, false, getResources().getString(C14030R.string.jccustomer_load_more_before));
        this.f48869c.setOnLoadListener(this);
        this.f48868b.setOnRefreshListener(this);
        ProblemPresenterImpl problemPresenterImpl = new ProblemPresenterImpl(this);
        this.f48867a = problemPresenterImpl;
        problemPresenterImpl.m25341a("", this.f48872f);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C14030R.C14035menu.jccustomer_menu_feedback, menu);
        menu.findItem(C14030R.C14033id.id_menu_feedback).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jccustomer.view.ProblemListActivity.3
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                JCCustomerInterface.getInstance().startFeedbackActivity(ProblemListActivity.this);
                return false;
            }
        });
        return super.onCreateOptionsMenu(menu);
    }

    @Override // co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener.OnLoadListener
    public void onLoad() {
        if (((ProblemPresenterImpl) this.f48867a).f48694e) {
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.ProblemListActivity.8
                @Override // java.lang.Runnable
                public void run() {
                    ProblemListActivity problemListActivity = ProblemListActivity.this;
                    AbstractC18840k kVar = problemListActivity.f48867a;
                    String str = problemListActivity.f48872f;
                    ProblemPresenterImpl problemPresenterImpl = (ProblemPresenterImpl) kVar;
                    problemPresenterImpl.f48692c++;
                    problemPresenterImpl.m25341a("", str);
                }
            }, 1000L);
            m25291a(1);
            this.f48868b.setRefreshing(false);
            return;
        }
        m25291a(2);
    }

    @Override // android.support.p019v4.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
        ((ProblemPresenterImpl) this.f48867a).m25341a("", this.f48872f);
        this.f48868b.setRefreshing(false);
        m25291a(0);
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
