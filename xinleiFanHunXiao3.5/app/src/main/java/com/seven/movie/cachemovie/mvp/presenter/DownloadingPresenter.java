package com.seven.movie.cachemovie.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.cachemovie.C3850R;
import com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class DownloadingPresenter extends HLWBasePagePresenter<DownloadingContract.Model, DownloadingContract.View, List<HEditBean<M3U8DloaderTask>>> {
    private HEditHelper<M3U8DloaderTask> hEditHelper;
    private PopupWindowService mPopupWindowService;
    private int watchPosition;

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return null;
    }

    public void notifyWatchTime() {
    }

    @Inject
    public DownloadingPresenter(DownloadingContract.Model model, DownloadingContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        loadFirstData();
        addItemOnClick();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new DownloadingAdapter();
    }

    private void addItemOnClick() {
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadingPresenter.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HEditBean hEditBean = (HEditBean) baseQuickAdapter.getData().get(i);
                if (hEditBean != null) {
                    M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) hEditBean.getData();
                    DloadTaskInfo dloadTaskInfo = m3U8DloaderTask.getmDloadTaskInfo();
                    DownloadData downloadData = (DownloadData) dloadTaskInfo.getMovieDloadInfo().getMovieInfo();
                    if (view.getId() == C3850R.C3855id.ll_play) {
                        int downState = dloadTaskInfo.getDownState();
                        if (downState == 9) {
                            ToastUtils.showShort("下载文件已经损害,不能正常播放");
                            return;
                        }
                        if (downState == 3) {
                            m3U8DloaderTask.playing();
                        }
                        DownloadingPresenter.this.startPlay(m3U8DloaderTask, downloadData);
                        DownloadingPresenter.this.watchPosition = i;
                    }
                }
            }
        });
    }

    public void notifyWatchPosition() {
        if (this.watchPosition != 0) {
            new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadingPresenter.2
                @Override // java.lang.Runnable
                public void run() {
                    if (((HLWBasePagePresenter) DownloadingPresenter.this).mAdapter != null) {
                        ((HLWBasePagePresenter) DownloadingPresenter.this).mAdapter.notifyItemChanged(DownloadingPresenter.this.watchPosition);
                        DownloadingPresenter.this.watchPosition = 0;
                    }
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPlay(M3U8DloaderTask m3U8DloaderTask, DownloadData downloadData) {
        Bundle bundle = new Bundle();
        bundle.putString(EventBusHub.DOWN.DOWNLOAD_KEY, m3U8DloaderTask.getId());
        bundle.putSerializable(EventBusHub.DOWN.DOWNLOAD_DATA, downloadData);
        ARouter.getInstance().build(RouterHub.APP_LOCAL_PLAYER).with(bundle).navigation(((DownloadingContract.View) this.mRootView).getHActivity());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<HEditBean<M3U8DloaderTask>> list) {
        List<M3U8DloaderTask> queryNotCompleteTask = M3U8ParallelDloader.with().parallelQueueHelper().queryNotCompleteTask();
        EventBus.getDefault().post(0, EventBusHub.TITLE_EDIT_CHANGE);
        return this.hEditHelper.convertData(queryNotCompleteTask);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        initEditHelper();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(4);
    }

    @Subscriber(tag = EventBusHub.DownloadTag.DOWN_FINISH)
    public void finishEB(String str) {
        onRefresh();
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper<>();
        ((DownloadingContract.View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new HEditHelper.IEditListener() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadingPresenter.3
            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void deleteAll(List<HEditBean> list) {
                DownloadingPresenter.this.removeLocalFile(list);
            }

            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void refresh() {
                ((HLWBasePagePresenter) DownloadingPresenter.this).mAdapter.notifyDataSetChanged();
            }
        });
        this.hEditHelper.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadingPresenter.4
            @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
            public void onItemClick() {
                ((DownloadingContract.View) ((BasePresenter) DownloadingPresenter.this).mRootView).showItemSelectState();
            }
        });
        ((DownloadingAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLocalFile(final List<HEditBean> list) {
        if (list != null && list.size() != 0) {
            new Thread() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadingPresenter.5
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    ((DownloadingContract.View) ((BasePresenter) DownloadingPresenter.this).mRootView).getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadingPresenter.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DownloadingPresenter.this.mPopupWindowService.showLoading(((DownloadingContract.View) ((BasePresenter) DownloadingPresenter.this).mRootView).getHActivity(), "正在删除影片，请稍等...");
                        }
                    });
                    for (HEditBean hEditBean : list) {
                        M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) hEditBean.getData();
                        if (m3U8DloaderTask != null) {
                            M3U8ParallelDloader.with().deleteTaskById(m3U8DloaderTask.getId());
                        }
                    }
                    ((DownloadingContract.View) ((BasePresenter) DownloadingPresenter.this).mRootView).getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadingPresenter.5.2
                        @Override // java.lang.Runnable
                        public void run() {
                            DownloadingPresenter.this.mPopupWindowService.hiddenLoading();
                            DownloadingPresenter.this.loadFirstData();
                            ((DownloadingContract.View) ((BasePresenter) DownloadingPresenter.this).mRootView).showDeleteSuccess();
                            EventBus.getDefault().post(1, MyCachePresenter.REFRESH_LOCAL_CACHE_FILE);
                        }
                    });
                }
            }.start();
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_DOWN_DATA)
    public void refreshLocal(String str) {
        loadFirstData();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
    }
}
