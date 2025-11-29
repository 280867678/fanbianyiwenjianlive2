package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.AbstractC3067k;

/* renamed from: com.google.android.gms.common.internal.i */
/* loaded from: classes.dex */
public abstract class AbstractDialogInterface$OnClickListenerC3233i implements DialogInterface.OnClickListener {
    /* renamed from: a */
    protected abstract void mo21482a();

    /* renamed from: a */
    public static AbstractDialogInterface$OnClickListenerC3233i m21481a(Activity activity, Intent intent, int i) {
        return new C3168aj(intent, activity, i);
    }

    /* renamed from: a */
    public static AbstractDialogInterface$OnClickListenerC3233i m21480a(@NonNull Fragment fragment, Intent intent, int i) {
        return new C3169ak(intent, fragment, i);
    }

    /* renamed from: a */
    public static AbstractDialogInterface$OnClickListenerC3233i m21479a(@NonNull AbstractC3067k kVar, Intent intent, int i) {
        return new C3170al(intent, kVar, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        try {
            mo21482a();
        } catch (ActivityNotFoundException e) {
            Log.e("DialogRedirect", "Failed to start resolution intent", e);
        } finally {
            dialogInterface.dismiss();
        }
    }
}
