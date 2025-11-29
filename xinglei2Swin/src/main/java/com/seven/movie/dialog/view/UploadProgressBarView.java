package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.widget.DonutProgress;
import com.seven.movie.dialog.R;

public class UploadProgressBarView extends CenterPopupView {
    private DonutProgress mCircleProgressBar;
    private OnClickListener mOnClickListener;
    private RelativeLayout rlClose;
    private TextView tvProgress;

    public UploadProgressBarView(@NonNull Context context) {
        super(context);
    }

    protected int getImplLayoutId() {
        return R.layout.m_upload_view;
    }

    protected void init() {
        super.init();
        this.rlClose = (RelativeLayout) findViewById(R.id.rl_close);
        this.mCircleProgressBar = (DonutProgress) findViewById(R.id.cpb_bar);
        this.tvProgress = (TextView) findViewById(R.id.tv_progress);
        this.rlClose.setOnClickListener(new -$$Lambda$UploadProgressBarView$z8hy1zxVOBDM9WmoS5piAq83lBc(this));
    }

    public /* synthetic */ void lambda$init$0$UploadProgressBarView(View view) {
        OnClickListener onClickListener = this.mOnClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setProgress(long j, int i) {
        this.mCircleProgressBar.setProgress((float) j);
        if (i == 1) {
            TextView textView = this.tvProgress;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("附件上传中...");
            stringBuilder.append(j);
            stringBuilder.append("%\n请耐心等候 ");
            textView.setText(stringBuilder.toString());
        }
        if (i == 3) {
            this.tvProgress.setText("上传信息处理中...");
        }
    }

    public void setOnCloseListener(OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }
}
