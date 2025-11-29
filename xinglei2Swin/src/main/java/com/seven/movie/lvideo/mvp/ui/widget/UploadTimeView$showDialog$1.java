package com.seven.movie.lvideo.mvp.ui.widget;

import android.widget.TextView;
import com.seven.movie.commonservice.dialog.service.TimeSelectListener;
import com.seven.movie.lvideo.R;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/lvideo/mvp/ui/widget/UploadTimeView$showDialog$1", "Lcom/seven/movie/commonservice/dialog/service/TimeSelectListener;", "cancel", "", "getTimer", "hour", "", "minute", "second", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UploadTimeView$showDialog$1 implements TimeSelectListener {
    final /* synthetic */ boolean $isStartTime;
    final /* synthetic */ TextView $timeView;
    final /* synthetic */ UploadTimeView this$0;

    UploadTimeView$showDialog$1(UploadTimeView uploadTimeView, TextView textView, boolean z) {
        this.this$0 = uploadTimeView;
        this.$timeView = textView;
        this.$isStartTime = z;
    }

    public void getTimer(int i, int i2, int i3) {
        TextView textView;
        StringBuilder stringBuilder;
        if (i != 0) {
            textView = this.$timeView;
            stringBuilder = new StringBuilder();
            stringBuilder.append(UploadTimeView.access$getHandleTime(this.this$0, i));
            stringBuilder.append(':');
            stringBuilder.append(UploadTimeView.access$getHandleTime(this.this$0, i2));
            stringBuilder.append(':');
            stringBuilder.append(UploadTimeView.access$getHandleTime(this.this$0, i3));
            textView.setText(stringBuilder.toString());
        } else {
            textView = this.$timeView;
            stringBuilder = new StringBuilder();
            stringBuilder.append(UploadTimeView.access$getHandleTime(this.this$0, i2));
            stringBuilder.append(':');
            stringBuilder.append(UploadTimeView.access$getHandleTime(this.this$0, i3));
            textView.setText(stringBuilder.toString());
        }
        if (this.$isStartTime) {
            ((TextView) this.this$0._$_findCachedViewById(R.id.tv_start_time)).setBackgroundResource(R.drawable.tv_upload_time_bg);
            UploadTimeView.access$setStartHour$p(this.this$0, i);
            UploadTimeView.access$setStartMinute$p(this.this$0, i2);
            UploadTimeView.access$setStartSecond$p(this.this$0, i3);
            return;
        }
        ((TextView) this.this$0._$_findCachedViewById(R.id.tv_end_time)).setBackgroundResource(R.drawable.tv_upload_time_bg);
        UploadTimeView.access$setEndHour$p(this.this$0, i);
        UploadTimeView.access$setEndMinute$p(this.this$0, i2);
        UploadTimeView.access$setEndSecond$p(this.this$0, i3);
    }

    public void cancel() {
        if (this.$isStartTime) {
            ((TextView) this.this$0._$_findCachedViewById(R.id.tv_start_time)).setBackgroundResource(R.drawable.tv_upload_time_bg);
        } else {
            ((TextView) this.this$0._$_findCachedViewById(R.id.tv_end_time)).setBackgroundResource(R.drawable.tv_upload_time_bg);
        }
    }
}
