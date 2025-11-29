package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;

@KeepForSdk
@KeepName
/* loaded from: classes.dex */
public final class BinderWrapper implements Parcelable {
    public static final Parcelable.Creator<BinderWrapper> CREATOR = new C2818aw();

    /* renamed from: a */
    private IBinder f19394a;

    public BinderWrapper() {
        this.f19394a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @KeepForSdk
    public BinderWrapper(IBinder iBinder) {
        this.f19394a = null;
        this.f19394a = iBinder;
    }

    private BinderWrapper(Parcel parcel) {
        this.f19394a = null;
        this.f19394a = parcel.readStrongBinder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.f19394a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ BinderWrapper(Parcel parcel, C2818aw awVar) {
        this(parcel);
    }
}
