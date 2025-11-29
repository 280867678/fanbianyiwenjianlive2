package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import com.coloros.ocs.base.internal.safeparcel.C1224b;
import com.coloros.ocs.base.p055a.C1205e;
import java.util.Arrays;

public class Status extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new C1221b();

    /* renamed from: a */
    private int f1260a;

    /* renamed from: b */
    private int f1261b;

    /* renamed from: c */
    private String f1262c;

    /* renamed from: d */
    private PendingIntent f1263d;

    Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.f1260a = i;
        this.f1261b = i2;
        this.f1262c = str;
        this.f1263d = pendingIntent;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1260a), Integer.valueOf(this.f1261b), this.f1262c, this.f1263d});
    }

    public String toString() {
        C1205e.C1206a a = C1205e.m1600a(this);
        String str = this.f1262c;
        if (str == null) {
            str = CommonStatusCodes.getStatusCodeString(this.f1261b);
        }
        a.mo21806a("statusCode", str);
        a.mo21806a("resolution", this.f1263d);
        return a.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            return this.f1260a == status.f1260a && this.f1261b == status.f1261b && C1205e.m1601a(this.f1262c, status.f1262c) && C1205e.m1601a(this.f1263d, status.f1263d);
        }
    }

    public void writeToParcel(Parcel parcel, int i) {
        int b = C1224b.m1641b(parcel, 20293);
        C1224b.m1640a(parcel, 1, this.f1261b);
        C1224b.m1640a(parcel, 1000, this.f1260a);
        String str = this.f1262c;
        if (str != null) {
            int b2 = C1224b.m1641b(parcel, 2);
            parcel.writeString(str);
            C1224b.m1639a(parcel, b2);
        }
        PendingIntent pendingIntent = this.f1263d;
        if (pendingIntent != null) {
            int b3 = C1224b.m1641b(parcel, 3);
            pendingIntent.writeToParcel(parcel, i);
            C1224b.m1639a(parcel, b3);
        }
        C1224b.m1639a(parcel, b);
    }
}
