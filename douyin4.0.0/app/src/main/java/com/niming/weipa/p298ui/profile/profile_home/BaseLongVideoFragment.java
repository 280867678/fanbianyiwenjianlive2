package com.niming.weipa.p298ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.profile.adapter.LongVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment */
/* loaded from: classes2.dex */
public abstract class BaseLongVideoFragment extends AbstractC5212a {

    /* renamed from: k */
    protected BaseEmptyAdapter f31412k;

    /* renamed from: l */
    protected String f31413l;
    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    public XRefreshLayout refreshLayout;

    /* renamed from: a */
    protected abstract void mo7227a(int i, int i2, int i3);

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: s */
    protected abstract void mo7385s();

    /* renamed from: u */
    protected BaseEmptyAdapter<VideoInfo2> mo7226u() {
        return null;
    }

    /* renamed from: a */
    static /* synthetic */ int m8176a(BaseLongVideoFragment baseLongVideoFragment) {
        int i = baseLongVideoFragment.f29122h;
        baseLongVideoFragment.f29122h = i + 1;
        return i;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f31413l = arguments.getString("targetId");
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        mo8174r();
        mo7225v();
        mo8177P_();
        mo7385s();
    }

    /* renamed from: P_ */
    public void mo8177P_() {
        setStatusLoading(this.refreshLayout);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public void mo8174r() {
        this.refreshLayout.mo5849b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment.1
            @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5809a_(@NonNull RefreshLayout jVar) {
                BaseLongVideoFragment.this.f29122h = 1;
                BaseLongVideoFragment.this.mo7385s();
            }
        });
        this.refreshLayout.mo5851b(new AbstractC6691b() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment.2
            @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
            /* renamed from: a */
            public void mo5810a(@NonNull RefreshLayout jVar) {
                BaseLongVideoFragment.m8176a(BaseLongVideoFragment.this);
                BaseLongVideoFragment.this.mo7385s();
            }
        });
    }

    /* renamed from: v */
    protected void mo7225v() {
        if (mo7226u() == null) {
            this.f31412k = new LongVideoAdapter(this.f28719c);
        } else {
            this.f31412k = mo7226u();
        }
        this.f31412k.setOnItemClickListener(new BaseAdapter.AbstractC5107a() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment.3
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
            /* renamed from: a */
            public void mo6818a(int i, int i2, int i3) {
                BaseLongVideoFragment.this.mo7227a(i, i2, i3);
            }
        });
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        this.recyclerView.setPadding(SizeUtils.m30309a(10.0f), SizeUtils.m30309a(10.0f), SizeUtils.m30309a(10.0f), SizeUtils.m30309a(10.0f));
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.recyclerView.addItemDecoration(fVar);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.recyclerView.setAdapter(this.f31412k);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo7246f() {
        super.mo7246f();
    }

    /* renamed from: y */
    public void m8173y() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.getRecycledViewPool().m36711a();
        }
    }
}
