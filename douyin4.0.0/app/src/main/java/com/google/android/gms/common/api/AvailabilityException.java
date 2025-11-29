package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.internal.C3031cz;
import com.google.android.gms.common.internal.C3156aa;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class AvailabilityException extends Exception {
    private final ArrayMap<C3031cz<?>, ConnectionResult> zaay;

    public AvailabilityException(ArrayMap<C3031cz<?>, ConnectionResult> aVar) {
        this.zaay = aVar;
    }

    public ConnectionResult getConnectionResult(C2941h<? extends C2917a.AbstractC2921d> hVar) {
        C3031cz<? extends C2917a.AbstractC2921d> d = hVar.m22388d();
        C3156aa.m21626b(this.zaay.get(d) != null, "The given API was not part of the availability request.");
        return this.zaay.get(d);
    }

    public final ArrayMap<C3031cz<?>, ConnectionResult> zaj() {
        return this.zaay;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (C3031cz<?> czVar : this.zaay.keySet()) {
            ConnectionResult connectionResult = this.zaay.get(czVar);
            if (connectionResult.m22484b()) {
                z = false;
            }
            String a = czVar.m22185a();
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(a).length() + 2 + String.valueOf(valueOf).length());
            sb.append(a);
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
}
