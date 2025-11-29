package android.support.p004v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: android.support.v4.media.session.b */
/* loaded from: classes.dex */
public interface AbstractC0022b extends IInterface {

    /* renamed from: android.support.v4.media.session.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0023a extends Binder implements AbstractC0022b {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: android.support.v4.media.session.b$a$a */
        /* loaded from: classes.dex */
        public static class C0024a implements AbstractC0022b {

            /* renamed from: a */
            public static AbstractC0022b f72a;

            /* renamed from: b */
            private IBinder f73b;

            C0024a(IBinder iBinder) {
                this.f73b = iBinder;
            }

            @Override // android.support.p004v4.media.session.AbstractC0022b
            /* renamed from: a */
            public void mo111a(AbstractC0020a abstractC0020a) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    obtain.writeStrongBinder(abstractC0020a != null ? abstractC0020a.asBinder() : null);
                    if (this.f73b.transact(3, obtain, obtain2, 0) || AbstractBinderC0023a.m71d() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC0023a.m71d().mo111a(abstractC0020a);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f73b;
            }
        }

        /* renamed from: c */
        public static AbstractC0022b m70c(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC0022b)) ? new C0024a(iBinder) : (AbstractC0022b) queryLocalInterface;
        }

        /* renamed from: d */
        public static AbstractC0022b m71d() {
            return C0024a.f72a;
        }
    }

    /* renamed from: a */
    void mo111a(AbstractC0020a abstractC0020a);
}
