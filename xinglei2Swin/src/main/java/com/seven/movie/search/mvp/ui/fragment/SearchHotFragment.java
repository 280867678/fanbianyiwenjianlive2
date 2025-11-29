package com.seven.movie.search.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.search.R;
import com.seven.movie.search.di.component.DaggerSearchHotComponent;
import com.seven.movie.search.mvp.contract.SearchHotContract.View;
import com.seven.movie.search.mvp.presenter.SearchHotPresenter;
import com.seven.movie.search.mvp.ui.adapter.SearchListAdapter;
import java.util.List;
import org.simple.eventbus.EventBus;

public class SearchHotFragment extends HLWBaseFragment<SearchHotPresenter> implements View {
    private SearchListAdapter hotAdapter;
    private RecyclerView rvHot;

    public void setData(@Nullable Object obj) {
    }

    public static SearchHotFragment newInstance() {
        Fragment searchHotFragment = new SearchHotFragment();
        searchHotFragment.setArguments(new Bundle());
        return searchHotFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchHotComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public android.view.View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_search_hot, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
    }

    public void initView(List<RankInfo> list) {
        this.rvHot = (RecyclerView) findViewById(R.id.rv_hot_list);
        this.hotAdapter = new SearchListAdapter(R.layout.item_main_search);
        this.rvHot.setLayoutManager(new SearchHotFragment$1(this, this.mContext));
        this.rvHot.setAdapter(this.hotAdapter);
        if (getArguments().containsKey(SearchHotPresenter.SEARCH_RANK_INFO)) {
            this.hotAdapter.setOnItemClickListener(new -$$Lambda$SearchHotFragment$VoiszA-GtLibLpHSsO6DanRX7oI(this));
            this.hotAdapter.setNewData(list);
        } else if (getArguments().containsKey(SearchHotPresenter.SEARCH_TYPE) != null && getArguments().getInt(SearchHotPresenter.SEARCH_TYPE) == 6) {
            this.hotAdapter.setOnItemClickListener(new -$$Lambda$SearchHotFragment$5l37Di0MZiI80Ryhpoa57wRaxdk(this));
            this.hotAdapter.setNewData(((SearchHotPresenter) this.mPresenter).getLVideoList());
        }
    }

    public /* synthetic */ void lambda$initView$0$SearchHotFragment(BaseQuickAdapter baseQuickAdapter, android.view.View view, int i) {
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_RESULT);
        baseQuickAdapter = new AddressInfoq();
        baseQuickAdapter.setVodId(((RankInfo) this.hotAdapter.getData().get(i)).getId());
        baseQuickAdapter.setPlayType(4);
        EventBus.getDefault().post(baseQuickAdapter, PLAY_SCREEN.ENTRY_PLAY);
    }

    public /* synthetic */ void lambda$initView$1$SearchHotFragment(BaseQuickAdapter baseQuickAdapter, android.view.View view, int i) {
        PlayerManager.getInstance().onRelease();
        view = "";
        EventBus.getDefault().post(view, PLAY_SCREEN.CLOSE_VIDEO);
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.SEARCH_RESULT);
        baseQuickAdapter = ((SearchHotPresenter) this.mPresenter).getVideoData(i);
        i = new Bundle();
        i.putInt(ApiConstant.VIDEO_ID, baseQuickAdapter.getId());
        i.putString("type", "searchShortVodOptScoll");
        i.putInt(ApiConstant.DATA, SessionManager.getDefault().getSessionUser().getUserId());
        i.putString(ApiConstant.SEARCH_CONTENT_DATA, view);
        i.putBoolean(ApiConstant.SEARCH_RESULT_DATA, true);
        SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(((SearchHotPresenter) this.mPresenter).getVideoList()));
        Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_INFO_ACTIVITY, i);
    }
}
