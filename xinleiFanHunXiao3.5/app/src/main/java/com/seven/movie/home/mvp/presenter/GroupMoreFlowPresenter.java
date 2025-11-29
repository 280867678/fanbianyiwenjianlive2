package com.seven.movie.home.mvp.presenter;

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
import com.seven.movie.commondata.entity.rep.PosterGroupInfo;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterMoreFlow;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.home.app.service.VideoModelImpl;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import timber.log.Timber;

@FragmentScope
/* loaded from: classes12.dex */
public class GroupMoreFlowPresenter extends HLWBasePagePresenter<GroupMoreFlowContract.Model, GroupMoreFlowContract.View, List<PosterInfo>> {
    public static final String ARGS_MODULE_ID = "args_module_id";
    public static final String ARGS_MODULE_TITLE = "args_module_title";
    public static final String ARGS_MODULE_TYPE = "args_module_type";
    public static final String ARGS_PLATE_ID = "args_plate_id";
    @Autowired(name = RouterHub.ADComponent.FETCH_AD_SERVICE)
    ADBizService mADService;
    private int moduleId;
    private int moduleType;
    private MultiTypePosterHelper multiTypePosterHelper;
    private int plateId;
    private String title;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Inject
    public GroupMoreFlowPresenter(GroupMoreFlowContract.Model model, GroupMoreFlowContract.View view) {
        super(model, view);
        ARouter.getInstance().inject(this);
        this.mPageEngine.newBuilder().setPageSize(24).builder();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        this.moduleId = bundle.getInt("args_module_id");
        this.plateId = bundle.getInt("args_plate_id");
        this.moduleType = bundle.getInt(ARGS_MODULE_TYPE);
        this.title = bundle.getString("args_module_title");
        this.multiTypePosterHelper = new MultiTypePosterHelper();
        if (StringUtils.isNotEmpty(this.title)) {
            ((GroupMoreFlowContract.View) this.mRootView).showTitle(this.title);
        }
        loadFirstData();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new MultiTypePosterAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return requestFlow();
    }

    private Observable requestFlow() {
        QPosterMoreFlow qPosterMoreFlow = new QPosterMoreFlow();
        qPosterMoreFlow.setModuleId(this.moduleId);
        qPosterMoreFlow.setPlateId(this.plateId);
        this.mPageEngine.setParam(qPosterMoreFlow);
        return ((GroupMoreFlowContract.Model) this.mModel).queryModuleMore(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<PosterInfo> list) {
        createMoviePosterList(list);
        Timber.Tree tag = Timber.tag("HHH");
        tag.mo18i("multiTypePosterHelper:" + this.multiTypePosterHelper.getMultiTypePosters().size() + " data:" + this.multiTypePosterHelper.getMultiTypePosters().toString(), new Object[0]);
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.multiTypePosterHelper.clearData();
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

    private void createMoviePosterList(List<PosterInfo> list) {
        if (!ArrayUtils.isEmpty(list)) {
            for (PosterInfo posterInfo : list) {
                convertPoster(posterInfo);
                createMoviePoster(posterInfo);
            }
        }
    }

    private void convertPoster(PosterInfo posterInfo) {
        if (posterInfo != null) {
            PosterGroupInfo posterGroupInfo = new PosterGroupInfo();
            posterGroupInfo.setModuleId(this.moduleId);
            posterGroupInfo.setType(this.moduleType);
            posterGroupInfo.setPlateId(this.plateId);
            posterInfo.setPosterGroupInfo(posterGroupInfo);
        }
    }

    private void createMoviePoster(PosterInfo posterInfo) {
        if (posterInfo != null) {
            createGroupAd(posterInfo.getFlowAdKey());
            this.multiTypePosterHelper.addGroupPoster(posterInfo);
        }
    }

    private void createGroupAd(String str) {
        PBootADs fetchOrderADByKey;
        if (!StringUtils.isEmpty(str) && (fetchOrderADByKey = this.mADService.fetchOrderADByKey(str)) != null) {
            this.multiTypePosterHelper.addGroupAd(fetchOrderADByKey);
        }
    }
}
