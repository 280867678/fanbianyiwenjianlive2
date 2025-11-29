package com.niming.weipa.p298ui.profile.profile_home;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.profile.adapter.ShortVideoAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment */
/* loaded from: classes2.dex */
public abstract class BaseShortVideoFragment extends AbstractC5212a {

    /* renamed from: k */
    protected BaseEmptyAdapter f31424k;

    /* renamed from: l */
    protected String f31425l;
    @BindView(R.id.recycler_view)
    public RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    public XRefreshLayout refreshLayout;

    /* renamed from: a */
    protected abstract void mo8018a(int i, int i2, int i3);

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_only_recycleview;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: s */
    protected abstract void mo8014s();

    /* renamed from: v */
    protected BaseEmptyAdapter<VideoInfo2> m8159v() {
        return null;
    }

    /* renamed from: a */
    static /* synthetic */ int m8163a(BaseShortVideoFragment baseShortVideoFragment) {
        int i = baseShortVideoFragment.f29122h;
        baseShortVideoFragment.f29122h = i + 1;
        return i;
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo7810h() {
        super.mo7810h();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f31425l = arguments.getString("targetId");
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(View view) {
        super.mo6934a(view);
        setStatusLoading(this.refreshLayout);
        mo8161r();
        m8160t();
        mo8014s();
    }

    /* renamed from: t */
    private void m8160t() {
        if (m8159v() == null) {
            this.f31424k = new ShortVideoAdapter(this.f28719c);
        } else {
            this.f31424k = m8159v();
        }
        this.f31424k.setOnItemClickListener(new BaseAdapter.AbstractC5107a() { // from class: com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment.1
            @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
            /* renamed from: a */
            public void mo6818a(int i, int i2, int i3) {
                BaseShortVideoFragment.this.mo8018a(i, i2, i3);
            }
        });
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(9.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        this.recyclerView.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.recyclerView.addItemDecoration(fVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f28719c, 2));
        this.recyclerView.setAdapter(this.f31424k);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public void mo8161r() {
        this.refreshLayout.setBackgroundColor(getResources().getColor(R.color.main_color));
        this.refreshLayout.mo5849b(new OnRefreshListener() { // from class: com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment.2
            @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5809a_(@NonNull RefreshLayout jVar) {
                BaseShortVideoFragment.this.f29122h = 1;
                BaseShortVideoFragment.this.mo8014s();
            }
        });
        this.refreshLayout.mo5851b(new AbstractC6691b() { // from class: com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment.3
            @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
            /* renamed from: a */
            public void mo5810a(@NonNull RefreshLayout jVar) {
                BaseShortVideoFragment.m8163a(BaseShortVideoFragment.this);
                BaseShortVideoFragment.this.mo8014s();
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
    public void mo8164a(RefreshEvent refreshEvent) {
        if (refreshEvent.isCode(11)) {
            this.f29122h = 1;
            mo8014s();
        }
    }

    /* renamed from: w */
    public void m8158w() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.getRecycledViewPool().m36711a();
        }
    }
}
