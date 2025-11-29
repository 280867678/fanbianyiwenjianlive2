package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

@SafeParcelable.Class(creator = "AuthAccountRequestCreator")
/* loaded from: classes.dex */
public class AuthAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthAccountRequest> CREATOR = new j0();
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    @SafeParcelable.Field(id = 2)
    @Deprecated
    private final IBinder p0;
    @SafeParcelable.Field(id = 3)
    private final Scope[] q0;
    @SafeParcelable.Field(id = 4)
    private Integer r0;
    @SafeParcelable.Field(id = 5)
    private Integer s0;
    @SafeParcelable.Field(id = 6, type = "android.accounts.Account")
    private Account t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public AuthAccountRequest(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) IBinder iBinder, @SafeParcelable.Param(id = 3) Scope[] scopeArr, @SafeParcelable.Param(id = 4) Integer num, @SafeParcelable.Param(id = 5) Integer num2, @SafeParcelable.Param(id = 6) Account account) {
        this.o0 = i;
        this.p0 = iBinder;
        this.q0 = scopeArr;
        this.r0 = num;
        this.s0 = num2;
        this.t0 = account;
    }

    public Account X() {
        Account account = this.t0;
        if (account != null) {
            return account;
        }
        IBinder iBinder = this.p0;
        if (iBinder != null) {
            return a.a(p.a.a(iBinder));
        }
        return null;
    }

    @Nullable
    public Integer Y() {
        return this.r0;
    }

    @Nullable
    public Integer Z() {
        return this.s0;
    }

    public AuthAccountRequest a(@Nullable Integer num) {
        this.r0 = num;
        return this;
    }

    public Set<Scope> a0() {
        return new HashSet(Arrays.asList(this.q0));
    }

    public AuthAccountRequest b(@Nullable Integer num) {
        this.s0 = num;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, this.p0, false);
        a.a(parcel, 3, (Parcelable[]) this.q0, i, false);
        a.a(parcel, 4, this.r0, false);
        a.a(parcel, 5, this.s0, false);
        a.a(parcel, 6, (Parcelable) this.t0, i, false);
        a.a(parcel, a2);
    }

    @Deprecated
    public AuthAccountRequest(p pVar, Set<Scope> set) {
        this(3, pVar.asBinder(), (Scope[]) set.toArray(new Scope[set.size()]), null, null, null);
    }

    public AuthAccountRequest(Account account, Set<Scope> set) {
        this(3, null, (Scope[]) set.toArray(new Scope[set.size()]), null, null, (Account) a0.a(account));
    }
}
