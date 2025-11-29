package com.seven.movie.actress.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.actress.R;
import com.seven.movie.actress.di.component.DaggerActressInfoNewComponent;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract$View;
import com.seven.movie.actress.mvp.presenter.ActressInfoNewPresenter;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonres.widget.filter.FilterLabelView;
import com.seven.movie.player.mvp.uitls.AnimationUtil;
import java.util.List;

@Route(path = "/actress/ActressClassifyNewFragment")
public class ActressInfoNewFragment extends HLWBasePageFragment<ActressInfoNewPresenter> implements ActressInfoNewContract$View {
    private FilterLabelView flvAvFilter;
    private View header;
    private View loadingView;
    TextView mTvFilter;
    private RelativeLayout rlRoot;

    protected boolean asActivity() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    protected boolean useLoadingView() {
        return false;
    }

    public static ActressInfoNewFragment newInstance() {
        Fragment actressInfoNewFragment = new ActressInfoNewFragment();
        actressInfoNewFragment.setArguments(new Bundle());
        return actressInfoNewFragment;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("");
        this.mTitleBarView.chooseWhiteTheme();
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressInfoNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_actress_info_new, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        this.mTvFilter = (TextView) findViewById(R.id.tv_filter);
        this.rlRoot = (RelativeLayout) findViewById(R.id.rl_root);
        initHeader();
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 4) {
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.mTvFilter.setText(Values.getInstance().getActressFilter());
        this.mTvFilter.setOnClickListener(new -$$Lambda$ActressInfoNewFragment$4nq6Bsaa7r32ONhO636neYWEKRA(this));
    }

    public /* synthetic */ void lambda$initWidget$0$ActressInfoNewFragment(View view) {
        this.ptrRecyclerView.getRecyclerView().smoothScrollToPosition(0);
        this.ptrRecyclerView.getRecyclerView().scrollToPosition(0);
        ((ActressInfoNewPresenter) this.mPresenter).setDistance(0);
    }

    protected void initRecyclerView() {
        this.ptrRecyclerView.getRecyclerView().addOnScrollListener(new OnScrollListener() {
            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                if (ActressInfoNewFragment.this.mPresenter != null) {
                    ((ActressInfoNewPresenter) ActressInfoNewFragment.this.mPresenter).onScrollChange(i, i2);
                }
            }
        });
    }

    public void initHeader() {
        this.header = LayoutInflater.from(getActivity()).inflate(R.layout.header_movie_avater, null, false);
        this.flvAvFilter = (FilterLabelView) this.header.findViewById(R.id.flv_movie_filter);
    }

    public void addView() {
        this.flvAvFilter.post(new -$$Lambda$ActressInfoNewFragment$Oaq8_9tWq9pmp54djWP6HkyhNSE(this));
    }

    public /* synthetic */ void lambda$addView$1$ActressInfoNewFragment() {
        int height = this.flvAvFilter.getHeight();
        this.loadingView = new View(getActivity());
        LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = height;
        this.loadingView.setLayoutParams(layoutParams);
        this.rlRoot.addView(this.loadingView);
        initLoadingStatusViewIfNeed(this.loadingView);
    }

    public void refreshTabDataSuccess(List<List<String>> list) {
        this.flvAvFilter.setDataList(list);
        ((ActressInfoNewPresenter) this.mPresenter).initMap(list);
    }

    public void addHeader() {
        ((ActressInfoNewPresenter) this.mPresenter).mAvAvatarNewAdapter.addHeaderView(this.header);
        addView();
    }

    public void showFilterText(boolean z) {
        this.mTvFilter.setVisibility(z ? false : true);
    }

    public void setStartAlphaAnimation() {
        AnimationUtil.setStartAlphaAnimation(this.mTvFilter);
    }

    public void setStopAlphaAnimation() {
        AnimationUtil.setStopAlphaAnimation(this.mTvFilter);
    }

    public void setFilterText(String str) {
        this.mTvFilter.setText(str);
    }

    public FilterLabelView getFilterView() {
        return this.flvAvFilter;
    }

    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }
}
