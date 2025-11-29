package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.FriendListContract$Model;
import com.seven.movie.lvideo.mvp.contract.FriendListContract$View;
import com.seven.movie.lvideo.mvp.ui.adapter.FriendListAdapter;
import com.seven.movie.lvideo.mvp.ui.adapter.FriendListAdapter$OnClickCallBack;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class FriendListPresenter extends HLWBasePagePresenter<FriendListContract$Model, FriendListContract$View, List<ShortAuthorRep>> {
    protected LVideoModelService mLVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    private int type = null;

    protected List convertPageData(List<ShortAuthorRep> list) {
        return list;
    }

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public FriendListPresenter(FriendListContract$Model friendListContract$Model, FriendListContract$View friendListContract$View) {
        super(friendListContract$Model, friendListContract$View);
        this.mLVideoModelService.initModelService(this.mRepositoryManager);
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new FriendListAdapter();
    }

    protected Observable exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        if (this.type == 0) {
            return ((FriendListContract$Model) this.mModel).queryFollowerList(this.mPageEngine.getmPage());
        }
        return ((FriendListContract$Model) this.mModel).queryFansList(this.mPageEngine.getmPage());
    }

    public void init(Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt("type");
        }
        super.init(bundle);
        loadFirstData();
        initOnClick();
    }

    public void subscribeUpUser(final int i) {
        this.mLVideoModelService.subscribeUpUser(compose(this.mApplication, this.mRootView), (ShortAuthorRep) this.mAdapter.getData().get(i), new NetModelCallback<ShortAuthorRep>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(ShortAuthorRep shortAuthorRep) {
                if (i < FriendListPresenter.this.mAdapter.getData().size()) {
                    FriendListPresenter.this.mAdapter.getData().set(i, shortAuthorRep);
                }
                ((FriendListAdapter) FriendListPresenter.this.mAdapter).refreshAttention(i);
            }

            public void onFail(String str) {
                ToastUtils.showShort(str);
            }
        });
    }

    private void initOnClick() {
        ((FriendListAdapter) this.mAdapter).setOnClickCallBack(new FriendListAdapter$OnClickCallBack() {
            public void OnLike(int i) {
                FriendListPresenter.this.subscribeUpUser(i);
            }
        });
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$FriendListPresenter$9VLBOFCbkXOF6MC3t3-SbwNuoDE());
    }

    public /* synthetic */ void lambda$initOnClick$0$FriendListPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == R.id.iv_head) {
            baseQuickAdapter = new Bundle();
            baseQuickAdapter.putParcelable(ApiConstant.DATA, (ShortAuthorRep) this.mAdapter.getData().get(i));
            StartActivityUtils.upInfo(baseQuickAdapter);
        }
    }
}
