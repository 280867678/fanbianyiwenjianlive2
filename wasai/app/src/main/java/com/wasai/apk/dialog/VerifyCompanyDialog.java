package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ApplyCompanyActivity;

/* renamed from: com.wasai.apk.dialog.n */
/* loaded from: classes2.dex */
public class VerifyCompanyDialog extends Dialog {

    /* renamed from: a */
    private Activity f22298a;

    public VerifyCompanyDialog(Activity activity) {
        super(activity, R.style.DialogStyle_Dark_Background);
        this.f22298a = activity;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_connect_qq_layout);
        m4197a((Dialog) this);
        Point point = new Point();
        this.f22298a.getWindowManager().getDefaultDisplay().getSize(point);
        Window window = this.f22298a.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        setCanceledOnTouchOutside(true);
    }

    /* renamed from: a */
    private void m4197a(final Dialog dialog) {
        ((ImageView) findViewById(R.id.cancel_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.n.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        ((TextView) findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.n.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VerifyCompanyDialog.this.f22298a.startActivity(new Intent(VerifyCompanyDialog.this.getContext(), ApplyCompanyActivity.class));
                dialog.dismiss();
            }
        });
    }
}
