package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

@WorkerThread
/* loaded from: classes6.dex */
public interface zacn {
    void zaa(ConnectionResult connectionResult);

    void zab(@Nullable IAccountAccessor iAccountAccessor, @Nullable Set<Scope> set);
}
