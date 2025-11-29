package com.niming.weipa.ui.search.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.k0;
import com.blankj.utilcode.util.t;
import com.niming.framework.net.Result;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.f.b.b.c;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.search.view.FinallySearchEmptyViewV2;
import com.scwang.smartrefresh.layout.b.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchFinallyResultFragment extends com.niming.weipa.base.a {
    private static final int E0 = 1;
    private static final int F0 = 2;
    private String B0;
    private com.niming.weipa.f.b.b.c C0;
    private int D0 = 2;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;

    /* loaded from: classes2.dex */
    class a implements c.b {
        a() {
        }

        @Override // com.niming.weipa.f.b.b.c.b
        public void a(VideoInfo2 videoInfo2, int i) {
        }
    }

    /* loaded from: classes2.dex */
    class b implements com.scwang.smartrefresh.layout.c.d {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public void a(j jVar) {
            ((com.niming.weipa.base.a) SearchFinallyResultFragment.this).w0 = 1;
            if (SearchFinallyResultFragment.this.D0 == 2) {
                SearchFinallyResultFragment searchFinallyResultFragment = SearchFinallyResultFragment.this;
                searchFinallyResultFragment.d(searchFinallyResultFragment.B0);
                return;
            }
            SearchFinallyResultFragment.this.t();
        }
    }

    /* loaded from: classes2.dex */
    class c implements com.scwang.smartrefresh.layout.c.b {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public void b(j jVar) {
            SearchFinallyResultFragment.g(SearchFinallyResultFragment.this);
            if (SearchFinallyResultFragment.this.D0 == 2) {
                SearchFinallyResultFragment searchFinallyResultFragment = SearchFinallyResultFragment.this;
                searchFinallyResultFragment.c(searchFinallyResultFragment.B0);
                return;
            }
            SearchFinallyResultFragment.this.u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (k0.b((Collection) a2)) {
                    SearchFinallyResultFragment.this.D0 = 2;
                    SearchFinallyResultFragment.this.C0.removeHeaderView();
                    SearchFinallyResultFragment.this.C0.replaceAll(a2);
                } else {
                    SearchFinallyResultFragment.this.D0 = 1;
                    SearchFinallyResultFragment.this.t();
                }
            } else {
                SearchFinallyResultFragment.this.C0.replaceAll(null);
                ToastUtils.c(result.getMessage());
            }
            XRefreshLayout xRefreshLayout = SearchFinallyResultFragment.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            SearchFinallyResultFragment.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                SearchFinallyResultFragment.this.C0.addAll(a2);
                if (k0.a((Collection) a2)) {
                    SearchFinallyResultFragment.j(SearchFinallyResultFragment.this);
                }
            } else {
                SearchFinallyResultFragment.b(SearchFinallyResultFragment.this);
                SearchFinallyResultFragment.this.C0.addAll(null);
                ToastUtils.c(result.getMessage());
            }
            XRefreshLayout xRefreshLayout = SearchFinallyResultFragment.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f extends com.niming.weipa.e.a {
        f() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                if (k0.b((Collection) a2)) {
                    SearchFinallyResultFragment.this.C0.removeHeaderView();
                    SearchFinallyResultFragment.this.C0.addHeaderView(new FinallySearchEmptyViewV2(SearchFinallyResultFragment.this.getContext()));
                    SearchFinallyResultFragment.this.C0.replaceAll(a2);
                }
            } else {
                ToastUtils.c(result.getMessage());
            }
            XRefreshLayout xRefreshLayout = SearchFinallyResultFragment.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.g();
            }
            SearchFinallyResultFragment.this.setStatusComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class g extends com.niming.weipa.e.a {
        g() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(Result result) {
            if (result.isOk()) {
                List a2 = com.niming.framework.b.g.a(result.getData(), VideoInfo2.class);
                SearchFinallyResultFragment.this.C0.addAll(a2);
                if (k0.a((Collection) a2)) {
                    SearchFinallyResultFragment.c(SearchFinallyResultFragment.this);
                }
            } else {
                SearchFinallyResultFragment.d(SearchFinallyResultFragment.this);
                SearchFinallyResultFragment.this.C0.addAll(null);
                ToastUtils.c(result.getMessage());
            }
            XRefreshLayout xRefreshLayout = SearchFinallyResultFragment.this.refreshLayout;
            if (xRefreshLayout != null) {
                xRefreshLayout.b();
            }
        }
    }

    static /* synthetic */ int b(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.w0;
        searchFinallyResultFragment.w0 = i - 1;
        return i;
    }

    static /* synthetic */ int c(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.w0;
        searchFinallyResultFragment.w0 = i - 1;
        return i;
    }

    static /* synthetic */ int d(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.w0;
        searchFinallyResultFragment.w0 = i - 1;
        return i;
    }

    static /* synthetic */ int g(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.w0;
        searchFinallyResultFragment.w0 = i + 1;
        return i;
    }

    static /* synthetic */ int j(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.w0;
        searchFinallyResultFragment.w0 = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        com.niming.weipa.e.c.b().o(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        com.niming.weipa.e.c.b().o(new g());
    }

    public static SearchFinallyResultFragment v() {
        Bundle bundle = new Bundle();
        SearchFinallyResultFragment searchFinallyResultFragment = new SearchFinallyResultFragment();
        searchFinallyResultFragment.setArguments(bundle);
        return searchFinallyResultFragment;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return R.layout.fragment_search_finally_result;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        com.niming.weipa.e.c.b().c(str, this.w0, new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        com.niming.weipa.e.c.b().c(str, this.w0, new d());
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(View view) {
        super.a(view);
        this.C0 = new com.niming.weipa.f.b.b.c(getContext());
        this.C0.a(new a());
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(8.0f));
        fVar.b(true);
        this.recyclerView.addItemDecoration(fVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.q0, 3));
        this.recyclerView.setAdapter(this.C0);
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.d) new b());
        this.refreshLayout.a((com.scwang.smartrefresh.layout.c.b) new c());
    }

    public void b(String str) {
        this.B0 = str;
        this.D0 = 2;
        this.w0 = 1;
        setStatusLoading(this.refreshLayout);
        d(str);
    }
}
