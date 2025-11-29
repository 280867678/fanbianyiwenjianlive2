package com.seven.movie.cachemovie.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract$Model;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract$View;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.DOWN;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class DownloadingPresenter extends HLWBasePagePresenter<DownloadingContract$Model, DownloadingContract$View, List<HEditBean<M3U8DloaderTask>>> {
    private HEditHelper<M3U8DloaderTask> hEditHelper;
    private PopupWindowService mPopupWindowService;
    private int watchPosition;

    protected Observable exePageRequest() {
        return null;
    }

    public void notifyWatchTime() {
    }

    @Inject
    public DownloadingPresenter(DownloadingContract$Model downloadingContract$Model, DownloadingContract$View downloadingContract$View) {
        super(downloadingContract$Model, downloadingContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        loadFirstData();
        addItemOnClick();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new DownloadingAdapter();
    }

    private void addItemOnClick() {
        this.mAdapter.setOnItemChildClickListener(new DownloadingPresenter$1(this));
    }

    public void notifyWatchPosition() {
        if (this.watchPosition != 0) {
            new Handler().postDelayed(new DownloadingPresenter$2(this), 500);
        }
    }

    private void startPlay(M3U8DloaderTask m3U8DloaderTask, DownloadData downloadData) {
        Bundle bundle = new Bundle();
        bundle.putString(DOWN.DOWNLOAD_KEY, m3U8DloaderTask.getId());
        bundle.putSerializable(DOWN.DOWNLOAD_DATA, downloadData);
        ARouter.getInstance().build(RouterHub.APP_LOCAL_PLAYER).with(bundle).navigation(((DownloadingContract$View) this.mRootView).getHActivity());
    }

    protected List convertPageData(List<HEditBean<M3U8DloaderTask>> list) {
        list = M3U8ParallelDloader.with().parallelQueueHelper().queryNotCompleteTask();
        EventBus.getDefault().post(Integer.valueOf(0), EventBusHub.TITLE_EDIT_CHANGE);
        return this.hEditHelper.convertData(list);
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return true;
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(4);
    }

    @Subscriber(tag = "down_finish")
    public void finishEB(String str) {
        onRefresh();
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper();
        ((DownloadingContract$View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new DownloadingPresenter$3(this));
        this.hEditHelper.setOnItemClick(new DownloadingPresenter$4(this));
        ((DownloadingAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    private void removeLocalFile(List<HEditBean> list) {
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            new DownloadingPresenter$5(this, list).start();
        }
    }

    @Subscriber(tag = "refresh_down_data")
    public void refreshLocal(String str) {
        loadFirstData();
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
