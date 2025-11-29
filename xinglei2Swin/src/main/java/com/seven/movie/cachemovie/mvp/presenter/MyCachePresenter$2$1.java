package com.seven.movie.cachemovie.mvp.presenter;

import com.seven.movie.cachemovie.mvp.contract.MyCacheContract$View;

class MyCachePresenter$2$1 implements Runnable {
    final /* synthetic */ MyCachePresenter$2 this$1;
    final /* synthetic */ String val$totalSize;
    final /* synthetic */ String val$usedSize;

    MyCachePresenter$2$1(MyCachePresenter$2 myCachePresenter$2, String str, String str2) {
        this.this$1 = myCachePresenter$2;
        this.val$usedSize = str;
        this.val$totalSize = str2;
    }

    public void run() {
        if (MyCachePresenter.access$500(this.this$1.this$0) != null) {
            ((MyCacheContract$View) MyCachePresenter.access$600(this.this$1.this$0)).showSDCardSpace(this.val$usedSize, this.val$totalSize);
        }
    }
}
