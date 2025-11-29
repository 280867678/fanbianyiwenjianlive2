package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.coloros.ocs.base.a.e;
import com.coloros.ocs.base.a.e.a;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import com.coloros.ocs.base.internal.safeparcel.b;
import java.util.Arrays;

public class Status extends AbstractSafeParcelable {
    public static final Creator<Status> CREATOR = new b();
    private int a;
    private int b;
    private String c;
    private PendingIntent d;

    Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = pendingIntent;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), this.c, this.d});
    }

    public String toString() {
        a a = e.a(this);
        Object obj = this.c;
        if (obj == null) {
            obj = CommonStatusCodes.getStatusCodeString(this.b);
        }
        return a.a("statusCode", obj).a("resolution", this.d).toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            if (this.a == status.a && this.b == status.b && e.a(this.c, status.c) && e.a(this.d, status.d) != null) {
                return true;
            }
        }
        return null;
    }

    public void writeToParcel(Parcel parcel, int i) {
        int b = b.b(parcel, 20293);
        b.a(parcel, 1, this.b);
        b.a(parcel, 1000, this.a);
        String str = this.c;
        if (str != null) {
            int b2 = b.b(parcel, 2);
            parcel.writeString(str);
            b.a(parcel, b2);
        }
        Parcelable parcelable = this.d;
        if (parcelable != null) {
            b2 = b.b(parcel, 3);
            parcelable.writeToParcel(parcel, i);
            b.a(parcel, b2);
        }
        b.a(parcel, b);
    }
}
