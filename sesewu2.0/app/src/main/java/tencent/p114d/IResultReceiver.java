package tencent.p114d;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.Objects;
import tencent.p114d.ResultReceiver;

/* renamed from: tencent.d.a */
/* loaded from: classes.dex */
public interface IResultReceiver extends IInterface {

    /* compiled from: IResultReceiver.java */
    /* renamed from: tencent.d.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC1461a extends Binder implements IResultReceiver {

        /* renamed from: a */
        public static final /* synthetic */ int f7138a = 0;

        /* compiled from: IResultReceiver.java */
        /* renamed from: tencent.d.a$a$a */
        /* loaded from: classes.dex */
        public static class C1462a implements IResultReceiver {

            /* renamed from: a */
            public IBinder f7139a;

            public C1462a(IBinder iBinder) {
                this.f7139a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7139a;
            }
        }

        public AbstractBinderC1461a() {
            attachInterface(this, "android.support.v4.os.IResultReceiver");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("android.support.v4.os.IResultReceiver");
                int readInt = parcel.readInt();
                Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
                ResultReceiver.BinderC1464b bVar = (ResultReceiver.BinderC1464b) this;
                Objects.requireNonNull(ResultReceiver.this);
                ResultReceiver.this.mo9303a(readInt, bundle);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("android.support.v4.os.IResultReceiver");
                return true;
            }
        }
    }
}
