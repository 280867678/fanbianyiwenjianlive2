package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.p;
import java.util.Set;

@WorkerThread
/* loaded from: classes.dex */
public interface i2 {
    void a(p pVar, Set<Scope> set);

    void b(ConnectionResult connectionResult);
}
