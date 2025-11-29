package com.google.android.gms.dynamic;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

/* renamed from: com.google.android.gms.dynamic.m */
/* loaded from: classes.dex */
final class View$OnClickListenerC3000m implements View.OnClickListener {

    /* renamed from: a */
    private final /* synthetic */ Context f19830a;

    /* renamed from: b */
    private final /* synthetic */ Intent f19831b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public View$OnClickListenerC3000m(Context context, Intent intent) {
        this.f19830a = context;
        this.f19831b = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f19830a.startActivity(this.f19831b);
        } catch (ActivityNotFoundException e) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
        }
    }
}
