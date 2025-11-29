package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
public interface e1 {
    <A extends a.b, T extends d.a<? extends p, A>> T a(T t);

    void a();

    void a(Bundle bundle);

    void a(ConnectionResult connectionResult, a<?> aVar, boolean z);

    <A extends a.b, R extends p, T extends d.a<R, A>> T b(T t);

    void connect();

    boolean disconnect();

    void g(int i);
}
