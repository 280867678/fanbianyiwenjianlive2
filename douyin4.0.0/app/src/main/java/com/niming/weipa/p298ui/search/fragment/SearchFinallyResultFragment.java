package com.niming.weipa.p298ui.search.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.search.p311a.FinallySearchAdapter;
import com.niming.weipa.p298ui.search.view.FinallySearchEmptyViewV2;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment */
/* loaded from: classes2.dex */
public class SearchFinallyResultFragment extends AbstractC5212a {

    /* renamed from: m */
    private static final int f31930m = 1;

    /* renamed from: n */
    private static final int f31931n = 2;

    /* renamed from: j */
    private String f31932j;

    /* renamed from: k */
    private FinallySearchAdapter f31933k;

    /* renamed from: l */
    private int f31934l = 2;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_search_finally_result;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: d */
    static /* synthetic */ int m7412d(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f29122h;
        searchFinallyResultFragment.f29122h = i + 1;
        return i;
    }

    /* renamed from: g */
    static /* synthetic */ int m7408g(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f29122h;
        searchFinallyResultFragment.f29122h = i - 1;
        return i;
    }

    /* renamed from: h */
    static /* synthetic */ int m7407h(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f29122h;
        searchFinallyResultFragment.f29122h = i - 1;
        return i;
    }

    /* renamed from: i */
    static /* synthetic */ int m7406i(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f29122h;
        searchFinallyResultFragment.f29122h = i - 1;
        return i;
    }

    /* renamed from: j */
    static /* synthetic */ int m7405j(SearchFinallyResultFragment searchFinallyResultFragment) {
        int i = searchFinallyResultFragment.f29122h;
        searchFinallyResultFragment.f29122h = i - 1;
        return i;
    }

    /* renamed from: r */
    public static SearchFinallyResultFragment m7404r() {
        Bundle bundle = new Bundle();
        SearchFinallyResultFragment searchFinallyResultFragment = new SearchFinallyResultFragment();
        searchFinallyResultFragment.setArguments(bundle);
        return searchFinallyResultFragment;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        this.f31933k = new FinallySearchAdapter(getContext());
        this.f31933k.m7437a(new FinallySearchAdapter.AbstractC6290a() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.1
            @Override // com.niming.weipa.p298ui.search.p311a.FinallySearchAdapter.AbstractC6290a
            /* renamed from: a */
            public void mo7401a(VideoInfo2 videoInfo2, int i) {
            }
        });
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(8.0f));
        fVar.m6066a(true);
        this.recyclerView.addItemDecoration(fVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f28719c, 3));
        this.recyclerView.setAdapter(this.f31933k);
        this.refreshLayout.mo5849b(new OnRefreshListener() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.2
            @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5809a_(RefreshLayout jVar) {
                SearchFinallyResultFragment.this.f29122h = 1;
                if (SearchFinallyResultFragment.this.f31934l == 2) {
                    SearchFinallyResultFragment searchFinallyResultFragment = SearchFinallyResultFragment.this;
                    searchFinallyResultFragment.m7413c(searchFinallyResultFragment.f31932j);
                    return;
                }
                SearchFinallyResultFragment.this.m7403s();
            }
        });
        this.refreshLayout.mo5851b(new AbstractC6691b() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.3
            @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
            /* renamed from: a */
            public void mo5810a(RefreshLayout jVar) {
                SearchFinallyResultFragment.m7412d(SearchFinallyResultFragment.this);
                if (SearchFinallyResultFragment.this.f31934l == 2) {
                    SearchFinallyResultFragment searchFinallyResultFragment = SearchFinallyResultFragment.this;
                    searchFinallyResultFragment.m7411d(searchFinallyResultFragment.f31932j);
                    return;
                }
                SearchFinallyResultFragment.this.m7402t();
            }
        });
    }

    /* renamed from: b */
    public void m7415b(String str) {
        this.f31932j = str;
        this.f31934l = 2;
        this.f29122h = 1;
        setStatusLoading(this.refreshLayout);
        m7413c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7413c(String str) {
        HttpHelper2.m11293a().m11249b(str, this.f29122h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.4
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                    if (ObjectUtils.m30695b((Collection) b)) {
                        SearchFinallyResultFragment.this.f31934l = 2;
                        SearchFinallyResultFragment.this.f31933k.removeHeaderView();
                        SearchFinallyResultFragment.this.f31933k.replaceAll(b);
                    } else {
                        SearchFinallyResultFragment.this.f31934l = 1;
                        SearchFinallyResultFragment.this.m7403s();
                    }
                } else {
                    SearchFinallyResultFragment.this.f31933k.replaceAll(null);
                    ToastUtils.m30046b(result.getMessage());
                }
                if (SearchFinallyResultFragment.this.refreshLayout != null) {
                    SearchFinallyResultFragment.this.refreshLayout.mo5826q();
                }
                SearchFinallyResultFragment.this.setStatusComplete();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m7411d(String str) {
        HttpHelper2.m11293a().m11249b(str, this.f29122h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.5
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                    SearchFinallyResultFragment.this.f31933k.addAll(b);
                    if (ObjectUtils.m30709a((Collection) b)) {
                        SearchFinallyResultFragment.m7408g(SearchFinallyResultFragment.this);
                    }
                } else {
                    SearchFinallyResultFragment.m7407h(SearchFinallyResultFragment.this);
                    SearchFinallyResultFragment.this.f31933k.addAll(null);
                    ToastUtils.m30046b(result.getMessage());
                }
                if (SearchFinallyResultFragment.this.refreshLayout != null) {
                    SearchFinallyResultFragment.this.refreshLayout.mo5828p();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m7403s() {
        HttpHelper2.m11293a().m11189j(new AbsHttpCallback() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.6
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                    if (ObjectUtils.m30695b((Collection) b)) {
                        SearchFinallyResultFragment.this.f31933k.removeHeaderView();
                        SearchFinallyResultFragment.this.f31933k.addHeaderView(new FinallySearchEmptyViewV2(SearchFinallyResultFragment.this.getContext()));
                        SearchFinallyResultFragment.this.f31933k.replaceAll(b);
                    }
                } else {
                    ToastUtils.m30046b(result.getMessage());
                }
                if (SearchFinallyResultFragment.this.refreshLayout != null) {
                    SearchFinallyResultFragment.this.refreshLayout.mo5826q();
                }
                SearchFinallyResultFragment.this.setStatusComplete();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m7402t() {
        HttpHelper2.m11293a().m11189j(new AbsHttpCallback() { // from class: com.niming.weipa.ui.search.fragment.SearchFinallyResultFragment.7
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m12168b(result.getData(), VideoInfo2.class);
                    SearchFinallyResultFragment.this.f31933k.addAll(b);
                    if (ObjectUtils.m30709a((Collection) b)) {
                        SearchFinallyResultFragment.m7406i(SearchFinallyResultFragment.this);
                    }
                } else {
                    SearchFinallyResultFragment.m7405j(SearchFinallyResultFragment.this);
                    SearchFinallyResultFragment.this.f31933k.addAll(null);
                    ToastUtils.m30046b(result.getMessage());
                }
                if (SearchFinallyResultFragment.this.refreshLayout != null) {
                    SearchFinallyResultFragment.this.refreshLayout.mo5828p();
                }
            }
        });
    }
}
