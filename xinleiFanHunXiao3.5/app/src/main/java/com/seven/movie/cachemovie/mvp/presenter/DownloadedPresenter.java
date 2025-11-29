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
import com.seven.movie.cachemovie.C3850R;
import com.seven.movie.cachemovie.mvp.adapter.DownloadedAdapter;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract;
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
public class DownloadedPresenter extends HLWBasePagePresenter<DownloadedContract.Model, DownloadedContract.View, List<HEditBean<M3U8DloaderTask>>> {
    private HEditHelper<M3U8DloaderTask> hEditHelper;
    private PopupWindowService mPopupWindowService;
    private int watchPosition;

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return null;
    }

    @Inject
    public DownloadedPresenter(DownloadedContract.Model model, DownloadedContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new DownloadedAdapter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<HEditBean<M3U8DloaderTask>> list) {
        List<M3U8DloaderTask> queryAllCompleteTask = M3U8ParallelDloader.with().parallelQueueHelper().queryAllCompleteTask();
        EventBus.getDefault().post(1, EventBusHub.TITLE_EDIT_CHANGE);
        return this.hEditHelper.convertData(queryAllCompleteTask);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        loadFirstData();
        addItemOnClick();
    }

    private void addItemOnClick() {
        this.mAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadedPresenter.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HEditBean hEditBean = (HEditBean) baseQuickAdapter.getData().get(i);
                if (hEditBean != null) {
                    M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) hEditBean.getData();
                    DownloadData downloadData = (DownloadData) m3U8DloaderTask.getmDloadTaskInfo().getMovieDloadInfo().getMovieInfo();
                    if (view.getId() == C3850R.C3855id.rl_user_cache) {
                        DownloadedPresenter.this.startPlay(m3U8DloaderTask, downloadData);
                        DownloadedPresenter.this.watchPosition = i;
                    }
                }
            }
        });
    }

    public void notifyWatchPosition() {
        if (this.watchPosition != 0) {
            new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadedPresenter.2
                @Override // java.lang.Runnable
                public void run() {
                    if (((HLWBasePagePresenter) DownloadedPresenter.this).mAdapter != null) {
                        ((HLWBasePagePresenter) DownloadedPresenter.this).mAdapter.notifyItemChanged(DownloadedPresenter.this.watchPosition);
                        DownloadedPresenter.this.watchPosition = 0;
                    }
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startPlay(M3U8DloaderTask m3U8DloaderTask, DownloadData downloadData) {
        m3U8DloaderTask.checkLocalTask();
        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != 7) {
            ToastUtils.showShort("该影片缓存文件部分丢失，请在缓存中播放！");
            EventBus.getDefault().post("", EventBusHub.REFRESH_DOWN_DATA);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(EventBusHub.DOWN.DOWNLOAD_KEY, m3U8DloaderTask.getId());
        bundle.putSerializable(EventBusHub.DOWN.DOWNLOAD_DATA, downloadData);
        ARouter.getInstance().build(RouterHub.APP_LOCAL_PLAYER).with(bundle).navigation(((DownloadedContract.View) this.mRootView).getHActivity());
    }

    public void refreshData() {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        initEditHelper();
        return true;
    }

    @Subscriber(tag = EventBusHub.DownloadTag.DOWN_FINISH)
    public void finishEB(String str) {
        onRefresh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(4);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper<>();
        ((DownloadedContract.View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new HEditHelper.IEditListener() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadedPresenter.3
            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void deleteAll(List<HEditBean> list) {
                DownloadedPresenter.this.removeLocalFile(list);
            }

            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void refresh() {
                ((HLWBasePagePresenter) DownloadedPresenter.this).mAdapter.notifyDataSetChanged();
            }
        });
        this.hEditHelper.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadedPresenter.4
            @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
            public void onItemClick() {
                ((DownloadedContract.View) ((BasePresenter) DownloadedPresenter.this).mRootView).showItemSelectState();
            }
        });
        ((DownloadedAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLocalFile(final List<HEditBean> list) {
        if (list != null && list.size() != 0) {
            new Thread() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadedPresenter.5
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    super.run();
                    ((DownloadedContract.View) ((BasePresenter) DownloadedPresenter.this).mRootView).getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadedPresenter.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DownloadedPresenter.this.mPopupWindowService.showLoading(((DownloadedContract.View) ((BasePresenter) DownloadedPresenter.this).mRootView).getHActivity(), "正在删除影片，请稍等...");
                        }
                    });
                    for (HEditBean hEditBean : list) {
                        M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) hEditBean.getData();
                        if (m3U8DloaderTask != null) {
                            M3U8ParallelDloader.with().deleteTaskById(m3U8DloaderTask.getId());
                        }
                    }
                    ((DownloadedContract.View) ((BasePresenter) DownloadedPresenter.this).mRootView).getHActivity().runOnUiThread(new Runnable() { // from class: com.seven.movie.cachemovie.mvp.presenter.DownloadedPresenter.5.2
                        @Override // java.lang.Runnable
                        public void run() {
                            DownloadedPresenter.this.mPopupWindowService.hiddenLoading();
                            DownloadedPresenter.this.loadFirstData();
                            ((DownloadedContract.View) ((BasePresenter) DownloadedPresenter.this).mRootView).showDeleteSuccess();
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

    @Subscriber(tag = EventBusHub.REFRESH_ABLUM_DOWN_DATA)
    public void onRefresh(String str) {
        ((DownloadedAdapter) this.mAdapter).initMap();
        loadFirstData();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
    }
}
