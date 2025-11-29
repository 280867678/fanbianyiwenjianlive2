package com.seven.movie.svideo.mvp.presenter;

import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.adapter.MultiTypePosterAdapter;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterFlow;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.svideo.mvp.contract.SVideoColumnContract;
import io.reactivex.Observable;
import java.util.LinkedList;
import java.util.List;
import javax.inject.Inject;
import timber.log.Timber;

@FragmentScope
/* loaded from: classes4.dex */
public class SVideoColumnPresenter extends HLWBasePagePresenter<SVideoColumnContract.Model, SVideoColumnContract.View, List<PosterInfo>> {
    public static final String ARGS_COLUMN_FLOW_TYPE = "args_column_flow_type";
    @Autowired(name = RouterHub.ADComponent.FETCH_AD_SERVICE)
    ADBizService mADService;
    private MultiTypePosterHelper multiTypePosterHelper;
    private QPosterFlow posterFlow;
    private int flowType = 1;
    private int[] positions = {-1};

    @Inject
    public SVideoColumnPresenter(SVideoColumnContract.Model model, SVideoColumnContract.View view) {
        super(model, view);
        ARouter.getInstance().inject(this);
        this.mPageEngine.newBuilder().setPageSize(24).builder();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        this.flowType = bundle.getInt(ARGS_COLUMN_FLOW_TYPE);
        this.multiTypePosterHelper = new MultiTypePosterHelper();
        this.posterFlow = new QPosterFlow();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new MultiTypePosterAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.posterFlow.setFlowType(this.flowType);
        this.posterFlow.setPositions(this.positions);
        this.mPageEngine.setParam(this.posterFlow);
        return ((SVideoColumnContract.Model) this.mModel).queryShortFilmFlow(this.mPageEngine.getmPage());
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<PosterInfo> list) {
        createMoviePosterList(list);
        Timber.Tree tag = Timber.tag("HHH");
        tag.mo18i("multiTypePosterHelper:" + this.multiTypePosterHelper.getMultiTypePosters().size() + " data:" + this.multiTypePosterHelper.getMultiTypePosters().toString(), new Object[0]);
        convertRequest(list);
        return this.multiTypePosterHelper.getMultiTypePosters();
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.multiTypePosterHelper.clearData();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void loadFirstData() {
        this.multiTypePosterHelper.initLoader();
        super.loadFirstData();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.mvp.IPagePresenter
    public void onRefresh() {
        this.positions = new int[]{-1};
        this.posterFlow.setPlayNum(0);
        this.posterFlow.setUpTime(0L);
        this.posterFlow.setVideoInfoId(0);
        this.multiTypePosterHelper.initLoader();
        super.onRefresh();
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
            this.positions = posterInfo.getPositions();
            this.multiTypePosterHelper.addGroupPoster(posterInfo);
            createGroupAd(posterInfo.getFlowAdKey());
        }
    }

    private void createGroupAd(String str) {
        PBootADs fetchOrderADByKey;
        if (!StringUtils.isEmpty(str) && (fetchOrderADByKey = this.mADService.fetchOrderADByKey(str)) != null) {
            this.multiTypePosterHelper.addGroupAd(fetchOrderADByKey);
        }
    }
}
