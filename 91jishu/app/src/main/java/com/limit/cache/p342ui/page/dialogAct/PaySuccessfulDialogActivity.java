package com.limit.cache.p342ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import com.limit.cache.p340h.C5531i;
import com.p481cw.p482x173d658.R;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.PaySuccessfulDialogActivity */
/* loaded from: classes.dex */
public final class PaySuccessfulDialogActivity extends Activity {
    /* renamed from: a */
    private final void m6371a() {
        Bundle extras = getIntent().getExtras();
        String string = extras == null ? null : extras.getString("hint");
        if (string != null) {
            C5531i.f23190a.m6994e(this, string);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_dialog_pay);
        m6371a();
    }
}
