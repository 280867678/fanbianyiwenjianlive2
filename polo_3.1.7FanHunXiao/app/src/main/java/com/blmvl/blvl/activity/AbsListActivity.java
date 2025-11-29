package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.blmvl.blvl.activity.AbsListActivity;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.list.BaseListViewAdapter.C0890c;
import com.comod.baselib.util.SpacesItemDecoration;
import com.comod.baselib.view.MultipleStatusLayout;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.PostRequest;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.C4220b;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p282r.p283a.p284a.p285a.RefreshFooter;
import p067e.p282r.p283a.p284a.p285a.RefreshHeader;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;

/* loaded from: classes.dex */
public abstract class AbsListActivity<T extends BaseListViewAdapter.C0890c> extends AbsActivity implements OnRefreshListener, OnLoadMoreListener {

    /* renamed from: e */
    public RecyclerView f355e;

    /* renamed from: f */
    public SmartRefreshLayout f356f;

    /* renamed from: g */
    public MultipleStatusLayout f357g;

    /* renamed from: h */
    public BaseListViewAdapter<T> f358h;

    /* renamed from: i */
    public RecyclerView.LayoutManager f359i;

    /* renamed from: b */
    public boolean f352b = false;

    /* renamed from: c */
    public int f353c = 1;

    /* renamed from: d */
    public boolean f354d = true;

    /* renamed from: j */
    public final HttpCallback f360j = new C0592c();

