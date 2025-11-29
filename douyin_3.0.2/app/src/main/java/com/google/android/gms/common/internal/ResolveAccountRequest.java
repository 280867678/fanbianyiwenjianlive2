package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ResolveAccountRequestCreator")
/* loaded from: classes.dex */
public class ResolveAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountRequest> CREATOR = new C2815at();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19412a;
    @SafeParcelable.Field(getter = "getAccount", m18767id = 2)

    /* renamed from: b */
    private final Account f19413b;
    @SafeParcelable.Field(getter = "getSessionId", m18767id = 3)

    /* renamed from: c */
    private final int f19414c;
    @SafeParcelable.Field(getter = "getSignInAccountHint", m18767id = 4)

    /* renamed from: d */
    private final GoogleSignInAccount f19415d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public ResolveAccountRequest(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) Account account, @SafeParcelable.Param(m18766id = 3) int i2, @SafeParcelable.Param(m18766id = 4) GoogleSignInAccount googleSignInAccount) {
        this.f19412a = i;
        this.f19413b = account;
        this.f19414c = i2;
        this.f19415d = googleSignInAccount;
    }

    public ResolveAccountRequest(Account account, int i, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i, googleSignInAccount);
    }

    /* renamed from: a */
    public Account m19074a() {
        return this.f19413b;
    }

    /* renamed from: b */
    public int m19073b() {
        return this.f19414c;
    }

    @Nullable
    /* renamed from: c */
    public GoogleSignInAccount m19072c() {
        return this.f19415d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19412a);
        C2890a.m18753a(parcel, 2, (Parcelable) m19074a(), i, false);
        C2890a.m18758a(parcel, 3, m19073b());
        C2890a.m18753a(parcel, 4, (Parcelable) m19072c(), i, false);
        C2890a.m18763a(parcel, a);
    }
}
