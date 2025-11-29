package tencent.p558r7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.ka */
/* loaded from: classes.dex */
public final class C4895ka extends AbstractC2140a {
    public static final Parcelable.Creator<C4895ka> CREATOR = new C4907la();

    /* renamed from: a */
    public final int f19039a;

    /* renamed from: b */
    public final String f19040b;

    /* renamed from: c */
    public final long f19041c;

    /* renamed from: d */
    public final Long f19042d;

    /* renamed from: e */
    public final String f19043e;

    /* renamed from: f */
    public final String f19044f;

    /* renamed from: g */
    public final Double f19045g;

    public C4895ka(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.f19039a = i;
        this.f19040b = str;
        this.f19041c = j;
        this.f19042d = l;
        if (i == 1) {
            this.f19045g = f != null ? Double.valueOf(f.doubleValue()) : null;
        } else {
            this.f19045g = d;
        }
        this.f19043e = str2;
        this.f19044f = str3;
    }

    /* renamed from: w */
    public final Object m4117w() {
        Long l = this.f19042d;
        if (l != null) {
            return l;
        }
        Double d = this.f19045g;
        if (d != null) {
            return d;
        }
        String str = this.f19043e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C4907la.m4090a(this, parcel, i);
    }

    public C4895ka(C4919ma maVar) {
        this(maVar.f19112c, maVar.f19113d, maVar.f19114e, maVar.f19111b);
    }

    public C4895ka(String str, long j, Object obj, String str2) {
        C5817h0.m2436n(str);
        this.f19039a = 2;
        this.f19040b = str;
        this.f19041c = j;
        this.f19044f = str2;
        if (obj == null) {
            this.f19042d = null;
            this.f19045g = null;
            this.f19043e = null;
        } else if (obj instanceof Long) {
            this.f19042d = (Long) obj;
            this.f19045g = null;
            this.f19043e = null;
        } else if (obj instanceof String) {
            this.f19042d = null;
            this.f19045g = null;
            this.f19043e = (String) obj;
        } else if (obj instanceof Double) {
            this.f19042d = null;
            this.f19045g = (Double) obj;
            this.f19043e = null;
        } else {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
