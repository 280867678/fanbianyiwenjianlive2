package com.toad.jccustomer.view;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.Toolbar;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCCoreBasicActivity;
import co.tinode.tinodesdk.basic.recycler.FooterData;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;
import co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.ProblemTypesBean;
import com.toad.jccustomer.presenter.FAQPresenterImpl$1;
import com.toad.jccustomer.view.FAQAdapter;
import com.toad.jccustomer.view.FAQMaterialSearchView;
import java.util.ArrayList;
import java.util.List;
import p477jc.customer.p480b.C18821d;
import p477jc.customer.p481c.AbstractC18830a;
import p477jc.customer.p481c.C18831b;
import p477jc.customer.p482d.AbstractC18844b;
import p477jc.skeleton.Skeleton;
import p477jc.skeleton.SkeletonScreen;

/* loaded from: classes5.dex */
public class FAQActivity extends JCCoreBasicActivity implements RecyclerViewScrollListener.OnLoadListener, AbstractC18844b {

    /* renamed from: a */
    public FAQAdapter f48709a;

    /* renamed from: b */
    public LoadRecyclerView f48710b;

    /* renamed from: c */
    public AbstractC18830a f48711c;

    /* renamed from: d */
    public FooterData f48712d;

    /* renamed from: e */
    public Toolbar f48713e;

    /* renamed from: f */
    public LinearLayout f48714f;

    /* renamed from: g */
    public LinearLayout f48715g;

    /* renamed from: h */
    public TextView f48716h;

    /* renamed from: i */
    public FAQMaterialSearchView f48717i;

    /* renamed from: j */
    public SkeletonScreen f48718j;

    /* renamed from: com.toad.jccustomer.view.FAQActivity$8 */
    /* loaded from: classes5.dex */
    public class RunnableC141638 implements Runnable {
        public final /* synthetic */ List val$list;

