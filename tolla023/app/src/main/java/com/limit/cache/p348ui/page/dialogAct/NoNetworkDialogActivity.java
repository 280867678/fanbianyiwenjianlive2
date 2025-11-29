package com.limit.cache.p348ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.widget.DialogC3421o;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

@Route(path = "/app/NoNetworkDialogActivity")
@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.NoNetworkDialogActivity */
/* loaded from: classes.dex */
public final class NoNetworkDialogActivity extends Activity {
    /* renamed from: b */
    private final void m6735b() {
        String string = getString(R.string.not_isconnect);
        C7603l.m1981d(string, "getString(R.string.not_isconnect)");
        m6734c("提示", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m6733d(DialogC3421o dialogC3421o, NoNetworkDialogActivity noNetworkDialogActivity) {
        C7603l.m1980e(dialogC3421o, "$dialog");
        C7603l.m1980e(noNetworkDialogActivity, "this$0");
        dialogC3421o.dismiss();
        noNetworkDialogActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public final void m6734c(String str, String str2) {
        final DialogC3421o dialogC3421o = new DialogC3421o(this, str, str2);
        dialogC3421o.show();
        dialogC3421o.setCancelable(false);
        dialogC3421o.setCanceledOnTouchOutside(false);
        dialogC3421o.m15439d("确定");
        dialogC3421o.m15438e(new DialogC3421o.AbstractC3422a() { // from class: com.limit.cache.ui.page.dialogAct.h
            @Override // com.basics.frame.widget.DialogC3421o.AbstractC3422a
            /* renamed from: a */
            public final void mo6620a() {
                NoNetworkDialogActivity.m6733d(DialogC3421o.this, this);
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m6735b();
    }
}
