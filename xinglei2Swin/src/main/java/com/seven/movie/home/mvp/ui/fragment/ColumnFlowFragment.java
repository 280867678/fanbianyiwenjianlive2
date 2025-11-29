package com.seven.movie.home.mvp.ui.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonres.utils.RecyclerViewController;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.home.R;
import com.seven.movie.home.di.component.DaggerColumnFlowComponent;
import com.seven.movie.home.mvp.contract.ColumnFlowContract$View;
import com.seven.movie.home.mvp.presenter.ColumnFlowPresenter;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = "/home/ColumnFlowFragment")
public class ColumnFlowFragment extends HLWBasePageFragment<ColumnFlowPresenter> implements ColumnFlowContract$View {
    boolean isActivity = false;
    @BindView(2131427716)
    ImageView ivPromotionEnter;

    public void setData(@Nullable Object obj) {
    }

    public static ColumnFlowFragment newInstance() {
        Fragment columnFlowFragment = new ColumnFlowFragment();
        columnFlowFragment.setArguments(new Bundle());
        return columnFlowFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerColumnFlowComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_column_flow, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    protected void initTitleBarView() {
        if (this.isActivity) {
            this.mTitleBarView.hasBackAndTitleAndRTxt("", "加入我的频道");
            this.mTitleBarView.chooseWhiteTheme();
            this.mImmersionProxy.statusBarDarkFont();
        }
    }

    protected void onRightTitleClick() {
        PlateColumn plateColumn = ((ColumnFlowPresenter) this.mPresenter).getmPlateColumn();
        if (plateColumn != null) {
            EventBus.getDefault().post(plateColumn, EventBusHub.REFRESH_MAIN_ADD_CHANNEL);
            killMyself();
        }
    }

    protected boolean asActivity() {
        this.isActivity = getArguments().getBoolean(ApiConstant.IS_ACTIVITY);
        return this.isActivity;
    }

    protected void initRecyclerView() {
        super.initRecyclerView();
        LayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 12);
        gridLayoutManager.setSpanSizeLookup(new ColumnFlowFragment$1(this, gridLayoutManager));
        this.ptrRecyclerView.configRecyclerView(gridLayoutManager);
        this.ptrRecyclerView.setDPPaddingRL(12);
        RecyclerViewController recyclerViewController;
        if (ChannelInfoMgr.getInstance().getPageNavigation().switchSidePromotion()) {
            this.ivPromotionEnter.setImageResource(R.mipmap.home_entrance_gamepro);
            recyclerViewController = new RecyclerViewController(this.ptrRecyclerView.getRecyclerView(), this.ivPromotionEnter, false);
            this.ivPromotionEnter.setOnClickListener(-$$Lambda$ColumnFlowFragment$G4LSw4INDRDa0I1bx1jan5lbJlI.INSTANCE);
        } else if (ChannelInfoMgr.getInstance().getPageNavigation().switchSideAgent()) {
            this.ivPromotionEnter.setImageResource(R.mipmap.home_entrance_agent);
            recyclerViewController = new RecyclerViewController(this.ptrRecyclerView.getRecyclerView(), this.ivPromotionEnter, false);
            this.ivPromotionEnter.setOnClickListener(-$$Lambda$ColumnFlowFragment$AFJ1MHD1KQgrP6tRquSZAn6Zarg.INSTANCE);
        } else if (ChannelInfoMgr.getInstance().getPageNavigation().appointMentAgent()) {
            this.ivPromotionEnter.setImageResource(R.mipmap.home_entrance_date);
            recyclerViewController = new RecyclerViewController(this.ptrRecyclerView.getRecyclerView(), this.ivPromotionEnter, false);
            this.ivPromotionEnter.setOnClickListener(-$$Lambda$ColumnFlowFragment$tlL_llVoARo_20P6Xx5SHHgnf6c.INSTANCE);
        }
        this.ptrRecyclerView.addOnScrollListener(PosterRecyclerViewScrollListener.getInstance());
    }

    public void showBannerView() {
        this.ptrRecyclerView.refreshTheme(R.color.white, R.color.bg_color);
    }

    public void updateTitle(String str) {
        if (this.isActivity) {
            TitleTheme titleTheme = this.mTitleBarView;
            if (titleTheme != null) {
                titleTheme.updateTitle(str);
            }
        }
    }

    @Subscriber(tag = "scroll_top_home")
    public void scrollTop(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("sUserVisibleHint:");
        stringBuilder.append(this.sUserVisibleHint);
        Log.i("BBB", stringBuilder.toString());
        if (this.sUserVisibleHint) {
            this.ptrRecyclerView.scrollToPosition(i);
        }
    }

    public void onPagePause() {
        super.onPagePause();
    }

    public void onPageResume() {
        super.onPageResume();
        if (this.isActivity) {
            this.mImmersionProxy.statusBarDarkFont();
        }
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void killMyself() {
        onLeftTitleClick();
    }
}
