package com.limit.cache.p343ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.Process;
import com.basics.frame.widget.DialogC3328j;
import com.limit.cache.p337d.C5352i;
import p423f.p437x.p439c.C7234l;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.RestartAppDialogActivity */
/* loaded from: classes.dex */
public final class RestartAppDialogActivity extends Activity {
    /* renamed from: c */
    private final void m25304c() {
        C5352i.m23828f(this);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: d */
    private final void m25305d() {
        final DialogC3328j dialogC3328j = new DialogC3328j(this, "提示", "应用已经加载最新的功能,期待你重启,使用最新的炫酷功能!!");
        dialogC3328j.show();
        dialogC3328j.setCancelable(false);
        dialogC3328j.setCanceledOnTouchOutside(false);
        dialogC3328j.mo12569g("重启应用");
        dialogC3328j.mo12568f("取消");
        dialogC3328j.mo12570h(new DialogC3328j.AbstractC3329a() { // from class: com.limit.cache.ui.page.dialogAct.i
            @Override // com.basics.frame.widget.DialogC3328j.AbstractC3329a
            /* renamed from: a */
            public final void mo12573a() {
                RestartAppDialogActivity.m25306e(DialogC3328j.this, this);
            }
        });
        dialogC3328j.mo12571i(new DialogC3328j.AbstractC3329a() { // from class: com.limit.cache.ui.page.dialogAct.j
            @Override // com.basics.frame.widget.DialogC3328j.AbstractC3329a
            /* renamed from: a */
            public final void mo12573a() {
                RestartAppDialogActivity.m25307f(RestartAppDialogActivity.this, dialogC3328j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m25306e(DialogC3328j dialogC3328j, RestartAppDialogActivity restartAppDialogActivity) {
        C7234l.m30617e(dialogC3328j, "$dialog");
        C7234l.m30617e(restartAppDialogActivity, "this$0");
        dialogC3328j.dismiss();
        restartAppDialogActivity.finish();
        restartAppDialogActivity.m25304c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m25307f(RestartAppDialogActivity restartAppDialogActivity, DialogC3328j dialogC3328j) {
        C7234l.m30617e(restartAppDialogActivity, "this$0");
        C7234l.m30617e(dialogC3328j, "$dialog");
        restartAppDialogActivity.finish();
        dialogC3328j.dismiss();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m25305d();
    }
}