    /* renamed from: com.blmvl.blvl.activity.AbsListActivity$a */
    /* loaded from: classes.dex */
    public class C0590a extends RecyclerView.OnScrollListener {
        public C0590a() {
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            try {
                if (AbsListActivity.this.m21278f0()) {
                    int i3 = 0;
                    if ((AbsListActivity.this.f359i instanceof GridLayoutManager) || (AbsListActivity.this.f359i instanceof LinearLayoutManager)) {
                        if (AbsListActivity.this.f359i instanceof GridLayoutManager) {
                            i3 = ((GridLayoutManager) AbsListActivity.this.m21286U()).findLastVisibleItemPosition();
                        } else {
                            i3 = ((LinearLayoutManager) AbsListActivity.this.m21286U()).findLastVisibleItemPosition();
                        }
                    }
                    if (AbsListActivity.this.f358h.getItemCount() - i3 < 6) {
                        AbsListActivity.this.m21276h0();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.AbsListActivity$b */
    /* loaded from: classes.dex */
    public class C0591b extends BaseListViewAdapter<T> {
        public C0591b() {
        }

        @Override // com.comod.baselib.list.BaseListViewAdapter
        public VHDelegateImpl<T> createVHDelegate(int i) {
            return AbsListActivity.this.mo20612m(i);
        }
    }

    /* renamed from: com.blmvl.blvl.activity.AbsListActivity$c */
    /* loaded from: classes.dex */
    public class C0592c extends HttpCallback {
        public C0592c() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            AbsListActivity.this.m21274j0();
            AbsListActivity.this.m21271l0();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            AbsListActivity.this.m21274j0();
            AbsListActivity.this.m21271l0();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            AbsListActivity.this.m21274j0();
            AbsListActivity.this.m21270m0();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            AbsListActivity.this.m21274j0();
            try {
                List<T> h = AbsListActivity.this.mo20613h(str);
                if (h == null || h.isEmpty()) {
                    AbsListActivity.this.f356f.m18522d(false);
                    AbsListActivity.this.f356f.m18515g();
                    AbsListActivity.this.f354d = false;
                } else {
                    if (AbsListActivity.this.f353c == 1) {
                        AbsListActivity.this.f358h.refreshAddItems(h);
                    } else if (AbsListActivity.this.mo20645d0()) {
                        AbsListActivity.this.f358h.addItemsNotifyAll(h);
                    } else {
                        AbsListActivity.this.f358h.addItems(h);
                    }
                    AbsListActivity.this.f353c++;
                }
                AbsListActivity.this.m21273k0();
            } catch (Exception e) {
                e.printStackTrace();
                AbsListActivity.this.m21271l0();
            }
        }
    }

    /* renamed from: G */
    public final void m21287G() {
        try {
            if (this.f356f != null) {
                this.f356f.m18551a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: N */
    public abstract String mo20616N();

    /* renamed from: Q */
    public RecyclerView.ItemDecoration mo20647Q() {
        return new SpacesItemDecoration(0, 0);
    }

    /* renamed from: R */
    public RecyclerView.LayoutManager mo20646R() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        return linearLayoutManager;
    }

    /* renamed from: U */
    public RecyclerView.LayoutManager m21286U() {
        return this.f359i;
    }

    /* renamed from: V */
    public final BaseListViewAdapter<T> m21285V() {
        return new C0591b();
    }

    /* renamed from: a */
    public void mo21145a(HttpParams httpParams) {
    }

    /* renamed from: a0 */
    public RefreshFooter m21282a0() {
        return SmartRefreshLayoutUtil.m9581a(this);
    }

    /* renamed from: b0 */
    public RefreshHeader m21280b0() {
        return SmartRefreshLayoutUtil.m9579b(this);
    }

    /* renamed from: c0 */
    public abstract String mo20614c0();

    /* renamed from: d0 */
    public boolean mo20645d0() {
        return false;
    }

    /* renamed from: e0 */
    public boolean m21279e0() {
        return true;
    }

    /* renamed from: f0 */
    public boolean m21278f0() {
        return true;
    }

    /* renamed from: g0 */
    public void m21277g0() {
        this.f357g.m20141a();
        if (m21279e0()) {
            ((PostRequest) C4220b.m9794b().m9793b(mo20616N(), mo20614c0()).params(m21272l(this.f353c))).execute(this.f360j);
        } else {
            ((GetRequest) C4220b.m9794b().m9796a(mo20616N(), mo20614c0()).params(m21272l(this.f353c))).execute(this.f360j);
        }
    }

    /* renamed from: h */
    public abstract List<T> mo20613h(String str);

    /* renamed from: h0 */
    public final void m21276h0() {
        if (!this.f352b && this.f354d) {
            this.f352b = true;
            m21277g0();
        }
    }

    /* renamed from: i0 */
    public void m21275i0() {
        if (!this.f352b) {
            this.f352b = true;
            this.f353c = 1;
            this.f356f.m18522d(true);
            this.f356f.m18515g();
            this.f354d = true;
            m21277g0();
        }
    }

    /* renamed from: j0 */
    public void m21274j0() {
        try {
            this.f352b = false;
            this.f356f.m18524d();
            this.f356f.m18534b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k0 */
    public void m21273k0() {
        try {
            if (this.f358h != null && this.f358h.getItemCount() == 0) {
                this.f357g.m20131c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: l */
    public HttpParams m21272l(int i) {
        HttpParams a = HttpUtil.m9789a();
        a.put("page", i, new boolean[0]);
        mo21145a(a);
        HttpUtil.m9767a(a);
        return a;
    }

    /* renamed from: l0 */
    public void m21271l0() {
        try {
            if (this.f358h != null && this.f358h.getItemCount() == 0) {
                this.f357g.m20128d();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: m */
    public abstract VHDelegateImpl<T> mo20612m(int i);

    /* renamed from: m0 */
    public void m21270m0() {
        try {
            if (this.f358h != null && this.f358h.getItemCount() == 0) {
                this.f357g.m20124f();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HttpUtil.m9735b(mo20614c0());
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_abs_title_recyclerview;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        try {
            this.f355e = (RecyclerView) findViewById(R.id.recyclerView);
            this.f356f = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            this.f356f.m18540a(m21280b0());
            this.f356f.m18542a(m21282a0());
            this.f356f.m18537a((OnRefreshListener) this);
            this.f356f.m18538a((OnLoadMoreListener) this);
            this.f359i = mo20646R();
            this.f355e.setLayoutManager(this.f359i);
            this.f355e.addItemDecoration(mo20647Q());
            this.f358h = m21285V();
            this.f355e.setAdapter(this.f358h);
            this.f355e.addOnScrollListener(new C0590a());
            this.f357g = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
            this.f357g.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.c.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbsListActivity.this.m21284a(view);
                }
            });
            m21287G();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m21275i0();
    }

    /* renamed from: a */
    public /* synthetic */ void m21284a(View view) {
        m21287G();
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(@NonNull RefreshLayout jVar) {
        m21276h0();
    }
}
