package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractBinderC2841be;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.dynamic.BinderC2993f;
import javax.annotation.Nullable;

@SafeParcelable.Class(creator = "GoogleCertificatesQueryCreator")
/* loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new C2979x();
    @SafeParcelable.Field(getter = "getCallingPackage", m18767id = 1)

    /* renamed from: a */
    private final String f19805a;
    @Nullable
    @SafeParcelable.Field(getter = "getCallingCertificateBinder", m18767id = 2, type = "android.os.IBinder")

    /* renamed from: b */
    private final AbstractBinderC2911q f19806b;
    @SafeParcelable.Field(getter = "getAllowTestKeys", m18767id = 3)

    /* renamed from: c */
    private final boolean f19807c;
    @SafeParcelable.Field(defaultValue = "false", getter = "getForbidTestKeys", m18767id = 4)

    /* renamed from: d */
    private final boolean f19808d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzk(@SafeParcelable.Param(m18766id = 1) String str, @SafeParcelable.Param(m18766id = 2) @Nullable IBinder iBinder, @SafeParcelable.Param(m18766id = 3) boolean z, @SafeParcelable.Param(m18766id = 4) boolean z2) {
        this.f19805a = str;
        this.f19806b = m18376a(iBinder);
        this.f19807c = z;
        this.f19808d = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzk(String str, @Nullable AbstractBinderC2911q qVar, boolean z, boolean z2) {
        this.f19805a = str;
        this.f19806b = qVar;
        this.f19807c = z;
        this.f19808d = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int a = C2890a.m18764a(parcel);
        C2890a.m18743a(parcel, 1, this.f19805a, false);
        AbstractBinderC2911q qVar = this.f19806b;
        if (qVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            iBinder = null;
        } else {
            iBinder = qVar.asBinder();
        }
        C2890a.m18755a(parcel, 2, iBinder, false);
        C2890a.m18738a(parcel, 3, this.f19807c);
        C2890a.m18738a(parcel, 4, this.f19808d);
        C2890a.m18763a(parcel, a);
    }

    @Nullable
    /* renamed from: a */
    private static AbstractBinderC2911q m18376a(@Nullable IBinder iBinder) {
        byte[] bArr;
        if (iBinder == null) {
            return null;
        }
        try {
            AbstractC2989d a = AbstractBinderC2841be.m19005a(iBinder).mo18662a();
            if (a == null) {
                bArr = null;
            } else {
                bArr = (byte[]) BinderC2993f.m18338a(a);
            }
            if (bArr != null) {
                return new BinderC2912s(bArr);
            }
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
            return null;
        } catch (RemoteException e) {
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            return null;
        }
    }
}
