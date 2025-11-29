package com.seven.movie.commonres.widget;

import android.content.Context;
import android.text.format.Formatter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.UploadTask;
import com.seven.movie.commonservice.utils.ARouterUtils;

/* loaded from: classes10.dex */
public class UploadView extends LinearLayout {
    private PopupWindowService mPopupWindowService;
    ProgressBar pbUser;
    TextView tvCancel;
    TextView tvRetry;
    TextView tvStatus;
    TextView tvTitle;
    private UploadListener uploadClickListener;
    private UploadTask uploadTask;

    /* loaded from: classes10.dex */
    public interface UploadListener {
        void cancelUpload();

        void retryUpload();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$initView$0(View view) {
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
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.view_upload, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.tvCancel = (TextView) inflate.findViewById(C4053R.C4058id.tv_cancel);
        this.tvTitle = (TextView) inflate.findViewById(C4053R.C4058id.tv_title);
        this.pbUser = (ProgressBar) inflate.findViewById(C4053R.C4058id.pb_user);
        this.tvStatus = (TextView) inflate.findViewById(C4053R.C4058id.tv_status);
        this.tvRetry = (TextView) inflate.findViewById(C4053R.C4058id.tv_retry);
        initRetryOnClick();
        initCancelOnClick();
        setOnClickListener($$Lambda$UploadView$SrhBXywnxVdRf0ViIe8xafioE.INSTANCE);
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
            String formatShortFileSize = Formatter.formatShortFileSize(getContext(), (uploadTask.getProgress() * uploadTask.getRealTotalSize()) / 100);
            String formatShortFileSize2 = Formatter.formatShortFileSize(getContext(), uploadTask.getRealTotalSize());
            TextView textView = this.tvStatus;
            textView.setText(formatShortFileSize + "/" + formatShortFileSize2);
            this.pbUser.setProgress(uploadTask.getProgress());
        } else if (status == 3) {
            this.pbUser.setProgressDrawable(ContextCompat.getDrawable(getContext(), C4053R.C4057drawable.bar_color_orange));
            this.tvStatus.setTextColor(ContextCompat.getColor(getContext(), C4053R.C4056color.color_down_progress_error));
            this.tvStatus.setText("上传失败");
            this.tvRetry.setVisibility(0);
            this.pbUser.setProgress(uploadTask.getProgress());
        }
    }

    public void setWaitStatus() {
        this.pbUser.setProgressDrawable(ContextCompat.getDrawable(getContext(), C4053R.C4057drawable.bar_color_blue));
        this.tvStatus.setTextColor(ContextCompat.getColor(getContext(), C4053R.C4056color.color_system1));
        this.tvRetry.setVisibility(8);
    }

    public void setProgress(int i) {
        if (this.uploadTask != null) {
            this.pbUser.setProgress(i);
            String formatShortFileSize = Formatter.formatShortFileSize(getContext(), (i * this.uploadTask.getRealTotalSize()) / 100);
            String formatShortFileSize2 = Formatter.formatShortFileSize(getContext(), this.uploadTask.getRealTotalSize());
            TextView textView = this.tvStatus;
            textView.setText(formatShortFileSize + "/" + formatShortFileSize2);
        }
    }

    private void initCancelOnClick() {
        this.tvCancel.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.UploadView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (UploadView.this.mPopupWindowService == null) {
                    UploadView.this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
                }
                UploadView.this.mPopupWindowService.centerPopupConfirm(AppManager.getAppManager().getTopActivity(), "视频正在上传中，是否取消？", new OnConfirm() { // from class: com.seven.movie.commonres.widget.UploadView.1.1
                    @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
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
        this.tvRetry.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.UploadView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (UploadView.this.uploadClickListener != null) {
                    UploadView.this.uploadClickListener.retryUpload();
                }
                UploadView.this.uploadTask.setStatus(2);
                UploadView uploadView = UploadView.this;
                uploadView.setStatus(uploadView.uploadTask);
            }
        });
    }

    public void setOnUploadClickListener(UploadListener uploadListener) {
        this.uploadClickListener = uploadListener;
    }
}
