package com.one.cucumber.p277b;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0220ap;
import android.text.TextUtils;
import android.widget.TextView;
import com.one.cucumber.C8607R;

/* renamed from: com.one.cucumber.b.d */
/* loaded from: classes4.dex */
public class DialogC8842d extends DialogC8838b {

    /* renamed from: c */
    private CharSequence f28750c;

    /* renamed from: d */
    private TextView f28751d;

    public DialogC8842d(@AbstractC0208af Context context) {
        super(context);
        setCancelable(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p277b.DialogC8838b, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8607R.C8611layout.dialog_loading);
        this.f28751d = (TextView) findViewById(C8607R.C8610id.tv_message);
        m41545a(this.f28750c);
    }

    /* renamed from: a */
    public DialogC8842d m41545a(CharSequence charSequence) {
        this.f28750c = charSequence;
        if (this.f28751d != null) {
            if (TextUtils.isEmpty(charSequence)) {
                this.f28751d.setText(C8607R.string.txt_loading);
            } else {
                this.f28751d.setText(charSequence);
            }
        }
        return this;
    }

    /* renamed from: a */
    public DialogC8842d m41546a(@AbstractC0220ap int i) {
        return m41545a(getContext().getString(i));
    }
}
