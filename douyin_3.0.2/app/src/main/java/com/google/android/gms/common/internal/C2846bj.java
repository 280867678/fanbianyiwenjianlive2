package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.zzk;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.internal.p197b.C3030a;
import com.google.android.gms.internal.p197b.C3032c;

/* renamed from: com.google.android.gms.common.internal.bj */
/* loaded from: classes.dex */
public final class C2846bj extends C3030a implements AbstractC2844bh {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C2846bj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.AbstractC2844bh
    /* renamed from: a */
    public final boolean mo19003a(zzk zzkVar, AbstractC2989d dVar) throws RemoteException {
        Parcel s = m18263s();
        C3032c.m18258a(s, zzkVar);
        C3032c.m18260a(s, dVar);
        Parcel a = m18266a(5, s);
        boolean a2 = C3032c.m18261a(a);
        a.recycle();
        return a2;
    }
}
