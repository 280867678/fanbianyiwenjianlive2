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
    public static final Parcelable.Creator<BinderWrapper> CREATOR = new y0();
    private IBinder o0;

    public BinderWrapper() {
        this.o0 = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.o0);
    }

    @KeepForSdk
    public BinderWrapper(IBinder iBinder) {
        this.o0 = null;
        this.o0 = iBinder;
    }

    private BinderWrapper(Parcel parcel) {
        this.o0 = null;
        this.o0 = parcel.readStrongBinder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ BinderWrapper(Parcel parcel, y0 y0Var) {
        this(parcel);
    }
}
