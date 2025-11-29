package com.niming.weipa.p274ui.series;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.leochuan.CenterSnapHelper;
import com.leochuan.ScaleLayoutManager;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.SeriesType;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p274ui.series.p284a.SeriesAdapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.series.SeriesListFragment */
/* loaded from: classes2.dex */
public class SeriesListFragment extends AbstractC4808a {

    /* renamed from: j */
    private SeriesAdapter f28674j;

    /* renamed from: k */
    private SpaceViewItemLine f28675k;

    /* renamed from: l */
    private CenterSnapHelper f28676l;

    /* renamed from: m */
    private boolean f28677m;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.title_view)
    TitleView titleView;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_series;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: s */
    public static SeriesListFragment m6859s() {
        Bundle bundle = new Bundle();
        SeriesListFragment seriesListFragment = new SeriesListFragment();
        seriesListFragment.setArguments(bundle);
        return seriesListFragment;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        m9140a(this.titleView, "系列");
        this.titleView.m9359a();
        this.f28676l = new CenterSnapHelper();
        this.titleView.getRightText().setTextColor(Color.rgb(235, 217, 3));
        this.titleView.m9353a("切换布局", new View.OnClickListener() { // from class: com.niming.weipa.ui.series.SeriesListFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                SeriesListFragment seriesListFragment = SeriesListFragment.this;
                seriesListFragment.f28677m = !seriesListFragment.f28677m;
                SeriesListFragment.this.m6858t();
            }
        });
        this.f28675k = new SpaceViewItemLine(ConvertUtils.m26054a(18.0f));
        this.f28675k.m6141a(true);
        this.recyclerView.m32970a(this.f28675k);
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.series.SeriesListFragment.2
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(@NonNull RefreshLayout jVar) {
                SeriesListFragment.this.f26886h = 1;
                SeriesListFragment.this.m6857u();
            }
        });
        this.f28674j = new SeriesAdapter(this.f26512c);
        m6858t();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m6858t() {
        this.recyclerView.m32947b(this.f28675k);
        if (this.f28677m) {
            this.recyclerView.setLayoutManager(new ScaleLayoutManager(this.f26512c, ConvertUtils.m26054a(0.0f)) { // from class: com.niming.weipa.ui.series.SeriesListFragment.3
                @Override // com.leochuan.ViewPagerLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0811g
                /* renamed from: a */
                public RecyclerView.LayoutParams mo6856a() {
                    return new RecyclerView.LayoutParams(ScreenUtils.m26832a() - ConvertUtils.m26054a(120.0f), -2);
                }
            });
            this.recyclerView.setAdapter(this.f28674j);
            this.f28676l.mo11829a(this.recyclerView);
            return;
        }
        this.f28676l.mo11829a((RecyclerView) null);
        this.recyclerView.m32970a(this.f28675k);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f26512c, 2));
        this.recyclerView.setAdapter(this.f28674j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
        setStatusLoading(this.refreshLayout);
        m6857u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m6857u() {
        HttpHelper.m9008a().m8928j(new AbsHttpCallback() { // from class: com.niming.weipa.ui.series.SeriesListFragment.4
            @Override // com.niming.weipa.p272d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    List b = JSONUtil.m9778b(result.getResultStr("data"), SeriesType.class);
                    if (ObjectUtils.m27070b((Collection) b)) {
                        SeriesListFragment.this.setStatusComplete();
                        SeriesListFragment.this.f28674j.replaceAll(b);
                    } else {
                        SeriesListFragment.this.setStatusEmpty();
                    }
                } else {
                    SeriesListFragment.this.setStatusNetworkError();
                }
                if (SeriesListFragment.this.refreshLayout != null) {
                    SeriesListFragment.this.refreshLayout.mo5905q();
                    SeriesListFragment.this.refreshLayout.mo5907p();
                }
            }
        });
    }

    @Override // com.niming.framework.base.BaseFragment, com.smartcity.commonbase.widget.pagestatus.OnErrorClickListener
    public void onErrorClick(View view) {
        m6857u();
    }
}
