package com.slzhibo.library.ui.view.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.support.p001v4.content.ContextCompat;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.NumberUtils;
import java.util.concurrent.TimeUnit;
import p067e.slzhibo.library.ui.p325d.OnPayLiveCallback;
import io1.reactivex.Observable;
import io1.reactivex.functions.Consumer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.CompositeDisposable;
import io1.reactivex.disposables.Disposable;

/* renamed from: com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog */
/* loaded from: classes2.dex */
public class PayLiveTipsDialog extends BaseDialogFragment {

    /* renamed from: b */
    public OnPayLiveCallback f7142b;

    /* renamed from: c */
    public CompositeDisposable f7143c;

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2602a implements View.OnClickListener {
        public View$OnClickListenerC2602a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PayLiveTipsDialog.this.f7142b != null) {
                PayLiveTipsDialog.this.dismiss();
                PayLiveTipsDialog.this.f7142b.mo4246a();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2603b implements View.OnClickListener {
        public View$OnClickListenerC2603b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PayLiveTipsDialog.this.f7142b != null) {
                PayLiveTipsDialog.this.dismiss();
                PayLiveTipsDialog.this.f7142b.mo4245a(view);
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog$c */
    /* loaded from: classes2.dex */
    public class C2604c implements Consumer<Long> {
        public C2604c() {
        }

        /* renamed from: a */
        public void accept(Long l) throws Exception {
            if (PayLiveTipsDialog.this.f7142b != null) {
                PayLiveTipsDialog.this.f7142b.mo4243b();
            }
        }
    }

    /* renamed from: b */
    public final void m15247b(long j) {
        Disposable b = Observable.m477e(j, TimeUnit.SECONDS).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m494b(new C2604c());
        CompositeDisposable aVar = this.f7143c;
        if (aVar != null) {
            aVar.mo446b(b);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return true;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_auth_tips;
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        if (this.f7143c == null) {
            this.f7143c = new CompositeDisposable();
        }
        String argumentsString = getArgumentsString("LIVE_TIME");
        String argumentsString2 = getArgumentsString("LIVE_PRICE");
        m15247b(NumberUtils.string2long(argumentsString, 60L) + 5);
        TextView textView = (TextView) view.findViewById(R$id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_cancel);
        textView3.setText(R$string.fq_pay_deal_with_later);
        textView2.setText(R$string.fq_pay_enter_room_tips);
        textView2.setEnabled(true);
        textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_black));
        textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_pay_live_tips_dialog_title, argumentsString, argumentsString2)));
        textView3.setOnClickListener(new View$OnClickListenerC2602a());
        textView2.setOnClickListener(new View$OnClickListenerC2603b());
    }

    @Override // com.slzhibo.library.p018ui.view.dialog.base.BaseRxDialogFragment, android.support.p001v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        OnPayLiveCallback jVar = this.f7142b;
        if (jVar != null) {
            jVar.mo4246a();
        }
    }

    /* renamed from: q */
    public void m15246q() {
        CompositeDisposable aVar = this.f7143c;
        if (aVar != null) {
            aVar.m449a();
        }
    }

    /* renamed from: a */
    public static PayLiveTipsDialog m15248a(String str, String str2, OnPayLiveCallback jVar) {
        Bundle bundle = new Bundle();
        PayLiveTipsDialog payLiveTipsDialog = new PayLiveTipsDialog();
        payLiveTipsDialog.setArguments(bundle);
        bundle.putString("LIVE_TIME", str);
        bundle.putString("LIVE_PRICE", str2);
        payLiveTipsDialog.m15249a(jVar);
        return payLiveTipsDialog;
    }

    /* renamed from: a */
    public void m15249a(OnPayLiveCallback jVar) {
        this.f7142b = jVar;
    }
}
