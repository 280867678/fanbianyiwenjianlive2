package com.niming.weipa.p298ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.p298ui.focus_on.adapter.FloorListAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment */
/* loaded from: classes2.dex */
public abstract class BaseLouFengFragment extends AbstractC5212a {

    /* renamed from: k */
    protected FloorListAdapter f31418k;

    /* renamed from: l */
    protected String f31419l;
    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    public XRefreshLayout refreshLayout;

    /* renamed from: a */
    protected abstract void mo8172a(int i, int i2, int i3);

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: r */
    protected abstract void mo8168r();

    /* renamed from: a */
    static /* synthetic */ int m8170a(BaseLouFengFragment baseLouFengFragment) {
        int i = baseLouFengFragment.f29122h;
        baseLouFengFragment.f29122h = i + 1;
        return i;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f31419l = arguments.getString("targetId");
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        setStatusLoading(this.refreshLayout);
        m8165u();
        m8167s();
        mo8168r();
    }

    /* renamed from: s */
    private void m8167s() {
        this.f31418k = new FloorListAdapter(this.f28719c);
        this.f31418k.setOnItemClickListener(new BaseAdapter.AbstractC5107a() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment.1
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
            /* renamed from: a */
            public void mo6818a(int i, int i2, int i3) {
                BaseLouFengFragment.this.mo8172a(i, i2, i3);
            }
        });
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        this.recyclerView.addItemDecoration(fVar);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.f28719c));
        this.recyclerView.setAdapter(this.f31418k);
    }

    /* renamed from: u */
    private void m8165u() {
        this.refreshLayout.mo5849b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment.2
            @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5809a_(@NonNull RefreshLayout jVar) {
                BaseLouFengFragment.this.f29122h = 1;
                BaseLouFengFragment.this.mo8168r();
            }
        });
        this.refreshLayout.mo5851b(new AbstractC6691b() { // from class: com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment.3
            @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
            /* renamed from: a */
            public void mo5810a(@NonNull RefreshLayout jVar) {
                BaseLouFengFragment.m8170a(BaseLouFengFragment.this);
                BaseLouFengFragment.this.mo8168r();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo7246f() {
        super.mo7246f();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public void m8171a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(11)) {
            this.f29122h = 1;
            mo8168r();
        }
    }

    /* renamed from: t */
    public void m8166t() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.getRecycledViewPool().m36711a();
        }
    }
}
