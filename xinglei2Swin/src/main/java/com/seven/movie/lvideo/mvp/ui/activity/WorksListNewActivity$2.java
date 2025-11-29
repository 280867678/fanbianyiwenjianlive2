package com.seven.movie.lvideo.mvp.ui.activity;

import com.seven.movie.commonres.widget.UploadView.UploadListener;
import com.seven.movie.lvideo.mvp.presenter.WorksListNewPresenter;

class WorksListNewActivity$2 implements UploadListener {
    final /* synthetic */ WorksListNewActivity this$0;

    WorksListNewActivity$2(WorksListNewActivity worksListNewActivity) {
        this.this$0 = worksListNewActivity;
    }

    public void cancelUpload() {
        ((WorksListNewPresenter) WorksListNewActivity.access$100(this.this$0)).cancelUpload();
    }

    public void retryUpload() {
        ((WorksListNewPresenter) WorksListNewActivity.access$200(this.this$0)).retryUpload();
    }
}
