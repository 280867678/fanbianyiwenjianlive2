package com.seven.movie.cachemovie.mvp.adapter;

import android.text.format.Formatter;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.seven.movie.cachemovie.R;
import com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.AnonymousClass2;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.cache.bean.DownloadData;

class DownloadingAdapter$2$5 implements Runnable {
    final /* synthetic */ AnonymousClass2 this$1;
    final /* synthetic */ HLWBaseViewHolder val$holder;
    final /* synthetic */ DloadTaskInfo val$taskInfo;

    DownloadingAdapter$2$5(AnonymousClass2 anonymousClass2, DloadTaskInfo dloadTaskInfo, HLWBaseViewHolder hLWBaseViewHolder) {
        this.this$1 = anonymousClass2;
        this.val$taskInfo = dloadTaskInfo;
        this.val$holder = hLWBaseViewHolder;
    }

    public void run() {
        DownloadData downloadData = (DownloadData) this.val$taskInfo.getMovieDloadInfo().getMovieInfo();
        this.val$holder.setText(R.id.tv_new_size, Formatter.formatShortFileSize(DownloadingAdapter.access$700(this.this$1.this$0), this.this$1.this$0.getDownSize(this.val$taskInfo.getDownPercent(), downloadData.getTotalSize())));
    }
}
