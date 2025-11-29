package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract;
import com.seven.movie.lvideo.mvp.p093ui.adapter.LikeLVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class MyLikeLVideoPresenter extends HLWBasePagePresenter<MyLikeLVideoContract.Model, MyLikeLVideoContract.View, List<LVideoPage>> {
    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<LVideoPage> list) {
        return list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        return true;
    }

    @Inject
    public MyLikeLVideoPresenter(MyLikeLVideoContract.Model model, MyLikeLVideoContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new LikeLVideoAdapter(this.mApplication);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        return ((MyLikeLVideoContract.Model) this.mModel).queryLikeVideoList(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return list;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        loadFirstData();
        initOnClick();
    }

    @Subscriber(tag = EventBusHub.SVIDEO.ATTENTION_CHANGE)
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        List data = this.mAdapter.getData();
        for (int i = 0; i < data.size(); i++) {
            if (((LVideoPage) data.get(i)).getUpUser() != null && ((LVideoPage) data.get(i)).getUpUser().getUpUid() == shortAuthorRep.getUpUid()) {
                ((LVideoPage) data.get(i)).setUpUser(shortAuthorRep);
                return;
            }
        }
    }

    public void initOnClick() {
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.lvideo.mvp.presenter.-$$Lambda$MyLikeLVideoPresenter$R9qAEGonfzeAnnrc2AHX9ehLJVM
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MyLikeLVideoPresenter.this.lambda$initOnClick$0$MyLikeLVideoPresenter(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initOnClick$0$MyLikeLVideoPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == C4717R.C4722id.rl_video) {
            Bundle bundle = new Bundle();
            bundle.putInt(ApiConstant.VIDEO_ID, ((LVideoPage) this.mAdapter.getData().get(i)).getId());
            bundle.putString("type", "likesVideoList");
            bundle.putInt(ApiConstant.DATA, SessionManager.getDefault().getSessionUser().getUserId());
            SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(this.mAdapter.getData()));
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_INFO_ACTIVITY, bundle);
        }
    }
}
