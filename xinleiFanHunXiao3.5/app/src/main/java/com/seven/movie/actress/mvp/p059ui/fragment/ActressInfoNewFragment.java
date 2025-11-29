package com.seven.movie.actress.mvp.p059ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.actress.C3623R;
import com.seven.movie.actress.mvp.contract.ActressInfoNewContract;
import com.seven.movie.actress.mvp.presenter.ActressInfoNewPresenter;
import com.seven.movie.actress.p058di.component.DaggerActressInfoNewComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonres.widget.filter.FilterLabelView;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.player.mvp.uitls.AnimationUtil;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.ACTRESS_CLASSIFY_NEW_FRAGMENT)
/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressInfoNewFragment */
/* loaded from: classes8.dex */
public class ActressInfoNewFragment extends HLWBasePageFragment<ActressInfoNewPresenter> implements ActressInfoNewContract.View {
    private FilterLabelView flvAvFilter;
    private View header;
    boolean isAllAv;
    private View loadingView;
    TextView mTvFilter;
    private RelativeLayout rlRoot;
    int type;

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

    public static ActressInfoNewFragment newInstance() {
        ActressInfoNewFragment actressInfoNewFragment = new ActressInfoNewFragment();
        actressInfoNewFragment.setArguments(new Bundle());
        return actressInfoNewFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.isAllAv = getArguments().getBoolean(ApiConstant.IS_ALL_AV);
        this.type = getArguments().getInt("type");
        if (this.isAllAv || this.type != 2) {
            this.mTitleBarView.hasBackAndTitle("");
        } else {
            this.mTitleBarView.hasBackAndTitleAndRTxt("", "全部女优");
        }
        this.mTitleBarView.chooseWhiteTheme();
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressInfoNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3623R.C3630layout.fragment_actress_info_new, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        this.mTvFilter = (TextView) findViewById(C3623R.C3628id.tv_filter);
        this.rlRoot = (RelativeLayout) findViewById(C3623R.C3628id.rl_root);
        if (!this.isAllAv && this.type == 2) {
            this.mTitleBarView.updateRightTxtColor(C3623R.C3626color.color_theme1);
        }
        initHeader();
        this.ptrRecyclerView.configRecyclerView(new GridLayoutManager(this.mContext, 4) { // from class: com.seven.movie.actress.mvp.ui.fragment.ActressInfoNewFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        });
        this.mTvFilter.setText(Values.getInstance().getActressFilter());
        this.mTvFilter.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.actress.mvp.ui.fragment.-$$Lambda$ActressInfoNewFragment$4nq6Bsaa7r32ONhO636neYWEKRA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActressInfoNewFragment.this.lambda$initWidget$0$ActressInfoNewFragment(view);
            }
        });
    }

    public /* synthetic */ void lambda$initWidget$0$ActressInfoNewFragment(View view) {
        this.ptrRecyclerView.getRecyclerView().smoothScrollToPosition(0);
        this.ptrRecyclerView.getRecyclerView().scrollToPosition(0);
        ((ActressInfoNewPresenter) this.mPresenter).setDistance(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        this.ptrRecyclerView.getRecyclerView().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.seven.movie.actress.mvp.ui.fragment.ActressInfoNewFragment.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                if (((BaseFragment) ActressInfoNewFragment.this).mPresenter != null) {
                    ((ActressInfoNewPresenter) ((BaseFragment) ActressInfoNewFragment.this).mPresenter).onScrollChange(i, i2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        Bundle bundle = new Bundle();
        bundle.putInt("type", ((ActressInfoNewPresenter) this.mPresenter).getType());
        bundle.putString("title", Values.getInstance().getActress());
        bundle.putBoolean(ApiConstant.IS_ALL_AV, true);
        EventBus.getDefault().post(new PagerData(RouterHub.ACTRESS_CLASSIFY_ALL_DETAIL_ACTIVITY, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
    }

    public void initHeader() {
        this.header = LayoutInflater.from(getActivity()).inflate(C3623R.C3630layout.header_movie_avater, (ViewGroup) null, false);
        this.flvAvFilter = (FilterLabelView) this.header.findViewById(C3623R.C3628id.flv_movie_filter);
    }

    public void addView() {
        this.flvAvFilter.post(new Runnable() { // from class: com.seven.movie.actress.mvp.ui.fragment.-$$Lambda$ActressInfoNewFragment$Oaq8_9tWq9pmp54djWP6HkyhNSE
            @Override // java.lang.Runnable
            public final void run() {
                ActressInfoNewFragment.this.lambda$addView$1$ActressInfoNewFragment();
            }
        });
    }

    public /* synthetic */ void lambda$addView$1$ActressInfoNewFragment() {
        int height = this.flvAvFilter.getHeight();
        this.loadingView = new View(getActivity());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = height;
        this.loadingView.setLayoutParams(layoutParams);
        this.rlRoot.addView(this.loadingView);
        initLoadingStatusViewIfNeed(this.loadingView);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoNewContract.View
    public void refreshTabDataSuccess(List<List<String>> list) {
        this.flvAvFilter.setDataList(list);
        ((ActressInfoNewPresenter) this.mPresenter).initMap(list);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoNewContract.View
    public void addHeader() {
        ((ActressInfoNewPresenter) this.mPresenter).mAvAvatarNewAdapter.addHeaderView(this.header);
        addView();
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoNewContract.View
    public void showFilterText(boolean z) {
        this.mTvFilter.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoNewContract.View
    public void setStartAlphaAnimation() {
        AnimationUtil.setStartAlphaAnimation(this.mTvFilter);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoNewContract.View
    public void setStopAlphaAnimation() {
        AnimationUtil.setStopAlphaAnimation(this.mTvFilter);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoNewContract.View
    public void setFilterText(String str) {
        this.mTvFilter.setText(str);
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoNewContract.View
    public FilterLabelView getFilterView() {
        return this.flvAvFilter;
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoNewContract.View
    public void setTitle(String str) {
        this.mTitleBarView.updateTitle(str);
    }
}