        public RunnableC141638(List list) {
            this.val$list = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            FAQAdapter fAQAdapter = FAQActivity.this.f48709a;
            List list = this.val$list;
            fAQAdapter.f48720b.clear();
            fAQAdapter.f48720b.addAll(list);
            fAQAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: com.toad.jccustomer.view.FAQActivity$9 */
    /* loaded from: classes5.dex */
    public class RunnableC141649 implements Runnable {
        public final /* synthetic */ List val$list;

        public RunnableC141649(List list) {
            this.val$list = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            FAQAdapter fAQAdapter = FAQActivity.this.f48709a;
            fAQAdapter.f48720b.addAll(this.val$list);
            fAQAdapter.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m25334a(int r4) {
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
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48710b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            r4.setShowFooter(r1)
            goto L5c
        L1d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48710b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            r4.setShowProgressBar(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more
            goto L64
        L35:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48710b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            r4.setShowFooter(r1)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_before
            goto L64
        L4d:
            co.tinode.tinodesdk.basic.recycler.LoadRecyclerView r4 = r3.f48710b
            r4.setLoading(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            r4.setShowProgressBar(r2)
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            r4.setShowFooter(r2)
        L5c:
            co.tinode.tinodesdk.basic.recycler.FooterData r4 = r3.f48712d
            android.content.res.Resources r0 = r3.getResources()
            int r2 = com.toad.jccustomer.C14030R.string.jccustomer_load_more_complete
        L64:
            java.lang.String r0 = r0.getString(r2)
            r4.setTitle(r0)
        L6b:
            com.toad.jccustomer.view.FAQAdapter r4 = r3.f48709a
            if (r4 == 0) goto L7b
            co.tinode.tinodesdk.basic.recycler.FooterData r0 = r3.f48712d
            r4.f48722d = r0
            int r0 = r4.getItemCount()
            int r0 = r0 - r1
            r4.notifyItemChanged(r0)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.toad.jccustomer.view.FAQActivity.m25334a(int):void");
    }

    /* renamed from: b */
    public void m25333b(final int i) {
        runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FAQActivity.5
            @Override // java.lang.Runnable
            public void run() {
                LinearLayout linearLayout;
                int i2 = i;
                if (i2 == 0) {
                    SkeletonScreen skeletonScreen = FAQActivity.this.f48718j;
                    if (skeletonScreen != null) {
                        skeletonScreen.hide();
                    }
                    LinearLayout linearLayout2 = FAQActivity.this.f48714f;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                    linearLayout = FAQActivity.this.f48715g;
                    if (linearLayout == null) {
                        return;
                    }
                } else if (i2 == 1) {
                    FAQActivity fAQActivity = FAQActivity.this;
                    SkeletonScreen skeletonScreen2 = fAQActivity.f48718j;
                    if (skeletonScreen2 == null) {
                        fAQActivity.f48718j = Skeleton.bind(fAQActivity.findViewById(C14030R.C14033id.rootView)).load(C14030R.C14034layout.jccustomer_activity_view_skeleton_faq).duration(1800).color(C14030R.color.jccore_shimmer_color).angle(0).show();
                    } else {
                        skeletonScreen2.show();
                    }
                    LinearLayout linearLayout3 = FAQActivity.this.f48714f;
                    if (linearLayout3 != null) {
                        linearLayout3.setVisibility(8);
                    }
                    linearLayout = FAQActivity.this.f48715g;
                    if (linearLayout == null) {
                        return;
                    }
                } else if (i2 == 2) {
                    LinearLayout linearLayout4 = FAQActivity.this.f48714f;
                    if (linearLayout4 != null) {
                        linearLayout4.setVisibility(0);
                    }
                    SkeletonScreen skeletonScreen3 = FAQActivity.this.f48718j;
                    if (skeletonScreen3 != null) {
                        skeletonScreen3.hide();
                    }
                    linearLayout = FAQActivity.this.f48715g;
                    if (linearLayout == null) {
                        return;
                    }
                } else if (i2 == 3) {
                    FAQActivity.this.f48715g.setVisibility(0);
                    SkeletonScreen skeletonScreen4 = FAQActivity.this.f48718j;
                    if (skeletonScreen4 != null) {
                        skeletonScreen4.hide();
                    }
                    linearLayout = FAQActivity.this.f48714f;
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

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 9999 && i2 == -1) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("android.speech.extra.RESULTS");
            if (stringArrayListExtra != null && stringArrayListExtra.size() > 0) {
                String str = stringArrayListExtra.get(0);
                if (!TextUtils.isEmpty(str)) {
                    this.f48717i.m25328a((CharSequence) str, false);
                    return;
                }
                return;
            }
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        FAQMaterialSearchView fAQMaterialSearchView = this.f48717i;
        if (fAQMaterialSearchView.f48724b) {
            fAQMaterialSearchView.m25325b();
        } else {
            super.onBackPressed();
        }
    }

    @Override // co.tinode.tinodesdk.basic.JCCoreBasicActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            JCCoreInterface.getInstance().forceOut();
            return;
        }
        setContentView(C14030R.C14034layout.jccustomer_activity_fag);
        Toolbar toolbar = (Toolbar) findViewById(C14030R.C14033id.toolbar);
        this.f48713e = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.f48713e.setTitle("FAQ");
        this.f48715g = (LinearLayout) findViewById(C14030R.C14033id.jccore_layout_empty);
        FAQMaterialSearchView fAQMaterialSearchView = (FAQMaterialSearchView) findViewById(C14030R.C14033id.search_view);
        this.f48717i = fAQMaterialSearchView;
        fAQMaterialSearchView.setVoiceSearch(false);
        this.f48717i.setCursorDrawable(C14030R.C14032drawable.jccustomer_custom_cursor);
        this.f48717i.setEllipsize(true);
        this.f48717i.setBackgroundColor(-1);
        this.f48717i.setTextColor(Color.parseColor("#333333"));
        this.f48717i.setOnSearchViewListener(new FAQMaterialSearchView.SearchViewListener() { // from class: com.toad.jccustomer.view.FAQActivity.1
            @Override // com.toad.jccustomer.view.FAQMaterialSearchView.SearchViewListener
            public void onSearchViewClosed() {
                FAQActivity.this.f48710b.setVisibility(0);
                FAQActivity.this.getSupportActionBar().show();
            }

            @Override // com.toad.jccustomer.view.FAQMaterialSearchView.SearchViewListener
            public void onSearchViewShown() {
                FAQActivity.this.f48710b.setVisibility(8);
                FAQActivity.this.getSupportActionBar().hide();
            }
        });
        this.f48717i.setHint("请输入关键字搜索");
        this.f48717i.setActivity(this);
        this.f48710b = (LoadRecyclerView) findViewById(C14030R.C14033id.recycler_view_list);
        this.f48714f = (LinearLayout) findViewById(C14030R.C14033id.jccore_layout_error);
        TextView textView = (TextView) findViewById(C14030R.C14033id.tv_retry);
        this.f48716h = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.FAQActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((C18831b) FAQActivity.this.f48711c).m14667a();
            }
        });
        this.f48710b.setLayoutManager(new LinearLayoutManager(this));
        this.f48712d = new FooterData(false, false, getResources().getString(C14030R.string.jccustomer_load_more_before));
        this.f48710b.setOnLoadListener(this);
        FAQAdapter fAQAdapter = new FAQAdapter(this, new FAQAdapter.OnWidgetsClickListener() { // from class: com.toad.jccustomer.view.FAQActivity.3
            @Override // com.toad.jccustomer.view.FAQAdapter.OnWidgetsClickListener
            public void onWidgetsClick(int i) {
                FAQActivity fAQActivity = FAQActivity.this;
                if (!fAQActivity.f48717i.f48724b) {
                    Object obj = fAQActivity.f48709a.f48720b.get(i);
                    if (obj instanceof ProblemTypesBean) {
                        ProblemTypesBean problemTypesBean = (ProblemTypesBean) obj;
                        FAQActivity fAQActivity2 = FAQActivity.this;
                        String name = problemTypesBean.getName();
                        String id = problemTypesBean.getId();
                        if (fAQActivity2 != null) {
                            Intent intent = new Intent(fAQActivity2, ProblemListActivity.class);
                            intent.putExtra("titleName", name);
                            intent.putExtra("problemType", id);
                            fAQActivity2.startActivity(intent);
                            return;
                        }
                        throw null;
                    }
                }
            }
        });
        this.f48709a = fAQAdapter;
        this.f48710b.setAdapter(fAQAdapter);
        C18831b bVar = new C18831b(this);
        this.f48711c = bVar;
        bVar.m14667a();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C14030R.C14035menu.jccustomer_menu_faq, menu);
        this.f48717i.setMenuItem(menu.findItem(C14030R.C14033id.action_search));
        menu.findItem(C14030R.C14033id.id_menu_feedback).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.toad.jccustomer.view.FAQActivity.4
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                JCCustomerInterface.getInstance().startFeedbackActivity(FAQActivity.this);
                return false;
            }
        });
        return super.onCreateOptionsMenu(menu);
    }

    @Override // co.tinode.tinodesdk.basic.recycler.RecyclerViewScrollListener.OnLoadListener
    public void onLoad() {
        int i;
        if (((C18831b) this.f48711c).f59542e) {
            new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.FAQActivity.11
                @Override // java.lang.Runnable
                public void run() {
                    C18831b bVar = (C18831b) FAQActivity.this.f48711c;
                    int i2 = bVar.f59540c + 1;
                    bVar.f59540c = i2;
                    ((C18821d) bVar.f59539b).m14674a(i2, bVar.f59541d, new FAQPresenterImpl$1(bVar));
                }
            }, 1000L);
            i = 1;
        } else {
            i = 2;
        }
        m25334a(i);
    }

    @Override // android.support.p022v7.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
