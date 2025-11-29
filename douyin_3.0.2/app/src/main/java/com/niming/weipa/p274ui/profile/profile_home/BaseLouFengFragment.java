package com.niming.weipa.p274ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.p274ui.focus_on.adapter.FloorListAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment */
/* loaded from: classes2.dex */
public abstract class BaseLouFengFragment extends AbstractC4808a {

    /* renamed from: k */
    protected FloorListAdapter f28304k;

    /* renamed from: l */
    protected String f28305l;
    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    public XRefreshLayout refreshLayout;

    /* renamed from: a */
    protected abstract void mo7340a(int i, int i2, int i3);

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: s */
    protected abstract void mo7336s();

    /* renamed from: a */
    static /* synthetic */ int m7338a(BaseLouFengFragment baseLouFengFragment) {
        int i = baseLouFengFragment.f26886h;
        baseLouFengFragment.f26886h = i + 1;
        return i;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28305l = arguments.getString("targetId");
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        setStatusLoading(this.refreshLayout);
        m7333v();
        m7335t();
        mo7336s();
    }

    /* renamed from: t */
    private void m7335t() {
        this.f28304k = new FloorListAdapter(this.f26512c);
        this.f28304k.setOnItemClickListener(new BaseAdapter.AbstractC4722a() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment.1
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
            /* renamed from: a */
            public void mo6642a(int i, int i2, int i3) {
                BaseLouFengFragment.this.mo7340a(i, i2, i3);
            }
        });
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(10.0f));
        cVar.m6141a(true);
        cVar.m6140b(true);
        this.recyclerView.m32970a(cVar);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.f26512c));
        this.recyclerView.setAdapter(this.f28304k);
    }

    /* renamed from: v */
    private void m7333v() {
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                BaseLouFengFragment.this.f26886h = 1;
                BaseLouFengFragment.this.mo7336s();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                BaseLouFengFragment.m7338a(BaseLouFengFragment.this);
                BaseLouFengFragment.this.mo7336s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7339a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(11)) {
            this.f26886h = 1;
            mo7336s();
        }
    }

    /* renamed from: u */
    public void m7334u() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.getRecycledViewPool().m32715a();
        }
    }
}
