package com.coloros.ocs.base.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.coloros.ocs.base.common.p131b.C4096b;
import com.coloros.ocs.base.internal.safeparcel.AbstractSafeParcelable;
import com.coloros.ocs.base.internal.safeparcel.C4101b;
import com.coloros.ocs.base.p128a.C4017e;
import com.umeng.commonsdk.proguard.C16041ao;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class Status extends AbstractSafeParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new C4097c();

    /* renamed from: a */
    private int f11803a;

    /* renamed from: b */
    private int f11804b;

    /* renamed from: c */
    private String f11805c;

    /* renamed from: d */
    private PendingIntent f11806d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Status(int i, int i2, String str, PendingIntent pendingIntent) {
        this.f11803a = i;
        this.f11804b = i2;
        this.f11805c = str;
        this.f11806d = pendingIntent;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f11803a), Integer.valueOf(this.f11804b), this.f11805c, this.f11806d});
    }

    public String toString() {
        C4017e.C4018a a = C4017e.m57123a(this);
        String str = this.f11805c;
        if (str == null) {
            str = C4096b.m56919a(this.f11804b);
        }
        return a.m57121a("statusCode", str).m57121a(C16041ao.f49897y, this.f11806d).toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof Status) {
            Status status = (Status) obj;
            if (this.f11803a == status.f11803a && this.f11804b == status.f11804b && C4017e.m57122a(this.f11805c, status.f11805c) && C4017e.m57122a(this.f11806d, status.f11806d)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int b = C4101b.m56910b(parcel, 20293);
        C4101b.m56911a(parcel, 1, this.f11804b);
        C4101b.m56911a(parcel, 1000, this.f11803a);
        String str = this.f11805c;
        if (str != null) {
            int b2 = C4101b.m56910b(parcel, 2);
            parcel.writeString(str);
            C4101b.m56912a(parcel, b2);
        }
        PendingIntent pendingIntent = this.f11806d;
        if (pendingIntent != null) {
            int b3 = C4101b.m56910b(parcel, 3);
            pendingIntent.writeToParcel(parcel, i);
            C4101b.m56912a(parcel, b3);
        }
        C4101b.m56912a(parcel, b);
    }
}
