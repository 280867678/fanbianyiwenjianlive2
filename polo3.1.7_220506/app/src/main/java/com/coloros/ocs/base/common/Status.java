package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import p067e.p119e.p120a.p121a.p122c.C4265c;
import p067e.p119e.p120a.p121a.p123d.C4296d;
import p067e.p119e.p120a.p121a.p123d.p125e.C4297a;
import p067e.p119e.p120a.p121a.p126e.p127b.C4299a;

/* loaded from: classes.dex */
public class Status extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new C4296d();

    /* renamed from: b */
    public int f1505b;

    /* renamed from: c */
    public int f1506c;

    /* renamed from: d */
    public String f1507d;

    /* renamed from: e */
    public PendingIntent f1508e;

    public Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.f1505b = i;
        this.f1506c = i2;
        this.f1507d = str;
        this.f1508e = pendingIntent;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            if (this.f1505b == status.f1505b && this.f1506c == status.f1506c && C4265c.m9328a(this.f1507d, status.f1507d) && C4265c.m9328a(this.f1508e, status.f1508e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f1505b), Integer.valueOf(this.f1506c), this.f1507d, this.f1508e});
    }

    public String toString() {
        C4265c.C4266a a = C4265c.m9329a(this);
        String str = this.f1507d;
        if (str == null) {
            str = C4297a.m9273a(this.f1506c);
        }
        a.m9327a("statusCode", str);
        a.m9327a("resolution", this.f1508e);
        return a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int b = C4299a.m9270b(parcel, 20293);
        C4299a.m9271a(parcel, 1, this.f1506c);
        C4299a.m9271a(parcel, 1000, this.f1505b);
        String str = this.f1507d;
        if (str != null) {
            int b2 = C4299a.m9270b(parcel, 2);
            parcel.writeString(str);
            C4299a.m9272a(parcel, b2);
        }
        PendingIntent pendingIntent = this.f1508e;
        if (pendingIntent != null) {
            int b3 = C4299a.m9270b(parcel, 3);
            pendingIntent.writeToParcel(parcel, i);
            C4299a.m9272a(parcel, b3);
        }
        C4299a.m9272a(parcel, b);
    }
}
