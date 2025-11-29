package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.AbstractC2879p;

/* renamed from: com.google.android.gms.common.internal.a */
/* loaded from: classes.dex */
public class BinderC2791a extends AbstractC2879p.AbstractBinderC2880a {
    @KeepForSdk
    /* renamed from: a */
    public static Account m19058a(AbstractC2879p pVar) {
        if (pVar != null) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return pVar.mo18836a();
            } catch (RemoteException unused) {
                Log.w("AccountAccessor", "Remote account accessor probably died");
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2879p
    /* renamed from: a */
    public final Account mo18836a() {
        throw new NoSuchMethodError();
    }

    public boolean equals(Object obj) {
        throw new NoSuchMethodError();
    }
}
