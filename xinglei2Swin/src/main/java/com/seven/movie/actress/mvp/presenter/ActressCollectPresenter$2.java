package com.seven.movie.actress.mvp.presenter;

import com.seven.movie.actress.mvp.contract.ActressCollectContract$View;
import com.seven.movie.common.helper.HEditHelper$IEditListener;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.actress.bean.PActress;
import java.util.ArrayList;
import java.util.List;

class ActressCollectPresenter$2 implements HEditHelper$IEditListener {
    final /* synthetic */ ActressCollectPresenter this$0;

    ActressCollectPresenter$2(ActressCollectPresenter actressCollectPresenter) {
        this.this$0 = actressCollectPresenter;
    }

    public void deleteAll(List<HEditBean> list) {
        List arrayList = new ArrayList();
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            for (HEditBean data : list) {
                PActress pActress = (PActress) data.getData();
                if (pActress != null) {
                    arrayList.add(Integer.valueOf(pActress.getId()));
                }
            }
            this.this$0.removeLikes(arrayList);
        }
    }

    public void refresh() {
        ActressCollectPresenter.access$400(this.this$0).notifyDataSetChanged();
        if (ActressCollectPresenter.access$500(this.this$0).getData().size() == 0) {
            ((ActressCollectContract$View) ActressCollectPresenter.access$600(this.this$0)).showEmptyView();
            this.this$0.setStatus();
        }
    }
}
