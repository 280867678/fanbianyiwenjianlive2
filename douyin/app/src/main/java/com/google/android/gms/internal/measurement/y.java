package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.measurement.internal.g6;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class y extends ic.a {
    private final /* synthetic */ g6 s0;
    private final /* synthetic */ ic t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ic icVar, g6 g6Var) {
        super(icVar);
        this.t0 = icVar;
        this.s0 = g6Var;
    }

    @Override // com.google.android.gms.internal.measurement.ic.a
    final void a() throws RemoteException {
        List list;
        Pair pair;
        za zaVar;
        List list2;
        String str;
        List list3;
        List list4;
        int i = 0;
        while (true) {
            list = this.t0.e;
            if (i >= list.size()) {
                pair = null;
                break;
            }
            g6 g6Var = this.s0;
            list3 = this.t0.e;
            if (g6Var.equals(((Pair) list3.get(i)).first)) {
                list4 = this.t0.e;
                pair = (Pair) list4.get(i);
                break;
            }
            i++;
        }
        if (pair == null) {
            str = this.t0.f6240a;
            Log.w(str, "OnEventListener had not been registered.");
            return;
        }
        zaVar = this.t0.i;
        zaVar.unregisterOnMeasurementEventListener((ec) pair.second);
        list2 = this.t0.e;
        list2.remove(pair);
    }
}
