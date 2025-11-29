package com.one.cucumber.widget;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class PayLoadingDialog extends ProgressDialog {
    public static int currentTime = 20;
    private C17788a mCompositeDisposable = new C17788a();
    String mShowDes;
    private TextView tvCurrentTime;
    private TextView tv_loading_des;

    public PayLoadingDialog(Context context, String str) {
        super(context, C8607R.style.Loading_Dialog);
        this.mShowDes = str;
    }

    public PayLoadingDialog(Context context, int i) {
        super(context, i);
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8607R.C8611layout.dialog_pay_loading);
        this.tvCurrentTime = (TextView) findViewById(C8607R.C8610id.tv_current_time);
        this.tv_loading_des = (TextView) findViewById(C8607R.C8610id.tv_current_time);
        this.tv_loading_des.setText(this.mShowDes);
        currentTime = 20;
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        stratLoopRequest();
    }

    private void stratLoopRequest() {
        this.mCompositeDisposable.m17132a();
        this.mCompositeDisposable.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 1000L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.one.cucumber.widget.PayLoadingDialog.1
            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(Object obj) {
                PayLoadingDialog.currentTime--;
                PayLoadingDialog.this.tvCurrentTime.setText(PayLoadingDialog.currentTime + "秒");
                if (PayLoadingDialog.currentTime <= 0) {
                    PayLoadingDialog.this.stopLoopTime();
                    PayLoadingDialog.this.dismiss();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopLoopTime() {
        C17788a aVar = this.mCompositeDisposable;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    public void refreshState() {
        currentTime = 20;
        C17788a aVar = this.mCompositeDisposable;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C17788a aVar = this.mCompositeDisposable;
        if (aVar != null) {
            aVar.m17132a();
        }
    }

    public static int getCurrentLoadingTime() {
        return currentTime;
    }
}
