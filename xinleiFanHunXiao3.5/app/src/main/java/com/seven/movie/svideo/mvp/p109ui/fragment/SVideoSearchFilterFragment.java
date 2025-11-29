package com.seven.movie.svideo.mvp.p109ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.commondata.entity.req.SearchInfoq;
import com.seven.movie.commonres.widget.filter.FilterLabelAdapter;
import com.seven.movie.commonres.widget.filter.FilterLabelView;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.player.mvp.uitls.AnimationUtil;
import com.seven.movie.svideo.C5614R;
import com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract;
import com.seven.movie.svideo.mvp.presenter.SVideoSearchFilterPresenter;
import com.seven.movie.svideo.p108di.component.DaggerSVideoSearchFilterComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Route(path = RouterHub.SVIDEO_SEARCH_FILTER_FRAGMENT)
/* renamed from: com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchFilterFragment */
/* loaded from: classes4.dex */
public class SVideoSearchFilterFragment extends HLWBasePageFragment<SVideoSearchFilterPresenter> implements SVideoSearchFilterContract.View {
    FilterLabelView flvSvFilter;
    @BindView(2131427775)
    LinearLayout mLlFilter;
    SearchInfoq mSearchInfoq;
    @BindView(2131428243)
    TextView mTvFilter;
    private Map<Integer, String> map;
    private LinearLayout placeHolderView;
    private View vLine;
    View view = null;
    boolean visible = false;
    int distance = 0;
    boolean isHeaderRefresh = false;

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useLoadingView() {
        return false;
    }

    public static SVideoSearchFilterFragment newInstance() {
        SVideoSearchFilterFragment sVideoSearchFilterFragment = new SVideoSearchFilterFragment();
        sVideoSearchFilterFragment.setArguments(new Bundle());
        return sVideoSearchFilterFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSVideoSearchFilterComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5614R.C5621layout.fragment_svideo_search_filter, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("短片");
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initLoadingStatusViewIfNeed(findViewById(C5614R.C5619id.view_loading));
        initHeadView();
        initPlaceHolder();
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 2) { // from class: com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchFilterFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
    }

    public void initHeadView() {
        this.view = LayoutInflater.from(getActivity()).inflate(C5614R.C5621layout.include_filter_header, (ViewGroup) null, false);
        this.vLine = this.view.findViewById(C5614R.C5619id.v_line);
        this.vLine.setVisibility(4);
        this.flvSvFilter = (FilterLabelView) this.view.findViewById(C5614R.C5619id.flv_movie_filter);
        this.flvSvFilter.setOnTabClickListener(new FilterLabelAdapter.ClickListener() { // from class: com.seven.movie.svideo.mvp.ui.fragment.-$$Lambda$SVideoSearchFilterFragment$Fh-fDo5L3tDbc4OvRVpHHqtCFds
            @Override // com.seven.movie.commonres.widget.filter.FilterLabelAdapter.ClickListener
            public final void onItemCLickListener(int i, int i2, String str) {
                SVideoSearchFilterFragment.this.lambda$initHeadView$0$SVideoSearchFilterFragment(i, i2, str);
            }
        });
    }

