package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.VipCenterActivity;

/* renamed from: com.wasai.apk.dialog.o */
/* loaded from: classes2.dex */
public class VipDialog extends Dialog {

    /* renamed from: a */
    private String f22303a;

    /* renamed from: b */
    private Activity f22304b;

    /* renamed from: c */
    private boolean f22305c;

    public VipDialog(Activity activity) {
        super(activity);
        this.f22304b = activity;
    }

    public VipDialog(Activity activity, String str) {
        super(activity);
        this.f22303a = str;
        this.f22304b = activity;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.vip_dialog);
        getWindow().setGravity(17);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCancelable(false);
        if (!TextUtils.isEmpty(this.f22303a)) {
            ((TextView) findViewById(R.id.content_tv)).setText(this.f22303a);
        }
        findViewById(R.id.confirm_tv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.o.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VipDialog.this.dismiss();
                VipCenterActivity.start(VipDialog.this.f22304b, VipDialog.this.f22305c);
            }
        });
        findViewById(R.id.cancel_tv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.o.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VipDialog.this.dismiss();
            }
        });
    }

    /* renamed from: a */
    public void m4195a() {
        this.f22305c = true;
        super.show();
    }
}
