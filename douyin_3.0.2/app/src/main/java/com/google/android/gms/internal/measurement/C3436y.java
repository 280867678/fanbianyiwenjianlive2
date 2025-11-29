package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C3418mi;
import com.google.android.gms.measurement.internal.AbstractC3654gg;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.y */
/* loaded from: classes.dex */
public final class C3436y extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ AbstractC3654gg f20521c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f20522d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3436y(C3418mi miVar, AbstractC3654gg ggVar) {
        super(miVar);
        this.f20522d = miVar;
        this.f20521c = ggVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        List list;
        Pair pair;
        AbstractC3381kz kzVar;
        List list2;
        String str;
        List list3;
        List list4;
        int i = 0;
        while (true) {
            list = this.f20522d.f20473f;
            if (i >= list.size()) {
                pair = null;
                break;
            }
            AbstractC3654gg ggVar = this.f20521c;
            list3 = this.f20522d.f20473f;
            if (ggVar.equals(((Pair) list3.get(i)).first)) {
                list4 = this.f20522d.f20473f;
                pair = (Pair) list4.get(i);
                break;
            }
            i++;
        }
        if (pair == null) {
            str = this.f20522d.f20470c;
            Log.w(str, "OnEventListener had not been registered.");
            return;
        }
        kzVar = this.f20522d.f20477r;
        kzVar.unregisterOnMeasurementEventListener((AbstractC3414me) pair.second);
        list2 = this.f20522d.f20473f;
        list2.remove(pair);
    }
}
