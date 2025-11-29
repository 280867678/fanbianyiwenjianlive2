package com.huawei.hms.p313c;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Objects;

/* renamed from: com.huawei.hms.c.d */
/* loaded from: classes.dex */
public final class ConnectionResult implements Parcelable {
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new Parcelable.Creator<ConnectionResult>() { // from class: com.huawei.hms.c.d.1
        /* renamed from: a */
        public ConnectionResult createFromParcel(Parcel parcel) {
            return new ConnectionResult(parcel);
        }

        /* renamed from: a */
        public ConnectionResult[] newArray(int i) {
            return new ConnectionResult[i];
        }
    };

    /* renamed from: a */
    private int f15407a;

    /* renamed from: b */
    private PendingIntent f15408b;

    /* renamed from: c */
    private String f15409c;

    /* renamed from: d */
    private int f15410d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    ConnectionResult(int i, int i2, PendingIntent pendingIntent, String str) {
        this.f15407a = 1;
        this.f15408b = null;
        this.f15409c = null;
        this.f15407a = i;
        this.f15410d = i2;
        this.f15408b = pendingIntent;
        this.f15409c = str;
    }

    public ConnectionResult(int i) {
        this(i, (PendingIntent) null);
    }

    public ConnectionResult(int i, PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public ConnectionResult(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str);
    }

    /* renamed from: a */
    public int m9259a() {
        return this.f15410d;
    }

    /* renamed from: b */
    public final String m9258b() {
        return this.f15409c;
    }

    /* renamed from: c */
    public final PendingIntent m9257c() {
        return this.f15408b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f15407a);
        parcel.writeInt(this.f15410d);
        parcel.writeString(this.f15409c);
        this.f15408b.writeToParcel(parcel, i);
    }

    private ConnectionResult(Parcel parcel) {
        this.f15407a = 1;
        this.f15408b = null;
        this.f15409c = null;
        this.f15407a = parcel.readInt();
        this.f15410d = parcel.readInt();
        this.f15409c = parcel.readString();
        Parcelable parcelable = (Parcelable) PendingIntent.CREATOR.createFromParcel(parcel);
        if (parcelable != null) {
            this.f15408b = (PendingIntent) parcelable;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if ((obj instanceof ConnectionResult) && this.f15407a == ((ConnectionResult) obj).f15407a && this.f15410d == ((ConnectionResult) obj).f15410d && this.f15409c.equals(((ConnectionResult) obj).f15409c)) {
                if (this.f15408b.equals(((ConnectionResult) obj).f15408b)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public int hashCode() {
        return Objects.m9094a(Long.valueOf(this.f15407a), Long.valueOf(m9259a()), m9258b(), this.f15408b);
    }
}
