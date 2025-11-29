package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3058g;
import com.google.android.gms.common.util.C3335v;

/* renamed from: com.google.android.gms.common.api.internal.ba */
/* loaded from: classes.dex */
public abstract class AbstractC2978ba {

    /* renamed from: a */
    private final int f21028a;

    public AbstractC2978ba(int i) {
        this.f21028a = i;
    }

    /* renamed from: a */
    public abstract void mo22191a(@NonNull Status status);

    /* renamed from: a */
    public abstract void mo22190a(@NonNull C2952ab abVar, boolean z);

    /* renamed from: a */
    public abstract void mo22192a(C3058g.C3059a<?> aVar) throws DeadObjectException;

    /* renamed from: a */
    public abstract void mo22189a(@NonNull RuntimeException runtimeException);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Status m22253b(RemoteException remoteException) {
        StringBuilder sb = new StringBuilder();
        if (C3335v.m20991d() && (remoteException instanceof TransactionTooLargeException)) {
            sb.append("TransactionTooLargeException: ");
        }
        sb.append(remoteException.getLocalizedMessage());
        return new Status(8, sb.toString());
    }
}
