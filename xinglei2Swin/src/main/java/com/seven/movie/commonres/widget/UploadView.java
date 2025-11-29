package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.format.Formatter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;

public class UploadView extends LinearLayout {
    private PopupWindowService mPopupWindowService;
    ProgressBar pbUser;
    TextView tvCancel;
    TextView tvRetry;
    TextView tvStatus;
    TextView tvTitle;
    private UploadListener uploadClickListener;
    private UploadTask uploadTask;

    public interface UploadListener {
        void cancelUpload();

        void retryUpload();
    }

    static /* synthetic */ void lambda$initView$0(View view) {
    }

    public UploadView(Context context) {
        this(context, null);
    }

    public UploadView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UploadView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.view_upload, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.tvCancel = (TextView) inflate.findViewById(R$id.tv_cancel);
        this.tvTitle = (TextView) inflate.findViewById(R$id.tv_title);
        this.pbUser = (ProgressBar) inflate.findViewById(R$id.pb_user);
        this.tvStatus = (TextView) inflate.findViewById(R$id.tv_status);
        this.tvRetry = (TextView) inflate.findViewById(R$id.tv_retry);
        initRetryOnClick();
        initCancelOnClick();
        setOnClickListener(-$$Lambda$UploadView$SrhBXyw-nxVd-Rf0ViIe8xafioE.INSTANCE);
    }

    public void setData(UploadTask uploadTask) {
        this.uploadTask = uploadTask;
        this.tvTitle.setText(uploadTask.getTitle());
        setStatus(uploadTask);
    }

    public void setStatus(UploadTask uploadTask) {
        int status = uploadTask.getStatus();
        if (status == 1) {
            setWaitStatus();
            this.tvStatus.setText("等待上传");
        } else if (status == 2) {
            setWaitStatus();
            String formatShortFileSize = Formatter.formatShortFileSize(getContext(), (((long) uploadTask.getProgress()) * uploadTask.getRealTotalSize()) / 100);
            String formatShortFileSize2 = Formatter.formatShortFileSize(getContext(), uploadTask.getRealTotalSize());
            TextView textView = this.tvStatus;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(formatShortFileSize);
            stringBuilder.append("/");
            stringBuilder.append(formatShortFileSize2);
            textView.setText(stringBuilder.toString());
            this.pbUser.setProgress(uploadTask.getProgress());
        } else if (status == 3) {
            this.pbUser.setProgressDrawable(ContextCompat.getDrawable(getContext(), R$drawable.bar_color_orange));
            this.tvStatus.setTextColor(ContextCompat.getColor(getContext(), R$color.color_down_progress_error));
            this.tvStatus.setText("上传失败");
            this.tvRetry.setVisibility(0);
            this.pbUser.setProgress(uploadTask.getProgress());
        }
    }

    public void setWaitStatus() {
        this.pbUser.setProgressDrawable(ContextCompat.getDrawable(getContext(), R$drawable.bar_color_blue));
        this.tvStatus.setTextColor(ContextCompat.getColor(getContext(), R$color.color_system1));
        this.tvRetry.setVisibility(8);
    }

    public void setProgress(int i) {
        if (this.uploadTask != null) {
            this.pbUser.setProgress(i);
            i = Formatter.formatShortFileSize(getContext(), (((long) i) * this.uploadTask.getRealTotalSize()) / 100);
            String formatShortFileSize = Formatter.formatShortFileSize(getContext(), this.uploadTask.getRealTotalSize());
            TextView textView = this.tvStatus;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("/");
            stringBuilder.append(formatShortFileSize);
            textView.setText(stringBuilder.toString());
        }
    }

    private void initCancelOnClick() {
        this.tvCancel.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (UploadView.this.mPopupWindowService == null) {
                    UploadView.this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
                }
                UploadView.this.mPopupWindowService.centerPopupConfirm(AppManager.getAppManager().getTopActivity(), "视频正在上传中，是否取消？", new OnConfirm() {
                    public void onConfirm() {
                        if (UploadView.this.uploadClickListener != null) {
                            UploadView.this.uploadClickListener.cancelUpload();
                        }
                    }
                });
            }
        });
    }

    private void initRetryOnClick() {
        this.tvRetry.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (UploadView.this.uploadClickListener != null) {
                    UploadView.this.uploadClickListener.retryUpload();
                }
                UploadView.this.uploadTask.setStatus(2);
                view = UploadView.this;
                view.setStatus(view.uploadTask);
            }
        });
    }

    public void setOnUploadClickListener(UploadListener uploadListener) {
        this.uploadClickListener = uploadListener;
    }
}
