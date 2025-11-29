package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.zzk;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.internal.p217b.C3393a;
import com.google.android.gms.internal.p217b.C3395c;

/* renamed from: com.google.android.gms.common.internal.bj */
/* loaded from: classes.dex */
public final class C3209bj extends C3393a implements AbstractC3207bh {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3209bj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.AbstractC3207bh
    /* renamed from: a */
    public final boolean mo21588a(zzk zzkVar, AbstractC3352d dVar) throws RemoteException {
        Parcel s = m20848s();
        C3395c.m20843a(s, zzkVar);
        C3395c.m20845a(s, dVar);
        Parcel a = m20851a(5, s);
        boolean a2 = C3395c.m20846a(a);
        a.recycle();
        return a2;
    }
}
