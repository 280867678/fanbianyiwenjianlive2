package com.google.android.gms.common.api;

import android.text.TextUtils;
import b.b.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.z2;
import com.google.android.gms.common.internal.a0;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class AvailabilityException extends Exception {
    private final a<z2<?>, ConnectionResult> zaay;

    public AvailabilityException(a<z2<?>, ConnectionResult> aVar) {
        this.zaay = aVar;
    }

    public ConnectionResult getConnectionResult(h<? extends a.d> hVar) {
        z2<? extends a.d> i = hVar.i();
        a0.a(this.zaay.get(i) != null, "The given API was not part of the availability request.");
        return this.zaay.get(i);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (z2<?> z2Var : this.zaay.keySet()) {
            ConnectionResult connectionResult = this.zaay.get(z2Var);
            if (connectionResult.b0()) {
                z = false;
            }
            String a2 = z2Var.a();
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(a2).length() + 2 + String.valueOf(valueOf).length());
            sb.append(a2);
            sb.append(": ");
            sb.append(valueOf);
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        if (z) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }

    public final b.b.a<z2<?>, ConnectionResult> zaj() {
        return this.zaay;
    }
}
