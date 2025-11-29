package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.common.use.util.TimerHandler;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.loading.LoadingView;

/* loaded from: classes10.dex */
public class BuyDialog extends Dialog {
    private static final int MAX = 11;
    private LoadingView mLvLoading;
    private TimerHandler oneMinuteTimerHandler;
    private TextView tvInfo;

    public BuyDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_buy);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        initView();
        oneMinuteTimerHandler();
    }

    public void initView() {
        this.mLvLoading = (LoadingView) findViewById(C4053R.C4058id.lv_loading);
        this.tvInfo = (TextView) findViewById(C4053R.C4058id.tv_info);
        LoadingView loadingView = this.mLvLoading;
        if (loadingView != null) {
            loadingView.startLoading();
        }
    }

    public void oneMinuteTimerHandler() {
        this.oneMinuteTimerHandler = new TimerHandler(11, 1000L);
        this.oneMinuteTimerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.commonres.widget.dialog.BuyDialog.1
            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void execInterval(int i) {
                if (BuyDialog.this.tvInfo != null) {
                    TextView textView = BuyDialog.this.tvInfo;
                    textView.setText("结果查询中…" + (11 - i));
                }
            }

            @Override // com.common.use.util.TimerHandler.ExecTimerListener
            public void autoFinish() {
                BuyDialog.this.hiddenDialog();
            }
        });
    }

    public void setFinish(int i) {
        if (i == 1 || i == 2) {
            hiddenDialog();
        }
    }

    public void showDialog() {
        LoadingView loadingView = this.mLvLoading;
        if (loadingView != null) {
            loadingView.startLoading();
        }
        show();
    }

    public void hiddenDialog() {
        LoadingView loadingView = this.mLvLoading;
        if (loadingView != null) {
            loadingView.releaseLoading();
        }
        if (isShowing()) {
            dismiss();
        }
    }

    public void startTimer() {
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
            this.oneMinuteTimerHandler = null;
        }
        oneMinuteTimerHandler();
        this.oneMinuteTimerHandler.startTime();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Window window = getWindow();
        if (window != null) {
            View decorView = window.getDecorView();
            if (!(decorView == null || decorView.getParent() == null)) {
                super.dismiss();
            }
            TimerHandler timerHandler = this.oneMinuteTimerHandler;
            if (timerHandler != null) {
                timerHandler.cancelTime();
            }
        }
    }
}
