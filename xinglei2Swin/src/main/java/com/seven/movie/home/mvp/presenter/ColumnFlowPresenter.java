package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.adapter.MultiTypePosterAdapter;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.home.mvp.contract.ColumnFlowContract$Model;
import com.seven.movie.home.mvp.contract.ColumnFlowContract$View;
import io.reactivex.Observable;
import java.util.LinkedList;
import java.util.List;
import javax.inject.Inject;
import timber.log.Timber;
import timber.log.Timber.Tree;

@ActivityScope
public class ColumnFlowPresenter extends HLWBasePagePresenter<ColumnFlowContract$Model, ColumnFlowContract$View, List<PosterInfo>> {
    public static final String ARGS_COLUMN_ITEM = "args_column_item";
    @Autowired(name = "/ad/service/ADService")
    ADBizService mADService;
    private PlateColumn mPlateColumn;
    private MultiTypePosterHelper multiTypePosterHelper;
    private int[] positions = new int[]{-1};
    private QPosterFlow posterFlow;

    @Inject
    public ColumnFlowPresenter(ColumnFlowContract$Model columnFlowContract$Model, ColumnFlowContract$View columnFlowContract$View) {
        super(columnFlowContract$Model, columnFlowContract$View);
        ARouter.getInstance().inject(this);
        this.mPageEngine.newBuilder().setPageSize(24).builder();
    }

    protected void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        this.mPlateColumn = (PlateColumn) bundle.getParcelable("args_column_item");
        ((ColumnFlowContract$View) this.mRootView).updateTitle(this.mPlateColumn.getPlateName());
        this.multiTypePosterHelper = new MultiTypePosterHelper();
        this.posterFlow = new QPosterFlow();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new MultiTypePosterAdapter(6);
    }

    protected Observable exePageRequest() {
        return requestFlow();
    }

    private Observable requestFlow() {
        this.posterFlow.setPlateId(this.mPlateColumn.getPlateId());
        this.posterFlow.setFlowType(3);
        this.posterFlow.setPositions(this.positions);
        this.mPageEngine.setParam(this.posterFlow);
        return ((ColumnFlowContract$Model) this.mModel).queryModuleFlow(this.mPageEngine.getmPage());
    }

    protected List convertPageData(List<PosterInfo> list) {
        createMoviePosterList(list);
        Tree tag = Timber.tag("HHH");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("multiTypePosterHelper:");
        stringBuilder.append(this.multiTypePosterHelper.getMultiTypePosters().size());
        stringBuilder.append(" data:");
        stringBuilder.append(this.multiTypePosterHelper.getMultiTypePosters().toString());
        tag.i(stringBuilder.toString(), new Object[0]);
        convertRequest(list);
        return this.multiTypePosterHelper.getMultiTypePosters();
    }

    private void convertRequest(List<PosterInfo> list) {
        if (!ArrayUtils.isEmpty(list)) {
            Object linkedList = new LinkedList(list);
            if (ArrayUtils.isEmpty(linkedList) == null) {
                PosterInfo posterInfo = (PosterInfo) linkedList.getLast();
                this.posterFlow.setPlayNum(posterInfo.getPlayNum());
                this.posterFlow.setUpTime((long) posterInfo.getUpTime());
                this.posterFlow.setVideoInfoId(posterInfo.getId());
            }
        }
    }

    public void onRefresh() {
        this.multiTypePosterHelper.initLoader();
        this.positions = new int[]{-1};
        this.posterFlow.setPlayNum(0);
        this.posterFlow.setUpTime(0);
        this.posterFlow.setVideoInfoId(0);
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
            Tree tag = Timber.tag("HHH");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("filterBannerAds:");
            stringBuilder.append(filterOperationAD.toString());
            tag.i(stringBuilder.toString(), new Object[0]);
            this.multiTypePosterHelper.addBannerAd(filterOperationAD);
            ((ColumnFlowContract$View) this.mRootView).showBannerView();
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
            for (PosterInfo createMoviePoster : list) {
                createMoviePoster(createMoviePoster);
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
            str = this.mPlateColumn.filterOperationAD(this.mADService.fetchOrderADByKey(str));
            if (str != null) {
                this.multiTypePosterHelper.addGroupAd(str);
                str = this.multiTypePosterHelper;
                str.addGroupLine(8, str.getLastItemType());
            }
        }
    }

    public PlateColumn getmPlateColumn() {
        return this.mPlateColumn;
    }
}
