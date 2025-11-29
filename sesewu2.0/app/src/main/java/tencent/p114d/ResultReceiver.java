package tencent.p114d;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p114d.IResultReceiver;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: tencent.d.b */
/* loaded from: classes.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new C1463a();

    /* renamed from: a */
    public IResultReceiver f7140a;

    /* compiled from: ResultReceiver.java */
    /* renamed from: tencent.d.b$a */
    /* loaded from: classes.dex */
    public class C1463a implements Parcelable.Creator<ResultReceiver> {
        @Override // android.os.Parcelable.Creator
        public ResultReceiver createFromParcel(Parcel parcel) {
            return new ResultReceiver(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ResultReceiver[] newArray(int i) {
            return new ResultReceiver[i];
        }
    }

    /* compiled from: ResultReceiver.java */
    /* renamed from: tencent.d.b$b */
    /* loaded from: classes.dex */
    public class BinderC1464b extends IResultReceiver.AbstractBinderC1461a {
        public BinderC1464b() {
        }
    }

    public ResultReceiver(Parcel parcel) {
        IResultReceiver aVar;
        IBinder readStrongBinder = parcel.readStrongBinder();
        int i = IResultReceiver.AbstractBinderC1461a.f7138a;
        if (readStrongBinder == null) {
            aVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.os.IResultReceiver");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IResultReceiver)) {
                aVar = new IResultReceiver.AbstractBinderC1461a.C1462a(readStrongBinder);
            } else {
                aVar = (IResultReceiver) queryLocalInterface;
            }
        }
        this.f7140a = aVar;
    }

    /* renamed from: a */
    public void mo9303a(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            if (this.f7140a == null) {
                this.f7140a = new BinderC1464b();
            }
            parcel.writeStrongBinder(this.f7140a.asBinder());
        }
    }
}
