package com.seven.movie.cachemovie.mvp.adapter;

import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.cachemovie.R;
import com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.AnonymousClass2;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;

class DownloadingAdapter$2$3 implements Runnable {
    final /* synthetic */ AnonymousClass2 this$1;
    final /* synthetic */ HLWBaseViewHolder val$holder;
    final /* synthetic */ String val$speed;
    final /* synthetic */ DloadTaskInfo val$taskInfo;

    DownloadingAdapter$2$3(AnonymousClass2 anonymousClass2, DloadTaskInfo dloadTaskInfo, HLWBaseViewHolder hLWBaseViewHolder, String str) {
        this.this$1 = anonymousClass2;
        this.val$taskInfo = dloadTaskInfo;
        this.val$holder = hLWBaseViewHolder;
        this.val$speed = str;
    }

    public void run() {
        if (this.val$taskInfo.getDownState() == 3) {
            this.val$holder.setText(R.id.tv_user_status, this.val$speed);
        }
    }
}
