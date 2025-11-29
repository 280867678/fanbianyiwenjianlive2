package com.limit.cache.p342ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.widget.DialogC3348k;
import com.limit.cache.p336d.C5377i;
import p421f.p435x.p437c.C7261l;

@Route(path = "/app/NoticeDialogActivity")
@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.NoticeDialogActivity */
/* loaded from: classes.dex */
public final class NoticeDialogActivity extends Activity {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m6378d(DialogC3348k dialogC3348k, int i, NoticeDialogActivity noticeDialogActivity) {
        C7261l.m1863e(dialogC3348k, "$dialog");
        C7261l.m1863e(noticeDialogActivity, "this$0");
        dialogC3348k.dismiss();
        if (i == 0) {
            C5377i.m7520R(noticeDialogActivity);
        }
        noticeDialogActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m6377e(NoticeDialogActivity noticeDialogActivity, DialogInterface dialogInterface) {
        C7261l.m1863e(noticeDialogActivity, "this$0");
        noticeDialogActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public final void m6379c(String str, String str2, String str3, final int i) {
        final DialogC3348k dialogC3348k = new DialogC3348k(this, str, str2);
        dialogC3348k.show();
        dialogC3348k.setCancelable(true);
        dialogC3348k.setCanceledOnTouchOutside(true);
        dialogC3348k.m14528d(str3);
        dialogC3348k.m14527e(new DialogC3348k.AbstractC3349a() { // from class: com.limit.cache.ui.page.dialogAct.f
            @Override // com.basics.frame.widget.DialogC3348k.AbstractC3349a
            /* renamed from: a */
            public final void mo6297a() {
                NoticeDialogActivity.m6378d(DialogC3348k.this, i, this);
            }
        });
        dialogC3348k.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.limit.cache.ui.page.dialogAct.g
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                NoticeDialogActivity.m6377e(NoticeDialogActivity.this, dialogInterface);
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m6379c("提示", getIntent().getStringExtra("content"), getIntent().getStringExtra("btnText"), getIntent().getIntExtra("type", 0));
    }
}
