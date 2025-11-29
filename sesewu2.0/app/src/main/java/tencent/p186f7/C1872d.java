package tencent.p186f7;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import tencent.p090c7.C1256c;
import tencent.p090c7.C1257d;
import tencent.p186f7.AbstractC1876f;
import tencent.p217g7.AbstractC2140a;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.d */
/* loaded from: classes.dex */
public class C1872d extends AbstractC2140a {
    public static final Parcelable.Creator<C1872d> CREATOR = new C1869b0();

    /* renamed from: a */
    public final int f8977a;

    /* renamed from: b */
    public final int f8978b;

    /* renamed from: c */
    public int f8979c;

    /* renamed from: d */
    public String f8980d;

    /* renamed from: e */
    public IBinder f8981e;

    /* renamed from: f */
    public Scope[] f8982f;

    /* renamed from: g */
    public Bundle f8983g;

    /* renamed from: h */
    public Account f8984h;

    /* renamed from: i */
    public C1256c[] f8985i;

    /* renamed from: j */
    public C1256c[] f8986j;

    /* renamed from: k */
    public boolean f8987k;

    /* renamed from: l */
    public int f8988l;

    /* renamed from: m */
    public boolean f8989m;

    /* renamed from: n */
    public String f8990n;

    public C1872d(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C1256c[] cVarArr, C1256c[] cVarArr2, boolean z, int i4, boolean z2, String str2) {
        this.f8977a = i;
        this.f8978b = i2;
        this.f8979c = i3;
        if ("com.google.android.gms".equals(str)) {
            this.f8980d = "com.google.android.gms";
        } else {
            this.f8980d = str;
        }
        if (i < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i5 = AbstractC1876f.AbstractBinderC1877a.f9001a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                AbstractC1876f h0Var = queryLocalInterface instanceof AbstractC1876f ? (AbstractC1876f) queryLocalInterface : new C1882h0(iBinder);
                int i6 = BinderC1862a.f8943b;
                if (h0Var != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            account2 = h0Var.mo8669d();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
            }
            this.f8984h = account2;
        } else {
            this.f8981e = iBinder;
            this.f8984h = account;
        }
        this.f8982f = scopeArr;
        this.f8983g = bundle;
        this.f8985i = cVarArr;
        this.f8986j = cVarArr2;
        this.f8987k = z;
        this.f8988l = i4;
        this.f8989m = z2;
        this.f8990n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C1869b0.m8673a(this, parcel, i);
    }

    public C1872d(int i, String str) {
        this.f8977a = 6;
        this.f8979c = C1257d.f6602a;
        this.f8978b = i;
        this.f8987k = true;
        this.f8990n = null;
    }
}
