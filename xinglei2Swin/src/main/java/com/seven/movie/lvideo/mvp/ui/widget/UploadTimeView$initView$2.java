package com.seven.movie.lvideo.mvp.ui.widget;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.data.TimeSelectDatahelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class UploadTimeView$initView$2 implements OnClickListener {
    final /* synthetic */ UploadTimeView this$0;

    UploadTimeView$initView$2(UploadTimeView uploadTimeView) {
        this.this$0 = uploadTimeView;
    }

    public final void onClick(View view) {
        ((TextView) this.this$0._$_findCachedViewById(R.id.tv_end_time)).setBackgroundResource(R.drawable.tv_upload_time_enable_bg);
        UploadTimeView uploadTimeView = this.this$0;
        TextView textView = (TextView) uploadTimeView._$_findCachedViewById(R.id.tv_end_time);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_end_time");
        List endTime = TimeSelectDatahelper.INSTANCE.getEndTime(this.this$0.getStartTime(), this.this$0.time, this.this$0.minTime, this.this$0.maxTime);
        Intrinsics.checkNotNull(endTime);
        uploadTimeView.showDialog(textView, endTime, false);
        OnClickListener access$getOnEndTimeClickListener$p = this.this$0.onEndTimeClickListener;
        if (access$getOnEndTimeClickListener$p != null) {
            access$getOnEndTimeClickListener$p.onClick(view);
        }
    }
}
