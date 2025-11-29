package com.seven.movie.cachemovie.mvp.presenter;

import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.cachemovie.mvp.contract.DownloadingContract$View;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import java.util.List;
import org.simple.eventbus.EventBus;

class DownloadingPresenter$5 extends Thread {
    final /* synthetic */ DownloadingPresenter this$0;
    final /* synthetic */ List val$list;

    DownloadingPresenter$5(DownloadingPresenter downloadingPresenter, List list) {
        this.this$0 = downloadingPresenter;
        this.val$list = list;
    }

    public void run() {
        super.run();
        ((DownloadingContract$View) DownloadingPresenter.access$900(this.this$0)).getHActivity().runOnUiThread(new Runnable() {
            public void run() {
                DownloadingPresenter.access$800(DownloadingPresenter$5.this.this$0).showLoading(((DownloadingContract$View) DownloadingPresenter.access$700(DownloadingPresenter$5.this.this$0)).getHActivity(), "正在删除影片，请稍等...");
            }
        });
        for (HEditBean data : this.val$list) {
            M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) data.getData();
            if (m3U8DloaderTask != null) {
                M3U8ParallelDloader.with().deleteTaskById(m3U8DloaderTask.getId());
            }
        }
        ((DownloadingContract$View) DownloadingPresenter.access$1100(this.this$0)).getHActivity().runOnUiThread(new Runnable() {
            public void run() {
                DownloadingPresenter.access$800(DownloadingPresenter$5.this.this$0).hiddenLoading();
                DownloadingPresenter$5.this.this$0.loadFirstData();
                ((DownloadingContract$View) DownloadingPresenter.access$1000(DownloadingPresenter$5.this.this$0)).showDeleteSuccess();
                EventBus.getDefault().post(Integer.valueOf(1), MyCachePresenter.REFRESH_LOCAL_CACHE_FILE);
            }
        });
    }
}
