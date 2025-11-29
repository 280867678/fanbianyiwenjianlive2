package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "SignInButtonConfigCreator")
/* loaded from: classes.dex */
public class SignInButtonConfig extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInButtonConfig> CREATOR = new C3180av();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21447a;
    @SafeParcelable.Field(getter = "getButtonSize", m21352id = 2)

    /* renamed from: b */
    private final int f21448b;
    @SafeParcelable.Field(getter = "getColorScheme", m21352id = 3)

    /* renamed from: c */
    private final int f21449c;
    @SafeParcelable.Field(getter = "getScopes", m21352id = 4)
    @Deprecated

    /* renamed from: d */
    private final Scope[] f21450d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public SignInButtonConfig(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) int i2, @SafeParcelable.Param(m21351id = 3) int i3, @SafeParcelable.Param(m21351id = 4) Scope[] scopeArr) {
        this.f21447a = i;
        this.f21448b = i2;
        this.f21449c = i3;
        this.f21450d = scopeArr;
    }

    public SignInButtonConfig(int i, int i2, Scope[] scopeArr) {
        this(1, i, i2, null);
    }

    /* renamed from: a */
    public int m21649a() {
        return this.f21448b;
    }

    /* renamed from: b */
    public int m21648b() {
        return this.f21449c;
    }

    @Deprecated
    /* renamed from: c */
    public Scope[] m21647c() {
        return this.f21450d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21447a);
        C3253a.m21343a(parcel, 2, m21649a());
        C3253a.m21343a(parcel, 3, m21648b());
        C3253a.m21314a(parcel, 4, (Parcelable[]) m21647c(), i, false);
        C3253a.m21348a(parcel, a);
    }
}
