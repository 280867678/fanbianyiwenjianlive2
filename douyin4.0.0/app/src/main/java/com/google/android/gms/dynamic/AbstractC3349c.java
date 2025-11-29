package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.internal.p217b.BinderC3394b;
import com.google.android.gms.internal.p217b.C3393a;
import com.google.android.gms.internal.p217b.C3395c;

/* renamed from: com.google.android.gms.dynamic.c */
/* loaded from: classes.dex */
public interface AbstractC3349c extends IInterface {

    /* renamed from: com.google.android.gms.dynamic.c$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3350a extends BinderC3394b implements AbstractC3349c {
        public AbstractBinderC3350a() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        /* renamed from: com.google.android.gms.dynamic.c$a$a */
        /* loaded from: classes.dex */
        public static class C3351a extends C3393a implements AbstractC3349c {
            C3351a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.dynamic.IFragmentWrapper");
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: a */
            public final AbstractC3352d mo20921a() throws RemoteException {
                Parcel a = m20851a(2, m20848s());
                AbstractC3352d a2 = AbstractC3352d.AbstractBinderC3353a.m20935a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: b */
            public final Bundle mo20915b() throws RemoteException {
                Parcel a = m20851a(3, m20848s());
                Bundle bundle = (Bundle) C3395c.m20844a(a, Bundle.CREATOR);
                a.recycle();
                return bundle;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: c */
            public final int mo20912c() throws RemoteException {
                Parcel a = m20851a(4, m20848s());
                int readInt = a.readInt();
                a.recycle();
                return readInt;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: d */
            public final AbstractC3349c mo20910d() throws RemoteException {
                Parcel a = m20851a(5, m20848s());
                AbstractC3349c a2 = AbstractBinderC3350a.m20936a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: e */
            public final AbstractC3352d mo20908e() throws RemoteException {
                Parcel a = m20851a(6, m20848s());
                AbstractC3352d a2 = AbstractC3352d.AbstractBinderC3353a.m20935a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: f */
            public final boolean mo20907f() throws RemoteException {
                Parcel a = m20851a(7, m20848s());
                boolean a2 = C3395c.m20846a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: g */
            public final String mo20906g() throws RemoteException {
                Parcel a = m20851a(8, m20848s());
                String readString = a.readString();
                a.recycle();
                return readString;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: h */
            public final AbstractC3349c mo20905h() throws RemoteException {
                Parcel a = m20851a(9, m20848s());
                AbstractC3349c a2 = AbstractBinderC3350a.m20936a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: i */
            public final int mo20904i() throws RemoteException {
                Parcel a = m20851a(10, m20848s());
                int readInt = a.readInt();
                a.recycle();
                return readInt;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: j */
            public final boolean mo20903j() throws RemoteException {
                Parcel a = m20851a(11, m20848s());
                boolean a2 = C3395c.m20846a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: k */
            public final AbstractC3352d mo20902k() throws RemoteException {
                Parcel a = m20851a(12, m20848s());
                AbstractC3352d a2 = AbstractC3352d.AbstractBinderC3353a.m20935a(a.readStrongBinder());
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: l */
            public final boolean mo20901l() throws RemoteException {
                Parcel a = m20851a(13, m20848s());
                boolean a2 = C3395c.m20846a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: m */
            public final boolean mo20900m() throws RemoteException {
                Parcel a = m20851a(14, m20848s());
                boolean a2 = C3395c.m20846a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: n */
            public final boolean mo20899n() throws RemoteException {
                Parcel a = m20851a(15, m20848s());
                boolean a2 = C3395c.m20846a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: o */
            public final boolean mo20898o() throws RemoteException {
                Parcel a = m20851a(16, m20848s());
                boolean a2 = C3395c.m20846a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: p */
            public final boolean mo20897p() throws RemoteException {
                Parcel a = m20851a(17, m20848s());
                boolean a2 = C3395c.m20846a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: q */
            public final boolean mo20896q() throws RemoteException {
                Parcel a = m20851a(18, m20848s());
                boolean a2 = C3395c.m20846a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: r */
            public final boolean mo20895r() throws RemoteException {
                Parcel a = m20851a(19, m20848s());
                boolean a2 = C3395c.m20846a(a);
                a.recycle();
                return a2;
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: a */
            public final void mo20917a(AbstractC3352d dVar) throws RemoteException {
                Parcel s = m20848s();
                C3395c.m20845a(s, dVar);
                m20850b(20, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: a */
            public final void mo20916a(boolean z) throws RemoteException {
                Parcel s = m20848s();
                C3395c.m20842a(s, z);
                m20850b(21, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: b */
            public final void mo20913b(boolean z) throws RemoteException {
                Parcel s = m20848s();
                C3395c.m20842a(s, z);
                m20850b(22, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: c */
            public final void mo20911c(boolean z) throws RemoteException {
                Parcel s = m20848s();
                C3395c.m20842a(s, z);
                m20850b(23, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: d */
            public final void mo20909d(boolean z) throws RemoteException {
                Parcel s = m20848s();
                C3395c.m20842a(s, z);
                m20850b(24, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: a */
            public final void mo20920a(Intent intent) throws RemoteException {
                Parcel s = m20848s();
                C3395c.m20843a(s, intent);
                m20850b(25, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: a */
            public final void mo20919a(Intent intent, int i) throws RemoteException {
                Parcel s = m20848s();
                C3395c.m20843a(s, intent);
                s.writeInt(i);
                m20850b(26, s);
            }

            @Override // com.google.android.gms.dynamic.AbstractC3349c
            /* renamed from: b */
            public final void mo20914b(AbstractC3352d dVar) throws RemoteException {
                Parcel s = m20848s();
                C3395c.m20845a(s, dVar);
                m20850b(27, s);
            }
        }

        /* renamed from: a */
        public static AbstractC3349c m20936a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IFragmentWrapper");
            if (queryLocalInterface instanceof AbstractC3349c) {
                return (AbstractC3349c) queryLocalInterface;
            }
            return new C3351a(iBinder);
        }

        @Override // com.google.android.gms.internal.p217b.BinderC3394b
        /* renamed from: a */
        protected final boolean mo20847a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 2:
                    AbstractC3352d a = mo20921a();
                    parcel2.writeNoException();
                    C3395c.m20845a(parcel2, a);
                    return true;
                case 3:
                    Bundle b = mo20915b();
                    parcel2.writeNoException();
                    C3395c.m20841b(parcel2, b);
                    return true;
                case 4:
                    int c = mo20912c();
                    parcel2.writeNoException();
                    parcel2.writeInt(c);
                    return true;
                case 5:
                    AbstractC3349c d = mo20910d();
                    parcel2.writeNoException();
                    C3395c.m20845a(parcel2, d);
                    return true;
                case 6:
                    AbstractC3352d e = mo20908e();
                    parcel2.writeNoException();
                    C3395c.m20845a(parcel2, e);
                    return true;
                case 7:
                    boolean f = mo20907f();
                    parcel2.writeNoException();
                    C3395c.m20842a(parcel2, f);
                    return true;
                case 8:
                    String g = mo20906g();
                    parcel2.writeNoException();
                    parcel2.writeString(g);
                    return true;
                case 9:
                    AbstractC3349c h = mo20905h();
                    parcel2.writeNoException();
                    C3395c.m20845a(parcel2, h);
                    return true;
                case 10:
                    int i3 = mo20904i();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                case 11:
                    boolean j = mo20903j();
                    parcel2.writeNoException();
                    C3395c.m20842a(parcel2, j);
                    return true;
                case 12:
                    AbstractC3352d k = mo20902k();
                    parcel2.writeNoException();
                    C3395c.m20845a(parcel2, k);
                    return true;
                case 13:
                    boolean l = mo20901l();
                    parcel2.writeNoException();
                    C3395c.m20842a(parcel2, l);
                    return true;
                case 14:
                    boolean m = mo20900m();
                    parcel2.writeNoException();
                    C3395c.m20842a(parcel2, m);
                    return true;
                case 15:
                    boolean n = mo20899n();
                    parcel2.writeNoException();
                    C3395c.m20842a(parcel2, n);
                    return true;
                case 16:
                    boolean o = mo20898o();
                    parcel2.writeNoException();
                    C3395c.m20842a(parcel2, o);
                    return true;
                case 17:
                    boolean p = mo20897p();
                    parcel2.writeNoException();
                    C3395c.m20842a(parcel2, p);
                    return true;
                case 18:
                    boolean q = mo20896q();
                    parcel2.writeNoException();
                    C3395c.m20842a(parcel2, q);
                    return true;
                case 19:
                    boolean r = mo20895r();
                    parcel2.writeNoException();
                    C3395c.m20842a(parcel2, r);
                    return true;
                case 20:
                    mo20917a(AbstractC3352d.AbstractBinderC3353a.m20935a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 21:
                    mo20916a(C3395c.m20846a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    mo20913b(C3395c.m20846a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 23:
                    mo20911c(C3395c.m20846a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 24:
                    mo20909d(C3395c.m20846a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    mo20920a((Intent) C3395c.m20844a(parcel, Intent.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    mo20919a((Intent) C3395c.m20844a(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 27:
                    mo20914b(AbstractC3352d.AbstractBinderC3353a.m20935a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }

    /* renamed from: a */
    AbstractC3352d mo20921a() throws RemoteException;

    /* renamed from: a */
    void mo20920a(Intent intent) throws RemoteException;

    /* renamed from: a */
    void mo20919a(Intent intent, int i) throws RemoteException;

    /* renamed from: a */
    void mo20917a(AbstractC3352d dVar) throws RemoteException;

    /* renamed from: a */
    void mo20916a(boolean z) throws RemoteException;

    /* renamed from: b */
    Bundle mo20915b() throws RemoteException;

    /* renamed from: b */
    void mo20914b(AbstractC3352d dVar) throws RemoteException;

    /* renamed from: b */
    void mo20913b(boolean z) throws RemoteException;

    /* renamed from: c */
    int mo20912c() throws RemoteException;

    /* renamed from: c */
    void mo20911c(boolean z) throws RemoteException;

    /* renamed from: d */
    AbstractC3349c mo20910d() throws RemoteException;

    /* renamed from: d */
    void mo20909d(boolean z) throws RemoteException;

    /* renamed from: e */
    AbstractC3352d mo20908e() throws RemoteException;

    /* renamed from: f */
    boolean mo20907f() throws RemoteException;

    /* renamed from: g */
    String mo20906g() throws RemoteException;

    /* renamed from: h */
    AbstractC3349c mo20905h() throws RemoteException;

    /* renamed from: i */
    int mo20904i() throws RemoteException;

    /* renamed from: j */
    boolean mo20903j() throws RemoteException;

    /* renamed from: k */
    AbstractC3352d mo20902k() throws RemoteException;

    /* renamed from: l */
    boolean mo20901l() throws RemoteException;

    /* renamed from: m */
    boolean mo20900m() throws RemoteException;

    /* renamed from: n */
    boolean mo20899n() throws RemoteException;

    /* renamed from: o */
    boolean mo20898o() throws RemoteException;

    /* renamed from: p */
    boolean mo20897p() throws RemoteException;

    /* renamed from: q */
    boolean mo20896q() throws RemoteException;

    /* renamed from: r */
    boolean mo20895r() throws RemoteException;
}
