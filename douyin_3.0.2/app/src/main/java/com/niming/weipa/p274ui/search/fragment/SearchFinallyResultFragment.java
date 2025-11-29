package com.niming.weipa.p274ui.search.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.search.p283a.FinallySearchAdapter;
import com.niming.weipa.p274ui.search.view.FinallySearchEmptyViewV2;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment */
/* loaded from: classes2.dex */
public class SearchFinallyResultFragment extends AbstractC4808a {

    /* renamed from: m */
    private static final int f28516m = 1;

    /* renamed from: n */
    private static final int f28517n = 2;

    /* renamed from: j */
    private String f28518j;

    /* renamed from: k */
    private FinallySearchAdapter f28519k;

    /* renamed from: l */
    private int f28520l = 2;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_search_finally_result;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: d */
    static /* synthetic */ int m7077d(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f26886h;
        searchFinallyResultFragment.f26886h = i + 1;
        return i;
    }

    /* renamed from: g */
    static /* synthetic */ int m7073g(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f26886h;
        searchFinallyResultFragment.f26886h = i - 1;
        return i;
    }

    /* renamed from: h */
    static /* synthetic */ int m7072h(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f26886h;
        searchFinallyResultFragment.f26886h = i - 1;
        return i;
    }

    /* renamed from: i */
    static /* synthetic */ int m7071i(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f26886h;
        searchFinallyResultFragment.f26886h = i - 1;
        return i;
    }

    /* renamed from: j */
    static /* synthetic */ int m7070j(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f26886h;
        searchFinallyResultFragment.f26886h = i - 1;
        return i;
    }

    /* renamed from: s */
    public static SearchFinallyResultFragment m7069s() {
        Bundle bundle = new Bundle();
        SearchFinallyResultFragment searchFinallyResultFragment = new SearchFinallyResultFragment();
        searchFinallyResultFragment.setArguments(bundle);
        return searchFinallyResultFragment;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        this.f28519k = new FinallySearchAdapter(getContext());
        this.f28519k.m7098a(new FinallySearchAdapter.AbstractC5297a() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.1
            @Override // com.niming.weipa.p274ui.search.p283a.FinallySearchAdapter.AbstractC5297a
            /* renamed from: a */
            public void mo7066a(VideoInfo2 videoInfo2, int i) {
            }
        });
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(8.0f));
        cVar.m6141a(true);
        this.recyclerView.m32970a(cVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f26512c, 3));
        this.recyclerView.setAdapter(this.f28519k);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(RefreshLayout jVar) {
                SearchFinallyResultFragment.this.f26886h = 1;
                if (SearchFinallyResultFragment.this.f28520l == 2) {
                    SearchFinallyResultFragment searchFinallyResultFragment = SearchFinallyResultFragment.this;
                    searchFinallyResultFragment.m7078c(searchFinallyResultFragment.f28518j);
                    return;
                }
                SearchFinallyResultFragment.this.m7068t();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(RefreshLayout jVar) {
                SearchFinallyResultFragment.m7077d(SearchFinallyResultFragment.this);
                if (SearchFinallyResultFragment.this.f28520l == 2) {
                    SearchFinallyResultFragment searchFinallyResultFragment = SearchFinallyResultFragment.this;
                    searchFinallyResultFragment.m7076d(searchFinallyResultFragment.f28518j);
                    return;
                }
                SearchFinallyResultFragment.this.m7067u();
            }
        });
    }

    /* renamed from: b */
    public void m7080b(String str) {
        this.f28518j = str;
        this.f28520l = 2;
        this.f26886h = 1;
        setStatusLoading(this.refreshLayout);
        m7078c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7078c(String str) {
        HttpHelper2.m8877a().m8868a(str, this.f26886h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    if (ObjectUtils.m27070b((Collection) b)) {
                        SearchFinallyResultFragment.this.f28520l = 2;
                        SearchFinallyResultFragment.this.f28519k.removeHeaderView();
                        SearchFinallyResultFragment.this.f28519k.replaceAll(b);
                    } else {
                        SearchFinallyResultFragment.this.f28520l = 1;
                        SearchFinallyResultFragment.this.m7068t();
                    }
                } else {
                    SearchFinallyResultFragment.this.f28519k.replaceAll(null);
                    ToastUtils.m26589b(result.getMessage());
                }
                if (SearchFinallyResultFragment.this.refreshLayout != null) {
                    SearchFinallyResultFragment.this.refreshLayout.mo5905q();
                }
                SearchFinallyResultFragment.this.setStatusComplete();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7076d(String str) {
        HttpHelper2.m8877a().m8868a(str, this.f26886h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.5
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    SearchFinallyResultFragment.this.f28519k.addAll(b);
                    if (ObjectUtils.m27083a((Collection) b)) {
                        SearchFinallyResultFragment.m7073g(SearchFinallyResultFragment.this);
                    }
                } else {
                    SearchFinallyResultFragment.m7072h(SearchFinallyResultFragment.this);
                    SearchFinallyResultFragment.this.f28519k.addAll(null);
                    ToastUtils.m26589b(result.getMessage());
                }
                if (SearchFinallyResultFragment.this.refreshLayout != null) {
                    SearchFinallyResultFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m7068t() {
        HttpHelper2.m8877a().m8825h(new AbsHttpCallback() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.6
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    if (ObjectUtils.m27070b((Collection) b)) {
                        SearchFinallyResultFragment.this.f28519k.removeHeaderView();
                        SearchFinallyResultFragment.this.f28519k.addHeaderView(new FinallySearchEmptyViewV2(SearchFinallyResultFragment.this.getContext()));
                        SearchFinallyResultFragment.this.f28519k.replaceAll(b);
                    }
                } else {
                    ToastUtils.m26589b(result.getMessage());
                }
                if (SearchFinallyResultFragment.this.refreshLayout != null) {
                    SearchFinallyResultFragment.this.refreshLayout.mo5905q();
                }
                SearchFinallyResultFragment.this.setStatusComplete();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m7067u() {
        HttpHelper2.m8877a().m8825h(new AbsHttpCallback() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.7
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    SearchFinallyResultFragment.this.f28519k.addAll(b);
                    if (ObjectUtils.m27083a((Collection) b)) {
                        SearchFinallyResultFragment.m7071i(SearchFinallyResultFragment.this);
                    }
                } else {
                    SearchFinallyResultFragment.m7070j(SearchFinallyResultFragment.this);
                    SearchFinallyResultFragment.this.f28519k.addAll(null);
                    ToastUtils.m26589b(result.getMessage());
                }
                if (SearchFinallyResultFragment.this.refreshLayout != null) {
                    SearchFinallyResultFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }
}
