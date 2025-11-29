package com.google.android.gms.internal.p196a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.a.g */
/* loaded from: classes.dex */
public final class C3029g extends C3023a implements AbstractC3027e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3029g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.p196a.AbstractC3027e
    /* renamed from: a */
    public final String mo18269a() throws RemoteException {
        Parcel a = m18274a(1, m18273m_());
        String readString = a.readString();
        a.recycle();
        return readString;
    }

    @Override // com.google.android.gms.internal.p196a.AbstractC3027e
    /* renamed from: a */
    public final boolean mo18268a(boolean z) throws RemoteException {
        Parcel m_ = m18273m_();
        C3025c.m18271a(m_, true);
        Parcel a = m18274a(2, m_);
        boolean a2 = C3025c.m18272a(a);
        a.recycle();
        return a2;
    }

    @Override // com.google.android.gms.internal.p196a.AbstractC3027e
    /* renamed from: b */
    public final boolean mo18267b() throws RemoteException {
        Parcel a = m18274a(6, m18273m_());
        boolean a2 = C3025c.m18272a(a);
        a.recycle();
        return a2;
    }
}
