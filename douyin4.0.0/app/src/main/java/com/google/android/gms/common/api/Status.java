package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
@SafeParcelable.Class(creator = "StatusCreator")
/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements AbstractC3099p, ReflectedParcelable {
    @SafeParcelable.VersionField(m21350id = 1000)

    /* renamed from: h */
    private final int f20846h;
    @SafeParcelable.Field(getter = "getStatusCode", m21352id = 1)

    /* renamed from: i */
    private final int f20847i;
    @Nullable
    @SafeParcelable.Field(getter = "getStatusMessage", m21352id = 2)

    /* renamed from: j */
    private final String f20848j;
    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntent", m21352id = 3)

    /* renamed from: k */
    private final PendingIntent f20849k;
    @VisibleForTesting
    @KeepForSdk

    /* renamed from: a */
    public static final Status f20839a = new Status(0);
    @KeepForSdk

    /* renamed from: b */
    public static final Status f20840b = new Status(14);
    @KeepForSdk

    /* renamed from: c */
    public static final Status f20841c = new Status(8);
    @KeepForSdk

    /* renamed from: d */
    public static final Status f20842d = new Status(15);
    @KeepForSdk

    /* renamed from: e */
    public static final Status f20843e = new Status(16);

    /* renamed from: g */
    private static final Status f20845g = new Status(17);
    @KeepForSdk

    /* renamed from: f */
    public static final Status f20844f = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new C3108y();

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    @KeepForSdk
    public Status(@SafeParcelable.Param(m21351id = 1000) int i, @SafeParcelable.Param(m21351id = 1) int i2, @Nullable @SafeParcelable.Param(m21351id = 2) String str, @Nullable @SafeParcelable.Param(m21351id = 3) PendingIntent pendingIntent) {
        this.f20846h = i;
        this.f20847i = i2;
        this.f20848j = str;
        this.f20849k = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.AbstractC3099p
    @KeepForSdk
    /* renamed from: a */
    public final Status mo18209a() {
        return this;
    }

    @KeepForSdk
    public Status(int i) {
        this(i, null);
    }

    @KeepForSdk
    public Status(int i, @Nullable String str) {
        this(1, i, str, null);
    }

    @KeepForSdk
    public Status(int i, @Nullable String str, @Nullable PendingIntent pendingIntent) {
        this(1, i, str, pendingIntent);
    }

    /* renamed from: a */
    public final void m22453a(Activity activity, int i) throws IntentSender.SendIntentException {
        if (m22451c()) {
            activity.startIntentSenderForResult(this.f20849k.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    @Nullable
    /* renamed from: b */
    public final String m22452b() {
        return this.f20848j;
    }

    @VisibleForTesting
    /* renamed from: c */
    public final boolean m22451c() {
        return this.f20849k != null;
    }

    /* renamed from: d */
    public final boolean m22450d() {
        return this.f20847i <= 0;
    }

    /* renamed from: e */
    public final boolean m22449e() {
        return this.f20847i == 16;
    }

    /* renamed from: f */
    public final boolean m22448f() {
        return this.f20847i == 14;
    }

    /* renamed from: g */
    public final int m22447g() {
        return this.f20847i;
    }

    /* renamed from: h */
    public final PendingIntent m22446h() {
        return this.f20849k;
    }

    public final int hashCode() {
        return C3262y.m21260a(Integer.valueOf(this.f20846h), Integer.valueOf(this.f20847i), this.f20848j, this.f20849k);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f20846h == status.f20846h && this.f20847i == status.f20847i && C3262y.m21261a(this.f20848j, status.f20848j) && C3262y.m21261a(this.f20849k, status.f20849k);
    }

    /* renamed from: i */
    public final String m22445i() {
        String str = this.f20848j;
        return str != null ? str : C2939f.m22404a(this.f20847i);
    }

    public final String toString() {
        return C3262y.m21262a(this).m21259a("statusCode", m22445i()).m21259a("resolution", this.f20849k).toString();
    }

    @Override // android.os.Parcelable
    @KeepForSdk
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, m22447g());
        C3253a.m21328a(parcel, 2, m22452b(), false);
        C3253a.m21338a(parcel, 3, (Parcelable) this.f20849k, i, false);
        C3253a.m21343a(parcel, 1000, this.f20846h);
        C3253a.m21348a(parcel, a);
    }
}
