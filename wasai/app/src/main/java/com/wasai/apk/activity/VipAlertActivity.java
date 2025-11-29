package com.wasai.apk.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.dialog.VipDialog;

/* loaded from: classes2.dex */
public class VipAlertActivity extends BaseActivity {
    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    public static void start(Context context) {
        context.startActivity(new Intent(context, VipAlertActivity.class));
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return new View(this);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        VipDialog oVar = new VipDialog(this);
        oVar.show();
        oVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.wasai.apk.activity.VipAlertActivity.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                VipAlertActivity.this.finish();
            }
        });
    }
}
