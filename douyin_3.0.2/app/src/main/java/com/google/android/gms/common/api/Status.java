package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
@SafeParcelable.Class(creator = "StatusCreator")
/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements AbstractC2736p, ReflectedParcelable {
    @SafeParcelable.VersionField(m18765id = 1000)

    /* renamed from: h */
    private final int f18820h;
    @SafeParcelable.Field(getter = "getStatusCode", m18767id = 1)

    /* renamed from: i */
    private final int f18821i;
    @Nullable
    @SafeParcelable.Field(getter = "getStatusMessage", m18767id = 2)

    /* renamed from: j */
    private final String f18822j;
    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntent", m18767id = 3)

    /* renamed from: k */
    private final PendingIntent f18823k;
    @VisibleForTesting
    @KeepForSdk

    /* renamed from: a */
    public static final Status f18813a = new Status(0);
    @KeepForSdk

    /* renamed from: b */
    public static final Status f18814b = new Status(14);
    @KeepForSdk

    /* renamed from: c */
    public static final Status f18815c = new Status(8);
    @KeepForSdk

    /* renamed from: d */
    public static final Status f18816d = new Status(15);
    @KeepForSdk

    /* renamed from: e */
    public static final Status f18817e = new Status(16);

    /* renamed from: g */
    private static final Status f18819g = new Status(17);
    @KeepForSdk

    /* renamed from: f */
    public static final Status f18818f = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new C2745y();

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    @KeepForSdk
    public Status(@SafeParcelable.Param(m18766id = 1000) int i, @SafeParcelable.Param(m18766id = 1) int i2, @Nullable @SafeParcelable.Param(m18766id = 2) String str, @Nullable @SafeParcelable.Param(m18766id = 3) PendingIntent pendingIntent) {
        this.f18820h = i;
        this.f18821i = i2;
        this.f18822j = str;
        this.f18823k = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.AbstractC2736p
    @KeepForSdk
    /* renamed from: a */
    public final Status mo15624a() {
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
    public final void m19868a(Activity activity, int i) throws IntentSender.SendIntentException {
        if (m19866c()) {
            activity.startIntentSenderForResult(this.f18823k.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    @Nullable
    /* renamed from: b */
    public final String m19867b() {
        return this.f18822j;
    }

    @VisibleForTesting
    /* renamed from: c */
    public final boolean m19866c() {
        return this.f18823k != null;
    }

    /* renamed from: d */
    public final boolean m19865d() {
        return this.f18821i <= 0;
    }

    /* renamed from: e */
    public final boolean m19864e() {
        return this.f18821i == 16;
    }

    /* renamed from: f */
    public final boolean m19863f() {
        return this.f18821i == 14;
    }

    /* renamed from: g */
    public final int m19862g() {
        return this.f18821i;
    }

    /* renamed from: h */
    public final PendingIntent m19861h() {
        return this.f18823k;
    }

    public final int hashCode() {
        return C2899y.m18675a(Integer.valueOf(this.f18820h), Integer.valueOf(this.f18821i), this.f18822j, this.f18823k);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f18820h == status.f18820h && this.f18821i == status.f18821i && C2899y.m18676a(this.f18822j, status.f18822j) && C2899y.m18676a(this.f18823k, status.f18823k);
    }

    /* renamed from: i */
    public final String m19860i() {
        String str = this.f18822j;
        return str != null ? str : C2576f.m19819a(this.f18821i);
    }

    public final String toString() {
        return C2899y.m18677a(this).m18674a("statusCode", m19860i()).m18674a("resolution", this.f18823k).toString();
    }

    @Override // android.os.Parcelable
    @KeepForSdk
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, m19862g());
        C2890a.m18743a(parcel, 2, m19867b(), false);
        C2890a.m18753a(parcel, 3, (Parcelable) this.f18823k, i, false);
        C2890a.m18758a(parcel, 1000, this.f18820h);
        C2890a.m18763a(parcel, a);
    }
}
