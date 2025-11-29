package com.tomatolive.library.p400ui.view.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.support.p019v4.content.ContextCompat;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.p400ui.interfaces.OnPayLiveCallback;
import com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment;
import com.tomatolive.library.utils.NumberUtils;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p471f.C17800b;
import java.util.concurrent.TimeUnit;

/* renamed from: com.tomatolive.library.ui.view.dialog.PayLiveTipsDialog */
/* loaded from: classes5.dex */
public class PayLiveTipsDialog extends BaseDialogFragment {
    private static final String LIVE_PRICE = "LIVE_PRICE";
    private static final String LIVE_TIME = "LIVE_TIME";
    private C17788a compositeDisposable;
    private OnPayLiveCallback onPayLiveCallback;

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return true;
    }

    public static PayLiveTipsDialog newInstance(String str, String str2, OnPayLiveCallback onPayLiveCallback) {
        Bundle bundle = new Bundle();
        PayLiveTipsDialog payLiveTipsDialog = new PayLiveTipsDialog();
        payLiveTipsDialog.setArguments(bundle);
        bundle.putString(LIVE_TIME, str);
        bundle.putString(LIVE_PRICE, str2);
        payLiveTipsDialog.setOnPayLiveCallback(onPayLiveCallback);
        return payLiveTipsDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    protected int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_auth_tips;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseDialogFragment
    protected void initView(View view) {
        if (this.compositeDisposable == null) {
            this.compositeDisposable = new C17788a();
        }
        String argumentsString = getArgumentsString(LIVE_TIME);
        String argumentsString2 = getArgumentsString(LIVE_PRICE);
        onPayLiveTimerHandle(NumberUtils.string2long(argumentsString, 60L) + 5);
        TextView textView = (TextView) view.findViewById(C14375R.C14378id.tv_content);
        TextView textView2 = (TextView) view.findViewById(C14375R.C14378id.tv_sure);
        TextView textView3 = (TextView) view.findViewById(C14375R.C14378id.tv_cancel);
        textView3.setText(C14375R.string.fq_pay_deal_with_later);
        textView2.setText(C14375R.string.fq_pay_enter_room_tips);
        textView2.setEnabled(true);
        textView.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_text_black));
        textView.setText(Html.fromHtml(this.mContext.getString(C14375R.string.fq_pay_live_tips_dialog_title, argumentsString, argumentsString2)));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.PayLiveTipsDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (PayLiveTipsDialog.this.onPayLiveCallback != null) {
                    PayLiveTipsDialog.this.dismiss();
                    PayLiveTipsDialog.this.onPayLiveCallback.onPayCancelListener();
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.PayLiveTipsDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (PayLiveTipsDialog.this.onPayLiveCallback != null) {
                    PayLiveTipsDialog.this.dismiss();
                    PayLiveTipsDialog.this.onPayLiveCallback.onPayEnterClickListener(view2);
                }
            }
        });
    }

    public void setOnPayLiveCallback(OnPayLiveCallback onPayLiveCallback) {
        this.onPayLiveCallback = onPayLiveCallback;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseRxDialogFragment, android.support.p019v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        OnPayLiveCallback onPayLiveCallback = this.onPayLiveCallback;
        if (onPayLiveCallback != null) {
            onPayLiveCallback.onPayCancelListener();
        }
    }

    private void onPayLiveTimerHandle(long j) {
        AbstractC17789b j2 = AbstractC18590z.m15326b(j, TimeUnit.SECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.ui.view.dialog.PayLiveTipsDialog.3
            public void accept(Long l) throws Exception {
                if (PayLiveTipsDialog.this.onPayLiveCallback != null) {
                    PayLiveTipsDialog.this.onPayLiveCallback.onPayExitClickListener();
                }
            }
        });
        C17788a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.mo16997a(j2);
        }
    }

    public void compositeDisposableClear() {
        C17788a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.m17132a();
        }
    }
}
