package com.limit.cache.p348ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.widget.DialogC3421o;
import com.limit.cache.p341d.C5477j;
import p426f.p440x.p442c.C7603l;

@Route(path = "/app/NoticeDialogActivity")
@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.NoticeDialogActivity */
/* loaded from: classes.dex */
public final class NoticeDialogActivity extends Activity {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m6729d(DialogC3421o dialogC3421o, int i, NoticeDialogActivity noticeDialogActivity) {
        C7603l.m1980e(dialogC3421o, "$dialog");
        C7603l.m1980e(noticeDialogActivity, "this$0");
        dialogC3421o.dismiss();
        if (i == 0) {
            C5477j.m8318Y(noticeDialogActivity);
        }
        noticeDialogActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m6728e(NoticeDialogActivity noticeDialogActivity, DialogInterface dialogInterface) {
        C7603l.m1980e(noticeDialogActivity, "this$0");
        noticeDialogActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public final void m6730c(String str, String str2, String str3, final int i) {
        final DialogC3421o dialogC3421o = new DialogC3421o(this, str, str2);
        dialogC3421o.show();
        dialogC3421o.setCancelable(true);
        dialogC3421o.setCanceledOnTouchOutside(true);
        dialogC3421o.m15439d(str3);
        dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.ui.page.dialogAct.i
            @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
            /* renamed from: a */
            public final void mo6620a() {
                NoticeDialogActivity.m6729d(DialogC3421o.this, i, this);
            }
        });
        dialogC3421o.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.limit.cache.ui.page.dialogAct.j
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                NoticeDialogActivity.m6728e(NoticeDialogActivity.this, dialogInterface);
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m6730c("提示", getIntent().getStringExtra("content"), getIntent().getStringExtra("btnText"), getIntent().getIntExtra("type", 0));
    }
}
