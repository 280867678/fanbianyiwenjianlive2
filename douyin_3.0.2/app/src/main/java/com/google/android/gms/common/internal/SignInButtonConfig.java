package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "SignInButtonConfigCreator")
/* loaded from: classes.dex */
public class SignInButtonConfig extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInButtonConfig> CREATOR = new C2817av();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19421a;
    @SafeParcelable.Field(getter = "getButtonSize", m18767id = 2)

    /* renamed from: b */
    private final int f19422b;
    @SafeParcelable.Field(getter = "getColorScheme", m18767id = 3)

    /* renamed from: c */
    private final int f19423c;
    @SafeParcelable.Field(getter = "getScopes", m18767id = 4)
    @Deprecated

    /* renamed from: d */
    private final Scope[] f19424d;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public SignInButtonConfig(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) int i2, @SafeParcelable.Param(m18766id = 3) int i3, @SafeParcelable.Param(m18766id = 4) Scope[] scopeArr) {
        this.f19421a = i;
        this.f19422b = i2;
        this.f19423c = i3;
        this.f19424d = scopeArr;
    }

    public SignInButtonConfig(int i, int i2, Scope[] scopeArr) {
        this(1, i, i2, null);
    }

    /* renamed from: a */
    public int m19064a() {
        return this.f19422b;
    }

    /* renamed from: b */
    public int m19063b() {
        return this.f19423c;
    }

    @Deprecated
    /* renamed from: c */
    public Scope[] m19062c() {
        return this.f19424d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19421a);
        C2890a.m18758a(parcel, 2, m19064a());
        C2890a.m18758a(parcel, 3, m19063b());
        C2890a.m18729a(parcel, 4, (Parcelable[]) m19062c(), i, false);
        C2890a.m18763a(parcel, a);
    }
}
