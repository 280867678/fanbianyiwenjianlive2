package com.huawei.hms.support.api.p337a;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.p318e.p319a.p320a.Packed;
import java.util.Arrays;

/* renamed from: com.huawei.hms.support.api.a.h */
/* loaded from: classes.dex */
public final class Status extends Result implements Parcelable {
    @Packed

    /* renamed from: j */
    private PendingIntent f16246j;
    @Packed

    /* renamed from: k */
    private Intent f16247k;
    @Packed

    /* renamed from: l */
    private int f16248l;
    @Packed

    /* renamed from: m */
    private String f16249m;

    /* renamed from: a */
    public static final Status f16237a = new Status(0);

    /* renamed from: b */
    public static final Status f16238b = new Status(1);
    @Deprecated

    /* renamed from: c */
    public static final Status f16239c = new Status(16);
    @Deprecated

    /* renamed from: d */
    public static final Status f16240d = new Status(18);
    @Deprecated

    /* renamed from: e */
    public static final Status f16241e = new Status(8);
    @Deprecated

    /* renamed from: f */
    public static final Status f16242f = new Status(14);
    @Deprecated

    /* renamed from: g */
    public static final Status f16243g = new Status(15);

    /* renamed from: h */
    public static final Status f16244h = new Status(404);

    /* renamed from: i */
    public static final Status f16245i = new Status(500);
    public static final Parcelable.Creator<Status> CREATOR = new Parcelable.Creator() { // from class: com.huawei.hms.support.api.a.h.1
        /* renamed from: a */
        public Status createFromParcel(Parcel parcel) {
            return new Status(parcel.readInt(), parcel.readString(), PendingIntent.readPendingIntentOrNullFromParcel(parcel));
        }

        /* renamed from: a */
        public Status[] newArray(int i) {
            return new Status[i];
        }
    };

    @Override // com.huawei.hms.support.api.p337a.Result
    /* renamed from: b */
    public Status mo8041b() {
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Status(int i) {
        this(i, null);
    }

    public Status(int i, String str) {
        this.f16248l = i;
        this.f16249m = str;
    }

    public Status(int i, String str, PendingIntent pendingIntent) {
        this.f16248l = i;
        this.f16249m = str;
        this.f16246j = pendingIntent;
    }

    /* renamed from: a */
    private static boolean m8042a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public int m8043a() {
        return this.f16248l;
    }

    /* renamed from: c */
    public String m8040c() {
        return this.f16249m;
    }

    /* renamed from: d */
    public PendingIntent m8039d() {
        return this.f16246j;
    }

    /* renamed from: e */
    public boolean m8038e() {
        return this.f16248l <= 0;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f16248l), this.f16249m, this.f16246j});
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Status)) {
            return false;
        }
        Status hVar = (Status) obj;
        return this.f16248l == hVar.f16248l && m8042a(this.f16249m, hVar.f16249m) && m8042a(this.f16246j, hVar.f16246j);
    }

    public String toString() {
        return "{statusCode: " + this.f16248l + ", statusMessage: " + this.f16249m + ", pendingIntent: " + this.f16246j + ", }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16248l);
        parcel.writeString(this.f16249m);
        PendingIntent pendingIntent = this.f16246j;
        if (pendingIntent != null) {
            pendingIntent.writeToParcel(parcel, i);
        }
        PendingIntent.writePendingIntentOrNullToParcel(this.f16246j, parcel);
        Intent intent = this.f16247k;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }
}
