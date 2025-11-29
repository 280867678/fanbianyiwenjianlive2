package cn.p065a.p066a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: cn.a.a.a */
/* loaded from: classes.dex */
public class C0901a implements Parcelable {
    public static final Parcelable.Creator<C0901a> CREATOR = new C0906f();

    /* renamed from: a */
    public String f5185a;

    /* renamed from: b */
    public Bundle f5186b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C0901a(Parcel parcel) {
        this.f5185a = parcel.readString();
        this.f5186b = parcel.readBundle();
    }

    public C0901a(String str, Bundle bundle) {
        this.f5185a = str;
        this.f5186b = bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5185a);
        parcel.writeBundle(this.f5186b);
    }
}
