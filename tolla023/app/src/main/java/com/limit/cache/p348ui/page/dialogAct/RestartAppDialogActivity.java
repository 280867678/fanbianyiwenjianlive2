package com.limit.cache.p348ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.Process;
import com.basics.frame.widget.DialogC3417m;
import com.limit.cache.p341d.C5477j;
import p426f.p440x.p442c.C7603l;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.RestartAppDialogActivity */
/* loaded from: classes.dex */
public final class RestartAppDialogActivity extends Activity {
    /* renamed from: c */
    private final void m6719c() {
        C5477j.m8303j(this);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: d */
    private final void m6718d() {
        final DialogC3417m dialogC3417m = new DialogC3417m(this, "提示", "应用已经加载最新的功能,期待你重启,使用最新的炫酷功能!!");
        dialogC3417m.show();
        dialogC3417m.setCancelable(false);
        dialogC3417m.setCanceledOnTouchOutside(false);
        dialogC3417m.m15458g("重启应用");
        dialogC3417m.m15459f("取消");
        dialogC3417m.m15457h(new DialogC3417m.AbstractC3418a() { // from class: com.limit.cache.ui.page.dialogAct.l
            @Override // com.basics.frame.widget.DialogC3417m.AbstractC3418a
            /* renamed from: a */
            public final void mo6715a() {
                RestartAppDialogActivity.m6717e(DialogC3417m.this, this);
            }
        });
        dialogC3417m.m15456i(new DialogC3417m.AbstractC3418a() { // from class: com.limit.cache.ui.page.dialogAct.m
            @Override // com.basics.frame.widget.DialogC3417m.AbstractC3418a
            /* renamed from: a */
            public final void mo6715a() {
                RestartAppDialogActivity.m6716f(RestartAppDialogActivity.this, dialogC3417m);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m6717e(DialogC3417m dialogC3417m, RestartAppDialogActivity restartAppDialogActivity) {
        C7603l.m1980e(dialogC3417m, "$dialog");
        C7603l.m1980e(restartAppDialogActivity, "this$0");
        dialogC3417m.dismiss();
        restartAppDialogActivity.finish();
        restartAppDialogActivity.m6719c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m6716f(RestartAppDialogActivity restartAppDialogActivity, DialogC3417m dialogC3417m) {
        C7603l.m1980e(restartAppDialogActivity, "this$0");
        C7603l.m1980e(dialogC3417m, "$dialog");
        restartAppDialogActivity.finish();
        dialogC3417m.dismiss();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m6718d();
    }
}
