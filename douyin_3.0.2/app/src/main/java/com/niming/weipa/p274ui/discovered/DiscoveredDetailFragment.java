package com.niming.weipa.p274ui.discovered;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.discovered.model.DiscoverRecommendModel;
import com.niming.weipa.p274ui.discovered.p275a.DiscoveredDetailAdapter;
import com.niming.weipa.p274ui.hot_video.activity.VideoListActivity;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailFragment */
/* loaded from: classes2.dex */
public class DiscoveredDetailFragment extends AbstractC4808a {

    /* renamed from: j */
    private DiscoveredDetailAdapter f27121j;

    /* renamed from: k */
    private DiscoverRecommendModel.DataBean f27122k;

    /* renamed from: l */
    private int f27123l = 0;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_discovered_detail_list;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: i */
    static /* synthetic */ int m8739i(DiscoveredDetailFragment discoveredDetailFragment) {
        int i = discoveredDetailFragment.f26886h;
        discoveredDetailFragment.f26886h = i + 1;
        return i;
    }

    /* renamed from: k */
    static /* synthetic */ int m8737k(DiscoveredDetailFragment discoveredDetailFragment) {
        int i = discoveredDetailFragment.f26886h;
        discoveredDetailFragment.f26886h = i - 1;
        return i;
    }

    /* renamed from: a */
    public static DiscoveredDetailFragment m8749a(int i, DiscoverRecommendModel.DataBean dataBean) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putSerializable("discovereditem", dataBean);
        DiscoveredDetailFragment discoveredDetailFragment = new DiscoveredDetailFragment();
        discoveredDetailFragment.setArguments(bundle);
        return discoveredDetailFragment;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        this.f27123l = getArguments().getInt("type");
        this.f27122k = (DiscoverRecommendModel.DataBean) getArguments().getSerializable("discovereditem");
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(4.0f));
        cVar.m6141a(true);
        this.recyclerView.m32970a(cVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f26512c, 2));
        this.f27121j = new DiscoveredDetailAdapter(this.f26512c);
        this.f27121j.m8698a(new DiscoveredDetailAdapter.AbstractC4884a() { // from class: com.niming.weipa.ui.discovered.DiscoveredDetailFragment.1
            @Override // com.niming.weipa.p274ui.discovered.p275a.DiscoveredDetailAdapter.AbstractC4884a
            /* renamed from: a */
            public void mo8697a(VideoInfo2 videoInfo2, int i) {
                if (DiscoveredDetailFragment.this.f27123l == 0) {
                    VideoListActivity.m8044a(DiscoveredDetailFragment.this.f26512c, (ArrayList) DiscoveredDetailFragment.this.f27121j.getData(), i, DiscoveredDetailFragment.this.f26886h, DiscoveredDetailFragment.this.f27122k.getKey_id(), 2);
                } else {
                    VideoListActivity.m8044a(DiscoveredDetailFragment.this.f26512c, (ArrayList) DiscoveredDetailFragment.this.f27121j.getData(), i, DiscoveredDetailFragment.this.f26886h, DiscoveredDetailFragment.this.f27122k.getKey_id(), 1);
                }
            }
        });
        this.recyclerView.setAdapter(this.f27121j);
        setStatusLoading(this.refreshLayout);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.discovered.DiscoveredDetailFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                DiscoveredDetailFragment.this.f26886h = 1;
                DiscoveredDetailFragment.this.m8736s();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.discovered.DiscoveredDetailFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                DiscoveredDetailFragment.m8739i(DiscoveredDetailFragment.this);
                DiscoveredDetailFragment.this.m8736s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
        m8736s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m8736s() {
        AbsHttpCallback aVar = new AbsHttpCallback() { // from class: com.niming.weipa.ui.discovered.DiscoveredDetailFragment.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getData(), VideoInfo2.class);
                    if (DiscoveredDetailFragment.this.f26886h == 1) {
                        DiscoveredDetailFragment.this.f27121j.replaceAll(b);
                    } else {
                        DiscoveredDetailFragment.this.f27121j.addAll(b);
                        if (ObjectUtils.m27083a((Collection) b)) {
                            DiscoveredDetailFragment.m8737k(DiscoveredDetailFragment.this);
                        }
                    }
                }
                if (DiscoveredDetailFragment.this.refreshLayout != null) {
                    DiscoveredDetailFragment.this.refreshLayout.mo5905q();
                    DiscoveredDetailFragment.this.refreshLayout.mo5907p();
                }
                DiscoveredDetailFragment.this.setStatusComplete();
            }
        };
        if (this.f27123l == 0) {
            m8750a(this.f26886h, this.f27122k.getKey_id(), aVar);
        }
    }

    /* renamed from: a */
    private void m8750a(int i, int i2, AbsHttpCallback aVar) {
        HttpHelper2.m8877a().m8876a(i, i2, aVar);
    }
}
