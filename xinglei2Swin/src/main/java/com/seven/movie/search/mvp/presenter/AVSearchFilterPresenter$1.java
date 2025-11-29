package com.seven.movie.search.mvp.presenter;

import android.content.Context;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.search.mvp.contract.AVSearchFilterContract.View;
import java.util.ArrayList;
import java.util.List;

class AVSearchFilterPresenter$1 extends ResultHandleSubscriber<List<PVideoPage>> {
    final /* synthetic */ AVSearchFilterPresenter this$0;
    final /* synthetic */ boolean val$isRefresh;

    AVSearchFilterPresenter$1(AVSearchFilterPresenter aVSearchFilterPresenter, Context context, boolean z) {
        this.this$0 = aVSearchFilterPresenter;
        this.val$isRefresh = z;
        super(context);
    }

    public void onSuccessHandler(List<PVideoPage> list) {
        if (list == null || list.size() <= 0) {
            if (this.val$isRefresh != null) {
                ((View) AVSearchFilterPresenter.access$300(this.this$0)).setData(new ArrayList());
            } else {
                ((View) AVSearchFilterPresenter.access$400(this.this$0)).setMoreData(new ArrayList());
            }
        } else if (this.val$isRefresh) {
            ((View) AVSearchFilterPresenter.access$000(this.this$0)).setData(list);
            if (list.size() == 12) {
                AVSearchFilterPresenter.access$108(this.this$0);
            }
        } else {
            ((View) AVSearchFilterPresenter.access$200(this.this$0)).setMoreData(list);
            AVSearchFilterPresenter.access$108(this.this$0);
        }
    }

    public void onErrorHandlerCode(String str) {
        super.onErrorHandlerCode(str);
        if (this.val$isRefresh != null) {
            ((View) AVSearchFilterPresenter.access$500(this.this$0)).setData(new ArrayList());
            ((View) AVSearchFilterPresenter.access$600(this.this$0)).showErrorView();
            return;
        }
        ((View) AVSearchFilterPresenter.access$700(this.this$0)).setMoreData(new ArrayList());
    }
}
