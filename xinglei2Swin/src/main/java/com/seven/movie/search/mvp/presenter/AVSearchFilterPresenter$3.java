package com.seven.movie.search.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.content.bean.Yearp;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract.View;
import java.util.List;

class AVSearchFilterPresenter$3 extends ResultHandleSubscriber<List<Yearp>> {
    final /* synthetic */ AVSearchFilterPresenter this$0;
    final /* synthetic */ List val$searchTypeps;

    AVSearchFilterPresenter$3(AVSearchFilterPresenter aVSearchFilterPresenter, List list) {
        this.this$0 = aVSearchFilterPresenter;
        this.val$searchTypeps = list;
    }

    public void onSuccessHandler(List<Yearp> list) throws Exception {
        AVSearchFilterPresenter aVSearchFilterPresenter = this.this$0;
        aVSearchFilterPresenter.refreshPMData(AVSearchFilterPresenter.access$2600(aVSearchFilterPresenter), AVSearchFilterPresenter.access$800(this.this$0), this.this$0.changeYearData(list), this.this$0.changeSVedioTypeData(this.val$searchTypeps));
        list.add(0, new Yearp());
        AVSearchFilterPresenter.access$2702(this.this$0, list);
        ((View) AVSearchFilterPresenter.access$2800(this.this$0)).showTypeError(false);
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((View) AVSearchFilterPresenter.access$2900(this.this$0)).showTypeError(true);
    }
}
