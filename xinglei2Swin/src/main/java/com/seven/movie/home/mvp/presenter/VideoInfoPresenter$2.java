package com.seven.movie.home.mvp.presenter;

import com.common.use.util.ArrayUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.home.mvp.contract.VideoInfoContract$View;
import java.util.ArrayList;
import java.util.List;

class VideoInfoPresenter$2 implements NetModelCallback<List<PVideoPage>> {
    final /* synthetic */ VideoInfoPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    VideoInfoPresenter$2(VideoInfoPresenter videoInfoPresenter) {
        this.this$0 = videoInfoPresenter;
    }

    public void onSuccess(List<PVideoPage> list) {
        List arrayList = new ArrayList();
        if (!ArrayUtils.isEmpty(list)) {
            for (PVideoPage pVideoPage : list) {
                if (pVideoPage.getId() != -1) {
                    arrayList.add(pVideoPage);
                }
            }
        }
        list = this.this$0;
        list.avNumberData = arrayList;
        if (VideoInfoPresenter.access$800(list) != null) {
            ((VideoInfoContract$View) VideoInfoPresenter.access$900(this.this$0)).setAvNumberSelect(arrayList.size() > 0);
        }
    }

    public void onFail(String str) {
        if (VideoInfoPresenter.access$1000(this.this$0) != null) {
            ((VideoInfoContract$View) VideoInfoPresenter.access$1100(this.this$0)).initLikeDataError(str);
            ((VideoInfoContract$View) VideoInfoPresenter.access$1200(this.this$0)).setAvNumberSelect(false);
        }
    }
}
