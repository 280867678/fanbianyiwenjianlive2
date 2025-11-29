package com.limit.cache.p343ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.widget.DialogC3330k;
import com.limit.cache.p337d.C5352i;
import p423f.p437x.p439c.C7234l;

@Route(path = "/app/NoticeDialogActivity")
@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.NoticeDialogActivity */
/* loaded from: classes.dex */
public final class NoticeDialogActivity extends Activity {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m25290d(DialogC3330k dialogC3330k, int i, NoticeDialogActivity noticeDialogActivity) {
        C7234l.m30617e(dialogC3330k, "$dialog");
        C7234l.m30617e(noticeDialogActivity, "this$0");
        dialogC3330k.dismiss();
        if (i == 0) {
            C5352i.m23816R(noticeDialogActivity);
        }
        noticeDialogActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m25291e(NoticeDialogActivity noticeDialogActivity, DialogInterface dialogInterface) {
        C7234l.m30617e(noticeDialogActivity, "this$0");
        noticeDialogActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public final void mo21404c(String str, String str2, String str3, final int i) {
        final DialogC3330k dialogC3330k = new DialogC3330k(this, str, str2);
        dialogC3330k.show();
        dialogC3330k.setCancelable(true);
        dialogC3330k.setCanceledOnTouchOutside(true);
        dialogC3330k.mo12575d(str3);
        dialogC3330k.mo12576e(new DialogC3330k.AbstractC3331a() { // from class: com.limit.cache.ui.page.dialogAct.f
            @Override // com.basics.frame.widget.DialogC3330k.AbstractC3331a
            /* renamed from: a */
            public final void mo12578a() {
                NoticeDialogActivity.m25290d(DialogC3330k.this, i, this);
            }
        });
        dialogC3330k.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.limit.cache.ui.page.dialogAct.g
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                NoticeDialogActivity.m25291e(NoticeDialogActivity.this, dialogInterface);
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mo21404c("提示", getIntent().getStringExtra("content"), getIntent().getStringExtra("btnText"), getIntent().getIntExtra("type", 0));
    }
}
