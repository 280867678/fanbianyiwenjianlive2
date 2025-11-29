package android.support.p004v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: android.support.v4.media.session.b */
/* loaded from: classes.dex */
public interface AbstractC0031b extends IInterface {

    /* renamed from: android.support.v4.media.session.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0032a extends Binder implements AbstractC0031b {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: android.support.v4.media.session.b$a$a */
        /* loaded from: classes.dex */
        public static class C0033a implements AbstractC0031b {

            /* renamed from: a */
            public static AbstractC0031b f72a;

            /* renamed from: b */
            private IBinder f73b;

            C0033a(IBinder iBinder) {
                this.f73b = iBinder;
            }

            @Override // android.support.p004v4.media.session.AbstractC0031b
            /* renamed from: a */
            public void mo26512a(AbstractC0029a abstractC0029a) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    obtain.writeStrongBinder(abstractC0029a != null ? abstractC0029a.asBinder() : null);
                    if (this.f73b.transact(3, obtain, obtain2, 0) || AbstractBinderC0032a.m26513d() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC0032a.m26513d().mo26512a(abstractC0029a);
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
        public static AbstractC0031b m26514c(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC0031b)) ? new C0033a(iBinder) : (AbstractC0031b) queryLocalInterface;
        }

        /* renamed from: d */
        public static AbstractC0031b m26513d() {
            return C0033a.f72a;
        }
    }

    /* renamed from: a */
    void mo26512a(AbstractC0029a abstractC0029a);
}
