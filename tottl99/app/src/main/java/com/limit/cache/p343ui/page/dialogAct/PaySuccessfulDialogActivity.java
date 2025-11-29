package com.limit.cache.p343ui.page.dialogAct;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import com.limit.cache.p341h.C5505i;
import com.p486fq.p000x2d5a7ca1.R;

@SuppressLint({"SetTextI18n"})
/* renamed from: com.limit.cache.ui.page.dialogAct.PaySuccessfulDialogActivity */
/* loaded from: classes.dex */
public final class PaySuccessfulDialogActivity extends Activity {
    /* renamed from: a */
    private final void m25301a() {
        Bundle extras = getIntent().getExtras();
        String string = extras == null ? null : extras.getString("hint");
        if (string != null) {
            C5505i.f21038a.mo21151e(this, string);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_dialog_pay);
        m25301a();
    }
}
