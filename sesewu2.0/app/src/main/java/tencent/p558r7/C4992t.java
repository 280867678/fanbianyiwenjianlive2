package tencent.p558r7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.t */
/* loaded from: classes.dex */
public final class C4992t extends AbstractC2140a implements Iterable<String> {
    public static final Parcelable.Creator<C4992t> CREATOR = new C5004u();

    /* renamed from: a */
    public final Bundle f19427a;

    public C4992t(Bundle bundle) {
        this.f19427a = bundle;
    }

    /* renamed from: A */
    public final String m3941A(String str) {
        return this.f19427a.getString(str);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new C4980s(this);
    }

    public final String toString() {
        return this.f19427a.toString();
    }

    /* renamed from: w */
    public final Bundle m3940w() {
        return new Bundle(this.f19427a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        C5817h0.m2441l0(parcel, 2, m3940w(), false);
        C5817h0.m2508J0(parcel, r0);
    }

    /* renamed from: x */
    public final Double m3939x() {
        return Double.valueOf(this.f19427a.getDouble("value"));
    }

    /* renamed from: y */
    public final Long m3938y() {
        return Long.valueOf(this.f19427a.getLong("value"));
    }

    /* renamed from: z */
    public final Object m3937z(String str) {
        return this.f19427a.get(str);
    }
}
