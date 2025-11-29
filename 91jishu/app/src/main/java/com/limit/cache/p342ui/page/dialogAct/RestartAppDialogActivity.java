package com.limit.cache.p342ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.Process;
import com.basics.frame.widget.DialogC3346j;
import com.limit.cache.p336d.C5377i;
import p421f.p435x.p437c.C7261l;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.RestartAppDialogActivity */
/* loaded from: classes.dex */
public final class RestartAppDialogActivity extends Activity {
    /* renamed from: c */
    private final void m6368c() {
        C5377i.m7508f(this);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: d */
    private final void m6367d() {
        final DialogC3346j dialogC3346j = new DialogC3346j(this, "提示", "应用已经加载最新的功能,期待你重启,使用最新的炫酷功能!!");
        dialogC3346j.show();
        dialogC3346j.setCancelable(false);
        dialogC3346j.setCanceledOnTouchOutside(false);
        dialogC3346j.m14534g("重启应用");
        dialogC3346j.m14535f("取消");
        dialogC3346j.m14533h(new DialogC3346j.AbstractC3347a() { // from class: com.limit.cache.ui.page.dialogAct.i
            @Override // com.basics.frame.widget.DialogC3346j.AbstractC3347a
            /* renamed from: a */
            public final void mo6364a() {
                RestartAppDialogActivity.m6366e(DialogC3346j.this, this);
            }
        });
        dialogC3346j.m14532i(new DialogC3346j.AbstractC3347a() { // from class: com.limit.cache.ui.page.dialogAct.j
            @Override // com.basics.frame.widget.DialogC3346j.AbstractC3347a
            /* renamed from: a */
            public final void mo6364a() {
                RestartAppDialogActivity.m6365f(RestartAppDialogActivity.this, dialogC3346j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m6366e(DialogC3346j dialogC3346j, RestartAppDialogActivity restartAppDialogActivity) {
        C7261l.m1863e(dialogC3346j, "$dialog");
        C7261l.m1863e(restartAppDialogActivity, "this$0");
        dialogC3346j.dismiss();
        restartAppDialogActivity.finish();
        restartAppDialogActivity.m6368c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m6365f(RestartAppDialogActivity restartAppDialogActivity, DialogC3346j dialogC3346j) {
        C7261l.m1863e(restartAppDialogActivity, "this$0");
        C7261l.m1863e(dialogC3346j, "$dialog");
        restartAppDialogActivity.finish();
        dialogC3346j.dismiss();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m6367d();
    }
}
