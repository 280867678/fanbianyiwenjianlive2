package com.one.cucumber.recyclerview;

import android.os.Bundle;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.support.p022v7.widget.StaggeredGridLayoutManager;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;

/* loaded from: classes4.dex */
public abstract class BaseRecyclerViewActivity extends BaseActivity {

    /* renamed from: a */
    public static final int f30794a = 1;

    /* renamed from: b */
    public static final int f30795b = 2;

    /* renamed from: c */
    protected int f30796c = 1;

    /* renamed from: d */
    protected int f30797d = 10;

    /* renamed from: e */
    protected SmartRefreshLayout f30798e;

    /* renamed from: f */
    protected RecyclerView f30799f;

    /* renamed from: g */
    protected ClassicsFooter f30800g;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo36794c() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo36793d() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m40600a();
        m40597b();
    }

    /* renamed from: a */
    protected void m40600a() {
        this.f30798e = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        SmartRefreshLayout smartRefreshLayout = this.f30798e;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.mo33357e(100);
            this.f30798e.mo33364c(true);
            this.f30798e.mo33368b(true);
            this.f30798e.mo33353f(true);
            this.f30798e.mo33373a(new AbstractC11542e() { // from class: com.one.cucumber.recyclerview.BaseRecyclerViewActivity.1
                @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
                public void onLoadMore(AbstractC11536j jVar) {
                    jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.recyclerview.BaseRecyclerViewActivity.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BaseRecyclerViewActivity.this.mo36793d();
                        }
                    }, 500L);
                }

                @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
                public void onRefresh(final AbstractC11536j jVar) {
                    jVar.getLayout().postDelayed(new Runnable() { // from class: com.one.cucumber.recyclerview.BaseRecyclerViewActivity.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            jVar.mo33368b(true);
                            BaseRecyclerViewActivity.this.mo36794c();
                        }
                    }, 500L);
                }
            });
            this.f30800g = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
            this.f30800g.mo33243b(getResources().getColor(C8607R.color.dd_desc));
        }
    }

    /* renamed from: b */
    protected void m40597b() {
        this.f30799f = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
        RecyclerView recyclerView = this.f30799f;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            m40599a(this.f30799f);
        }
    }

    /* renamed from: a */
    protected final void m40599a(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
    }

    /* renamed from: b */
    protected final void m40596b(RecyclerView recyclerView) {
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 0, false));
    }

    /* renamed from: a */
    protected final void m40598a(RecyclerView recyclerView, int i) {
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(i, 1));
    }

    /* renamed from: b */
    protected final void m40595b(RecyclerView recyclerView, int i) {
        recyclerView.setLayoutManager(new GridLayoutManager(this, i));
    }
}
