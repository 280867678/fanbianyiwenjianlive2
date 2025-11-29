package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import c.c.a.a.d.b.b;
import com.google.android.gms.dynamic.d;

/* loaded from: classes.dex */
public interface c extends IInterface {
    int a() throws RemoteException;

    void a(Intent intent) throws RemoteException;

    void a(d dVar) throws RemoteException;

    void b(d dVar) throws RemoteException;

    void c(boolean z) throws RemoteException;

    void d(boolean z) throws RemoteException;

    void e(boolean z) throws RemoteException;

    void f(boolean z) throws RemoteException;

    d g() throws RemoteException;

    Bundle getArguments() throws RemoteException;

    String getTag() throws RemoteException;

    c h() throws RemoteException;

    d i() throws RemoteException;

    boolean isVisible() throws RemoteException;

    c j() throws RemoteException;

    d k() throws RemoteException;

    boolean l() throws RemoteException;

    boolean m() throws RemoteException;

    boolean n() throws RemoteException;

    boolean o() throws RemoteException;

    boolean p() throws RemoteException;

    boolean q() throws RemoteException;

    boolean r() throws RemoteException;

    boolean s() throws RemoteException;

    void startActivityForResult(Intent intent, int i) throws RemoteException;

    int t() throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class a extends b implements c {
        public a() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        public static c a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IFragmentWrapper");
            if (queryLocalInterface instanceof c) {
                return (c) queryLocalInterface;
            }
            return new C0226a(iBinder);
        }

