package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class VideoCutActivity$initRangeSeekBarListener$1 implements OnClickListener {
    final /* synthetic */ VideoCutActivity this$0;

    VideoCutActivity$initRangeSeekBarListener$1(VideoCutActivity videoCutActivity) {
        this.this$0 = videoCutActivity;
    }

    public final void onClick(View view) {
        view = UploadInfoUtils.getUploadConfig();
        String str = "UploadInfoUtils.getUploadConfig()";
        Intrinsics.checkNotNullExpressionValue(view, str);
        view = view.getMinDuration();
        UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(uploadConfig, str);
        int longMinDuration = uploadConfig.getLongMinDuration();
        UploadInfoConfig uploadConfig2 = UploadInfoUtils.getUploadConfig();
        Intrinsics.checkNotNullExpressionValue(uploadConfig2, str);
        int longMaxDuration = uploadConfig2.getLongMaxDuration();
        long j = (long) 1000;
        if ((VideoCutActivity.access$getMEndTime$p(this.this$0) / j) - (VideoCutActivity.access$getMStartTime$p(this.this$0) / j) >= ((long) view) && (VideoCutActivity.access$getMEndTime$p(this.this$0) / j) - (VideoCutActivity.access$getMStartTime$p(this.this$0) / j) <= ((long) longMinDuration)) {
            VideoCutActivity.access$setType$p(this.this$0, 2);
        } else if ((VideoCutActivity.access$getMEndTime$p(this.this$0) / j) - (VideoCutActivity.access$getMStartTime$p(this.this$0) / j) <= ((long) longMinDuration) || (VideoCutActivity.access$getMEndTime$p(this.this$0) / j) - (VideoCutActivity.access$getMStartTime$p(this.this$0) / j) >= ((long) longMaxDuration)) {
            HLWBaseActivity hLWBaseActivity = this.this$0;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("视频时长要介于");
            stringBuilder.append(view);
            stringBuilder.append("秒-");
            stringBuilder.append(longMaxDuration);
            stringBuilder.append("秒之间");
            hLWBaseActivity.showMessage(stringBuilder.toString());
            return;
        } else {
            VideoCutActivity.access$setType$p(this.this$0, 1);
        }
        if (VideoCutActivity.access$getVideoTime$p(this.this$0) - (VideoCutActivity.access$getMEndTime$p(this.this$0) - VideoCutActivity.access$getMStartTime$p(this.this$0)) < ((long) 3000)) {
            VideoCutActivity.access$noCutVideo(this.this$0);
        } else {
            VideoCutActivity.access$onClipMp4(this.this$0);
        }
    }
}
