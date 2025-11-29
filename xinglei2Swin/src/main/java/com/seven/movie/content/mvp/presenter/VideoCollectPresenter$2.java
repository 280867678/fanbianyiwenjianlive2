package com.seven.movie.content.mvp.presenter;

import com.seven.movie.common.helper.HEditHelper$IEditListener;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.content.mvp.contract.VideoCollectContract$View;
import java.util.ArrayList;
import java.util.List;

class VideoCollectPresenter$2 implements HEditHelper$IEditListener {
    final /* synthetic */ VideoCollectPresenter this$0;

    VideoCollectPresenter$2(VideoCollectPresenter videoCollectPresenter) {
        this.this$0 = videoCollectPresenter;
    }

    public void deleteAll(List<HEditBean> list) {
        List arrayList = new ArrayList();
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            for (HEditBean data : list) {
                PVideoPage pVideoPage = (PVideoPage) data.getData();
                if (pVideoPage != null) {
                    arrayList.add(Integer.valueOf(pVideoPage.getId()));
                }
            }
            this.this$0.removeLikes(arrayList);
        }
    }

    public void refresh() {
        VideoCollectPresenter.access$400(this.this$0).notifyDataSetChanged();
        if (VideoCollectPresenter.access$500(this.this$0).getData().size() == 0) {
            ((VideoCollectContract$View) VideoCollectPresenter.access$600(this.this$0)).showEmptyView();
            this.this$0.setStatus();
        }
    }
}
