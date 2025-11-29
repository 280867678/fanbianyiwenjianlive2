package com.seven.movie.mvp.presenter;

import com.common.use.util.StringUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.R;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.mvp.contract.MainContract$View;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager.OnTaskRunListener;

class MainPresenter$1 implements OnTaskRunListener {
    final /* synthetic */ MainPresenter this$0;

    public void onTaskFinish(String str) {
    }

    MainPresenter$1(MainPresenter mainPresenter) {
        this.this$0 = mainPresenter;
    }

    public void onProjectSuccessFinish() {
        ((MainContract$View) MainPresenter.access$000(this.this$0)).hiddenLoading();
        this.this$0.initAppBaseData(1);
        this.this$0.initHomeView();
        MainPresenter.access$100(this.this$0).getImToken();
        MainPresenter.access$100(this.this$0).removeAllListener();
        MainPresenter.access$100(this.this$0).addListener(MainPresenter.access$200(this.this$0));
        MainPresenter.access$300(this.this$0).initMessageService();
        if (StringUtils.isNotEmpty(ChannelInfoMgr.getChannelInfo().getCdnKey())) {
            ProxyCacheDefaultManager.getInstance().initParam(ChannelInfoMgr.getChannelInfo().getCdnKey(), SessionManager.getDefault().getSessionUser().getUserId(), (int) SessionManager.getDefault().getDiffServerTime());
            M3U8ParallelDloader.with().initParam(ChannelInfoMgr.getChannelInfo().getCdnKey(), SessionManager.getDefault().getSessionUser().getUserId(), (int) SessionManager.getDefault().getDiffServerTime());
        }
        ProxyCacheDefaultManager.getInstance().initDomain(SessionManager.getDefault().getResourceDomain().fetchVideoDomain());
        M3U8ParallelDloader.with().initDomain(SessionManager.getDefault().getResourceDomain().fetchVideoDomain());
    }

    public void onProjectOnceFailFinish() {
        ((MainContract$View) MainPresenter.access$400(this.this$0)).hiddenLoading();
        ((MainContract$View) MainPresenter.access$500(this.this$0)).showPageForMenuId(R.id.page_main_first);
    }
}
