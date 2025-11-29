package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.adapter.MultiTypePosterAdapter;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.home.app.service.VideoModelImpl;
import com.seven.movie.home.mvp.contract.ColumnFlowContract;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import javax.inject.Inject;
import timber.log.Timber;

@ActivityScope
/* loaded from: classes12.dex */
public class ColumnFlowPresenter extends HLWBasePagePresenter<ColumnFlowContract.Model, ColumnFlowContract.View, List<PosterInfo>> {
    public static final String ARGS_COLUMN_ITEM = "args_column_item";
    @Autowired(name = RouterHub.ADComponent.FETCH_AD_SERVICE)
    ADBizService mADService;
    private PlateColumn mPlateColumn;
    private MultiTypePosterHelper multiTypePosterHelper;
    private int[] positions = {-1};
    private QPosterFlow posterFlow;

    @Inject
    public ColumnFlowPresenter(ColumnFlowContract.Model model, ColumnFlowContract.View view) {
        super(model, view);
        ARouter.getInstance().inject(this);
        this.mPageEngine.newBuilder().setPageSize(24).builder();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        this.mPlateColumn = (PlateColumn) bundle.getParcelable("args_column_item");
        ((ColumnFlowContract.View) this.mRootView).updateTitle(this.mPlateColumn.getPlateName());
        this.multiTypePosterHelper = new MultiTypePosterHelper();
        this.posterFlow = new QPosterFlow();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new MultiTypePosterAdapter(6);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return requestFlow();
    }

    private Observable requestFlow() {
        this.posterFlow.setPlateId(this.mPlateColumn.getPlateId());
        this.posterFlow.setFlowType(3);
        this.posterFlow.setPositions(this.positions);
        this.mPageEngine.setParam(this.posterFlow);
        return ((ColumnFlowContract.Model) this.mModel).queryModuleFlow(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<PosterInfo> list) {
        createMoviePosterList(list);
        Timber.Tree tag = Timber.tag("HHH");
        tag.mo18i("multiTypePosterHelper:" + this.multiTypePosterHelper.getMultiTypePosters().size() + " data:" + this.multiTypePosterHelper.getMultiTypePosters().toString(), new Object[0]);
        convertRequest(list);
        queryPreVideo(list);
        return this.multiTypePosterHelper.getMultiTypePosters();
    }

    private void queryPreVideo(List<PosterInfo> list) {
        if (!ArrayUtils.isEmpty(list)) {
            ArrayList arrayList = new ArrayList();
            for (PosterInfo posterInfo : list) {
                if (posterInfo.hasGif()) {
                    arrayList.add(Integer.valueOf(posterInfo.getId()));
                }
            }
            new VideoModelImpl().queryGifAddrs(arrayList, null);
        }
    }

    private void convertRequest(List<PosterInfo> list) {
        if (!ArrayUtils.isEmpty(list)) {
            LinkedList linkedList = new LinkedList(list);
            if (!ArrayUtils.isEmpty(linkedList)) {
                PosterInfo posterInfo = (PosterInfo) linkedList.getLast();
                this.posterFlow.setPlayNum(posterInfo.getPlayNum());
                this.posterFlow.setUpTime(posterInfo.getUpTime());
                this.posterFlow.setVideoInfoId(posterInfo.getId());
            }
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.multiTypePosterHelper.initLoader();
        this.positions = new int[]{-1};
        this.posterFlow.setPlayNum(0);
        this.posterFlow.setUpTime(0L);
        this.posterFlow.setVideoInfoId(0);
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
            Timber.Tree tag = Timber.tag("HHH");
            tag.mo18i("filterBannerAds:" + filterOperationAD.toString(), new Object[0]);
            this.multiTypePosterHelper.addBannerAd(filterOperationAD);
            ((ColumnFlowContract.View) this.mRootView).showBannerView();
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

    private void createMoviePosterList(List<PosterInfo> list) {
        int i = this.requestDataType;
        if (i == 2 || i == 1) {
            convertADHeader();
        }
        if (!ArrayUtils.isEmpty(list)) {
            MultiTypePosterHelper multiTypePosterHelper = this.multiTypePosterHelper;
            multiTypePosterHelper.addMultiGroupLine(multiTypePosterHelper.getLastItemType());
            for (PosterInfo posterInfo : list) {
                createMoviePoster(posterInfo);
            }
        }
    }

    private void createMoviePoster(PosterInfo posterInfo) {
        if (posterInfo != null) {
            this.positions = posterInfo.getPositions();
            this.multiTypePosterHelper.addGroupPoster(posterInfo);
            createGroupAd(posterInfo.getFlowAdKey());
        }
    }

    private void createGroupAd(String str) {
        if (!StringUtils.isEmpty(str)) {
            PBootADs filterOperationAD = this.mPlateColumn.filterOperationAD(this.mADService.fetchOrderADByKey(str));
            if (filterOperationAD != null) {
                this.multiTypePosterHelper.addGroupAd(filterOperationAD);
                MultiTypePosterHelper multiTypePosterHelper = this.multiTypePosterHelper;
                multiTypePosterHelper.addGroupLine(8, multiTypePosterHelper.getLastItemType());
            }
        }
    }

    public PlateColumn getmPlateColumn() {
        return this.mPlateColumn;
    }
}
