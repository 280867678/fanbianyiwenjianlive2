package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import e.e.a.a.c.c;
import e.e.a.a.d.d;
import e.e.a.a.d.e.a;
import java.util.Arrays;

/* loaded from: classes.dex */
public class Status extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new d();

    /* renamed from: b  reason: collision with root package name */
    public int f934b;

    /* renamed from: c  reason: collision with root package name */
    public int f935c;

    /* renamed from: d  reason: collision with root package name */
    public String f936d;

    /* renamed from: e  reason: collision with root package name */
    public PendingIntent f937e;

    public Status(int i2, int i3, String str, PendingIntent pendingIntent) {
        this.f934b = i2;
        this.f935c = i3;
        this.f936d = str;
        this.f937e = pendingIntent;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            if (this.f934b == status.f934b && this.f935c == status.f935c && c.a(this.f936d, status.f936d) && c.a(this.f937e, status.f937e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f934b), Integer.valueOf(this.f935c), this.f936d, this.f937e});
    }

    public String toString() {
        c.a a2 = c.a(this);
        String str = this.f936d;
        if (str == null) {
            str = a.a(this.f935c);
        }
        a2.a("statusCode", str);
        a2.a("resolution", this.f937e);
        return a2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int b2 = e.e.a.a.e.b.a.b(parcel, 20293);
        e.e.a.a.e.b.a.a(parcel, 1, this.f935c);
        e.e.a.a.e.b.a.a(parcel, 1000, this.f934b);
        String str = this.f936d;
        if (str != null) {
            int b3 = e.e.a.a.e.b.a.b(parcel, 2);
            parcel.writeString(str);
            e.e.a.a.e.b.a.a(parcel, b3);
        }
        PendingIntent pendingIntent = this.f937e;
        if (pendingIntent != null) {
            int b4 = e.e.a.a.e.b.a.b(parcel, 3);
            pendingIntent.writeToParcel(parcel, i2);
            e.e.a.a.e.b.a.a(parcel, b4);
        }
        e.e.a.a.e.b.a.a(parcel, b2);
    }
}
