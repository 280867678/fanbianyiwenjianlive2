package com.google.android.gms.internal.p216a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.a.g */
/* loaded from: classes.dex */
public final class C3392g extends C3386a implements AbstractC3390e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3392g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.p216a.AbstractC3390e
    /* renamed from: a */
    public final String mo20854a() throws RemoteException {
        Parcel a = m20859a(1, m20858l_());
        String readString = a.readString();
        a.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.p216a.AbstractC3390e
    /* renamed from: a */
    public final boolean mo20853a(boolean z) throws RemoteException {
        Parcel l_ = m20858l_();
        C3388c.m20856a(l_, true);
        Parcel a = m20859a(2, l_);
        boolean a2 = C3388c.m20857a(a);
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.internal.p216a.AbstractC3390e
    /* renamed from: b */
    public final boolean mo20852b() throws RemoteException {
        Parcel a = m20859a(6, m20858l_());
        boolean a2 = C3388c.m20857a(a);
        a.recycle();
        return a2;
    }
}
