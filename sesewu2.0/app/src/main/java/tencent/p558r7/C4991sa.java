package tencent.p558r7;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import tencent.p217g7.AbstractC2140a;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.sa */
/* loaded from: classes.dex */
public final class C4991sa extends AbstractC2140a {
    public static final Parcelable.Creator<C4991sa> CREATOR = new C5003ta();

    /* renamed from: a */
    public final String f19403a;

    /* renamed from: b */
    public final String f19404b;

    /* renamed from: c */
    public final String f19405c;

    /* renamed from: d */
    public final String f19406d;

    /* renamed from: e */
    public final long f19407e;

    /* renamed from: f */
    public final long f19408f;

    /* renamed from: g */
    public final String f19409g;

    /* renamed from: h */
    public final boolean f19410h;

    /* renamed from: i */
    public final boolean f19411i;

    /* renamed from: j */
    public final long f19412j;

    /* renamed from: k */
    public final String f19413k;

    /* renamed from: l */
    public final long f19414l;

    /* renamed from: m */
    public final long f19415m;

    /* renamed from: n */
    public final int f19416n;

    /* renamed from: o */
    public final boolean f19417o;

    /* renamed from: p */
    public final boolean f19418p;

    /* renamed from: q */
    public final String f19419q;

    /* renamed from: r */
    public final Boolean f19420r;

    /* renamed from: s */
    public final long f19421s;

    /* renamed from: t */
    public final List f19422t;

    /* renamed from: u */
    public final String f19423u;

    /* renamed from: v */
    public final String f19424v;

    /* renamed from: w */
    public final String f19425w;

    /* renamed from: x */
    public final String f19426x;

    public C4991sa(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10) {
        C5817h0.m2436n(str);
        this.f19403a = str;
        this.f19404b = true != TextUtils.isEmpty(str2) ? str2 : null;
        this.f19405c = str3;
        this.f19412j = j;
        this.f19406d = str4;
        this.f19407e = j2;
        this.f19408f = j3;
        this.f19409g = str5;
        this.f19410h = z;
        this.f19411i = z2;
        this.f19413k = str6;
        this.f19414l = j4;
        this.f19415m = j5;
        this.f19416n = i;
        this.f19417o = z3;
        this.f19418p = z4;
        this.f19419q = str7;
        this.f19420r = bool;
        this.f19421s = j6;
        this.f19422t = list;
        this.f19423u = null;
        this.f19424v = str8;
        this.f19425w = str9;
        this.f19426x = str10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        C5817h0.m2432o0(parcel, 2, this.f19403a, false);
        C5817h0.m2432o0(parcel, 3, this.f19404b, false);
        C5817h0.m2432o0(parcel, 4, this.f19405c, false);
        C5817h0.m2432o0(parcel, 5, this.f19406d, false);
        long j = this.f19407e;
        parcel.writeInt(524294);
        parcel.writeLong(j);
        long j2 = this.f19408f;
        parcel.writeInt(524295);
        parcel.writeLong(j2);
        C5817h0.m2432o0(parcel, 8, this.f19409g, false);
        boolean z = this.f19410h;
        parcel.writeInt(262153);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.f19411i;
        parcel.writeInt(262154);
        parcel.writeInt(z2 ? 1 : 0);
        long j3 = this.f19412j;
        parcel.writeInt(524299);
        parcel.writeLong(j3);
        C5817h0.m2432o0(parcel, 12, this.f19413k, false);
        long j4 = this.f19414l;
        parcel.writeInt(524301);
        parcel.writeLong(j4);
        long j5 = this.f19415m;
        parcel.writeInt(524302);
        parcel.writeLong(j5);
        int i2 = this.f19416n;
        parcel.writeInt(262159);
        parcel.writeInt(i2);
        boolean z3 = this.f19417o;
        parcel.writeInt(262160);
        parcel.writeInt(z3 ? 1 : 0);
        boolean z4 = this.f19418p;
        parcel.writeInt(262162);
        parcel.writeInt(z4 ? 1 : 0);
        C5817h0.m2432o0(parcel, 19, this.f19419q, false);
        Boolean bool = this.f19420r;
        if (bool != null) {
            parcel.writeInt(262165);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        long j6 = this.f19421s;
        parcel.writeInt(524310);
        parcel.writeLong(j6);
        List<String> list = this.f19422t;
        if (list != null) {
            int r02 = C5817h0.m2425r0(parcel, 23);
            parcel.writeStringList(list);
            C5817h0.m2508J0(parcel, r02);
        }
        C5817h0.m2432o0(parcel, 24, this.f19423u, false);
        C5817h0.m2432o0(parcel, 25, this.f19424v, false);
        C5817h0.m2432o0(parcel, 26, this.f19425w, false);
        C5817h0.m2432o0(parcel, 27, this.f19426x, false);
        C5817h0.m2508J0(parcel, r0);
    }

    public C4991sa(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, long j5, int i, boolean z3, boolean z4, String str7, Boolean bool, long j6, List list, String str8, String str9, String str10, String str11) {
        this.f19403a = str;
        this.f19404b = str2;
        this.f19405c = str3;
        this.f19412j = j3;
        this.f19406d = str4;
        this.f19407e = j;
        this.f19408f = j2;
        this.f19409g = str5;
        this.f19410h = z;
        this.f19411i = z2;
        this.f19413k = str6;
        this.f19414l = j4;
        this.f19415m = j5;
        this.f19416n = i;
        this.f19417o = z3;
        this.f19418p = z4;
        this.f19419q = str7;
        this.f19420r = bool;
        this.f19421s = j6;
        this.f19422t = list;
        this.f19423u = str8;
        this.f19424v = str9;
        this.f19425w = str10;
        this.f19426x = str11;
    }
}
