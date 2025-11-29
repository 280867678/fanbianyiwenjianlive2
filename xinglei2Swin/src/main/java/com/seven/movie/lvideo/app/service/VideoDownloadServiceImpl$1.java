package com.seven.movie.lvideo.app.service;

import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonservice.dialog.service.ShortVideoListener;
import org.jetbrains.annotations.NotNull;

class VideoDownloadServiceImpl$1 extends Handler {
    final /* synthetic */ VideoDownloadServiceImpl this$0;

    VideoDownloadServiceImpl$1(VideoDownloadServiceImpl videoDownloadServiceImpl) {
        this.this$0 = videoDownloadServiceImpl;
    }

    public void handleMessage(@NotNull @NonNull Message message) {
        VideoDownloadServiceImpl videoDownloadServiceImpl = this.this$0;
        ShortVideoListener shortVideoListener = videoDownloadServiceImpl.shortVideoListener;
        if (shortVideoListener != null) {
            int i = message.what;
            if (i == 1) {
                if (VideoDownloadServiceImpl.access$000(videoDownloadServiceImpl)) {
                    ToastUtils.showShort("下载完成, 请到系统相册查看");
                } else {
                    this.this$0.showSuccessDialog();
                }
                this.this$0.shortVideoListener.onSuccess((String) message.obj);
            } else if (i == 2) {
                shortVideoListener.onError((String) message.obj);
            } else if (i == 3) {
                shortVideoListener.onProgress(((Integer) message.obj).intValue());
            }
        }
    }
}
