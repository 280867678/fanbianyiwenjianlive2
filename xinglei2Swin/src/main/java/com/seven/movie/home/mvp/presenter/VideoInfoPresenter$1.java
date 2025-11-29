package com.seven.movie.home.mvp.presenter;

import com.common.use.util.ArrayUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.home.mvp.contract.VideoInfoContract$View;
import java.util.ArrayList;
import java.util.List;

class VideoInfoPresenter$1 implements NetModelCallback<List<PVideoPage>> {
    final /* synthetic */ VideoInfoPresenter this$0;
    final /* synthetic */ int val$isOnly;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    VideoInfoPresenter$1(VideoInfoPresenter videoInfoPresenter, int i) {
        this.this$0 = videoInfoPresenter;
        this.val$isOnly = i;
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
        boolean z = true;
        if (this.val$isOnly == 1) {
            list = this.this$0;
            list.avNumberData = arrayList;
            VideoInfoPresenter.access$002(list, true);
            return;
        }
        list = this.this$0;
        list.allData = arrayList;
        if (VideoInfoPresenter.access$100(list) != null) {
            ((VideoInfoContract$View) VideoInfoPresenter.access$200(this.this$0)).initLikeDataSuccess(this.this$0.getPvideoPage(arrayList));
            ((VideoInfoContract$View) VideoInfoPresenter.access$300(this.this$0)).initLikeDataError("noData");
        }
        if (VideoInfoPresenter.access$400(this.this$0) != null) {
            VideoInfoContract$View videoInfoContract$View = (VideoInfoContract$View) VideoInfoPresenter.access$500(this.this$0);
            if (arrayList.size() <= 0) {
                z = false;
            }
            videoInfoContract$View.setAvNumberSelect(z);
        }
    }

    public void onFail(String str) {
        if (VideoInfoPresenter.access$600(this.this$0) != null) {
            ((VideoInfoContract$View) VideoInfoPresenter.access$700(this.this$0)).initLikeDataError(str);
        }
    }
}
