package com.seven.movie.cachemovie.mvp.presenter;

class DownloadedPresenter$2 implements Runnable {
    final /* synthetic */ DownloadedPresenter this$0;

    DownloadedPresenter$2(DownloadedPresenter downloadedPresenter) {
        this.this$0 = downloadedPresenter;
    }

    public void run() {
        if (DownloadedPresenter.access$200(this.this$0) != null) {
            DownloadedPresenter.access$300(this.this$0).notifyItemChanged(DownloadedPresenter.access$100(this.this$0));
            DownloadedPresenter.access$102(this.this$0, 0);
        }
    }
}
