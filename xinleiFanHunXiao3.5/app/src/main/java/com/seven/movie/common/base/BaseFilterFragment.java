package com.seven.movie.common.base;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.C3954R;
import com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter;
import com.seven.movie.commonres.adapter.FilterTypeAdapter;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonres.recyclerview.decoration.RvDivider;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonres.widget.FilterClassificationNewView;
import com.seven.movie.commonres.widget.FilterClassificationView;
import com.seven.movie.commonres.widget.filter.FilterLabelAdapter;
import com.seven.movie.commonres.widget.filter.FilterLabelView;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class BaseFilterFragment<P extends IPresenter> extends HLWBaseFragment<P> implements MyRecyclerView.OnRefreshListener {
    public FilterLabelView flvAvFilter;
    private FilterClassificationNewView headClassificationNewView;
    private FilterClassificationView headClassificationView;
    private View header;
    public RecyclerView mClassificationRecyclerView;
    private FilterTypeAdapter mFilterTypeAdapter;
    private LinearLayout mLlFilter;
    public BaseLongVideoAdapter mMovieAdapter;
    private TextView mTvFilter;
    private Map<Integer, String> map;
    private RelativeLayout rlClassification;
    public MyRecyclerView rvList;
    private LinearLayout view;
    boolean visible = false;
    int distance = 0;

    public void setClassificationValue(List<SearchTypep> list) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: setSearchInfo */
    public abstract void lambda$initHeadView$2$BaseFilterFragment(int i, int i2, String str);

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mTvFilter = (TextView) findViewById(C3954R.C3959id.tv_filter);
        this.rvList = (MyRecyclerView) findViewById(C3954R.C3959id.recycler_new_view);
        this.rvList.setPageNum(12);
        this.mClassificationRecyclerView = (RecyclerView) findViewById(C3954R.C3959id.rv_classification);
        this.mLlFilter = (LinearLayout) findViewById(C3954R.C3959id.ll_filter);
        this.rlClassification = (RelativeLayout) findViewById(C3954R.C3959id.rl_classification);
        initHeadView();
        initClassificationView();
        initPlaceHolder();
        initFilterTypeRecyclerView();
        this.mLlFilter.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.common.base.-$$Lambda$BaseFilterFragment$4X3MHoPk03jgFH-U-jPV0t12rPg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseFilterFragment.this.lambda$initWidget$0$BaseFilterFragment(view);
            }
        });
        initRecyclerView();
    }

    public /* synthetic */ void lambda$initWidget$0$BaseFilterFragment(View view) {
        this.rvList.getListview().smoothScrollToPosition(0);
        this.rvList.getListview().scrollToPosition(0);
        this.distance = 0;
    }

    protected void initRecyclerView() {
        this.rvList.setLayoutManager(getLayoutManager());
        this.mMovieAdapter = new BaseLongVideoAdapter(4);
        this.rvList.setAdapter(this.mMovieAdapter);
        this.rvList.setHeaderAndEmpty(true);
        this.rvList.getListview().setHasFixedSize(true);
        this.rvList.setListener(this);
        this.rvList.setScrollMode(false);
        this.rvList.showBtnEmpty(false);
        this.rvList.getListview().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.seven.movie.common.base.BaseFilterFragment.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                try {
                    if (BaseFilterFragment.this.rvList.getHeadView() != null) {
                        float height = BaseFilterFragment.this.rvList.getHeadView().getHeight();
                        BaseFilterFragment.this.distance += i2;
                        if (BaseFilterFragment.this.distance > height && !BaseFilterFragment.this.visible) {
                            BaseFilterFragment.this.visible = true;
                            BaseFilterFragment.this.mLlFilter.setVisibility(0);
                            AnimationUtil.setStartAlphaAnimation(BaseFilterFragment.this.mLlFilter);
                        } else if (BaseFilterFragment.this.distance < height && BaseFilterFragment.this.visible) {
                            BaseFilterFragment.this.visible = false;
                            BaseFilterFragment.this.mLlFilter.setVisibility(8);
                            AnimationUtil.setStopAlphaAnimation(BaseFilterFragment.this.mLlFilter);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void addAvHeadHeader() {
        this.rvList.addHeader(this.header);
        this.rvList.addHeader(this.headClassificationNewView);
        this.rvList.addHeader(this.view);
    }

    public void addSVideoHeader() {
        this.rvList.addHeader(this.header);
        this.rvList.addHeader(this.headClassificationNewView);
        this.rvList.addHeader(this.view);
    }

    public RecyclerView.LayoutManager getLayoutManager() {
        return new LinearLayoutManager(getActivity());
    }

    public void initFilterTypeRecyclerView() {
        this.mClassificationRecyclerView.setLayoutManager(provideLayoutManager());
        this.mFilterTypeAdapter = new FilterTypeAdapter();
        this.mClassificationRecyclerView.addItemDecoration(new RvDivider.Builder(getContext()).color(0).widthDp(10.0f).type(RvDivider.DividerType.TYPE_WITH_START_END).build());
        this.mClassificationRecyclerView.setAdapter(this.mFilterTypeAdapter);
        this.mFilterTypeAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.common.base.-$$Lambda$BaseFilterFragment$tSy6pm3W30Su1HDYcCSyps3kNBg
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseFilterFragment.this.lambda$initFilterTypeRecyclerView$1$BaseFilterFragment(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initFilterTypeRecyclerView$1$BaseFilterFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.rvList.getListview().smoothScrollToPosition(0);
        this.rvList.getListview().scrollToPosition(0);
        this.distance = 0;
    }

    public void initHeadView() {
        this.header = LayoutInflater.from(getActivity()).inflate(C3954R.C3961layout.include_filter_header, (ViewGroup) null, false);
        this.flvAvFilter = (FilterLabelView) this.header.findViewById(C3954R.C3959id.flv_movie_filter);
        this.flvAvFilter.setOnTabClickListener(new FilterLabelAdapter.ClickListener() { // from class: com.seven.movie.common.base.-$$Lambda$BaseFilterFragment$2rulTbDspcrCwGbQuHE3bJ6lbeM
            @Override // com.seven.movie.commonres.widget.filter.FilterLabelAdapter.ClickListener
            public final void onItemCLickListener(int i, int i2, String str) {
                BaseFilterFragment.this.lambda$initHeadView$2$BaseFilterFragment(i, i2, str);
            }
        });
    }

    public void initPlaceHolder() {
        this.view = new LinearLayout(getActivity());
        this.view.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) DeviceUtils.dpToPixel(getActivity(), 8.0f)));
    }

    public void initClassificationView() {
        this.headClassificationNewView = new FilterClassificationNewView(getActivity());
        this.headClassificationNewView.setVisibility(8);
        this.headClassificationNewView.setSelectListener(new FilterClassificationNewView.SelectTypeListener() { // from class: com.seven.movie.common.base.-$$Lambda$BaseFilterFragment$AxNijFfX89CT24h5Xj7ubLjl0nc
            @Override // com.seven.movie.commonres.widget.FilterClassificationNewView.SelectTypeListener
            public final void onChangeSearchType(SearchTypep searchTypep, int i) {
                BaseFilterFragment.this.lambda$initClassificationView$3$BaseFilterFragment(searchTypep, i);
            }
        });
    }

    public /* synthetic */ void lambda$initClassificationView$3$BaseFilterFragment(SearchTypep searchTypep, int i) {
        if (this.headClassificationNewView.getSelectData() == null || this.headClassificationNewView.getSelectData().size() <= 0) {
            this.rlClassification.setVisibility(8);
        } else {
            this.rlClassification.setVisibility(0);
            this.mFilterTypeAdapter.setNewData(this.headClassificationNewView.getSelectData());
        }
        setClassificationValue(this.headClassificationNewView.getSelectData());
    }

    public void setClassificationDatas(List<SearchTypep> list) {
        this.headClassificationNewView.setVisibility(0);
        this.headClassificationNewView.setData(list);
    }

    public void refreshTabDataSuccess(List<List<String>> list) {
        this.header.setVisibility(0);
        this.flvAvFilter.setDataList(list);
        initMap(list);
    }

    public void initMap(List<List<String>> list) {
        this.map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            this.map.put(Integer.valueOf(i), list.get(i).get(0));
        }
        this.mTvFilter.setText(FilterUtils.getFilterValue(this.map));
    }

    public void setFilterText() {
        this.mTvFilter.setText(StringUtils.emptyString(FilterUtils.getFilterValue(this.map)));
    }

    public void setFilterInfo(int i, String str) {
        this.map.put(Integer.valueOf(i), str);
        setFilterText();
    }

    public RecyclerView.LayoutManager provideLayoutManager() {
        return new LinearLayoutManager(getActivity(), 0, false) { // from class: com.seven.movie.common.base.BaseFilterFragment.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
    }
}
