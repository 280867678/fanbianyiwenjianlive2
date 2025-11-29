package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.LVideoSingleVideoContract;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.p093ui.adapter.AttentionLVideoAdapter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class LVideoSingleVideoPresenter extends BaseLVideoPresenter<LVideoSingleVideoContract.Model, LVideoSingleVideoContract.View, List<LVideoPage>> {
    private int videoId;
    private List<LVideoPage> mLVideoPageList = new ArrayList();
    LVideoModelService mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
    private SVideoAdDataManager sVideoAdDataManager = new SVideoAdDataManager();

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Inject
    public LVideoSingleVideoPresenter(LVideoSingleVideoContract.Model model, LVideoSingleVideoContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new AttentionLVideoAdapter(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<LVideoPage> list) {
        return this.sVideoAdDataManager.getNoAdsVideoData(this.mLVideoPageList);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.videoId = bundle.getInt(ApiConstant.VIDEO_ID);
        this.videoCommentId = bundle.getInt("args_video_comment_id");
        requestVideoPage();
    }

    public void requestVideoPage() {
        this.mLVideoModelService.queryWorksVideoInfo(composeHasLoading(this.mRootView), new NetModelCallback<LVideoPage>() { // from class: com.seven.movie.lvideo.mvp.presenter.LVideoSingleVideoPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(LVideoPage lVideoPage) {
                LVideoSingleVideoPresenter.this.mLVideoPageList.add(lVideoPage);
                LVideoSingleVideoPresenter.this.loadFirstData();
                ((LVideoSingleVideoContract.View) ((BasePresenter) LVideoSingleVideoPresenter.this).mRootView).selectPos(0);
            }
        }, this.videoId);
    }
}
