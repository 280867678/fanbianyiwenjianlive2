package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzag;
import com.google.android.gms.measurement.internal.zzhc;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzbk extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ zzhc f20270e;

    /* renamed from: f */
    public final /* synthetic */ zzag f20271f;

    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    public final void mo24570a() throws RemoteException {
        List list;
        Pair pair;
        zzv zzvVar;
        List list2;
        String str;
        List list3;
        List list4;
        int i = 0;
        while (true) {
            list = this.f20271f.f20184h;
            if (i >= list.size()) {
                pair = null;
                break;
            }
            zzhc zzhcVar = this.f20270e;
            list3 = this.f20271f.f20184h;
            if (zzhcVar.equals(((Pair) list3.get(i)).first)) {
                list4 = this.f20271f.f20184h;
                pair = (Pair) list4.get(i);
                break;
            }
            i++;
        }
        if (pair == null) {
            str = this.f20271f.f20180d;
            Log.w(str, "OnEventListener had not been registered.");
            return;
        }
        zzvVar = this.f20271f.f20188l;
        zzvVar.unregisterOnMeasurementEventListener((zzab) pair.second);
        list2 = this.f20271f.f20184h;
        list2.remove(pair);
    }
}
