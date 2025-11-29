package com.limit.cache.p348ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import com.limit.cache.p346h.C5672n;
import com.p490wr.p491xf0493707.R;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.PaySuccessfulDialogActivity */
/* loaded from: classes.dex */
public final class PaySuccessfulDialogActivity extends Activity {
    /* renamed from: a */
    private final void m6722a() {
        Bundle extras = getIntent().getExtras();
        String string = extras == null ? null : extras.getString("hint");
        if (string != null) {
            C5672n.f23530a.m7649r(this, string);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_dialog_pay);
        m6722a();
    }
}
