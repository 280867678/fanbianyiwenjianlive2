package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import com.coloros.ocs.base.internal.safeparcel.C1626b;
import com.coloros.ocs.base.p026a.C1606e;
import java.util.Arrays;

/* loaded from: classes7.dex */
public class Status extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new C1623b();

    /* renamed from: a */
    private int f945a;

    /* renamed from: b */
    private int f946b;

    /* renamed from: c */
    private String f947c;

    /* renamed from: d */
    private PendingIntent f948d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.f945a = i;
        this.f946b = i2;
        this.f947c = str;
        this.f948d = pendingIntent;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f945a), Integer.valueOf(this.f946b), this.f947c, this.f948d});
    }

    public String toString() {
        C1606e.C1607a a = C1606e.m1735a(this);
        String str = this.f947c;
        if (str == null) {
            str = CommonStatusCodes.getStatusCodeString(this.f946b);
        }
        return a.m1733a("statusCode", str).m1733a("resolution", this.f948d).toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            if (this.f945a == status.f945a && this.f946b == status.f946b && C1606e.m1734a(this.f947c, status.f947c) && C1606e.m1734a(this.f948d, status.f948d)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int b = C1626b.m1690b(parcel, 20293);
        C1626b.m1691a(parcel, 1, this.f946b);
        C1626b.m1691a(parcel, 1000, this.f945a);
        String str = this.f947c;
        if (str != null) {
            int b2 = C1626b.m1690b(parcel, 2);
            parcel.writeString(str);
            C1626b.m1692a(parcel, b2);
        }
        PendingIntent pendingIntent = this.f948d;
        if (pendingIntent != null) {
            int b3 = C1626b.m1690b(parcel, 3);
            pendingIntent.writeToParcel(parcel, i);
            C1626b.m1692a(parcel, b3);
        }
        C1626b.m1692a(parcel, b);
    }
}
