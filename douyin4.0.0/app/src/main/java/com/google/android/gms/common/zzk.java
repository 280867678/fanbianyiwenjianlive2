package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractBinderC3204be;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.dynamic.BinderC3356f;
import javax.annotation.Nullable;

@SafeParcelable.Class(creator = "GoogleCertificatesQueryCreator")
/* loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new C3342x();
    @SafeParcelable.Field(getter = "getCallingPackage", m21352id = 1)

    /* renamed from: a */
    private final String f21831a;
    @Nullable
    @SafeParcelable.Field(getter = "getCallingCertificateBinder", m21352id = 2, type = "android.os.IBinder")

    /* renamed from: b */
    private final AbstractBinderC3274q f21832b;
    @SafeParcelable.Field(getter = "getAllowTestKeys", m21352id = 3)

    /* renamed from: c */
    private final boolean f21833c;
    @SafeParcelable.Field(defaultValue = "false", getter = "getForbidTestKeys", m21352id = 4)

    /* renamed from: d */
    private final boolean f21834d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzk(@SafeParcelable.Param(m21351id = 1) String str, @SafeParcelable.Param(m21351id = 2) @Nullable IBinder iBinder, @SafeParcelable.Param(m21351id = 3) boolean z, @SafeParcelable.Param(m21351id = 4) boolean z2) {
        this.f21831a = str;
        this.f21832b = m20961a(iBinder);
        this.f21833c = z;
        this.f21834d = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzk(String str, @Nullable AbstractBinderC3274q qVar, boolean z, boolean z2) {
        this.f21831a = str;
        this.f21832b = qVar;
        this.f21833c = z;
        this.f21834d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int a = C3253a.m21349a(parcel);
        C3253a.m21328a(parcel, 1, this.f21831a, false);
        AbstractBinderC3274q qVar = this.f21832b;
        if (qVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            iBinder = null;
        } else {
            iBinder = qVar.asBinder();
        }
        C3253a.m21340a(parcel, 2, iBinder, false);
        C3253a.m21323a(parcel, 3, this.f21833c);
        C3253a.m21323a(parcel, 4, this.f21834d);
        C3253a.m21348a(parcel, a);
    }

    @Nullable
    /* renamed from: a */
    private static AbstractBinderC3274q m20961a(@Nullable IBinder iBinder) {
        byte[] bArr;
        if (iBinder == null) {
            return null;
        }
        try {
            AbstractC3352d a = AbstractBinderC3204be.m21590a(iBinder).mo21247a();
            if (a == null) {
                bArr = null;
            } else {
                bArr = (byte[]) BinderC3356f.m20923a(a);
            }
            if (bArr != null) {
                return new BinderC3275s(bArr);
            }
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
            return null;
        } catch (RemoteException e) {
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            return null;
        }
    }
}
