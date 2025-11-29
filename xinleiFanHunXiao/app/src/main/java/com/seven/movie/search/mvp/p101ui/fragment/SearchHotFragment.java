package com.seven.movie.search.mvp.p101ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.search.bean.RankInfo;
import com.seven.movie.search.C5437R;
import com.seven.movie.search.mvp.contract.SearchHotContract;
import com.seven.movie.search.mvp.p101ui.adapter.SearchListAdapter;
import com.seven.movie.search.mvp.presenter.SearchHotPresenter;
import com.seven.movie.search.p100di.component.DaggerSearchHotComponent;
import java.util.List;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.search.mvp.ui.fragment.SearchHotFragment */
/* loaded from: classes4.dex */
public class SearchHotFragment extends HLWBaseFragment<SearchHotPresenter> implements SearchHotContract.View {
    private SearchListAdapter hotAdapter;
    private RecyclerView rvHot;

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    public static SearchHotFragment newInstance() {
        SearchHotFragment searchHotFragment = new SearchHotFragment();
        searchHotFragment.setArguments(new Bundle());
        return searchHotFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerSearchHotComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5437R.C5444layout.fragment_search_hot, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
    }

    @Override // com.seven.movie.search.mvp.contract.SearchHotContract.View
    public void initView(List<RankInfo> list) {
        this.rvHot = (RecyclerView) findViewById(C5437R.C5442id.rv_hot_list);
        this.hotAdapter = new SearchListAdapter(C5437R.C5444layout.item_main_search);
        this.rvHot.setLayoutManager(new LinearLayoutManager(this.mContext) { // from class: com.seven.movie.search.mvp.ui.fragment.SearchHotFragment.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        this.rvHot.setAdapter(this.hotAdapter);
        if (getArguments().containsKey(SearchHotPresenter.SEARCH_RANK_INFO)) {
            this.hotAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.search.mvp.ui.fragment.-$$Lambda$SearchHotFragment$VoiszA-GtLibLpHSsO6DanRX7oI
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    SearchHotFragment.this.lambda$initView$0$SearchHotFragment(baseQuickAdapter, view, i);
                }
            });
            this.hotAdapter.setNewData(list);
        } else if (getArguments().containsKey(SearchHotPresenter.SEARCH_TYPE) && getArguments().getInt(SearchHotPresenter.SEARCH_TYPE) == 6) {
            this.hotAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.search.mvp.ui.fragment.-$$Lambda$SearchHotFragment$5l37Di0MZiI80Ryhpoa57wRaxdk
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                    SearchHotFragment.this.lambda$initView$1$SearchHotFragment(baseQuickAdapter, view, i);
                }
            });
            this.hotAdapter.setNewData(((SearchHotPresenter) this.mPresenter).getLVideoList());
        }
    }

    public /* synthetic */ void lambda$initView$0$SearchHotFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        EventBus.getDefault().post(true, EventBusHub.SEARCH_RESULT);
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(this.hotAdapter.getData().get(i).getId());
        addressInfoq.setPlayType(4);
        EventBus.getDefault().post(addressInfoq, EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
    }

    public /* synthetic */ void lambda$initView$1$SearchHotFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PlayerManager.getInstance().onRelease();
        EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
        EventBus.getDefault().post(true, EventBusHub.SEARCH_RESULT);
        LVideoPage videoData = ((SearchHotPresenter) this.mPresenter).getVideoData(i);
        Bundle bundle = new Bundle();
        bundle.putInt(ApiConstant.VIDEO_ID, videoData.getId());
        bundle.putString("type", "searchShortVodOptScoll");
        bundle.putInt(ApiConstant.DATA, SessionManager.getDefault().getSessionUser().getUserId());
        bundle.putString(ApiConstant.SEARCH_CONTENT_DATA, "");
        bundle.putBoolean(ApiConstant.SEARCH_RESULT_DATA, true);
        SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(((SearchHotPresenter) this.mPresenter).getVideoList()));
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle);
    }
}
