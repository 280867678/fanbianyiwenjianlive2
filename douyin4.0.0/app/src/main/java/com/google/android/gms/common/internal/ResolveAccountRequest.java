package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ResolveAccountRequestCreator")
/* loaded from: classes.dex */
public class ResolveAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountRequest> CREATOR = new C3178at();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21438a;
    @SafeParcelable.Field(getter = "getAccount", m21352id = 2)

    /* renamed from: b */
    private final Account f21439b;
    @SafeParcelable.Field(getter = "getSessionId", m21352id = 3)

    /* renamed from: c */
    private final int f21440c;
    @SafeParcelable.Field(getter = "getSignInAccountHint", m21352id = 4)

    /* renamed from: d */
    private final GoogleSignInAccount f21441d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public ResolveAccountRequest(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) Account account, @SafeParcelable.Param(m21351id = 3) int i2, @SafeParcelable.Param(m21351id = 4) GoogleSignInAccount googleSignInAccount) {
        this.f21438a = i;
        this.f21439b = account;
        this.f21440c = i2;
        this.f21441d = googleSignInAccount;
    }

    public ResolveAccountRequest(Account account, int i, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i, googleSignInAccount);
    }

    /* renamed from: a */
    public Account m21659a() {
        return this.f21439b;
    }

    /* renamed from: b */
    public int m21658b() {
        return this.f21440c;
    }

    @Nullable
    /* renamed from: c */
    public GoogleSignInAccount m21657c() {
        return this.f21441d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21438a);
        C3253a.m21338a(parcel, 2, (Parcelable) m21659a(), i, false);
        C3253a.m21343a(parcel, 3, m21658b());
        C3253a.m21338a(parcel, 4, (Parcelable) m21657c(), i, false);
        C3253a.m21348a(parcel, a);
    }
}
