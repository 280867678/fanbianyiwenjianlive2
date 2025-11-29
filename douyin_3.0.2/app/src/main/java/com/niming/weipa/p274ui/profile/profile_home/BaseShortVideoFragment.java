package com.niming.weipa.p274ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.profile.p281a.ShortVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment */
/* loaded from: classes2.dex */
public abstract class BaseShortVideoFragment extends AbstractC4808a {

    /* renamed from: k */
    protected BaseEmptyAdapter f28310k;

    /* renamed from: l */
    protected String f28311l;
    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    public XRefreshLayout refreshLayout;

    /* renamed from: a */
    protected abstract void mo7219a(int i, int i2, int i3);

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: s */
    protected abstract void mo7215s();

    /* renamed from: v */
    protected BaseEmptyAdapter<VideoInfo2> m7327v() {
        return null;
    }

    /* renamed from: a */
    static /* synthetic */ int m7331a(BaseShortVideoFragment baseShortVideoFragment) {
        int i = baseShortVideoFragment.f26886h;
        baseShortVideoFragment.f26886h = i + 1;
        return i;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28311l = arguments.getString("targetId");
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        setStatusLoading(this.refreshLayout);
        m7328u();
        m7329t();
        mo7215s();
    }

    /* renamed from: t */
    private void m7329t() {
        if (m7327v() == null) {
            this.f28310k = new ShortVideoAdapter(this.f26512c);
        } else {
            this.f28310k = m7327v();
        }
        this.f28310k.setOnItemClickListener(new BaseAdapter.AbstractC4722a() { // from class: com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment.1
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
            /* renamed from: a */
            public void mo6642a(int i, int i2, int i3) {
                BaseShortVideoFragment.this.mo7219a(i, i2, i3);
            }
        });
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(9.0f));
        cVar.m6141a(true);
        cVar.m6140b(true);
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.recyclerView.m32970a(cVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f26512c, 2));
        this.recyclerView.setAdapter(this.f28310k);
    }

    /* renamed from: u */
    private void m7328u() {
        this.refreshLayout.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                BaseShortVideoFragment.this.f26886h = 1;
                BaseShortVideoFragment.this.mo7215s();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                BaseShortVideoFragment.m7331a(BaseShortVideoFragment.this);
                BaseShortVideoFragment.this.mo7215s();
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
    public void mo7332a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(11)) {
            this.f26886h = 1;
            mo7215s();
        }
    }

    /* renamed from: w */
    public void m7326w() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.getRecycledViewPool().m32715a();
        }
    }
}
