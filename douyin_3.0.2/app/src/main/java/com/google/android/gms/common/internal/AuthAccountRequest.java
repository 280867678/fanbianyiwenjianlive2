package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC2879p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

@SafeParcelable.Class(creator = "AuthAccountRequestCreator")
/* loaded from: classes.dex */
public class AuthAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthAccountRequest> CREATOR = new C2803ah();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19388a;
    @SafeParcelable.Field(m18767id = 2)
    @Deprecated

    /* renamed from: b */
    private final IBinder f19389b;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: c */
    private final Scope[] f19390c;
    @SafeParcelable.Field(m18767id = 4)

    /* renamed from: d */
    private Integer f19391d;
    @SafeParcelable.Field(m18767id = 5)

    /* renamed from: e */
    private Integer f19392e;
    @SafeParcelable.Field(m18767id = 6, type = "android.accounts.Account")

    /* renamed from: f */
    private Account f19393f;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public AuthAccountRequest(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) IBinder iBinder, @SafeParcelable.Param(m18766id = 3) Scope[] scopeArr, @SafeParcelable.Param(m18766id = 4) Integer num, @SafeParcelable.Param(m18766id = 5) Integer num2, @SafeParcelable.Param(m18766id = 6) Account account) {
        this.f19388a = i;
        this.f19389b = iBinder;
        this.f19390c = scopeArr;
        this.f19391d = num;
        this.f19392e = num2;
        this.f19393f = account;
    }

    @Deprecated
    public AuthAccountRequest(AbstractC2879p pVar, Set<Scope> set) {
        this(3, pVar.asBinder(), (Scope[]) set.toArray(new Scope[set.size()]), null, null, null);
    }

    public AuthAccountRequest(Account account, Set<Scope> set) {
        this(3, null, (Scope[]) set.toArray(new Scope[set.size()]), null, null, (Account) C2793aa.m19050a(account));
    }

    /* renamed from: a */
    public Account m19087a() {
        Account account = this.f19393f;
        if (account != null) {
            return account;
        }
        IBinder iBinder = this.f19389b;
        if (iBinder != null) {
            return BinderC2791a.m19058a(AbstractC2879p.AbstractBinderC2880a.m18837a(iBinder));
        }
        return null;
    }

    /* renamed from: b */
    public Set<Scope> m19085b() {
        return new HashSet(Arrays.asList(this.f19390c));
    }

    /* renamed from: a */
    public AuthAccountRequest m19086a(@Nullable Integer num) {
        this.f19391d = num;
        return this;
    }

    @Nullable
    /* renamed from: c */
    public Integer m19083c() {
        return this.f19391d;
    }

    /* renamed from: b */
    public AuthAccountRequest m19084b(@Nullable Integer num) {
        this.f19392e = num;
        return this;
    }

    @Nullable
    /* renamed from: d */
    public Integer m19082d() {
        return this.f19392e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19388a);
        C2890a.m18755a(parcel, 2, this.f19389b, false);
        C2890a.m18729a(parcel, 3, (Parcelable[]) this.f19390c, i, false);
        C2890a.m18745a(parcel, 4, this.f19391d, false);
        C2890a.m18745a(parcel, 5, this.f19392e, false);
        C2890a.m18753a(parcel, 6, (Parcelable) this.f19393f, i, false);
        C2890a.m18763a(parcel, a);
    }
}
