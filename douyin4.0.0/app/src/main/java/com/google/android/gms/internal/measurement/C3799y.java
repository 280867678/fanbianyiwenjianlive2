package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C3781mi;
import com.google.android.gms.measurement.internal.AbstractC4017gg;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.y */
/* loaded from: classes.dex */
public final class C3799y extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ AbstractC4017gg f22547c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22548d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3799y(C3781mi miVar, AbstractC4017gg ggVar) {
        super(miVar);
        this.f22548d = miVar;
        this.f22547c = ggVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        List list;
        Pair pair;
        AbstractC3744kz kzVar;
        List list2;
        String str;
        List list3;
        List list4;
        int i = 0;
        while (true) {
            list = this.f22548d.f22499f;
            if (i >= list.size()) {
                pair = null;
                break;
            }
            AbstractC4017gg ggVar = this.f22547c;
            list3 = this.f22548d.f22499f;
            if (ggVar.equals(((Pair) list3.get(i)).first)) {
                list4 = this.f22548d.f22499f;
                pair = (Pair) list4.get(i);
                break;
            }
            i++;
        }
        if (pair == null) {
            str = this.f22548d.f22496c;
            Log.w(str, "OnEventListener had not been registered.");
            return;
        }
        kzVar = this.f22548d.f22503r;
        kzVar.unregisterOnMeasurementEventListener((AbstractC3777me) pair.second);
        list2 = this.f22548d.f22499f;
        list2.remove(pair);
    }
}
