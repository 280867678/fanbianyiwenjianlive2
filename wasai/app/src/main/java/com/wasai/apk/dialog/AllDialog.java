package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.tencent.qcloud.tim.uikit.utils.ScreenUtil;
import com.wasai.apk.R;

/* renamed from: com.wasai.apk.dialog.a */
/* loaded from: classes2.dex */
public class AllDialog extends Dialog {

    /* renamed from: a */
    private String f22169a;

    /* renamed from: b */
    private Activity f22170b;

    public AllDialog(Activity activity, String str) {
        super(activity);
        this.f22169a = str;
        this.f22170b = activity;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_all_chat);
        getWindow().setGravity(17);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = (ScreenUtil.getScreenWidth(getContext()) / 10) * 9;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCancelable(false);
        if (!TextUtils.isEmpty(this.f22169a)) {
            ((TextView) findViewById(R.id.content_all_tv)).setText(this.f22169a);
        }
        findViewById(R.id.confirm_all_tv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AllDialog.this.dismiss();
            }
        });
    }
}
