package com.niming.weipa.p274ui.series;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.google.android.material.appbar.AppBarLayout;
import com.lili.dwalulu.R;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.framework.p267a.XStatusBarHelper;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.base.AbstractC4808a;
import com.niming.weipa.model.SeriesType;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper;
import com.niming.weipa.p274ui.series.p284a.SeriesDetailV2Adapter;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;
import com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p289b.OnRefreshListener;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.series.SeriesDetailFragment */
/* loaded from: classes2.dex */
public class SeriesDetailFragment extends AbstractC4808a {
    @BindView(R.id.app_bar)
    AppBarLayout appBar;
    @BindView(R.id.iv_cover)
    ImageView ivCover;

    /* renamed from: j */
    private SeriesDetailV2Adapter f28663j;

    /* renamed from: k */
    private SeriesType f28664k;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.refresh_layout)
    XRefreshLayout refreshLayout;
    @BindView(R.id.toolbar)
    Toolbar toolbar;
    @BindView(R.id.tv_desc)
    TextView tvDesc;
    @BindView(R.id.tv_name)
    TextView tvName;
    @BindView(R.id.tv_title)
    TextView tvTitle;

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6860i() {
        return R.layout.fragment_series_detail;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: e */
    static /* synthetic */ int m6874e(SeriesDetailFragment seriesDetailFragment) {
        int i = seriesDetailFragment.f26886h;
        seriesDetailFragment.f26886h = i + 1;
        return i;
    }

    /* renamed from: h */
    static /* synthetic */ int m6870h(SeriesDetailFragment seriesDetailFragment) {
        int i = seriesDetailFragment.f26886h;
        seriesDetailFragment.f26886h = i - 1;
        return i;
    }

    /* renamed from: a */
    public static SeriesDetailFragment m6880a(SeriesType seriesType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("seriesType", seriesType);
        SeriesDetailFragment seriesDetailFragment = new SeriesDetailFragment();
        seriesDetailFragment.setArguments(bundle);
        return seriesDetailFragment;
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: h */
    public void mo6871h() {
        super.mo6871h();
        this.f28664k = (SeriesType) getArguments().getSerializable("seriesType");
    }

    @Override // com.niming.weipa.base.AbstractC4808a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6868a(View view) {
        super.mo6868a(view);
        XStatusBarHelper.m9750b(this.f26512c, this.toolbar);
        m9133o();
        this.appBar.m15491a(new AppBarLayout.AbstractC3857b() { // from class: com.niming.weipa.ui.series.SeriesDetailFragment.1
            @Override // com.google.android.material.appbar.AppBarLayout.AbstractC3857b, com.google.android.material.appbar.AppBarLayout.AbstractC3856a
            /* renamed from: a */
            public void mo5879a(AppBarLayout appBarLayout, int i) {
                if (i > (-SeriesDetailFragment.this.appBar.getHeight()) / 2) {
                    SeriesDetailFragment.this.tvTitle.setText(" ");
                    SeriesDetailFragment.this.toolbar.setBackgroundColor(ContextCompat.m35928c(SeriesDetailFragment.this.f26512c, 17170445));
                } else if (ObjectUtils.m27072b(SeriesDetailFragment.this.f28664k)) {
                    SeriesDetailFragment.this.tvTitle.setText(SeriesDetailFragment.this.f28664k.getViewKeyTitle());
                    SeriesDetailFragment.this.toolbar.setBackgroundColor(ContextCompat.m35928c(SeriesDetailFragment.this.f26512c, R.color.main_color));
                }
            }
        });
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(8.0f));
        cVar.m6141a(true);
        this.recyclerView.m32970a(cVar);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.f26512c, 3));
        this.f28663j = new SeriesDetailV2Adapter(this.f26512c);
        this.f28663j.m6850a(new SeriesDetailV2Adapter.AbstractC5367a() { // from class: com.niming.weipa.ui.series.SeriesDetailFragment.2
            @Override // com.niming.weipa.p274ui.series.p284a.SeriesDetailV2Adapter.AbstractC5367a
            /* renamed from: a */
            public void mo6848a(VideoInfo2 videoInfo2, int i) {
            }
        });
        this.recyclerView.setAdapter(this.f28663j);
        if (ObjectUtils.m27072b(this.f28664k)) {
            ImageLoaderUtils.m9148c(this.f26512c, this.f28664k.getCover(), this.ivCover);
            this.tvName.setText(this.f28664k.getViewKeyTitle());
            this.tvDesc.setText(this.f28664k.getIntro());
        }
        this.refreshLayout.mo5928b(new OnRefreshListener() { // from class: com.niming.weipa.ui.series.SeriesDetailFragment.3
            @Override // com.scwang.smartrefresh.layout.p289b.OnRefreshListener
            /* renamed from: a_ */
            public void mo5888a_(RefreshLayout jVar) {
                SeriesDetailFragment.this.f26886h = 1;
                SeriesDetailFragment.this.m6869s();
            }
        });
        this.refreshLayout.mo5930b(new OnLoadMoreListener() { // from class: com.niming.weipa.ui.series.SeriesDetailFragment.4
            @Override // com.scwang.smartrefresh.layout.p289b.OnLoadMoreListener
            /* renamed from: a */
            public void mo5889a(RefreshLayout jVar) {
                SeriesDetailFragment.m6874e(SeriesDetailFragment.this);
                SeriesDetailFragment.this.m6869s();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseFragment
    /* renamed from: f */
    public void mo6861f() {
        super.mo6861f();
        setStatusLoading(this.refreshLayout);
        m6869s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m6869s() {
        if (!ObjectUtils.m27085a(this.f28664k)) {
            HttpHelper.m9008a().m8961c(this.f28664k.getId(), this.f26886h, new AbsHttpCallback() { // from class: com.niming.weipa.ui.series.SeriesDetailFragment.5
                @Override // com.niming.weipa.p272d.AbsHttpCallback
                protected void onSuccess(Result result) {
                    if (result.isOk()) {
                        List b = JSONUtil.m9778b(result.getResultStr("data"), VideoInfo2.class);
                        if (!ObjectUtils.m27070b((Collection) b)) {
                            SeriesDetailFragment.m6870h(SeriesDetailFragment.this);
                        } else if (SeriesDetailFragment.this.f26886h == 1) {
                            SeriesDetailFragment.this.f28663j.replaceAll(b);
                        } else {
                            SeriesDetailFragment.this.f28663j.addAll(b);
                        }
                    }
                    if (SeriesDetailFragment.this.refreshLayout != null) {
                        SeriesDetailFragment.this.refreshLayout.mo5905q();
                        SeriesDetailFragment.this.refreshLayout.mo5907p();
                    }
                    SeriesDetailFragment.this.setStatusComplete();
                }
            });
        }
    }

    @OnClick({R.id.iv_return})
    public void onViewClicked() {
        this.f26512c.finish();
    }
}
