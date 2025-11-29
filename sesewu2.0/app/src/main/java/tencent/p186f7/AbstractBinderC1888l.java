package tencent.p186f7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import java.util.Objects;
import tencent.p434n7.BinderC3412b;
import tencent.p434n7.C3413c;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.l */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1888l extends BinderC3412b implements AbstractC1879g {
    public AbstractBinderC1888l() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // tencent.p434n7.BinderC3412b
    /* renamed from: A */
    public final boolean mo6824A(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            ((BinderC1897u) this).m8657B(parcel.readInt(), parcel.readStrongBinder(), (Bundle) C3413c.m6823a(parcel, Bundle.CREATOR));
        } else if (i == 2) {
            parcel.readInt();
            Bundle bundle = (Bundle) C3413c.m6823a(parcel, Bundle.CREATOR);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else if (i != 3) {
            return false;
        } else {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            C1901y yVar = (C1901y) C3413c.m6823a(parcel, C1901y.CREATOR);
            BinderC1897u uVar = (BinderC1897u) this;
            C5817h0.m2430p(uVar.f9028a, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            Objects.requireNonNull(yVar, "null reference");
            uVar.m8657B(readInt, readStrongBinder, yVar.f9035a);
        }
        parcel2.writeNoException();
        return true;
    }
}
