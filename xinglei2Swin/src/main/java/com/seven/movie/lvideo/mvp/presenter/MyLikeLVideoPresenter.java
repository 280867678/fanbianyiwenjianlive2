package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.MyLikeLVideoContract$View;
import com.seven.movie.lvideo.mvp.ui.adapter.LikeLVideoAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class MyLikeLVideoPresenter extends HLWBasePagePresenter<MyLikeLVideoContract$Model, MyLikeLVideoContract$View, List<LVideoPage>> {
    protected List convertPageData(List<LVideoPage> list) {
        return list;
    }

    protected boolean loadPageBefore() {
        return true;
    }

    @Inject
    public MyLikeLVideoPresenter(MyLikeLVideoContract$Model myLikeLVideoContract$Model, MyLikeLVideoContract$View myLikeLVideoContract$View) {
        super(myLikeLVideoContract$Model, myLikeLVideoContract$View);
        this.mPageEngine.newBuilder().setPageSize(18).builder();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new LikeLVideoAdapter(this.mApplication);
    }

    protected Observable exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(SessionManager.getDefault().getSessionUser().getUserId()));
        return ((MyLikeLVideoContract$Model) this.mModel).queryLikeVideoList(this.mPageEngine.getmPage());
    }

    protected List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return list;
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        loadFirstData();
        initOnClick();
    }

    @Subscriber(tag = "attention_change")
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        List data = this.mAdapter.getData();
        int i = 0;
        while (i < data.size()) {
            if (((LVideoPage) data.get(i)).getUpUser() == null || ((LVideoPage) data.get(i)).getUpUser().getUpUid() != shortAuthorRep.getUpUid()) {
                i++;
            } else {
                ((LVideoPage) data.get(i)).setUpUser(shortAuthorRep);
                return;
            }
        }
    }

    public void initOnClick() {
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$MyLikeLVideoPresenter$R9qAEGonfzeAnnrc2AHX9ehLJVM(this));
    }

    public /* synthetic */ void lambda$initOnClick$0$MyLikeLVideoPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == R.id.rl_video) {
            baseQuickAdapter = new Bundle();
            baseQuickAdapter.putInt(ApiConstant.VIDEO_ID, ((LVideoPage) this.mAdapter.getData().get(i)).getId());
            baseQuickAdapter.putString("type", "likesVideoList");
            baseQuickAdapter.putInt(ApiConstant.DATA, SessionManager.getDefault().getSessionUser().getUserId());
            SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(this.mAdapter.getData()));
            Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_INFO_ACTIVITY, baseQuickAdapter);
        }
    }
}
