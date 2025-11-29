package com.seven.movie.cachemovie.mvp.presenter;

import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.cachemovie.mvp.contract.DownloadedContract$View;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import java.util.List;
import org.simple.eventbus.EventBus;

class DownloadedPresenter$5 extends Thread {
    final /* synthetic */ DownloadedPresenter this$0;
    final /* synthetic */ List val$list;

    DownloadedPresenter$5(DownloadedPresenter downloadedPresenter, List list) {
        this.this$0 = downloadedPresenter;
        this.val$list = list;
    }

    public void run() {
        super.run();
        ((DownloadedContract$View) DownloadedPresenter.access$900(this.this$0)).getHActivity().runOnUiThread(new Runnable() {
            public void run() {
                DownloadedPresenter.access$800(DownloadedPresenter$5.this.this$0).showLoading(((DownloadedContract$View) DownloadedPresenter.access$700(DownloadedPresenter$5.this.this$0)).getHActivity(), "正在删除影片，请稍等...");
            }
        });
        for (HEditBean data : this.val$list) {
            M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) data.getData();
            if (m3U8DloaderTask != null) {
                M3U8ParallelDloader.with().deleteTaskById(m3U8DloaderTask.getId());
            }
        }
        ((DownloadedContract$View) DownloadedPresenter.access$1100(this.this$0)).getHActivity().runOnUiThread(new Runnable() {
            public void run() {
                DownloadedPresenter.access$800(DownloadedPresenter$5.this.this$0).hiddenLoading();
                DownloadedPresenter$5.this.this$0.loadFirstData();
                ((DownloadedContract$View) DownloadedPresenter.access$1000(DownloadedPresenter$5.this.this$0)).showDeleteSuccess();
                EventBus.getDefault().post(Integer.valueOf(1), MyCachePresenter.REFRESH_LOCAL_CACHE_FILE);
            }
        });
    }
}
