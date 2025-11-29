package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2695g;
import com.google.android.gms.common.util.C2972v;

/* renamed from: com.google.android.gms.common.api.internal.ba */
/* loaded from: classes.dex */
public abstract class AbstractC2615ba {

    /* renamed from: a */
    private final int f19002a;

    public AbstractC2615ba(int i) {
        this.f19002a = i;
    }

    /* renamed from: a */
    public abstract void mo19606a(@NonNull Status status);

    /* renamed from: a */
    public abstract void mo19605a(@NonNull C2589ab abVar, boolean z);

    /* renamed from: a */
    public abstract void mo19607a(C2695g.C2696a<?> aVar) throws DeadObjectException;

    /* renamed from: a */
    public abstract void mo19604a(@NonNull RuntimeException runtimeException);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Status m19668b(RemoteException remoteException) {
        StringBuilder sb = new StringBuilder();
        if (C2972v.m18406d() && (remoteException instanceof TransactionTooLargeException)) {
            sb.append("TransactionTooLargeException: ");
        }
        sb.append(remoteException.getLocalizedMessage());
        return new Status(8, sb.toString());
    }
}
