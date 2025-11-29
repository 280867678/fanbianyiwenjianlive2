package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.TransactionTooLargeException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.util.v;

/* loaded from: classes.dex */
public abstract class a1 {

    /* renamed from: a  reason: collision with root package name */
    private final int f5778a;

    public a1(int i) {
        this.f5778a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status a(RemoteException remoteException) {
        StringBuilder sb = new StringBuilder();
        if (v.d() && (remoteException instanceof TransactionTooLargeException)) {
            sb.append("TransactionTooLargeException: ");
        }
        sb.append(remoteException.getLocalizedMessage());
        return new Status(8, sb.toString());
    }

    public abstract void a(@NonNull Status status);

    public abstract void a(@NonNull b0 b0Var, boolean z);

    public abstract void a(g.a<?> aVar) throws DeadObjectException;

    public abstract void a(@NonNull RuntimeException runtimeException);
}
