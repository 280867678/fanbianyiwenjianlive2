package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.a.e;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import com.coloros.ocs.base.internal.safeparcel.b;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class Status extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new b();

    /* renamed from: a  reason: collision with root package name */
    private int f467a;

    /* renamed from: b  reason: collision with root package name */
    private int f468b;
    private String c;
    private PendingIntent d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.f467a = i;
        this.f468b = i2;
        this.c = str;
        this.d = pendingIntent;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f467a), Integer.valueOf(this.f468b), this.c, this.d});
    }

    public String toString() {
        e.a a2 = e.a(this);
        String str = this.c;
        if (str == null) {
            str = CommonStatusCodes.getStatusCodeString(this.f468b);
        }
        a2.a("statusCode", str);
        a2.a("resolution", this.d);
        return a2.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            if (this.f467a == status.f467a && this.f468b == status.f468b && e.a(this.c, status.c) && e.a(this.d, status.d)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int b2 = b.b(parcel, 20293);
        b.a(parcel, 1, this.f468b);
        b.a(parcel, 1000, this.f467a);
        String str = this.c;
        if (str != null) {
            int b3 = b.b(parcel, 2);
            parcel.writeString(str);
            b.a(parcel, b3);
        }
        PendingIntent pendingIntent = this.d;
        if (pendingIntent != null) {
            int b4 = b.b(parcel, 3);
            pendingIntent.writeToParcel(parcel, i);
            b.a(parcel, b4);
        }
        b.a(parcel, b2);
    }
}
