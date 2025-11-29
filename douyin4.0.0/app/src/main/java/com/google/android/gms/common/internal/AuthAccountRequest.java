package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.AbstractC3242p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

@SafeParcelable.Class(creator = "AuthAccountRequestCreator")
/* loaded from: classes.dex */
public class AuthAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthAccountRequest> CREATOR = new C3166ah();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21414a;
    @SafeParcelable.Field(m21352id = 2)
    @Deprecated

    /* renamed from: b */
    private final IBinder f21415b;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: c */
    private final Scope[] f21416c;
    @SafeParcelable.Field(m21352id = 4)

    /* renamed from: d */
    private Integer f21417d;
    @SafeParcelable.Field(m21352id = 5)

    /* renamed from: e */
    private Integer f21418e;
    @SafeParcelable.Field(m21352id = 6, type = "android.accounts.Account")

    /* renamed from: f */
    private Account f21419f;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public AuthAccountRequest(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) IBinder iBinder, @SafeParcelable.Param(m21351id = 3) Scope[] scopeArr, @SafeParcelable.Param(m21351id = 4) Integer num, @SafeParcelable.Param(m21351id = 5) Integer num2, @SafeParcelable.Param(m21351id = 6) Account account) {
        this.f21414a = i;
        this.f21415b = iBinder;
        this.f21416c = scopeArr;
        this.f21417d = num;
        this.f21418e = num2;
        this.f21419f = account;
    }

    @Deprecated
    public AuthAccountRequest(AbstractC3242p pVar, Set<Scope> set) {
        this(3, pVar.asBinder(), (Scope[]) set.toArray(new Scope[set.size()]), null, null, null);
    }

    public AuthAccountRequest(Account account, Set<Scope> set) {
        this(3, null, (Scope[]) set.toArray(new Scope[set.size()]), null, null, (Account) C3156aa.m21635a(account));
    }

    /* renamed from: a */
    public Account m21672a() {
        Account account = this.f21419f;
        if (account != null) {
            return account;
        }
        IBinder iBinder = this.f21415b;
        if (iBinder != null) {
            return BinderC3154a.m21643a(AbstractC3242p.AbstractBinderC3243a.m21422a(iBinder));
        }
        return null;
    }

    /* renamed from: b */
    public Set<Scope> m21670b() {
        return new HashSet(Arrays.asList(this.f21416c));
    }

    /* renamed from: a */
    public AuthAccountRequest m21671a(@Nullable Integer num) {
        this.f21417d = num;
        return this;
    }

    @Nullable
    /* renamed from: c */
    public Integer m21668c() {
        return this.f21417d;
    }

    /* renamed from: b */
    public AuthAccountRequest m21669b(@Nullable Integer num) {
        this.f21418e = num;
        return this;
    }

    @Nullable
    /* renamed from: d */
    public Integer m21667d() {
        return this.f21418e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21414a);
        C3253a.m21340a(parcel, 2, this.f21415b, false);
        C3253a.m21314a(parcel, 3, (Parcelable[]) this.f21416c, i, false);
        C3253a.m21330a(parcel, 4, this.f21417d, false);
        C3253a.m21330a(parcel, 5, this.f21418e, false);
        C3253a.m21338a(parcel, 6, (Parcelable) this.f21419f, i, false);
        C3253a.m21348a(parcel, a);
    }
}
