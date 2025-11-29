package com.seven.movie.home.mvp.p080ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonres.utils.RecyclerViewController;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.home.C4540R;
import com.seven.movie.home.mvp.contract.ColumnContract;
import com.seven.movie.home.mvp.presenter.ColumnPresenter;
import com.seven.movie.home.p079di.component.DaggerColumnComponent;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.HomeComponent.HOME_GROUP_COLUMN_FRAGMENT)
/* renamed from: com.seven.movie.home.mvp.ui.fragment.ColumnFragment */
/* loaded from: classes.dex */
public class ColumnFragment extends HLWBasePageFragment<ColumnPresenter> implements ColumnContract.View {
    boolean isActivity = false;
    @BindView(2131427716)
    ImageView ivPromotionEnter;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static ColumnFragment newInstance() {
        ColumnFragment columnFragment = new ColumnFragment();
        columnFragment.setArguments(new Bundle());
        return columnFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerColumnComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C4540R.C4547layout.fragment_column, viewGroup, false);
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
        PlateColumn plateColumn = ((ColumnPresenter) this.mPresenter).getmPlateColumn();
        if (plateColumn != null) {
            EventBus.getDefault().post(plateColumn, EventBusHub.REFRESH_MAIN_ADD_CHANNEL);
            killMyself();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePageFragment
    public void initRecyclerView() {
        super.initRecyclerView();
        final GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 12);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.seven.movie.home.mvp.ui.fragment.ColumnFragment.1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                List data;
                MultiTypePoster multiTypePoster;
                PosterInfo posterMovie;
                int spanCount = ((GridLayoutManager) gridLayoutManager).getSpanCount();
                if (((HLWBasePageFragment) ColumnFragment.this).mAdapter == null || (data = ((HLWBasePageFragment) ColumnFragment.this).mAdapter.getData()) == null || data.size() == 0 || (multiTypePoster = (MultiTypePoster) data.get(i)) == null) {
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
            this.ivPromotionEnter.setOnClickListener($$Lambda$ColumnFragment$3TKmz03KJkbr1AyAfbsGH6SYsXo.INSTANCE);
        } else if (ChannelInfoMgr.getInstance().getPageNavigation().switchSideAgent()) {
            this.ivPromotionEnter.setImageResource(C4540R.mipmap.home_entrance_agent);
            new RecyclerViewController(this.ptrRecyclerView.getRecyclerView(), this.ivPromotionEnter, false);
            this.ivPromotionEnter.setOnClickListener($$Lambda$ColumnFragment$WILenSi_gTxYcDDzwNYX2LcJ3Q.INSTANCE);
        } else if (ChannelInfoMgr.getInstance().getPageNavigation().appointMentAgent()) {
            this.ivPromotionEnter.setImageResource(C4540R.mipmap.home_entrance_date);
            new RecyclerViewController(this.ptrRecyclerView.getRecyclerView(), this.ivPromotionEnter, false);
            this.ivPromotionEnter.setOnClickListener($$Lambda$ColumnFragment$9cL9FoGbqhKAoUjl_Iyn9FZmeRU.INSTANCE);
        }
        this.ptrRecyclerView.addOnScrollListener(PosterRecyclerViewScrollListener.getInstance());
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        this.isActivity = getArguments().getBoolean(ApiConstant.IS_ACTIVITY, false);
        return this.isActivity;
    }

    @Override // com.seven.movie.home.mvp.contract.ColumnContract.View
    public void showBannerView() {
        this.ptrRecyclerView.refreshTheme(C4540R.C4543color.white, C4540R.C4543color.bg_color);
    }

    @Override // com.seven.movie.home.mvp.contract.ColumnContract.View
    public void updateTitle(String str) {
        if (this.isActivity) {
            this.mTitleBarView.updateTitle(StringUtils.emptyString(str));
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePageFragment, com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
    }

    @Subscriber(tag = EventBusHub.MAIN.SCROLL_TOP_HOME)
    public void scrollTop(int i) {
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
