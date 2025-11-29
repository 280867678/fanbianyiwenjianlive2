package com.limit.cache.p343ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.basics.frame.widget.DialogC3330k;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

@Route(path = "/app/NoNetworkDialogActivity")
@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.NoNetworkDialogActivity */
/* loaded from: classes.dex */
public final class NoNetworkDialogActivity extends Activity {
    /* renamed from: b */
    private final void m25285b() {
        String string = getString(R.string.not_isconnect);
        C7234l.m30616d(string, "getString(R.string.not_isconnect)");
        mo21402c("提示", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m25286d(DialogC3330k dialogC3330k, NoNetworkDialogActivity noNetworkDialogActivity) {
        C7234l.m30617e(dialogC3330k, "$dialog");
        C7234l.m30617e(noNetworkDialogActivity, "this$0");
        dialogC3330k.dismiss();
        noNetworkDialogActivity.finish();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: c */
    public final void mo21402c(String str, String str2) {
        final DialogC3330k dialogC3330k = new DialogC3330k(this, str, str2);
        dialogC3330k.show();
        dialogC3330k.setCancelable(false);
        dialogC3330k.setCanceledOnTouchOutside(false);
        dialogC3330k.mo12575d("确定");
        dialogC3330k.mo12576e(new DialogC3330k.AbstractC3331a() { // from class: com.limit.cache.ui.page.dialogAct.e
            @Override // com.basics.frame.widget.DialogC3330k.AbstractC3331a
            /* renamed from: a */
            public final void mo12578a() {
                NoNetworkDialogActivity.m25286d(DialogC3330k.this, this);
            }
        });
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m25285b();
    }
}
