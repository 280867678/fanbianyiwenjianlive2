package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract$View;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.ui.adapter.AttentionLVideoAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class LVideoSingleVideoPresenter extends BaseLVideoPresenter<LVideoSingleVideoContract$Model, LVideoSingleVideoContract$View, List<LVideoPage>> {
    LVideoModelService mLVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    private List<LVideoPage> mLVideoPageList = new ArrayList();
    private SVideoAdDataManager sVideoAdDataManager = new SVideoAdDataManager();
    private int videoId;

    protected Observable exePageRequest() {
        return null;
    }

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public LVideoSingleVideoPresenter(LVideoSingleVideoContract$Model lVideoSingleVideoContract$Model, LVideoSingleVideoContract$View lVideoSingleVideoContract$View) {
        super(lVideoSingleVideoContract$Model, lVideoSingleVideoContract$View);
    }

    protected BaseQuickAdapter providerAdapter() {
        return new AttentionLVideoAdapter(this);
    }

    protected List convertPageData(List<LVideoPage> list) {
        return this.sVideoAdDataManager.getNoAdsVideoData(this.mLVideoPageList);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.videoId = bundle.getInt(ApiConstant.VIDEO_ID);
        this.videoCommentId = bundle.getInt("args_video_comment_id");
        requestVideoPage();
    }

    public void requestVideoPage() {
        this.mLVideoModelService.queryWorksVideoInfo(composeHasLoading(this.mRootView), new NetModelCallback<LVideoPage>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onFail(String str) {
            }

            public void onSuccess(LVideoPage lVideoPage) {
                LVideoSingleVideoPresenter.this.mLVideoPageList.add(lVideoPage);
                LVideoSingleVideoPresenter.this.loadFirstData();
                ((LVideoSingleVideoContract$View) LVideoSingleVideoPresenter.this.mRootView).selectPos(0);
            }
        }, this.videoId);
    }
}
