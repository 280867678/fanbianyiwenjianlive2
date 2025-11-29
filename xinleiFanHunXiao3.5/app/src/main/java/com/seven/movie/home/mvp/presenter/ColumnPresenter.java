package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.adapter.MultiTypePosterAdapter;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.model.PosterHeader;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.rep.GroupPoster;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commondata.entity.rep.PosterGroupInfo;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.operation.bean.CollectMovieModule;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.app.service.VideoModelImpl;
import com.seven.movie.home.mvp.contract.ColumnContract;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@FragmentScope
/* loaded from: classes12.dex */
public class ColumnPresenter extends HLWBasePagePresenter<ColumnContract.Model, ColumnContract.View, List<GroupPoster>> {
    public static final String ARGS_COLUMN_ITEM = "args_column_item";
    @Autowired(name = RouterHub.ADComponent.FETCH_AD_SERVICE)
    ADBizService mADService;
    private PlateColumn mPlateColumn;
    private MultiTypePosterHelper multiTypePosterHelper;

    @Inject
    public ColumnPresenter(ColumnContract.Model model, ColumnContract.View view) {
        super(model, view);
        ARouter.getInstance().inject(this);
        this.mPageEngine.newBuilder().setPageSize(5).builder();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        this.mPlateColumn = (PlateColumn) bundle.getParcelable("args_column_item");
        this.multiTypePosterHelper = new MultiTypePosterHelper();
        ((ColumnContract.View) this.mRootView).updateTitle(this.mPlateColumn.getPlateName());
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init() {
        super.init();
        addListener();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new MultiTypePosterAdapter(6);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        PlateColumn plateColumn = this.mPlateColumn;
        if (plateColumn == null) {
            return null;
        }
        this.mPageEngine.setParam(Integer.valueOf(plateColumn.getPlateId()));
        return ((ColumnContract.Model) this.mModel).queryModule(this.mPageEngine.getmPage());
    }

    private void addListener() {
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.home.mvp.presenter.ColumnPresenter.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                int id = view.getId();
                if (id == C4541R.C4546id.rrl_poster_header_container) {
                    ColumnPresenter.this.clickHeader(i);
                } else if (id == C4541R.C4546id.ll_item_avatar_container) {
                    ColumnPresenter.this.clickAvatar(i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickHeader(int i) {
        Object obj;
        MultiTypePoster multiTypePoster;
        PosterHeader posterHeader;
        List data = this.mAdapter.getData();
        if (!ArrayUtils.isEmpty(data) && i <= data.size() - 1 && (obj = data.get(i)) != null && (multiTypePoster = (MultiTypePoster) obj) != null && (posterHeader = multiTypePoster.getPosterHeader()) != null) {
            int moduleId = posterHeader.getModuleId();
            int moduleType = posterHeader.getModuleType();
            String title = posterHeader.getTitle();
            if (StringUtils.isEmpty(title)) {
                title = "";
            }
            int moduleType2 = posterHeader.getModuleType();
            if (moduleType2 == 2 || moduleType2 == 8 || moduleType2 == 9) {
                Bundle bundle = new Bundle();
                bundle.putInt("type", posterHeader.getModuleType());
                bundle.putString("title", posterHeader.getTitle());
                bundle.putInt(ApiConstant.MODULE_ID, posterHeader.getModuleId());
                EventBus.getDefault().post(new PagerData(RouterHub.ACTRESS_CLASSIFY_NEW_FRAGMENT, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("args_plate_id", this.mPlateColumn.getPlateId());
            bundle2.putInt("args_module_id", moduleId);
            bundle2.putInt(GroupMoreFlowPresenter.ARGS_MODULE_TYPE, moduleType);
            bundle2.putString("args_module_title", title);
            new CollectMovieModule(moduleId, this.mPlateColumn.getPlateId(), moduleType).record();
            EventBus.getDefault().post(new PagerData(RouterHub.HomeComponent.HOME_GROUP_MOREFLOW_FRAGMENT, bundle2), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickAvatar(int i) {
        Object obj;
        MultiTypePoster multiTypePoster;
        PosterInfo posterMovie;
        List data = this.mAdapter.getData();
        if (!ArrayUtils.isEmpty(data) && i <= data.size() - 1 && (obj = data.get(i)) != null && (multiTypePoster = (MultiTypePoster) obj) != null && (posterMovie = multiTypePoster.getPosterMovie()) != null) {
            PActress pActress = new PActress();
            pActress.setIsLike(posterMovie.isLike());
            pActress.setCup(posterMovie.getCup());
            pActress.setYearBirth(posterMovie.getYearBirth());
            pActress.setId(posterMovie.getId());
            pActress.setName(posterMovie.getTitle());
            pActress.setVodNum(posterMovie.getVodNum());
            pActress.setHeadImg(posterMovie.getPosterUrl());
            pActress.setModuleType(posterMovie.getModuleType());
            Bundle bundle = new Bundle();
            bundle.putParcelable(EventBusHub.ARGS_ACTRESS_INFO, pActress);
            StartActivityUtils.startActressDetail(bundle);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.multiTypePosterHelper.initLoader();
        super.onRefresh();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        this.multiTypePosterHelper.initLoader();
        super.loadFirstData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.multiTypePosterHelper.clearData();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<GroupPoster> list) {
        convertGroupPoster(list);
        this.multiTypePosterHelper.convertMultiType();
        Timber.Tree tag = Timber.tag("HHH");
        tag.mo18i("multiTypePosterHelper:" + this.multiTypePosterHelper.getMultiTypePosters().size() + " data:" + this.multiTypePosterHelper.getMultiTypePosters().toString(), new Object[0]);
        queryPreVideo(list);
        return this.multiTypePosterHelper.getMultiTypePosters();
    }

    private void queryPreVideo(List<GroupPoster> list) {
        if (!ArrayUtils.isEmpty(list)) {
            ArrayList arrayList = new ArrayList();
            for (GroupPoster groupPoster : list) {
                for (PosterInfo posterInfo : groupPoster.getContentList()) {
                    if (posterInfo.hasGif()) {
                        arrayList.add(Integer.valueOf(posterInfo.getId()));
                    }
                }
            }
            new VideoModelImpl().queryGifAddrs(arrayList, null);
        }
    }

    private void convertADHeader() {
        PlateColumn plateColumn = this.mPlateColumn;
        if (plateColumn != null) {
            if (plateColumn.isSupportBanner()) {
                createBanner();
            }
            createTopAd();
        }
    }

    private void createBanner() {
        List<PBootADs> filterOperationAD = this.mPlateColumn.filterOperationAD(this.mADService.fetchADByKey(this.mPlateColumn.getBannerAdKey()));
        if (!ArrayUtils.isEmpty(filterOperationAD)) {
            this.multiTypePosterHelper.addBannerAd(filterOperationAD);
            ((ColumnContract.View) this.mRootView).showBannerView();
        }
    }

    private void createTopAd() {
        PBootADs filterOperationAD = this.mPlateColumn.filterOperationAD(this.mADService.fetchOrderADByKey(this.mPlateColumn.getTopAdKey()));
        if (filterOperationAD != null) {
            MultiTypePosterHelper multiTypePosterHelper = this.multiTypePosterHelper;
            multiTypePosterHelper.addMultiGroupLine(multiTypePosterHelper.getLastItemType());
            this.multiTypePosterHelper.addAd(filterOperationAD);
        }
    }

    private void convertGroupPoster(List<GroupPoster> list) {
        int i = this.requestDataType;
        if (i == 2 || i == 1) {
            convertADHeader();
        }
        if (!ArrayUtils.isEmpty(list)) {
            for (GroupPoster groupPoster : list) {
                createPosterGroup(groupPoster);
            }
        }
    }

    private void createPosterGroup(GroupPoster groupPoster) {
        if (groupPoster != null) {
            String moduleName = groupPoster.getModuleName();
            if (!StringUtils.isEmpty(moduleName)) {
                PosterHeader posterHeader = new PosterHeader();
                posterHeader.setTitle(moduleName);
                posterHeader.setModuleId(groupPoster.getModuleId());
                posterHeader.setModuleType(groupPoster.getModuleType());
                List<PosterInfo> contentList = groupPoster.getContentList();
                if (!ArrayUtils.isEmpty(contentList)) {
                    MultiTypePosterHelper multiTypePosterHelper = this.multiTypePosterHelper;
                    multiTypePosterHelper.addMultiGroupLine(multiTypePosterHelper.getLastItemType());
                    int moduleType = groupPoster.getModuleType();
                    if (moduleType == 2 || moduleType == 8 || moduleType == 9) {
                        this.multiTypePosterHelper.addHeader(posterHeader, 2);
                        createAvatarPosterList(contentList, groupPoster.getModuleType());
                    } else {
                        this.multiTypePosterHelper.addHeader(posterHeader, 1);
                        convertPoster(contentList, groupPoster);
                        createMoviePosterList(contentList);
                    }
                    createGroupAd(groupPoster.getModuleAdKey());
                }
            }
        }
    }

    private void convertPoster(List<PosterInfo> list, GroupPoster groupPoster) {
        if (!ArrayUtils.isEmpty(list) && groupPoster != null) {
            PosterGroupInfo posterGroupInfo = new PosterGroupInfo();
            posterGroupInfo.setModuleId(groupPoster.getModuleId());
            posterGroupInfo.setType(groupPoster.getModuleType());
            posterGroupInfo.setPlateId(this.mPlateColumn.getPlateId());
            for (PosterInfo posterInfo : list) {
                posterInfo.setPosterGroupInfo(posterGroupInfo);
            }
        }
    }

    private void createMoviePosterList(List<PosterInfo> list) {
        if (!ArrayUtils.isEmpty(list)) {
            for (PosterInfo posterInfo : list) {
                createMoviePoster(posterInfo);
            }
        }
    }

    private void createMoviePoster(PosterInfo posterInfo) {
        if (posterInfo != null) {
            this.multiTypePosterHelper.addGroupPoster(posterInfo);
            createGroupAd(posterInfo.getFlowAdKey());
        }
    }

    private void createGroupAd(String str) {
        if (!StringUtils.isEmpty(str)) {
            PBootADs filterOperationAD = this.mPlateColumn.filterOperationAD(this.mADService.fetchOrderADByKey(str));
            if (filterOperationAD != null) {
                this.multiTypePosterHelper.addGroupAd(filterOperationAD);
            }
        }
    }

    private void createAvatarPosterList(List<PosterInfo> list, int i) {
        if (!ArrayUtils.isEmpty(list)) {
            int size = list.size();
            int ceil = (int) Math.ceil(Double.valueOf(size).doubleValue() / 4.0d);
            int i2 = 0;
            while (i2 < size) {
                PosterInfo posterInfo = list.get(i2);
                i2++;
                boolean z = ((int) Math.ceil(Double.valueOf((double) i2).doubleValue() / 4.0d)) == ceil;
                posterInfo.setModuleType(i);
                this.multiTypePosterHelper.addGroupAvatar(posterInfo, 1, z);
            }
            int size2 = list.size() % 4;
            int i3 = size2 == 0 ? 0 : 4 - size2;
            for (int i4 = 0; i4 < i3; i4++) {
                PosterInfo posterInfo2 = new PosterInfo();
                posterInfo2.setCoverType(4);
                this.multiTypePosterHelper.addGroupAvatar(posterInfo2, -1, true);
            }
        }
    }

    public PlateColumn getmPlateColumn() {
        return this.mPlateColumn;
    }
}
