package tencent.p558r7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import tencent.p217g7.AbstractC2140a;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.v */
/* loaded from: classes.dex */
public final class C5016v extends AbstractC2140a {
    public static final Parcelable.Creator<C5016v> CREATOR = new C5028w();

    /* renamed from: a */
    public final String f19472a;

    /* renamed from: b */
    public final C4992t f19473b;

    /* renamed from: c */
    public final String f19474c;

    /* renamed from: d */
    public final long f19475d;

    public C5016v(C5016v vVar, long j) {
        Objects.requireNonNull(vVar, "null reference");
        this.f19472a = vVar.f19472a;
        this.f19473b = vVar.f19473b;
        this.f19474c = vVar.f19474c;
        this.f19475d = j;
    }

    public final String toString() {
        String str = this.f19474c;
        String str2 = this.f19472a;
        String valueOf = String.valueOf(this.f19473b);
        StringBuilder X = outline.m3642X("origin=", str, ",name=", str2, ",params=");
        X.append(valueOf);
        return X.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C5028w.m3911a(this, parcel, i);
    }

    public C5016v(String str, C4992t tVar, String str2, long j) {
        this.f19472a = str;
        this.f19473b = tVar;
        this.f19474c = str2;
        this.f19475d = j;
    }
}
