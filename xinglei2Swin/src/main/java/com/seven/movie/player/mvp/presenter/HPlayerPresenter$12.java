package com.seven.movie.player.mvp.presenter;

import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.commonservice.cache.service.DownloadTaskListener;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;

class HPlayerPresenter$12 implements DownloadTaskListener {
    final /* synthetic */ HPlayerPresenter this$0;

    HPlayerPresenter$12(HPlayerPresenter hPlayerPresenter) {
        this.this$0 = hPlayerPresenter;
    }

    public void taskStateChange(DloadTaskInfo dloadTaskInfo, int i) {
        if (HPlayerPresenter.access$1400(this.this$0) != null) {
            dloadTaskInfo = this.this$0;
            if (dloadTaskInfo.mCacheService != 0 && dloadTaskInfo.videoDetail != 0) {
                HPlayerContract$View hPlayerContract$View = (HPlayerContract$View) HPlayerPresenter.access$1500(dloadTaskInfo);
                i = this.this$0;
                hPlayerContract$View.refreshDownloadStatus(i.mCacheService.getDownStateByVideoId(i.videoDetail.getId()));
            }
        }
    }
}
