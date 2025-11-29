package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.AbstractC2704k;

/* renamed from: com.google.android.gms.common.internal.i */
/* loaded from: classes.dex */
public abstract class AbstractDialogInterface$OnClickListenerC2870i implements DialogInterface.OnClickListener {
    /* renamed from: a */
    protected abstract void mo18897a();

    /* renamed from: a */
    public static AbstractDialogInterface$OnClickListenerC2870i m18896a(Activity activity, Intent intent, int i) {
        return new C2805aj(intent, activity, i);
    }

    /* renamed from: a */
    public static AbstractDialogInterface$OnClickListenerC2870i m18895a(@NonNull Fragment fragment, Intent intent, int i) {
        return new C2806ak(intent, fragment, i);
    }

    /* renamed from: a */
    public static AbstractDialogInterface$OnClickListenerC2870i m18894a(@NonNull AbstractC2704k kVar, Intent intent, int i) {
        return new C2807al(intent, kVar, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        try {
            mo18897a();
        } catch (ActivityNotFoundException e) {
            Log.e("DialogRedirect", "Failed to start resolution intent", e);
        } finally {
            dialogInterface.dismiss();
        }
    }
}
