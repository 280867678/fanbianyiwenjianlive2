package com.seven.movie.cachemovie.mvp.presenter;

import com.seven.movie.cachemovie.mvp.contract.MyCacheContract$View;

class MyCachePresenter$2$2 implements Runnable {
    final /* synthetic */ MyCachePresenter$2 this$1;

    MyCachePresenter$2$2(MyCachePresenter$2 myCachePresenter$2) {
        this.this$1 = myCachePresenter$2;
    }

    public void run() {
        if (MyCachePresenter.access$900(this.this$1.this$0) != null) {
            ((MyCacheContract$View) MyCachePresenter.access$1000(this.this$1.this$0)).showSDCardSpace("空间已满", "");
        }
    }
}
