package com.niming.weipa.p274ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.lili.dwalulu.R;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.profile.p281a.LongVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment */
/* loaded from: classes2.dex */
public abstract class BaseLongVideoFragment extends AbstractC4808a {

    /* renamed from: k */
    protected BaseEmptyAdapter f28298k;

    /* renamed from: l */
    protected String f28299l;
    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    public XRefreshLayout refreshLayout;

    /* renamed from: a */
    protected abstract void mo6939a(int i, int i2, int i3);

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: s */
    protected abstract void mo7047s();

    /* renamed from: t */
    protected BaseEmptyAdapter<VideoInfo2> mo6938t() {
        return null;
    }

    /* renamed from: a */
    static /* synthetic */ int m7344a(BaseLongVideoFragment baseLongVideoFragment) {
        int i = baseLongVideoFragment.f26886h;
        baseLongVideoFragment.f26886h = i + 1;
        return i;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28299l = arguments.getString("targetId");
        }
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        mo7346P_();
        m7342v();
        mo6937u();
    }

    /* renamed from: P_ */
    public void mo7346P_() {
        setStatusLoading(this.refreshLayout);
    }

    /* renamed from: v */
    private void m7342v() {
        this.refreshLayout.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment.1
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                BaseLongVideoFragment.this.f26886h = 1;
                BaseLongVideoFragment.this.mo7047s();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(@NonNull RefreshLayout jVar) {
                BaseLongVideoFragment.m7344a(BaseLongVideoFragment.this);
                BaseLongVideoFragment.this.mo7047s();
            }
        });
    }

    /* renamed from: u */
    protected void mo6937u() {
        if (mo6938t() == null) {
            this.f28298k = new LongVideoAdapter(this.f26512c);
        } else {
            this.f28298k = mo6938t();
        }
        this.f28298k.setOnItemClickListener(new BaseAdapter.AbstractC4722a() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment.3
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC4722a
            /* renamed from: a */
            public void mo6642a(int i, int i2, int i3) {
                BaseLongVideoFragment.this.mo6939a(i, i2, i3);
            }
        });
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(10.0f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        this.recyclerView.setPadding(SizeUtils.m26797a(10.0f), SizeUtils.m26797a(10.0f), SizeUtils.m26797a(10.0f), SizeUtils.m26797a(10.0f));
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.recyclerView.m32970a(cVar);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.f28298k);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
        mo7047s();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m7345a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(11)) {
            this.f26886h = 1;
            mo7047s();
        }
    }

    /* renamed from: x */
    public void m7341x() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.getRecycledViewPool().m32715a();
        }
    }
}
