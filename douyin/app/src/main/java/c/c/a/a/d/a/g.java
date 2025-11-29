package c.c.a.a.d.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public final class g extends a implements e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // c.c.a.a.d.a.e
    public final String a() throws RemoteException {
        Parcel a2 = a(1, v());
        String readString = a2.readString();
        a2.recycle();
        return readString;
    }

    @Override // c.c.a.a.d.a.e
    public final boolean b(boolean z) throws RemoteException {
        Parcel v = v();
        c.a(v, true);
        Parcel a2 = a(2, v);
        boolean a3 = c.a(a2);
        a2.recycle();
        return a3;
    }

    @Override // c.c.a.a.d.a.e
    public final boolean c() throws RemoteException {
        Parcel a2 = a(6, v());
        boolean a3 = c.a(a2);
        a2.recycle();
        return a3;
    }
}
