package com.seven.movie.cachemovie.mvp.adapter;

import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import com.okdl.movie.download.api.TaskStateConvert;
import com.seven.movie.cachemovie.R;
import com.seven.movie.cachemovie.mvp.adapter.DownloadingAdapter.AnonymousClass2;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.EventBusHub.DownloadTag;
import org.simple.eventbus.EventBus;

class DownloadingAdapter$2$2 implements Runnable {
    final /* synthetic */ AnonymousClass2 this$1;
    final /* synthetic */ HLWBaseViewHolder val$holder;
    final /* synthetic */ int val$taskState;

    DownloadingAdapter$2$2(AnonymousClass2 anonymousClass2, int i, HLWBaseViewHolder hLWBaseViewHolder) {
        this.this$1 = anonymousClass2;
        this.val$taskState = i;
        this.val$holder = hLWBaseViewHolder;
    }

    public void run() {
        this.val$holder.setText(R.id.tv_user_status, TaskStateConvert.stateConvert(this.val$taskState));
        this.val$holder.setGone(R.id.ll_play, 3 == this.val$taskState);
        String str = "";
        EventBus.getDefault().post(str, DownloadTag.DOWNLOADING_STATE_CHANGE);
        int i = this.val$taskState;
        if (i != 13) {
            if (i == 7) {
                EventBus.getDefault().post(str, DownloadTag.DOWN_FINISH);
            } else {
                ((ProgressBar) this.val$holder.getView(R.id.pb_user)).setProgressDrawable(ContextCompat.getDrawable(DownloadingAdapter.access$600(this.this$1.this$0), this.this$1.this$0.getProgressDrawable(this.val$taskState)));
            }
        }
    }
}
