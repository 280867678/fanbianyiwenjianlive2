package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.adapter.MultiTypePosterAdapter;
import com.seven.movie.common.adapter.multi.MultiTypePosterHelper;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commondata.entity.rep.PosterGroupInfo;
import com.seven.movie.commondata.entity.rep.PosterInfo;
import com.seven.movie.commondata.entity.req.QPosterMoreFlow;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract$Model;
import com.seven.movie.home.mvp.contract.GroupMoreFlowContract$View;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import timber.log.Timber;

@FragmentScope
public class GroupMoreFlowPresenter extends HLWBasePagePresenter<GroupMoreFlowContract$Model, GroupMoreFlowContract$View, List<PosterInfo>> {
    public static final String ARGS_MODULE_ID = "args_module_id";
    public static final String ARGS_MODULE_TITLE = "args_module_title";
    public static final String ARGS_MODULE_TYPE = "args_module_type";
    public static final String ARGS_PLATE_ID = "args_plate_id";
    @Autowired(name = "/ad/service/ADService")
    ADBizService mADService;
    private int moduleId;
    private int moduleType;
    private MultiTypePosterHelper multiTypePosterHelper;
    private int plateId;
    private String title;

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public GroupMoreFlowPresenter(GroupMoreFlowContract$Model groupMoreFlowContract$Model, GroupMoreFlowContract$View groupMoreFlowContract$View) {
        super(groupMoreFlowContract$Model, groupMoreFlowContract$View);
        ARouter.getInstance().inject(this);
        this.mPageEngine.newBuilder().setPageSize(24).builder();
    }

    protected void initParameter(Bundle bundle) {
        super.initParameter(bundle);
        this.moduleId = bundle.getInt("args_module_id");
        this.plateId = bundle.getInt("args_plate_id");
        this.moduleType = bundle.getInt(ARGS_MODULE_TYPE);
        this.title = bundle.getString("args_module_title");
        this.multiTypePosterHelper = new MultiTypePosterHelper();
        if (StringUtils.isNotEmpty(this.title) != null) {
            ((GroupMoreFlowContract$View) this.mRootView).showTitle(this.title);
        }
        loadFirstData();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new MultiTypePosterAdapter();
    }

    protected Observable exePageRequest() {
        return requestFlow();
    }

    private Observable requestFlow() {
        QPosterMoreFlow qPosterMoreFlow = new QPosterMoreFlow();
        qPosterMoreFlow.setModuleId(this.moduleId);
        qPosterMoreFlow.setPlateId(this.plateId);
        this.mPageEngine.setParam(qPosterMoreFlow);
        return ((GroupMoreFlowContract$Model) this.mModel).queryModuleMore(this.mPageEngine.getmPage());
    }

    protected List convertPageData(List<PosterInfo> list) {
        createMoviePosterList(list);
        list = Timber.tag("HHH");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("multiTypePosterHelper:");
        stringBuilder.append(this.multiTypePosterHelper.getMultiTypePosters().size());
        stringBuilder.append(" data:");
        stringBuilder.append(this.multiTypePosterHelper.getMultiTypePosters().toString());
        list.i(stringBuilder.toString(), new Object[0]);
        return this.multiTypePosterHelper.getMultiTypePosters();
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.multiTypePosterHelper.clearData();
    }

    public void onRefresh() {
        this.multiTypePosterHelper.initLoader();
        super.onRefresh();
    }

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
        if (!StringUtils.isEmpty(str)) {
            str = this.mADService.fetchOrderADByKey(str);
            if (str != null) {
                this.multiTypePosterHelper.addGroupAd(str);
            }
        }
    }
}
