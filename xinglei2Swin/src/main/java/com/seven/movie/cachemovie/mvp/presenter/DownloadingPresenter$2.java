package com.seven.movie.cachemovie.mvp.presenter;

class DownloadingPresenter$2 implements Runnable {
    final /* synthetic */ DownloadingPresenter this$0;

    DownloadingPresenter$2(DownloadingPresenter downloadingPresenter) {
        this.this$0 = downloadingPresenter;
    }

    public void run() {
        if (DownloadingPresenter.access$200(this.this$0) != null) {
            DownloadingPresenter.access$300(this.this$0).notifyItemChanged(DownloadingPresenter.access$100(this.this$0));
            DownloadingPresenter.access$102(this.this$0, 0);
        }
    }
}
