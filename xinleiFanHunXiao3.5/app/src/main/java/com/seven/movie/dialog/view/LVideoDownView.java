package com.seven.movie.dialog.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.common.use.util.ToastUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.okdl.movie.download.VideoDownTask;
import com.seven.movie.commonres.widget.DonutProgress;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.dialog.service.EncodeVideoListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.dialog.service.ShortVideoListener;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.VideoDownloadModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.C4417R;
import com.video.editor.VideoHandler;

/* loaded from: classes11.dex */
public class LVideoDownView extends CenterPopupView {
    public VideoDownTask dTask;
    private String downUrl;
    private EncodeVideoListener encodeVideoListener;
    private int fromType;
    private CacheService mCacheService;
    private Context mContext;
    private PopupWindowService mPopupWindowService;
    private VideoDownloadModelService mVideoDownloadModelService;
    private int movieId;
    private DonutProgress progressBar;
    private RelativeLayout rlClose;
    private long totalSize;
    private TextView tvProgress;
    private TextView tvState;
    private String type;
    private String vName;

    public LVideoDownView(@NonNull Context context) {
        super(context);
        this.mContext = context;
    }

    public LVideoDownView setDownUrl(String str) {
        this.downUrl = str;
        return this;
    }

    public LVideoDownView setVName(String str) {
        this.vName = str;
        return this;
    }

    public LVideoDownView setType(String str) {
        this.type = str;
        return this;
    }

    public LVideoDownView fromStatus(int i) {
        this.fromType = i;
        return this;
    }

    public LVideoDownView setMovieId(int i) {
        this.movieId = i;
        return this;
    }

    public LVideoDownView setTotalSize(long j) {
        this.totalSize = j;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_center_down;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.mVideoDownloadModelService = (VideoDownloadModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_DOWNLOAD_MODEL_SERVICE);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        this.progressBar = (DonutProgress) findViewById(C4417R.C4422id.pb_view);
        this.tvState = (TextView) findViewById(C4417R.C4422id.tv_state);
        this.tvProgress = (TextView) findViewById(C4417R.C4422id.tv_progress);
        this.rlClose = (RelativeLayout) findViewById(C4417R.C4422id.rl_close);
        VideoHandler.isCancel = false;
        this.tvState.setText("正在导出到相册\n手机性能会影响导出速度，请耐心等待");
        this.tvProgress.setText("0%");
        initDownloadVideo();
        this.rlClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.LVideoDownView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LVideoDownView.this.mPopupWindowService.cancelUploadView(LVideoDownView.this.mContext, "确定取消下载视频？", new OnConfirm() { // from class: com.seven.movie.dialog.view.LVideoDownView.1.1
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public void onConfirm() {
                        LVideoDownView.this.mVideoDownloadModelService.onCancelConcat();
                        LVideoDownView.this.dismiss();
                    }
                }, new OnConfirm() { // from class: com.seven.movie.dialog.view.LVideoDownView.1.2
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                    public void onConfirm() {
                    }
                });
            }
        });
    }

    public void initDownloadVideo() {
        PhotoAlbumq photoAlbumq = new PhotoAlbumq();
        photoAlbumq.setSourceType(this.type);
        photoAlbumq.setVodId(this.movieId);
        this.mVideoDownloadModelService.downloadCachePhoneAlbum(this.downUrl, this.vName, photoAlbumq, this.totalSize, this.fromType, new ShortVideoListener() { // from class: com.seven.movie.dialog.view.LVideoDownView.2
            @Override // com.seven.movie.commonservice.dialog.service.ShortVideoListener
            public void onSuccess(String str) {
                if (LVideoDownView.this.encodeVideoListener != null) {
                    LVideoDownView.this.encodeVideoListener.onSuccess(str);
                }
                LVideoDownView.this.tvProgress.setVisibility(8);
                LVideoDownView.this.dismiss();
            }

            @Override // com.seven.movie.commonservice.dialog.service.ShortVideoListener
            public void onError(String str) {
                if (LVideoDownView.this.encodeVideoListener != null) {
                    LVideoDownView.this.encodeVideoListener.onError(str);
                }
                if (!TextUtils.isEmpty(str)) {
                    ToastUtils.showShort(str);
                }
                LVideoDownView.this.dismiss();
            }

            @Override // com.seven.movie.commonservice.dialog.service.ShortVideoListener
            public void onProgress(int i) {
                TextView textView = LVideoDownView.this.tvProgress;
                textView.setText(i + "%");
                LVideoDownView.this.progressBar.setProgress((float) i);
            }
        });
    }

    public void setOnVideoListener(EncodeVideoListener encodeVideoListener) {
        this.encodeVideoListener = encodeVideoListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        VideoDownTask videoDownTask = this.dTask;
        if (videoDownTask != null) {
            videoDownTask.delete();
        }
    }
}
