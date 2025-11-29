package com.seven.movie.common.base;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.R;
import com.seven.movie.common.mvp.model.adapter.BaseLongVideoAdapter;
import com.seven.movie.commonres.adapter.FilterTypeAdapter;
import com.seven.movie.commonres.recyclerview.MyRecyclerView;
import com.seven.movie.commonres.recyclerview.MyRecyclerView.OnRefreshListener;
import com.seven.movie.commonres.recyclerview.decoration.RvDivider.Builder;
import com.seven.movie.commonres.recyclerview.decoration.RvDivider.DividerType;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonres.utils.FilterUtils;
import com.seven.movie.commonres.widget.FilterClassificationNewView;
import com.seven.movie.commonres.widget.FilterClassificationView;
import com.seven.movie.commonres.widget.filter.FilterLabelView;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BaseFilterFragment<P extends IPresenter> extends HLWBaseFragment<P> implements OnRefreshListener {
    int distance = 0;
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

    public void setClassificationValue(List<SearchTypep> list) {
    }

    protected abstract void setSearchInfo(int i, int i2, String str);

    public void initWidget() {
        super.initWidget();
        this.mTvFilter = (TextView) findViewById(R.id.tv_filter);
        this.rvList = (MyRecyclerView) findViewById(R.id.recycler_new_view);
        this.rvList.setPageNum(12);
        this.mClassificationRecyclerView = (RecyclerView) findViewById(R.id.rv_classification);
        this.mLlFilter = (LinearLayout) findViewById(R.id.ll_filter);
        this.rlClassification = (RelativeLayout) findViewById(R.id.rl_classification);
        initHeadView();
        initClassificationView();
        initPlaceHolder();
        initFilterTypeRecyclerView();
        this.mLlFilter.setOnClickListener(new -$$Lambda$BaseFilterFragment$4X3MHoPk03jgFH-U-jPV0t12rPg(this));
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
        this.rvList.getListview().addOnScrollListener(new OnScrollListener() {
            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                try {
                    if (BaseFilterFragment.this.rvList.getHeadView() != null) {
                        recyclerView = (float) BaseFilterFragment.this.rvList.getHeadView().getHeight();
                        i = BaseFilterFragment.this;
                        i.distance += i2;
                        if (((float) BaseFilterFragment.this.distance) <= recyclerView || BaseFilterFragment.this.visible != 0) {
                            if (((float) BaseFilterFragment.this.distance) < recyclerView && BaseFilterFragment.this.visible != null) {
                                BaseFilterFragment.this.visible = false;
                                BaseFilterFragment.this.mLlFilter.setVisibility(8);
                                AnimationUtil.setStopAlphaAnimation(BaseFilterFragment.this.mLlFilter);
                            }
                        }
                        BaseFilterFragment.this.visible = true;
                        BaseFilterFragment.this.mLlFilter.setVisibility(0);
                        AnimationUtil.setStartAlphaAnimation(BaseFilterFragment.this.mLlFilter);
                    }
                } catch (RecyclerView recyclerView2) {
                    recyclerView2.printStackTrace();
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

    public LayoutManager getLayoutManager() {
        return new LinearLayoutManager(getActivity());
    }

    public void initFilterTypeRecyclerView() {
        this.mClassificationRecyclerView.setLayoutManager(provideLayoutManager());
        this.mFilterTypeAdapter = new FilterTypeAdapter();
        this.mClassificationRecyclerView.addItemDecoration(new Builder(getContext()).color(0).widthDp(10.0f).type(DividerType.TYPE_WITH_START_END).build());
        this.mClassificationRecyclerView.setAdapter(this.mFilterTypeAdapter);
        this.mFilterTypeAdapter.setOnItemClickListener(new -$$Lambda$BaseFilterFragment$tSy6pm3W30Su1HDYcCSyps3kNBg());
    }

    public /* synthetic */ void lambda$initFilterTypeRecyclerView$1$BaseFilterFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.rvList.getListview().smoothScrollToPosition(0);
        this.rvList.getListview().scrollToPosition(0);
        this.distance = 0;
    }

    public void initHeadView() {
        this.header = LayoutInflater.from(getActivity()).inflate(R.layout.include_filter_header, null, false);
        this.flvAvFilter = (FilterLabelView) this.header.findViewById(R.id.flv_movie_filter);
        this.flvAvFilter.setOnTabClickListener(new -$$Lambda$BaseFilterFragment$2rulTbDspcrCwGbQuHE3bJ6lbeM());
    }

    public /* synthetic */ void lambda$initHeadView$2$BaseFilterFragment(int i, int i2, String str) {
        setSearchInfo(i, i2, str);
    }

    public void initPlaceHolder() {
        this.view = new LinearLayout(getActivity());
        this.view.setLayoutParams(new LayoutParams(-1, (int) DeviceUtils.dpToPixel(getActivity(), 8.0f)));
    }

    public void initClassificationView() {
        this.headClassificationNewView = new FilterClassificationNewView(getActivity());
        this.headClassificationNewView.setVisibility(8);
        this.headClassificationNewView.setSelectListener(new -$$Lambda$BaseFilterFragment$AxNijFfX89CT24h5Xj7ubLjl0nc());
    }

    public /* synthetic */ void lambda$initClassificationView$3$BaseFilterFragment(SearchTypep searchTypep, int i) {
        if (this.headClassificationNewView.getSelectData() == null || this.headClassificationNewView.getSelectData().size() <= null) {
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
            this.map.put(Integer.valueOf(i), ((List) list.get(i)).get(0));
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

    public LayoutManager provideLayoutManager() {
        return new LinearLayoutManager(getActivity(), 0, false) {
            public boolean canScrollVertically() {
                return false;
            }
        };
    }
}
