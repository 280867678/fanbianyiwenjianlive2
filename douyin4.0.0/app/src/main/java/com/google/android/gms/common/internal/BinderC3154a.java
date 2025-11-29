package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.AbstractC3242p;

/* renamed from: com.google.android.gms.common.internal.a */
/* loaded from: classes.dex */
public class BinderC3154a extends AbstractC3242p.AbstractBinderC3243a {
    @KeepForSdk
    /* renamed from: a */
    public static Account m21643a(AbstractC3242p pVar) {
        if (pVar != null) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return pVar.mo21421a();
            } catch (RemoteException unused) {
                Log.w("AccountAccessor", "Remote account accessor probably died");
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3242p
    /* renamed from: a */
    public final Account mo21421a() {
        throw new NoSuchMethodError();
    }

    public boolean equals(Object obj) {
        throw new NoSuchMethodError();
    }
}