    public /* synthetic */ void lambda$initHeadView$0$SVideoSearchFilterFragment(int i, int i2, String str) {
        setSearchSVedioInfo(i, i2, str);
        ((SVideoSearchFilterPresenter) this.mPresenter).loadFirstData();
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract.View
    public void refreshTabDataSuccess(List<List<String>> list) {
        this.view.setVisibility(0);
        this.flvSvFilter.setDataList(list);
        initMap(list);
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract.View
    public SearchInfoq getSearchInfoq() {
        if (this.mSearchInfoq == null) {
            this.mSearchInfoq = new SearchInfoq();
            this.mSearchInfoq.setType(2);
        }
        return this.mSearchInfoq;
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract.View
    public View getHeaderView() {
        return this.view;
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract.View
    public LinearLayout getPlaceHolderView() {
        return this.placeHolderView;
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.ptrRecyclerView.getRecyclerView().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.seven.movie.svideo.mvp.ui.fragment.SVideoSearchFilterFragment.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                try {
                    float height = ((HLWBasePageFragment) SVideoSearchFilterFragment.this).mAdapter.getHeaderLayout().getHeight();
                    SVideoSearchFilterFragment.this.distance += i2;
                    if (SVideoSearchFilterFragment.this.distance > height && !SVideoSearchFilterFragment.this.visible) {
                        SVideoSearchFilterFragment.this.visible = true;
                        SVideoSearchFilterFragment.this.mLlFilter.setVisibility(0);
                        AnimationUtil.setStartAlphaAnimation(SVideoSearchFilterFragment.this.mLlFilter);
                    } else if (SVideoSearchFilterFragment.this.distance < height && SVideoSearchFilterFragment.this.visible) {
                        SVideoSearchFilterFragment.this.visible = false;
                        SVideoSearchFilterFragment.this.mLlFilter.setVisibility(8);
                        AnimationUtil.setStopAlphaAnimation(SVideoSearchFilterFragment.this.mLlFilter);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.ptrRecyclerView.addOnScrollListener(PosterRecyclerViewScrollListener.getInstance());
    }

    public void setSearchSVedioInfo(int i, int i2, String str) {
        if (this.mSearchInfoq == null) {
            this.mSearchInfoq = new SearchInfoq();
            this.mSearchInfoq.setType(2);
        }
        int i3 = 1;
        if (i == 0) {
            SearchInfoq searchInfoq = this.mSearchInfoq;
            if (i2 == 0) {
                i3 = 2;
            }
            searchInfoq.setQueryType(i3);
        } else if (i != 1) {
            if (i == 2) {
                this.mSearchInfoq.setArea(i2);
            }
        } else if (i2 > 0) {
            this.mSearchInfoq.setTypeIdList(Arrays.asList(Integer.valueOf(((SVideoSearchFilterPresenter) this.mPresenter).getSearchType().get(i2).getId())));
        } else {
            this.mSearchInfoq.setTypeIdList(new ArrayList());
        }
        this.map.put(Integer.valueOf(i), str);
        this.mTvFilter.setText(getFilterValue());
    }

    public void initPlaceHolder() {
        this.placeHolderView = new LinearLayout(getActivity());
        this.placeHolderView.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) DeviceUtils.dpToPixel(getActivity(), 16.0f)));
    }

    public void initMap(List<List<String>> list) {
        this.map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            this.map.put(Integer.valueOf(i), list.get(i).get(0));
        }
        this.mTvFilter.setText(getFilterValue());
    }

    public String getFilterValue() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < this.map.size(); i++) {
            if (i != this.map.size() - 1) {
                stringBuffer.append(this.map.get(Integer.valueOf(i)));
                stringBuffer.append("/");
            } else {
                stringBuffer.append(this.map.get(Integer.valueOf(i)));
            }
        }
        return stringBuffer.toString();
    }

    @OnClick({2131428243})
    public void onClick(View view) {
        if (view.getId() == C5614R.C5619id.tv_filter) {
            this.ptrRecyclerView.getRecyclerView().scrollToPosition(0);
            this.distance = 0;
        }
    }

    @Override // com.seven.movie.svideo.mvp.contract.SVideoSearchFilterContract.View
    public void showTypeError(boolean z) {
        showErrorView();
        this.isHeaderRefresh = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment
    public void onLoadRetry() {
        super.onLoadRetry();
        if (this.isHeaderRefresh) {
            ((SVideoSearchFilterPresenter) this.mPresenter).getTypes();
        } else {
            ((SVideoSearchFilterPresenter) this.mPresenter).loadFirstData();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPagePause() {
        super.onPagePause();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        PlayerManager.getInstance().onRelease();
        PosterRecyclerViewScrollListener.getInstance().release();
    }
}
