package com.one.tomato.mvp.p080ui.download.view;

import com.one.tomato.mvp.p080ui.download.presenter.DownloadPresenter;
import com.one.tomato.thirdpart.m3u8.download.entity.M3U8Task;
import com.one.tomato.thirdpart.m3u8.download.listener.IM3U8DownloadListener;
import com.one.tomato.utils.LogUtil;

/* renamed from: com.one.tomato.mvp.ui.download.view.VideoDownloadActivity$iM3U8DownloadListener$1 */
/* compiled from: VideoDownloadActivity.kt */
public final class VideoDownloadActivity$iM3U8DownloadListener$1 implements IM3U8DownloadListener {
    final /* synthetic */ VideoDownloadActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    VideoDownloadActivity$iM3U8DownloadListener$1(VideoDownloadActivity videoDownloadActivity) {
        this.this$0 = videoDownloadActivity;
    }

    @Override // com.one.tomato.thirdpart.m3u8.download.listener.IM3U8DownloadListener
    public void onDownloadPending(M3U8Task m3U8Task) {
        LogUtil.m2061i("Download", "onDownloadPending");
        this.this$0.notifyDataChanged(m3U8Task);
    }

    @Override // com.one.tomato.thirdpart.m3u8.download.listener.IM3U8DownloadListener
    public void onDownloadPrepare(M3U8Task m3U8Task) {
        LogUtil.m2061i("Download", "onDownloadPrepare");
        this.this$0.notifyDataChanged(m3U8Task);
    }

    @Override // com.one.tomato.thirdpart.m3u8.download.listener.IM3U8DownloadListener
    public void onDownloadProgress(M3U8Task m3U8Task) {
        LogUtil.m2061i("Download", "onDownloadProgress");
        this.this$0.notifyDataChanged(m3U8Task);
    }

    @Override // com.one.tomato.thirdpart.m3u8.download.listener.IM3U8DownloadListener
    public void onDownloadSuccess(M3U8Task m3U8Task) {
        LogUtil.m2061i("Download", "onDownloadSuccess");
        this.this$0.notifyDataChanged(m3U8Task);
        DownloadPresenter access$getMPresenter$p = VideoDownloadActivity.access$getMPresenter$p(this.this$0);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.findCachedSize();
        }
    }

    @Override // com.one.tomato.thirdpart.m3u8.download.listener.IM3U8DownloadListener
    public void onDownloadPause(M3U8Task m3U8Task) {
        LogUtil.m2061i("Download", "onDownloadPause");
        this.this$0.notifyDataChanged(m3U8Task);
    }

    @Override // com.one.tomato.thirdpart.m3u8.download.listener.IM3U8DownloadListener
    public void onDownloadError(M3U8Task m3U8Task, Throwable th) {
        LogUtil.m2061i("Download", "onDownloadError");
        this.this$0.notifyDataChanged(m3U8Task);
    }
}
