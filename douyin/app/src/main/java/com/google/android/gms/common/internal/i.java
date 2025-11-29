package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.k;

/* loaded from: classes.dex */
public abstract class i implements DialogInterface.OnClickListener {
    public static i a(Activity activity, Intent intent, int i) {
        return new l0(intent, activity, i);
    }

    protected abstract void a();

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        try {
            a();
        } catch (ActivityNotFoundException e) {
            Log.e("DialogRedirect", "Failed to start resolution intent", e);
        } finally {
            dialogInterface.dismiss();
        }
    }

    public static i a(@NonNull Fragment fragment, Intent intent, int i) {
        return new m0(intent, fragment, i);
    }

    public static i a(@NonNull k kVar, Intent intent, int i) {
        return new n0(intent, kVar, i);
    }
}
