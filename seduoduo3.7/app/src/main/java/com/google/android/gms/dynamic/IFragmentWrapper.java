package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

/* loaded from: classes.dex */
public interface IFragmentWrapper extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class Stub extends zzb implements IFragmentWrapper {

        /* loaded from: classes.dex */
        public static class zza extends com.google.android.gms.internal.common.zza implements IFragmentWrapper {
        }

        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        @Override // com.google.android.gms.internal.common.zzb
        /* renamed from: a */
        public final boolean mo24636a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 2:
                    IObjectWrapper d = mo24682d();
                    parcel2.writeNoException();
                    zzc.m24634a(parcel2, d);
                    return true;
                case 3:
                    Bundle a = mo24691a();
                    parcel2.writeNoException();
                    zzc.m24630b(parcel2, a);
                    return true;
                case 4:
                    int id = getId();
                    parcel2.writeNoException();
                    parcel2.writeInt(id);
                    return true;
                case 5:
                    IFragmentWrapper e = mo24680e();
                    parcel2.writeNoException();
                    zzc.m24634a(parcel2, e);
                    return true;
                case 6:
                    IObjectWrapper c = mo24683c();
                    parcel2.writeNoException();
                    zzc.m24634a(parcel2, c);
                    return true;
                case 7:
                    boolean o = mo24672o();
                    parcel2.writeNoException();
                    zzc.m24631a(parcel2, o);
                    return true;
                case 8:
                    String tag = getTag();
                    parcel2.writeNoException();
                    parcel2.writeString(tag);
                    return true;
                case 9:
                    IFragmentWrapper g = mo24677g();
                    parcel2.writeNoException();
                    zzc.m24634a(parcel2, g);
                    return true;
                case 10:
                    int i3 = mo24675i();
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                case 11:
                    boolean f = mo24678f();
                    parcel2.writeNoException();
                    zzc.m24631a(parcel2, f);
                    return true;
                case 12:
                    IObjectWrapper j = mo24674j();
                    parcel2.writeNoException();
                    zzc.m24634a(parcel2, j);
                    return true;
                case 13:
                    boolean h = mo24676h();
                    parcel2.writeNoException();
                    zzc.m24631a(parcel2, h);
                    return true;
                case 14:
                    boolean n = mo24673n();
                    parcel2.writeNoException();
                    zzc.m24631a(parcel2, n);
                    return true;
                case 15:
                    boolean isHidden = isHidden();
                    parcel2.writeNoException();
                    zzc.m24631a(parcel2, isHidden);
                    return true;
                case 16:
                    boolean p = mo24671p();
                    parcel2.writeNoException();
                    zzc.m24631a(parcel2, p);
                    return true;
                case 17:
                    boolean r = mo24670r();
                    parcel2.writeNoException();
                    zzc.m24631a(parcel2, r);
                    return true;
                case 18:
                    boolean s = mo24669s();
                    parcel2.writeNoException();
                    zzc.m24631a(parcel2, s);
                    return true;
                case 19:
                    boolean isVisible = isVisible();
                    parcel2.writeNoException();
                    zzc.m24631a(parcel2, isVisible);
                    return true;
                case 20:
                    mo24685b(IObjectWrapper.Stub.m24694a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 21:
                    mo24679e(zzc.m24635a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    mo24684b(zzc.m24635a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 23:
                    mo24681d(zzc.m24635a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 24:
                    mo24686a(zzc.m24635a(parcel));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    mo24690a((Intent) zzc.m24633a(parcel, Intent.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    mo24689a((Intent) zzc.m24633a(parcel, Intent.CREATOR), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 27:
                    mo24687a(IObjectWrapper.Stub.m24694a(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return false;
            }
        }
    }

    /* renamed from: a */
    Bundle mo24691a() throws RemoteException;

    /* renamed from: a */
    void mo24690a(Intent intent) throws RemoteException;

    /* renamed from: a */
    void mo24689a(Intent intent, int i) throws RemoteException;

    /* renamed from: a */
    void mo24687a(IObjectWrapper iObjectWrapper) throws RemoteException;

    /* renamed from: a */
    void mo24686a(boolean z) throws RemoteException;

    /* renamed from: b */
    void mo24685b(IObjectWrapper iObjectWrapper) throws RemoteException;

    /* renamed from: b */
    void mo24684b(boolean z) throws RemoteException;

    /* renamed from: c */
    IObjectWrapper mo24683c() throws RemoteException;

    /* renamed from: d */
    IObjectWrapper mo24682d() throws RemoteException;

    /* renamed from: d */
    void mo24681d(boolean z) throws RemoteException;

    /* renamed from: e */
    IFragmentWrapper mo24680e() throws RemoteException;

    /* renamed from: e */
    void mo24679e(boolean z) throws RemoteException;

    /* renamed from: f */
    boolean mo24678f() throws RemoteException;

    /* renamed from: g */
    IFragmentWrapper mo24677g() throws RemoteException;

    int getId() throws RemoteException;

    String getTag() throws RemoteException;

    /* renamed from: h */
    boolean mo24676h() throws RemoteException;

    /* renamed from: i */
    int mo24675i() throws RemoteException;

    boolean isHidden() throws RemoteException;

    boolean isVisible() throws RemoteException;

    /* renamed from: j */
    IObjectWrapper mo24674j() throws RemoteException;

    /* renamed from: n */
    boolean mo24673n() throws RemoteException;

    /* renamed from: o */
    boolean mo24672o() throws RemoteException;

    /* renamed from: p */
    boolean mo24671p() throws RemoteException;

    /* renamed from: r */
    boolean mo24670r() throws RemoteException;

    /* renamed from: s */
    boolean mo24669s() throws RemoteException;
}
