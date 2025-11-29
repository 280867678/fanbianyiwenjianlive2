package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.internal.p197b.BinderC3031b;
import com.google.android.gms.internal.p197b.C3030a;
import com.google.android.gms.internal.p197b.C3032c;

/* renamed from: com.google.android.gms.dynamic.c */
/* loaded from: classes.dex */
public interface AbstractC2986c extends IInterface {

    /* renamed from: com.google.android.gms.dynamic.c$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC2987a extends BinderC3031b implements AbstractC2986c {
        public AbstractBinderC2987a() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        /* renamed from: com.google.android.gms.dynamic.c$a$a */
        /* loaded from: classes.dex */
        public static class C2988a extends C3030a implements AbstractC2986c {
            C2988a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.dynamic.IFragmentWrapper");
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: a */
            public final AbstractC2989d mo18336a() throws RemoteException {
                Parcel a = m18266a(2, m18263s());
                AbstractC2989d a2 = AbstractC2989d.AbstractBinderC2990a.m18350a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: b */
            public final Bundle mo18330b() throws RemoteException {
                Parcel a = m18266a(3, m18263s());
                Bundle bundle = (Bundle) C3032c.m18259a(a, Bundle.CREATOR);
                a.recycle();
                return bundle;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: c */
            public final int mo18327c() throws RemoteException {
                Parcel a = m18266a(4, m18263s());
                int readInt = a.readInt();
                a.recycle();
                return readInt;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: d */
            public final AbstractC2986c mo18325d() throws RemoteException {
                Parcel a = m18266a(5, m18263s());
                AbstractC2986c a2 = AbstractBinderC2987a.m18351a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: e */
            public final AbstractC2989d mo18323e() throws RemoteException {
                Parcel a = m18266a(6, m18263s());
                AbstractC2989d a2 = AbstractC2989d.AbstractBinderC2990a.m18350a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: f */
            public final boolean mo18322f() throws RemoteException {
                Parcel a = m18266a(7, m18263s());
                boolean a2 = C3032c.m18261a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: g */
            public final String mo18321g() throws RemoteException {
                Parcel a = m18266a(8, m18263s());
                String readString = a.readString();
                a.recycle();
                return readString;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: h */
            public final AbstractC2986c mo18320h() throws RemoteException {
                Parcel a = m18266a(9, m18263s());
                AbstractC2986c a2 = AbstractBinderC2987a.m18351a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: i */
            public final int mo18319i() throws RemoteException {
                Parcel a = m18266a(10, m18263s());
                int readInt = a.readInt();
                a.recycle();
                return readInt;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: j */
            public final boolean mo18318j() throws RemoteException {
                Parcel a = m18266a(11, m18263s());
                boolean a2 = C3032c.m18261a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: k */
            public final AbstractC2989d mo18317k() throws RemoteException {
                Parcel a = m18266a(12, m18263s());
                AbstractC2989d a2 = AbstractC2989d.AbstractBinderC2990a.m18350a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: l */
            public final boolean mo18316l() throws RemoteException {
                Parcel a = m18266a(13, m18263s());
                boolean a2 = C3032c.m18261a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: m */
            public final boolean mo18315m() throws RemoteException {
                Parcel a = m18266a(14, m18263s());
                boolean a2 = C3032c.m18261a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: n */
            public final boolean mo18314n() throws RemoteException {
                Parcel a = m18266a(15, m18263s());
                boolean a2 = C3032c.m18261a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: o */
            public final boolean mo18313o() throws RemoteException {
                Parcel a = m18266a(16, m18263s());
                boolean a2 = C3032c.m18261a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: p */
            public final boolean mo18312p() throws RemoteException {
                Parcel a = m18266a(17, m18263s());
                boolean a2 = C3032c.m18261a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: q */
            public final boolean mo18311q() throws RemoteException {
                Parcel a = m18266a(18, m18263s());
                boolean a2 = C3032c.m18261a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: r */
            public final boolean mo18310r() throws RemoteException {
                Parcel a = m18266a(19, m18263s());
                boolean a2 = C3032c.m18261a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: a */
            public final void mo18332a(AbstractC2989d dVar) throws RemoteException {
                Parcel s = m18263s();
                C3032c.m18260a(s, dVar);
                m18265b(20, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: a */
            public final void mo18331a(boolean z) throws RemoteException {
                Parcel s = m18263s();
                C3032c.m18257a(s, z);
                m18265b(21, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: b */
            public final void mo18328b(boolean z) throws RemoteException {
                Parcel s = m18263s();
                C3032c.m18257a(s, z);
                m18265b(22, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: c */
            public final void mo18326c(boolean z) throws RemoteException {
                Parcel s = m18263s();
                C3032c.m18257a(s, z);
                m18265b(23, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: d */
            public final void mo18324d(boolean z) throws RemoteException {
                Parcel s = m18263s();
                C3032c.m18257a(s, z);
                m18265b(24, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: a */
            public final void mo18335a(Intent intent) throws RemoteException {
                Parcel s = m18263s();
                C3032c.m18258a(s, intent);
                m18265b(25, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: a */
            public final void mo18334a(Intent intent, int i) throws RemoteException {
                Parcel s = m18263s();
                C3032c.m18258a(s, intent);
                s.writeInt(i);
                m18265b(26, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC2986c
            /* renamed from: b */
            public final void mo18329b(AbstractC2989d dVar) throws RemoteException {
                Parcel s = m18263s();
                C3032c.m18260a(s, dVar);
                m18265b(27, s);
            }
        }

        /* renamed from: a */
        public static AbstractC2986c m18351a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IFragmentWrapper");
            if (queryLocalInterface instanceof AbstractC2986c) {
                return (AbstractC2986c) queryLocalInterface;
            }
            return new C2988a(iBinder);
        }

        @Override // com.google.android.gms.internal.p197b.BinderC3031b
        /* renamed from: a */
        protected final boolean mo18262a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 2:
                    AbstractC2989d a = mo18336a();
                    parcel2.writeNoException();
                    C3032c.m18260a(parcel2, a);
                    return true;
                case 3:
                    Bundle b = mo18330b();
                    parcel2.writeNoException();
                    C3032c.m18256b(parcel2, b);
                    return true;
                case 4:
                    int c = mo18327c();
                    parcel2.writeNoException();
                    parcel2.writeInt(c);
                    return true;
                case 5:
                    AbstractC2986c d = mo18325d();
                    parcel2.writeNoException();
                    C3032c.m18260a(parcel2, d);
                    return true;
                case 6:
                    AbstractC2989d e = mo18323e();
                    parcel2.writeNoException();
                    C3032c.m18260a(parcel2, e);
                    return true;
                case 7:
                    boolean f = mo18322f();
                    parcel2.writeNoException();
                    C3032c.m18257a(parcel2, f);
                    return true;
                case 8:
                    String g = mo18321g();
                    parcel2.writeNoException();
                    parcel2.writeString(g);
                    return true;
                case 9:
                    AbstractC2986c h = mo18320h();
                    parcel2.writeNoException();
                    C3032c.m18260a(parcel2, h);
                    return true;
                case 10:
                    int i3 = mo18319i();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                case 11:
                    boolean j = mo18318j();
                    parcel2.writeNoException();
                    C3032c.m18257a(parcel2, j);
                    return true;
                case 12:
                    AbstractC2989d k = mo18317k();
                    parcel2.writeNoException();
                    C3032c.m18260a(parcel2, k);
                    return true;
                case 13:
                    boolean l = mo18316l();
                    parcel2.writeNoException();
                    C3032c.m18257a(parcel2, l);
                    return true;
                case 14:
                    boolean m = mo18315m();
                    parcel2.writeNoException();
                    C3032c.m18257a(parcel2, m);
                    return true;
                case 15:
                    boolean n = mo18314n();
                    parcel2.writeNoException();
                    C3032c.m18257a(parcel2, n);
                    return true;
                case 16:
                    boolean o = mo18313o();
                    parcel2.writeNoException();
                    C3032c.m18257a(parcel2, o);
                    return true;
                case 17:
                    boolean p = mo18312p();
                    parcel2.writeNoException();
                    C3032c.m18257a(parcel2, p);
                    return true;
                case 18:
                    boolean q = mo18311q();
                    parcel2.writeNoException();
                    C3032c.m18257a(parcel2, q);
                    return true;
                case 19:
                    boolean r = mo18310r();
                    parcel2.writeNoException();
                    C3032c.m18257a(parcel2, r);
                    return true;
                case 20:
                    mo18332a(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 21:
                    mo18331a(C3032c.m18261a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    mo18328b(C3032c.m18261a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 23:
                    mo18326c(C3032c.m18261a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 24:
                    mo18324d(C3032c.m18261a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    mo18335a((Intent) C3032c.m18259a(parcel, Intent.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    mo18334a((Intent) C3032c.m18259a(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 27:
                    mo18329b(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }

    /* renamed from: a */
    AbstractC2989d mo18336a() throws RemoteException;

    /* renamed from: a */
    void mo18335a(Intent intent) throws RemoteException;

    /* renamed from: a */
    void mo18334a(Intent intent, int i) throws RemoteException;

    /* renamed from: a */
    void mo18332a(AbstractC2989d dVar) throws RemoteException;

    /* renamed from: a */
    void mo18331a(boolean z) throws RemoteException;

    /* renamed from: b */
    Bundle mo18330b() throws RemoteException;

    /* renamed from: b */
    void mo18329b(AbstractC2989d dVar) throws RemoteException;

    /* renamed from: b */
    void mo18328b(boolean z) throws RemoteException;

    /* renamed from: c */
    int mo18327c() throws RemoteException;

    /* renamed from: c */
    void mo18326c(boolean z) throws RemoteException;

    /* renamed from: d */
    AbstractC2986c mo18325d() throws RemoteException;

    /* renamed from: d */
    void mo18324d(boolean z) throws RemoteException;

    /* renamed from: e */
    AbstractC2989d mo18323e() throws RemoteException;

    /* renamed from: f */
    boolean mo18322f() throws RemoteException;

    /* renamed from: g */
    String mo18321g() throws RemoteException;

    /* renamed from: h */
    AbstractC2986c mo18320h() throws RemoteException;

    /* renamed from: i */
    int mo18319i() throws RemoteException;

    /* renamed from: j */
    boolean mo18318j() throws RemoteException;

    /* renamed from: k */
    AbstractC2989d mo18317k() throws RemoteException;

    /* renamed from: l */
    boolean mo18316l() throws RemoteException;

    /* renamed from: m */
    boolean mo18315m() throws RemoteException;

    /* renamed from: n */
    boolean mo18314n() throws RemoteException;

    /* renamed from: o */
    boolean mo18313o() throws RemoteException;

    /* renamed from: p */
    boolean mo18312p() throws RemoteException;

    /* renamed from: q */
    boolean mo18311q() throws RemoteException;

    /* renamed from: r */
    boolean mo18310r() throws RemoteException;
}
