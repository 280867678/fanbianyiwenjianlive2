package com.slzhibo.library.p095ui.view.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.support.p002v4.content.ContextCompat;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.p095ui.interfaces.OnPayLiveCallback;
import com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.NumberUtils;
import java.util.concurrent.TimeUnit;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.CompositeDisposable;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Consumer;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog */
public class PayLiveTipsDialog extends BaseDialogFragment {
    private CompositeDisposable compositeDisposable;
    private OnPayLiveCallback onPayLiveCallback;

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return true;
    }

    public static PayLiveTipsDialog newInstance(String str, String str2, OnPayLiveCallback onPayLiveCallback2) {
        Bundle bundle = new Bundle();
        PayLiveTipsDialog payLiveTipsDialog = new PayLiveTipsDialog();
        payLiveTipsDialog.setArguments(bundle);
        bundle.putString("LIVE_TIME", str);
        bundle.putString("LIVE_PRICE", str2);
        payLiveTipsDialog.setOnPayLiveCallback(onPayLiveCallback2);
        return payLiveTipsDialog;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        if (this.compositeDisposable == null) {
            this.compositeDisposable = new CompositeDisposable();
        }
        String argumentsString = getArgumentsString("LIVE_TIME");
        String argumentsString2 = getArgumentsString("LIVE_PRICE");
        onPayLiveTimerHandle(NumberUtils.string2long(argumentsString, 60) + 5);
        TextView textView = (TextView) view.findViewById(R$id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_cancel);
        textView3.setText(R$string.fq_pay_deal_with_later);
        textView2.setText(R$string.fq_pay_enter_room_tips);
        textView2.setEnabled(true);
        textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
        textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_pay_live_tips_dialog_title, argumentsString, argumentsString2)));
        textView3.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.PayLiveTipsDialog.View$OnClickListenerC38391 */

            public void onClick(View view) {
                if (PayLiveTipsDialog.this.onPayLiveCallback != null) {
                    PayLiveTipsDialog.this.dismiss();
                    PayLiveTipsDialog.this.onPayLiveCallback.onPayCancelListener();
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.p095ui.view.dialog.PayLiveTipsDialog.View$OnClickListenerC38402 */

            public void onClick(View view) {
                if (PayLiveTipsDialog.this.onPayLiveCallback != null) {
                    PayLiveTipsDialog.this.dismiss();
                    PayLiveTipsDialog.this.onPayLiveCallback.onPayEnterClickListener(view);
                }
            }
        });
    }

    public void setOnPayLiveCallback(OnPayLiveCallback onPayLiveCallback2) {
        this.onPayLiveCallback = onPayLiveCallback2;
    }

    @Override // android.support.p002v4.app.DialogFragment, com.slzhibo.library.p095ui.view.dialog.base.BaseRxDialogFragment
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        OnPayLiveCallback onPayLiveCallback2 = this.onPayLiveCallback;
        if (onPayLiveCallback2 != null) {
            onPayLiveCallback2.onPayCancelListener();
        }
    }

    private void onPayLiveTimerHandle(long j) {
        Disposable subscribe = Observable.timer(j, TimeUnit.SECONDS).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() {
            /* class com.slzhibo.library.p095ui.view.dialog.PayLiveTipsDialog.C38413 */

            public void accept(Long l) throws Exception {
                if (PayLiveTipsDialog.this.onPayLiveCallback != null) {
                    PayLiveTipsDialog.this.onPayLiveCallback.onPayExitClickListener();
                }
            }
        });
        CompositeDisposable compositeDisposable2 = this.compositeDisposable;
        if (compositeDisposable2 != null) {
            compositeDisposable2.add(subscribe);
        }
    }

    public void compositeDisposableClear() {
        CompositeDisposable compositeDisposable2 = this.compositeDisposable;
        if (compositeDisposable2 != null) {
            compositeDisposable2.clear();
        }
    }
}
