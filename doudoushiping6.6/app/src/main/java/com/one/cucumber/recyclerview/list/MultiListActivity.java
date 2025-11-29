package com.one.cucumber.recyclerview.list;

import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.recyclerview.list.adapter.AbstractC9296a;
import com.one.cucumber.recyclerview.list.adapter.BaseUpMultiItemQuickAdapter;
import com.one.cucumber.recyclerview.list.adapter.MultiListAdapter;
import com.one.cucumber.recyclerview.list.p291a.AbstractC9284c;
import com.one.cucumber.utils.C10680c;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.footer.ClassicsFooter;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11542e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class MultiListActivity<T extends MultiItemEntity, K extends BaseViewHolder> extends BaseActivity implements AbstractC9284c<T, K>, BaseUpMultiItemQuickAdapter.AbstractC9289b<T, K>, BaseUpMultiItemQuickAdapter.AbstractC9290c<T, K>, AbstractC9296a<T, K>, AbstractC11542e {

    /* renamed from: a */
    protected MultiListAdapter<T, K> f30890a;

    /* renamed from: b */
    protected ArrayList<T> f30891b;

    /* renamed from: c */
    protected Gloading.Holder f30892c;

    /* renamed from: d */
    protected SmartRefreshLayout f30893d;

    /* renamed from: e */
    protected ClassicsFooter f30894e;

    /* renamed from: f */
    protected RecyclerView f30895f;

    /* renamed from: a */
    public void m40545a() {
    }

    @Override // com.one.cucumber.recyclerview.list.adapter.BaseUpMultiItemQuickAdapter.AbstractC9289b
    /* renamed from: a */
    public void mo40528a(BaseUpMultiItemQuickAdapter<T, K> baseUpMultiItemQuickAdapter, View view, int i) {
    }

    /* renamed from: b */
    public void m40540b() {
    }

    @Override // com.one.cucumber.recyclerview.list.adapter.BaseUpMultiItemQuickAdapter.AbstractC9290c
    /* renamed from: b */
    public boolean mo40527b(BaseUpMultiItemQuickAdapter<T, K> baseUpMultiItemQuickAdapter, View view, int i) {
        return false;
    }

    /* renamed from: c */
    protected void m40538c() {
    }

    /* renamed from: d */
    public boolean m40537d() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.one.cucumber.recyclerview.list.adapter.AbstractC9296a
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo40521a(BaseViewHolder baseViewHolder, Object obj) {
        m40543a((MultiListActivity<T, K>) baseViewHolder, (BaseViewHolder) ((MultiItemEntity) obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.base.BaseActivity, android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.one.cucumber.base.BaseActivity, com.one.cucumber.base.AbstractC8854b
    public void initView() {
        this.f30892c = Gloading.inject(this);
        this.f30891b = new ArrayList<>();
        this.f30890a = new MultiListAdapter<>(this.f30891b, this);
        this.f30895f.setLayoutManager(new LinearLayoutManager(this));
        this.f30895f.setAdapter(this.f30890a);
        this.f30890a.isFirstOnly(false);
        this.f30890a.setOnUpItemClickListener(this);
        this.f30890a.setOnUpItemLongClickListener(this);
        this.f30893d.mo33373a((AbstractC11542e) this);
        m40532f();
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f30893d = (SmartRefreshLayout) findViewById(C8607R.C8610id.refreshLayout);
        this.f30894e = (ClassicsFooter) findViewById(C8607R.C8610id.footer);
        this.f30895f = (RecyclerView) findViewById(C8607R.C8610id.recyclerView);
    }

    /* renamed from: a */
    public void m40543a(K k, T t) {
        if (t != null) {
            m40535b(k, t);
        }
    }

    /* renamed from: a */
    protected void m40544a(int i, @AbstractC0203aa int i2) {
        this.f30890a.m40523a(i, i2);
    }

    /* renamed from: a */
    protected void m40542a(T t) {
        this.f30890a.addData((MultiListAdapter<T, K>) t);
    }

    /* renamed from: a */
    protected void m40541a(List<T> list) {
        this.f30890a.addData((Collection) list);
    }

    /* renamed from: b */
    protected void m40539b(List<T> list) {
        this.f30890a.setNewData(list);
    }

    @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11539b
    public void onLoadMore(AbstractC11536j jVar) {
        jVar.mo33363d();
        if (C10680c.m36261w()) {
            m40538c();
        }
    }

    @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
    public void onRefresh(AbstractC11536j jVar) {
        jVar.mo33366c();
        jVar.mo33328t(false);
        if (C10680c.m36261w() || m40537d()) {
            m40545a();
            m40540b();
            return;
        }
        this.f30892c.showNetError();
    }

    public void addHeader(View view) {
        this.f30890a.addHeaderView(view);
    }

    public void addFooterView(View view) {
        this.f30890a.addFooterView(view);
    }

    public void removeHeadView(View view) {
        this.f30890a.removeHeaderView(view);
    }

    public void removeFooterView(View view) {
        this.f30890a.removeFooterView(view);
    }

    /* renamed from: e */
    public void m40536e() {
        this.f30890a.removeAllHeaderView();
    }

    public void removeAllFooterView(View view) {
        this.f30890a.removeAllFooterView();
    }
}
