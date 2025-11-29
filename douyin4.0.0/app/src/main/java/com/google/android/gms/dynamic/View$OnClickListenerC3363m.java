package com.google.android.gms.dynamic;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* renamed from: com.google.android.gms.dynamic.m */
/* loaded from: classes.dex */
final class View$OnClickListenerC3363m implements View.OnClickListener {

    /* renamed from: a */
    private final /* synthetic */ Context f21856a;

    /* renamed from: b */
    private final /* synthetic */ Intent f21857b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnClickListenerC3363m(Context context, Intent intent) {
        this.f21856a = context;
        this.f21857b = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f21856a.startActivity(this.f21857b);
        } catch (ActivityNotFoundException e) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
        }
    }
}
