package com.one.tomato.mvp.p080ui.login.view;

import android.content.Context;
import android.view.View;
import com.one.tomato.mvp.p080ui.login.view.CountryCodeActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.AccoutnAprealActivity$initView$9 */
/* compiled from: AccoutnAprealActivity.kt */
final class AccoutnAprealActivity$initView$9 implements View.OnClickListener {
    final /* synthetic */ AccoutnAprealActivity this$0;

    AccoutnAprealActivity$initView$9(AccoutnAprealActivity accoutnAprealActivity) {
        this.this$0 = accoutnAprealActivity;
    }

    public final void onClick(View view) {
        CountryCodeActivity.Companion companion = CountryCodeActivity.Companion;
        Context access$getMContext$p = AccoutnAprealActivity.access$getMContext$p(this.this$0);
        if (access$getMContext$p != null) {
            companion.startActivity(access$getMContext$p, 111);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
