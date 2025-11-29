package com.seven.movie.home.mvp.p080ui.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonres.utils.RecyclerViewController;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.home.C4540R;
import com.seven.movie.home.mvp.contract.ColumnFlowContract;
import com.seven.movie.home.mvp.presenter.ColumnFlowPresenter;
import com.seven.movie.home.p079di.component.DaggerColumnFlowComponent;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.HomeComponent.HOME_GROUP_COLUMN_FLOW_FRAGMENT)
/* renamed from: com.seven.movie.home.mvp.ui.fragment.ColumnFlowFragment */
/* loaded from: classes.dex */
public class ColumnFlowFragment extends HLWBasePageFragment<ColumnFlowPresenter> implements ColumnFlowContract.View {
    boolean isActivity = false;
    @BindView(2131427716)
    ImageView ivPromotionEnter;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static ColumnFlowFragment newInstance() {
        ColumnFlowFragment columnFlowFragment = new ColumnFlowFragment();
        columnFlowFragment.setArguments(new Bundle());
        return columnFlowFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerColumnFlowComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4540R.C4547layout.fragment_column_flow, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        if (this.isActivity) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("", "加入我的频道");
            this.mTitleBarView.chooseWhiteTheme();
            this.mImmersionProxy.statusBarDarkFont();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void onRightTitleClick() {
        PlateColumn plateColumn = ((ColumnFlowPresenter) this.mPresenter).getmPlateColumn();
        if (plateColumn != null) {
            EventBus.getDefault().post(plateColumn, EventBusHub.REFRESH_MAIN_ADD_CHANNEL);
            killMyself();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        this.isActivity = getArguments().getBoolean(ApiConstant.IS_ACTIVITY);
        return this.isActivity;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        super.initRecyclerView();
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 12);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.seven.movie.home.mvp.ui.fragment.ColumnFlowFragment.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                List data;
                MultiTypePoster multiTypePoster;
                PosterInfo posterMovie;
                int spanCount = ((GridLayoutManager) gridLayoutManager).getSpanCount();
                if (((HLWBasePageFragment) ColumnFlowFragment.this).mAdapter == null || (data = ((HLWBasePageFragment) ColumnFlowFragment.this).mAdapter.getData()) == null || data.size() == 0 || (multiTypePoster = (MultiTypePoster) data.get(i)) == null) {
                    return spanCount;
                }
                int posterType = multiTypePoster.getPosterType();
                if (posterType == 4) {
                    return MultiTypePosterHelper.getAvatarArrangement();
                }
                return (posterType == 3 && (posterMovie = multiTypePoster.getPosterMovie()) != null) ? MultiTypePosterHelper.getFilmArrangement(MultiTypePosterHelper.convertPosterType(posterMovie.getCoverType())) : spanCount;
            }
        });
        this.ptrRecyclerView.configRecyclerView(gridLayoutManager);
        this.ptrRecyclerView.setDPPaddingRL(12);
        if (ChannelInfoMgr.getInstance().getPageNavigation().switchSidePromotion()) {
            this.ivPromotionEnter.setImageResource(C4540R.mipmap.home_entrance_gamepro);
            new RecyclerViewController(this.ptrRecyclerView.getRecyclerView(), this.ivPromotionEnter, false);
            this.ivPromotionEnter.setOnClickListener($$Lambda$ColumnFlowFragment$G4LSw4INDRDa0I1bx1jan5lbJlI.INSTANCE);
        } else if (ChannelInfoMgr.getInstance().getPageNavigation().switchSideAgent()) {
            this.ivPromotionEnter.setImageResource(C4540R.mipmap.home_entrance_agent);
            new RecyclerViewController(this.ptrRecyclerView.getRecyclerView(), this.ivPromotionEnter, false);
            this.ivPromotionEnter.setOnClickListener($$Lambda$ColumnFlowFragment$AFJ1MHD1KQgrP6tRquSZAn6Zarg.INSTANCE);
        } else if (ChannelInfoMgr.getInstance().getPageNavigation().appointMentAgent()) {
            this.ivPromotionEnter.setImageResource(C4540R.mipmap.home_entrance_date);
            new RecyclerViewController(this.ptrRecyclerView.getRecyclerView(), this.ivPromotionEnter, false);
            this.ivPromotionEnter.setOnClickListener($$Lambda$ColumnFlowFragment$tlL_llVoARo_20P6Xx5SHHgnf6c.INSTANCE);
        }
        this.ptrRecyclerView.addOnScrollListener(PosterRecyclerViewScrollListener.getInstance());
    }

    @Override // com.seven.movie.home.mvp.contract.ColumnFlowContract.View
    public void showBannerView() {
        this.ptrRecyclerView.refreshTheme(C4540R.C4543color.white, C4540R.C4543color.bg_color);
    }

    @Override // com.seven.movie.home.mvp.contract.ColumnFlowContract.View
    public void updateTitle(String str) {
        TitleTheme titleTheme;
        if (this.isActivity && (titleTheme = this.mTitleBarView) != null) {
            titleTheme.updateTitle(str);
        }
    }

    @Subscriber(tag = EventBusHub.MAIN.SCROLL_TOP_HOME)
    public void scrollTop(int i) {
        Log.i("BBB", "sUserVisibleHint:" + this.sUserVisibleHint);
        if (this.sUserVisibleHint) {
            this.ptrRecyclerView.scrollToPosition(i);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPagePause() {
        super.onPagePause();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.seven.movie.common.base.ImmersionOwner
    public void onPageResume() {
        super.onPageResume();
        if (this.isActivity) {
            this.mImmersionProxy.statusBarDarkFont();
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.mvp.IView
    public void killMyself() {
        onLeftTitleClick();
    }
}
