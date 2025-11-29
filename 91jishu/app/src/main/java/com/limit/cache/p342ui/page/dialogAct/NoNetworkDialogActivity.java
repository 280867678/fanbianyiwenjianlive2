package com.limit.cache.p342ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.widget.DialogC3348k;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;

@Route(path = "/app/NoNetworkDialogActivity")
@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.NoNetworkDialogActivity */
/* loaded from: classes.dex */
public final class NoNetworkDialogActivity extends Activity {
    /* renamed from: b */
    private final void m6384b() {
        String string = getString(R.string.not_isconnect);
        C7261l.m1864d(string, "getString(R.string.not_isconnect)");
        m6383c("提示", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m6382d(DialogC3348k dialogC3348k, NoNetworkDialogActivity noNetworkDialogActivity) {
        C7261l.m1863e(dialogC3348k, "$dialog");
        C7261l.m1863e(noNetworkDialogActivity, "this$0");
        dialogC3348k.dismiss();
        noNetworkDialogActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public final void m6383c(String str, String str2) {
        final DialogC3348k dialogC3348k = new DialogC3348k(this, str, str2);
        dialogC3348k.show();
        dialogC3348k.setCancelable(false);
        dialogC3348k.setCanceledOnTouchOutside(false);
        dialogC3348k.m14528d("确定");
        dialogC3348k.m14527e(new DialogC3348k.AbstractC3349a() { // from class: com.limit.cache.ui.page.dialogAct.e
            @Override // com.basics.frame.widget.DialogC3348k.AbstractC3349a
            /* renamed from: a */
            public final void mo6297a() {
                NoNetworkDialogActivity.m6382d(DialogC3348k.this, this);
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m6384b();
    }
}
