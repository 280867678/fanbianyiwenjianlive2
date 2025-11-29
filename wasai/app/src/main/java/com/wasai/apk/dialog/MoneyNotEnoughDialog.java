package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ChargeActivity;

/* renamed from: com.wasai.apk.dialog.k */
/* loaded from: classes2.dex */
public class MoneyNotEnoughDialog extends Dialog {

    /* renamed from: a */
    private Activity f22278a;

    public MoneyNotEnoughDialog(Activity activity) {
        super(activity, R.style.DialogStyle);
        this.f22278a = activity;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_money_not_enough_layout);
        setCanceledOnTouchOutside(true);
        ((TextView) findViewById(R.id.ignore_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.k.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoneyNotEnoughDialog.this.dismiss();
            }
        });
        ((TextView) findViewById(R.id.charge_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.k.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MoneyNotEnoughDialog.this.f22278a.startActivity(new Intent(MoneyNotEnoughDialog.this.f22278a, ChargeActivity.class));
                MoneyNotEnoughDialog.this.dismiss();
            }
        });
    }
}
