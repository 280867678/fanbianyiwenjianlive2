package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.widget.DonutProgress;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class UploadProgressBarView extends CenterPopupView {
    private DonutProgress mCircleProgressBar;
    private View.OnClickListener mOnClickListener;
    private RelativeLayout rlClose;
    private TextView tvProgress;

    public UploadProgressBarView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_upload_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.rlClose = (RelativeLayout) findViewById(C4417R.C4422id.rl_close);
        this.mCircleProgressBar = (DonutProgress) findViewById(C4417R.C4422id.cpb_bar);
        this.tvProgress = (TextView) findViewById(C4417R.C4422id.tv_progress);
        this.rlClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.-$$Lambda$UploadProgressBarView$z8hy1zxVOBDM9WmoS5piAq83lBc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadProgressBarView.this.lambda$init$0$UploadProgressBarView(view);
            }
        });
    }

    public /* synthetic */ void lambda$init$0$UploadProgressBarView(View view) {
        View.OnClickListener onClickListener = this.mOnClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setProgress(long j, int i) {
        this.mCircleProgressBar.setProgress((float) j);
        if (i == 1) {
            TextView textView = this.tvProgress;
            textView.setText("附件上传中..." + j + "%\n请耐心等候 ");
        }
        if (i == 3) {
            this.tvProgress.setText("上传信息处理中...");
        }
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }
}
