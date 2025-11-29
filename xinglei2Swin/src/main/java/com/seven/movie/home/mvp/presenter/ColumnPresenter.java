package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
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
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.operation.bean.CollectMovieModule;
import com.seven.movie.home.R;
import com.seven.movie.home.mvp.contract.ColumnContract$Model;
import com.seven.movie.home.mvp.contract.ColumnContract$View;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

@FragmentScope
public class ColumnPresenter extends HLWBasePagePresenter<ColumnContract$Model, ColumnContract$View, List<GroupPoster>> {
    public static final String ARGS_COLUMN_ITEM = "args_column_item";
    @Autowired(name = "/ad/service/ADService")
    ADBizService mADService;
    private PlateColumn mPlateColumn;
    private MultiTypePosterHelper multiTypePosterHelper;

    @Inject
    public ColumnPresenter(ColumnContract$Model columnContract$Model, ColumnContract$View columnContract$View) {
        super(columnContract$Model, columnContract$View);
        ARouter.getInstance().inject(this);
        this.mPageEngine.newBuilder().setPageSize(5).builder();
    }

    protected void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        this.mPlateColumn = (PlateColumn) bundle.getParcelable("args_column_item");
        this.multiTypePosterHelper = new MultiTypePosterHelper();
        ((ColumnContract$View) this.mRootView).updateTitle(this.mPlateColumn.getPlateName());
    }

    public void init() {
        super.init();
        addListener();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new MultiTypePosterAdapter(6);
    }

    protected Observable exePageRequest() {
        PlateColumn plateColumn = this.mPlateColumn;
        if (plateColumn == null) {
            return null;
        }
        this.mPageEngine.setParam(Integer.valueOf(plateColumn.getPlateId()));
        return ((ColumnContract$Model) this.mModel).queryModule(this.mPageEngine.getmPage());
    }

    private void addListener() {
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter$OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                baseQuickAdapter = view.getId();
                if (baseQuickAdapter == R.id.rrl_poster_header_container) {
                    ColumnPresenter.this.clickHeader(i);
                } else if (baseQuickAdapter == R.id.ll_item_avatar_container) {
                    ColumnPresenter.this.clickAvatar(i);
                }
            }
        });
    }

    private void clickHeader(int i) {
        List data = this.mAdapter.getData();
        if (!ArrayUtils.isEmpty(data) && i <= data.size() - 1) {
            i = data.get(i);
            if (i != 0) {
                MultiTypePoster multiTypePoster = (MultiTypePoster) i;
                if (multiTypePoster != null) {
                    i = multiTypePoster.getPosterHeader();
                    if (i != 0) {
                        int moduleId = i.getModuleId();
                        int moduleType = i.getModuleType();
                        String title = i.getTitle();
                        if (StringUtils.isEmpty(title)) {
                            title = "";
                        }
                        int moduleType2 = i.getModuleType();
                        String str = RouterHub.ACTRESS_CLASSIFY_NEW_FRAGMENT;
                        String str2 = "title";
                        String str3 = "type";
                        String str4 = PLAYER_CONTAINER.INTO_ACTIVITY;
                        Bundle bundle;
                        if (moduleType2 == 2) {
                            bundle = new Bundle();
                            bundle.putInt(str3, i.getModuleType());
                            bundle.putString(str2, Values.getInstance().getActress());
                            EventBus.getDefault().post(new PagerData(str, bundle), str4);
                        } else if (moduleType2 == 8 || moduleType2 == 9) {
                            bundle = new Bundle();
                            bundle.putInt(str3, i.getModuleType());
                            bundle.putString(str2, i.getTitle());
                            bundle.putInt(ApiConstant.MODULE_ID, i.getModuleId());
                            EventBus.getDefault().post(new PagerData(str, bundle), str4);
                        } else {
                            i = new Bundle();
                            i.putInt("args_plate_id", this.mPlateColumn.getPlateId());
                            i.putInt("args_module_id", moduleId);
                            i.putInt(GroupMoreFlowPresenter.ARGS_MODULE_TYPE, moduleType);
                            i.putString("args_module_title", title);
                            new CollectMovieModule(moduleId, this.mPlateColumn.getPlateId(), moduleType).record();
                            EventBus.getDefault().post(new PagerData(HomeComponent.HOME_GROUP_MOREFLOW_FRAGMENT, i), str4);
                        }
                    }
                }
            }
        }
    }

    private void clickAvatar(int i) {
        List data = this.mAdapter.getData();
        if (!ArrayUtils.isEmpty(data) && i <= data.size() - 1) {
            i = data.get(i);
            if (i != 0) {
                MultiTypePoster multiTypePoster = (MultiTypePoster) i;
                if (multiTypePoster != null) {
                    i = multiTypePoster.getPosterMovie();
                    if (i != 0) {
                        Parcelable pActress = new PActress();
                        pActress.setIsLike(i.isLike());
                        pActress.setCup(i.getCup());
                        pActress.setYearBirth(i.getYearBirth());
                        pActress.setId(i.getId());
                        pActress.setName(i.getTitle());
                        pActress.setVodNum(i.getVodNum());
                        pActress.setHeadImg(i.getPosterUrl());
                        pActress.setModuleType(i.getModuleType());
                        i = new Bundle();
                        i.putParcelable(EventBusHub.ARGS_ACTRESS_INFO, pActress);
                        StartActivityUtils.startActressDetail(i);
                    }
                }
            }
        }
    }

    public void onRefresh() {
        this.multiTypePosterHelper.initLoader();
        super.onRefresh();
    }

    public void loadFirstData() {
        this.multiTypePosterHelper.initLoader();
        super.loadFirstData();
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.multiTypePosterHelper.clearData();
    }

    protected List convertPageData(List<GroupPoster> list) {
        convertGroupPoster(list);
        this.multiTypePosterHelper.convertMultiType();
        list = Timber.tag("HHH");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("multiTypePosterHelper:");
        stringBuilder.append(this.multiTypePosterHelper.getMultiTypePosters().size());
        stringBuilder.append(" data:");
        stringBuilder.append(this.multiTypePosterHelper.getMultiTypePosters().toString());
        list.i(stringBuilder.toString(), new Object[0]);
        return this.multiTypePosterHelper.getMultiTypePosters();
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
        List filterOperationAD = this.mPlateColumn.filterOperationAD(this.mADService.fetchADByKey(this.mPlateColumn.getBannerAdKey()));
        if (!ArrayUtils.isEmpty(filterOperationAD)) {
            this.multiTypePosterHelper.addBannerAd(filterOperationAD);
            ((ColumnContract$View) this.mRootView).showBannerView();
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
            for (GroupPoster createPosterGroup : list) {
                createPosterGroup(createPosterGroup);
            }
        }
    }

    private void createPosterGroup(GroupPoster groupPoster) {
        if (groupPoster != null) {
            Object moduleName = groupPoster.getModuleName();
            if (!StringUtils.isEmpty(moduleName)) {
                PosterHeader posterHeader = new PosterHeader();
                posterHeader.setTitle(moduleName);
                posterHeader.setModuleId(groupPoster.getModuleId());
                posterHeader.setModuleType(groupPoster.getModuleType());
                List contentList = groupPoster.getContentList();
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
            for (PosterInfo posterGroupInfo2 : list) {
                posterGroupInfo2.setPosterGroupInfo(posterGroupInfo);
            }
        }
    }

    private void createMoviePosterList(List<PosterInfo> list) {
        if (!ArrayUtils.isEmpty(list)) {
            for (PosterInfo createMoviePoster : list) {
                createMoviePoster(createMoviePoster);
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
            str = this.mPlateColumn.filterOperationAD(this.mADService.fetchOrderADByKey(str));
            if (str != null) {
                this.multiTypePosterHelper.addGroupAd(str);
            }
        }
    }

    private void createAvatarPosterList(List<PosterInfo> list, int i) {
        if (!ArrayUtils.isEmpty(list)) {
            int size = list.size();
            int ceil = (int) Math.ceil(Double.valueOf((double) size).doubleValue() / 4.0d);
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                PosterInfo posterInfo = (PosterInfo) list.get(i3);
                i3++;
                boolean z = ((int) Math.ceil(Double.valueOf((double) i3).doubleValue() / 4.0d)) == ceil;
                posterInfo.setModuleType(i);
                this.multiTypePosterHelper.addGroupAvatar(posterInfo, 1, z);
            }
            list = list.size() % 4;
            list = list == null ? null : 4 - list;
            while (i2 < list) {
                PosterInfo posterInfo2 = new PosterInfo();
                posterInfo2.setCoverType(4);
                this.multiTypePosterHelper.addGroupAvatar(posterInfo2, -1, true);
                i2++;
            }
        }
    }

    public PlateColumn getmPlateColumn() {
        return this.mPlateColumn;
    }
}
