package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import tencent.p154e7.C1725a;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* loaded from: classes.dex */
public final class Scope extends AbstractC2140a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C1725a();

    /* renamed from: a */
    public final int f1913a;

    /* renamed from: b */
    public final String f1914b;

    public Scope(int i, String str) {
        C5817h0.m2439m(str, "scopeUri must not be null or empty");
        this.f1913a = i;
        this.f1914b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f1914b.equals(((Scope) obj).f1914b);
    }

    public int hashCode() {
        return this.f1914b.hashCode();
    }

    public String toString() {
        return this.f1914b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        int i2 = this.f1913a;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        C5817h0.m2432o0(parcel, 2, this.f1914b, false);
        C5817h0.m2508J0(parcel, r0);
    }
}
