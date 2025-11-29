package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.FriendListContract;
import com.seven.movie.lvideo.mvp.p093ui.adapter.FriendListAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class FriendListPresenter extends HLWBasePagePresenter<FriendListContract.Model, FriendListContract.View, List<ShortAuthorRep>> {
    private int type = 0;
    protected LVideoModelService mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<ShortAuthorRep> list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Inject
    public FriendListPresenter(FriendListContract.Model model, FriendListContract.View view) {
        super(model, view);
        this.mLVideoModelService.initModelService(this.mRepositoryManager);
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new FriendListAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        if (this.type == 0) {
            return ((FriendListContract.Model) this.mModel).queryFollowerList(this.mPageEngine.getmPage());
        }
        return ((FriendListContract.Model) this.mModel).queryFansList(this.mPageEngine.getmPage());
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt("type");
        }
        super.init(bundle);
        loadFirstData();
        initOnClick();
    }

    public void subscribeUpUser(final int i) {
        this.mLVideoModelService.subscribeUpUser(compose(this.mApplication, this.mRootView), (ShortAuthorRep) this.mAdapter.getData().get(i), new NetModelCallback<ShortAuthorRep>() { // from class: com.seven.movie.lvideo.mvp.presenter.FriendListPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(ShortAuthorRep shortAuthorRep) {
                if (i < ((HLWBasePagePresenter) FriendListPresenter.this).mAdapter.getData().size()) {
                    ((HLWBasePagePresenter) FriendListPresenter.this).mAdapter.getData().set(i, shortAuthorRep);
                }
                ((FriendListAdapter) ((HLWBasePagePresenter) FriendListPresenter.this).mAdapter).refreshAttention(i);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ToastUtils.showShort(str);
            }
        });
    }

    private void initOnClick() {
        ((FriendListAdapter) this.mAdapter).setOnClickCallBack(new FriendListAdapter.OnClickCallBack() { // from class: com.seven.movie.lvideo.mvp.presenter.FriendListPresenter.2
            @Override // com.seven.movie.lvideo.mvp.p093ui.adapter.FriendListAdapter.OnClickCallBack
            public void OnLike(int i) {
                FriendListPresenter.this.subscribeUpUser(i);
            }
        });
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$FriendListPresenter$9VLBOFCbkXOF6MC3t3-SbwNuoDE
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                FriendListPresenter.this.lambda$initOnClick$0$FriendListPresenter(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initOnClick$0$FriendListPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == C4717R.C4722id.iv_head) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(ApiConstant.DATA, (ShortAuthorRep) this.mAdapter.getData().get(i));
            StartActivityUtils.upInfo(bundle);
        }
    }
}
