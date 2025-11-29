package com.seven.movie.search.mvp.presenter;

import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract.View;
import java.util.List;

class AVSearchFilterPresenter$2 extends ResultHandleSubscriber<List<SearchTypep>> {
    final /* synthetic */ AVSearchFilterPresenter this$0;

    AVSearchFilterPresenter$2(AVSearchFilterPresenter aVSearchFilterPresenter) {
        this.this$0 = aVSearchFilterPresenter;
    }

    public void onSuccessHandler(List<SearchTypep> list) throws Exception {
        if (list == null || list.size() <= 0) {
            if (AVSearchFilterPresenter.access$800(this.this$0) != 1) {
                if (AVSearchFilterPresenter.access$800(this.this$0) != 4) {
                    if (AVSearchFilterPresenter.access$800(this.this$0) == 3) {
                        list = this.this$0;
                        list.refreshThirdLevelData(AVSearchFilterPresenter.access$2100(list));
                        ((View) AVSearchFilterPresenter.access$2200(this.this$0)).showTypeError(false);
                        return;
                    } else if (AVSearchFilterPresenter.access$800(this.this$0) == 2) {
                        AVSearchFilterPresenter aVSearchFilterPresenter = this.this$0;
                        aVSearchFilterPresenter.refreshSVedioData(AVSearchFilterPresenter.access$2300(aVSearchFilterPresenter), this.this$0.changeSVedioTypeData(list));
                        ((View) AVSearchFilterPresenter.access$2400(this.this$0)).showTypeError(false);
                        return;
                    } else {
                        return;
                    }
                }
            }
            list = this.this$0;
            list.refreshAVData(AVSearchFilterPresenter.access$1900(list));
            ((View) AVSearchFilterPresenter.access$2000(this.this$0)).showTypeError(false);
            return;
        }
        if (AVSearchFilterPresenter.access$800(this.this$0) != 1) {
            if (AVSearchFilterPresenter.access$800(this.this$0) != 4) {
                if (AVSearchFilterPresenter.access$800(this.this$0) == 3) {
                    aVSearchFilterPresenter = this.this$0;
                    aVSearchFilterPresenter.refreshThirdLevelData(AVSearchFilterPresenter.access$1200(aVSearchFilterPresenter));
                    ((View) AVSearchFilterPresenter.access$1300(this.this$0)).setClassificationDatas(list);
                    ((View) AVSearchFilterPresenter.access$1400(this.this$0)).showTypeError(false);
                    return;
                } else if (AVSearchFilterPresenter.access$800(this.this$0) == 2) {
                    aVSearchFilterPresenter = this.this$0;
                    aVSearchFilterPresenter.refreshSVedioData(AVSearchFilterPresenter.access$1500(aVSearchFilterPresenter), this.this$0.changeSVedioTypeData(list));
                    ((View) AVSearchFilterPresenter.access$1600(this.this$0)).setClassificationDatas(list);
                    ((View) AVSearchFilterPresenter.access$1700(this.this$0)).showTypeError(false);
                    return;
                } else if (AVSearchFilterPresenter.access$800(this.this$0) == 21 || AVSearchFilterPresenter.access$800(this.this$0) == 22 || AVSearchFilterPresenter.access$800(this.this$0) == 23 || AVSearchFilterPresenter.access$800(this.this$0) == 24 || AVSearchFilterPresenter.access$800(this.this$0) == 25) {
                    this.this$0.searchYearType(list);
                    AVSearchFilterPresenter.access$1802(this.this$0, list);
                    return;
                } else {
                    return;
                }
            }
        }
        aVSearchFilterPresenter = this.this$0;
        aVSearchFilterPresenter.refreshAVData(AVSearchFilterPresenter.access$900(aVSearchFilterPresenter));
        ((View) AVSearchFilterPresenter.access$1000(this.this$0)).setClassificationDatas(list);
        ((View) AVSearchFilterPresenter.access$1100(this.this$0)).showTypeError(false);
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        ((View) AVSearchFilterPresenter.access$2500(this.this$0)).showTypeError(true);
    }
}
