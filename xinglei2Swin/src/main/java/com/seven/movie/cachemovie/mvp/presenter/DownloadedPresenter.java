package com.seven.movie.cachemovie.mvp.presenter;

import android.os.Bundle;
import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.alibaba.android.arouter.launcher.ARouter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.cachemovie.mvp.adapter.DownloadedAdapter;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract$Model;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract$View;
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
public class DownloadedPresenter extends HLWBasePagePresenter<DownloadedContract$Model, DownloadedContract$View, List<HEditBean<M3U8DloaderTask>>> {
    private HEditHelper<M3U8DloaderTask> hEditHelper;
    private PopupWindowService mPopupWindowService;
    private int watchPosition;

    protected Observable exePageRequest() {
        return null;
    }

    @Inject
    public DownloadedPresenter(DownloadedContract$Model downloadedContract$Model, DownloadedContract$View downloadedContract$View) {
        super(downloadedContract$Model, downloadedContract$View);
    }

    protected BaseQuickAdapter providerAdapter() {
        return new DownloadedAdapter();
    }

    protected List convertPageData(List<HEditBean<M3U8DloaderTask>> list) {
        list = M3U8ParallelDloader.with().parallelQueueHelper().queryAllCompleteTask();
        EventBus.getDefault().post(Integer.valueOf(1), EventBusHub.TITLE_EDIT_CHANGE);
        return this.hEditHelper.convertData(list);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        loadFirstData();
        addItemOnClick();
    }

    private void addItemOnClick() {
        this.mAdapter.setOnItemChildClickListener(new DownloadedPresenter$1(this));
    }

    public void notifyWatchPosition() {
        if (this.watchPosition != 0) {
            new Handler().postDelayed(new DownloadedPresenter$2(this), 1000);
        }
    }

    private void startPlay(M3U8DloaderTask m3U8DloaderTask, DownloadData downloadData) {
        m3U8DloaderTask.checkLocalTask();
        if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() != 7) {
            ToastUtils.showShort("该影片缓存文件部分丢失，请在缓存中播放！");
            EventBus.getDefault().post("", EventBusHub.REFRESH_DOWN_DATA);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(DOWN.DOWNLOAD_KEY, m3U8DloaderTask.getId());
        bundle.putSerializable(DOWN.DOWNLOAD_DATA, downloadData);
        ARouter.getInstance().build(RouterHub.APP_LOCAL_PLAYER).with(bundle).navigation(((DownloadedContract$View) this.mRootView).getHActivity());
    }

    public void refreshData() {
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    protected boolean loadPageBefore() {
        initEditHelper();
        return true;
    }

    @Subscriber(tag = "down_finish")
    public void finishEB(String str) {
        onRefresh();
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(4);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper();
        ((DownloadedContract$View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new DownloadedPresenter$3(this));
        this.hEditHelper.setOnItemClick(new DownloadedPresenter$4(this));
        ((DownloadedAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    private void removeLocalFile(List<HEditBean> list) {
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            new DownloadedPresenter$5(this, list).start();
        }
    }

    @Subscriber(tag = "refresh_down_data")
    public void refreshLocal(String str) {
        loadFirstData();
    }

    @Subscriber(tag = "refresh_ablum_down_data")
    public void onRefresh(String str) {
        ((DownloadedAdapter) this.mAdapter).initMap();
        loadFirstData();
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
