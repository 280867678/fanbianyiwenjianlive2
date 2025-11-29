package tencent.p211g1;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: tencent.g1.e */
/* loaded from: classes.dex */
public interface IMultiInstanceInvalidationCallback extends IInterface {

    /* compiled from: IMultiInstanceInvalidationCallback.java */
    /* renamed from: tencent.g1.e$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2076a extends Binder implements IMultiInstanceInvalidationCallback {

        /* renamed from: a */
        public static final /* synthetic */ int f9514a = 0;

        /* compiled from: IMultiInstanceInvalidationCallback.java */
        /* renamed from: tencent.g1.e$a$a */
        /* loaded from: classes.dex */
        public static class C2077a implements IMultiInstanceInvalidationCallback {

            /* renamed from: a */
            public IBinder f9515a;

            public C2077a(IBinder iBinder) {
                this.f9515a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f9515a;
            }

            @Override // tencent.p211g1.IMultiInstanceInvalidationCallback
            /* renamed from: o */
            public void mo8516o(String[] strArr) {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationCallback");
                    obtain.writeStringArray(strArr);
                    if (!this.f9515a.transact(1, obtain, null, 1)) {
                        int i = AbstractBinderC2076a.f9514a;
                    }
                } finally {
                    obtain.recycle();
                }
            }
        }

        /* renamed from: A */
        public static IMultiInstanceInvalidationCallback m8517A(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IMultiInstanceInvalidationCallback)) {
                return new C2077a(iBinder);
            }
            return (IMultiInstanceInvalidationCallback) queryLocalInterface;
        }
    }

    /* renamed from: o */
    void mo8516o(String[] strArr);
}
