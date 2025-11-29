package com.seven.movie.cachemovie.mvp.adapter;

import com.seven.movie.cachemovie.R;
import com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.AnonymousClass2;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;

class DownloadingAdapter$2$4 implements Runnable {
    final /* synthetic */ AnonymousClass2 this$1;
    final /* synthetic */ HLWBaseViewHolder val$holder;
    final /* synthetic */ int val$progress;

    DownloadingAdapter$2$4(AnonymousClass2 anonymousClass2, HLWBaseViewHolder hLWBaseViewHolder, int i) {
        this.this$1 = anonymousClass2;
        this.val$holder = hLWBaseViewHolder;
        this.val$progress = i;
    }

    public void run() {
        this.val$holder.setProgress(R.id.pb_user, this.val$progress);
    }
}