        /* renamed from: com.google.android.gms.dynamic.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0226a extends c.c.a.a.d.b.a implements c {
            C0226a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.dynamic.IFragmentWrapper");
            }

            @Override // com.google.android.gms.dynamic.c
            public final int a() throws RemoteException {
                Parcel a2 = a(4, zza());
                int readInt = a2.readInt();
                a2.recycle();
                return readInt;
            }

            @Override // com.google.android.gms.dynamic.c
            public final void b(d dVar) throws RemoteException {
                Parcel zza = zza();
                c.c.a.a.d.b.c.a(zza, dVar);
                b(20, zza);
            }

            @Override // com.google.android.gms.dynamic.c
            public final void c(boolean z) throws RemoteException {
                Parcel zza = zza();
                c.c.a.a.d.b.c.a(zza, z);
                b(21, zza);
            }

            @Override // com.google.android.gms.dynamic.c
            public final void d(boolean z) throws RemoteException {
                Parcel zza = zza();
                c.c.a.a.d.b.c.a(zza, z);
                b(24, zza);
            }

            @Override // com.google.android.gms.dynamic.c
            public final void e(boolean z) throws RemoteException {
                Parcel zza = zza();
                c.c.a.a.d.b.c.a(zza, z);
                b(22, zza);
            }

            @Override // com.google.android.gms.dynamic.c
            public final void f(boolean z) throws RemoteException {
                Parcel zza = zza();
                c.c.a.a.d.b.c.a(zza, z);
                b(23, zza);
            }

            @Override // com.google.android.gms.dynamic.c
            public final d g() throws RemoteException {
                Parcel a2 = a(6, zza());
                d a3 = d.a.a(a2.readStrongBinder());
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final Bundle getArguments() throws RemoteException {
                Parcel a2 = a(3, zza());
                Bundle bundle = (Bundle) c.c.a.a.d.b.c.a(a2, Bundle.CREATOR);
                a2.recycle();
                return bundle;
            }

            @Override // com.google.android.gms.dynamic.c
            public final String getTag() throws RemoteException {
                Parcel a2 = a(8, zza());
                String readString = a2.readString();
                a2.recycle();
                return readString;
            }

            @Override // com.google.android.gms.dynamic.c
            public final c h() throws RemoteException {
                Parcel a2 = a(9, zza());
                c a3 = a.a(a2.readStrongBinder());
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final d i() throws RemoteException {
                Parcel a2 = a(2, zza());
                d a3 = d.a.a(a2.readStrongBinder());
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final boolean isVisible() throws RemoteException {
                Parcel a2 = a(19, zza());
                boolean a3 = c.c.a.a.d.b.c.a(a2);
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final c j() throws RemoteException {
                Parcel a2 = a(5, zza());
                c a3 = a.a(a2.readStrongBinder());
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final d k() throws RemoteException {
                Parcel a2 = a(12, zza());
                d a3 = d.a.a(a2.readStrongBinder());
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final boolean l() throws RemoteException {
                Parcel a2 = a(15, zza());
                boolean a3 = c.c.a.a.d.b.c.a(a2);
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final boolean m() throws RemoteException {
                Parcel a2 = a(11, zza());
                boolean a3 = c.c.a.a.d.b.c.a(a2);
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final boolean n() throws RemoteException {
                Parcel a2 = a(14, zza());
                boolean a3 = c.c.a.a.d.b.c.a(a2);
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final boolean o() throws RemoteException {
                Parcel a2 = a(7, zza());
                boolean a3 = c.c.a.a.d.b.c.a(a2);
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final boolean p() throws RemoteException {
                Parcel a2 = a(16, zza());
                boolean a3 = c.c.a.a.d.b.c.a(a2);
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final boolean q() throws RemoteException {
                Parcel a2 = a(17, zza());
                boolean a3 = c.c.a.a.d.b.c.a(a2);
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final boolean r() throws RemoteException {
                Parcel a2 = a(18, zza());
                boolean a3 = c.c.a.a.d.b.c.a(a2);
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final boolean s() throws RemoteException {
                Parcel a2 = a(13, zza());
                boolean a3 = c.c.a.a.d.b.c.a(a2);
                a2.recycle();
                return a3;
            }

            @Override // com.google.android.gms.dynamic.c
            public final void startActivityForResult(Intent intent, int i) throws RemoteException {
                Parcel zza = zza();
                c.c.a.a.d.b.c.a(zza, intent);
                zza.writeInt(i);
                b(26, zza);
            }

            @Override // com.google.android.gms.dynamic.c
            public final int t() throws RemoteException {
                Parcel a2 = a(10, zza());
                int readInt = a2.readInt();
                a2.recycle();
                return readInt;
            }

            @Override // com.google.android.gms.dynamic.c
            public final void a(Intent intent) throws RemoteException {
                Parcel zza = zza();
                c.c.a.a.d.b.c.a(zza, intent);
                b(25, zza);
            }

            @Override // com.google.android.gms.dynamic.c
            public final void a(d dVar) throws RemoteException {
                Parcel zza = zza();
                c.c.a.a.d.b.c.a(zza, dVar);
                b(27, zza);
            }
        }

        @Override // c.c.a.a.d.b.b
        protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 2:
                    d i3 = i();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, i3);
                    return true;
                case 3:
                    Bundle arguments = getArguments();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.b(parcel2, arguments);
                    return true;
                case 4:
                    int a2 = a();
                    parcel2.writeNoException();
                    parcel2.writeInt(a2);
                    return true;
                case 5:
                    c j = j();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, j);
                    return true;
                case 6:
                    d g = g();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, g);
                    return true;
                case 7:
                    boolean o = o();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, o);
                    return true;
                case 8:
                    String tag = getTag();
                    parcel2.writeNoException();
                    parcel2.writeString(tag);
                    return true;
                case 9:
                    c h = h();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, h);
                    return true;
                case 10:
                    int t = t();
                    parcel2.writeNoException();
                    parcel2.writeInt(t);
                    return true;
                case 11:
                    boolean m = m();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, m);
                    return true;
                case 12:
                    d k = k();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, k);
                    return true;
                case 13:
                    boolean s = s();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, s);
                    return true;
                case 14:
                    boolean n = n();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, n);
                    return true;
                case 15:
                    boolean l = l();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, l);
                    return true;
                case 16:
                    boolean p = p();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, p);
                    return true;
                case 17:
                    boolean q = q();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, q);
                    return true;
                case 18:
                    boolean r = r();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, r);
                    return true;
                case 19:
                    boolean isVisible = isVisible();
                    parcel2.writeNoException();
                    c.c.a.a.d.b.c.a(parcel2, isVisible);
                    return true;
                case 20:
                    b(d.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 21:
                    c(c.c.a.a.d.b.c.a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    e(c.c.a.a.d.b.c.a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 23:
                    f(c.c.a.a.d.b.c.a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 24:
                    d(c.c.a.a.d.b.c.a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    a((Intent) c.c.a.a.d.b.c.a(parcel, Intent.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    startActivityForResult((Intent) c.c.a.a.d.b.c.a(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 27:
                    a(d.a.a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }
}
